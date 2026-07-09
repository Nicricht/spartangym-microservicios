package com.spartangym.finanzas.service;

import com.spartangym.finanzas.client.NotificacionesClient;
import com.spartangym.finanzas.client.PlanesClient;
import com.spartangym.finanzas.dto.DeudaCreateDTO;
import com.spartangym.finanzas.dto.PagoCreateDTO;
import com.spartangym.finanzas.dto.PlanDTO;
import com.spartangym.finanzas.model.Boleta;
import com.spartangym.finanzas.model.Deuda;
import com.spartangym.finanzas.model.Pago;
import com.spartangym.finanzas.repository.BoletaRepository;
import com.spartangym.finanzas.repository.DeudaRepository;
import com.spartangym.finanzas.repository.PagoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FinanzasServiceTest {

    @Mock
    private PagoRepository pagoRepository;
    @Mock
    private BoletaRepository boletaRepository;
    @Mock
    private DeudaRepository deudaRepository;
    @Mock
    private PlanesClient planesClient;
    @Mock
    private NotificacionesClient notificacionesClient;
    @InjectMocks
    private FinanzasService service;

    @Test
    void consultasDePagosBoletasYDeudasFuncionan() {
        Pago pago = pago();
        Boleta boleta = new Boleta(1, pago, "BOL-1", 29990.0, LocalDateTime.now());
        Deuda deuda = deuda();
        when(pagoRepository.findAll()).thenReturn(List.of(pago));
        when(pagoRepository.findById(1)).thenReturn(Optional.of(pago));
        when(pagoRepository.findById(99)).thenReturn(Optional.empty());
        when(pagoRepository.findByUsuarioId(10)).thenReturn(List.of(pago));
        when(pagoRepository.findByEstadoIgnoreCase("PAGADO")).thenReturn(List.of(pago));
        when(boletaRepository.findAll()).thenReturn(List.of(boleta));
        when(boletaRepository.findById(1)).thenReturn(Optional.of(boleta));
        when(boletaRepository.findByPago_Id(1)).thenReturn(Optional.of(boleta));
        when(deudaRepository.findAll()).thenReturn(List.of(deuda));
        when(deudaRepository.findById(1)).thenReturn(Optional.of(deuda));
        when(deudaRepository.findById(99)).thenReturn(Optional.empty());
        when(deudaRepository.findByUsuarioId(10)).thenReturn(List.of(deuda));
        when(deudaRepository.findByEstadoIgnoreCase("PENDIENTE")).thenReturn(List.of(deuda));
        when(deudaRepository.findByUsuarioIdAndEstadoIgnoreCase(10, "PENDIENTE")).thenReturn(List.of(deuda));

        assertEquals(1, service.listarPagos().size());
        assertTrue(service.buscarPagoPorId(1).isPresent());
        assertTrue(service.buscarPagoPorId(99).isEmpty());
        assertEquals(1, service.buscarPagosPorUsuario(10).size());
        assertEquals(1, service.buscarPagosPorEstado("PAGADO").size());
        assertEquals(1, service.listarBoletas().size());
        assertTrue(service.buscarBoletaPorId(1).isPresent());
        assertTrue(service.buscarBoletaPorPago(1).isPresent());
        assertEquals(1, service.listarDeudas().size());
        assertTrue(service.buscarDeudaPorId(1).isPresent());
        assertTrue(service.buscarDeudaPorId(99).isEmpty());
        assertEquals(1, service.buscarDeudasPorUsuario(10).size());
        assertEquals(1, service.buscarDeudasPorEstado("PENDIENTE").size());
        assertEquals(1, service.buscarDeudasPendientesPorUsuario(10).size());
    }

    @Test
    void registrarPagoCreaFlujoCompleto() {
        PlanDTO plan = new PlanDTO();
        plan.setId(2);
        plan.setNombre("Mensual");
        plan.setPrecio(29990.0);
        plan.setEstado("ACTIVO");
        when(planesClient.buscarPlanPorId(2)).thenReturn(plan);
        when(pagoRepository.save(any(Pago.class))).thenAnswer(invocation -> {
            Pago guardado = invocation.getArgument(0);
            guardado.setId(1);
            return guardado;
        });

        var resultado = service.registrarPago(pagoDto());

        assertEquals("PAGADO", resultado.getEstado());
        assertEquals(29990.0, resultado.getMonto());
        verify(boletaRepository).save(any(Boleta.class));
        verify(planesClient).crearMembresia(any());
        verify(notificacionesClient).crear(any());
    }

    @Test
    void deudaYAnulacionAplicanReglas() {
        Pago pago = pago();
        Deuda deuda = deuda();
        when(pagoRepository.findById(1)).thenReturn(Optional.of(pago));
        when(pagoRepository.save(any(Pago.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(deudaRepository.findById(1)).thenReturn(Optional.of(deuda));
        when(deudaRepository.findById(99)).thenReturn(Optional.empty());
        when(deudaRepository.save(any(Deuda.class))).thenAnswer(invocation -> {
            Deuda guardada = invocation.getArgument(0);
            guardada.setId(1);
            return guardada;
        });

        assertEquals("ANULADO", service.anularPago(1).orElseThrow().getEstado());
        assertThrows(IllegalArgumentException.class, () -> service.anularPago(1));
        assertEquals("PENDIENTE", service.crearDeuda(deudaDto()).getEstado());
        assertEquals("PAGADA", service.pagarDeuda(1).orElseThrow().getEstado());
        assertThrows(IllegalArgumentException.class, () -> service.pagarDeuda(1));
        deuda.setEstado("PENDIENTE");
        assertTrue(service.eliminarDeuda(1));
        assertFalse(service.eliminarDeuda(99));
        verify(deudaRepository).deleteById(1);
    }

    @Test
    void registrarPagoControlaPlanInvalidoYFallaRemota() {
        PlanDTO inactivo = new PlanDTO();
        inactivo.setEstado("INACTIVO");
        when(planesClient.buscarPlanPorId(2)).thenReturn(inactivo);
        assertThrows(IllegalArgumentException.class, () -> service.registrarPago(pagoDto()));

        when(planesClient.buscarPlanPorId(2)).thenThrow(new RuntimeException("sin conexión"));
        assertThrows(IllegalArgumentException.class, () -> service.registrarPago(pagoDto()));
    }

    private Pago pago() {
        return new Pago(1, 10, 2, 29990.0, "TARJETA", "PAGADO", LocalDateTime.now());
    }

    private Deuda deuda() {
        return new Deuda(1, 10, 15000.0, "Cuota", "PENDIENTE", LocalDate.now().plusDays(10));
    }

    private PagoCreateDTO pagoDto() {
        PagoCreateDTO dto = new PagoCreateDTO();
        dto.setUsuarioId(10);
        dto.setPlanId(2);
        dto.setMetodoPago("tarjeta");
        return dto;
    }

    private DeudaCreateDTO deudaDto() {
        DeudaCreateDTO dto = new DeudaCreateDTO();
        dto.setUsuarioId(10);
        dto.setMonto(15000.0);
        dto.setDescripcion("Cuota");
        dto.setFechaVencimiento(LocalDate.now().plusDays(10));
        return dto;
    }
}
