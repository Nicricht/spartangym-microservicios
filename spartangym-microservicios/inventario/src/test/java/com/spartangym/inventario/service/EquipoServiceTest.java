package com.spartangym.inventario.service;

import com.spartangym.inventario.dto.EquipoCreateDTO;
import com.spartangym.inventario.dto.MantencionCreateDTO;
import com.spartangym.inventario.model.Equipo;
import com.spartangym.inventario.model.Mantencion;
import com.spartangym.inventario.repository.EquipoRepository;
import com.spartangym.inventario.repository.MantencionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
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
class EquipoServiceTest {

    @Mock
    private EquipoRepository equipoRepository;
    @Mock
    private MantencionRepository mantencionRepository;
    @InjectMocks
    private EquipoService service;

    @Test
    void crudEquipoYMantencionesFuncionan() {
        Equipo equipo = new Equipo(1, "Caminadora", "CARDIO", "ACTIVO", LocalDate.now());
        when(equipoRepository.findAll()).thenReturn(List.of(equipo));
        when(equipoRepository.findById(1)).thenReturn(Optional.of(equipo));
        when(equipoRepository.findById(99)).thenReturn(Optional.empty());
        when(equipoRepository.findByZonaIgnoreCase("CARDIO")).thenReturn(List.of(equipo));
        when(equipoRepository.findByEstadoIgnoreCase("ACTIVO")).thenReturn(List.of(equipo));
        when(equipoRepository.save(any(Equipo.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(equipoRepository.existsById(1)).thenReturn(true);
        when(equipoRepository.existsById(99)).thenReturn(false);

        assertEquals(1, service.listarEquipos().size());
        assertTrue(service.buscarEquipoPorId(1).isPresent());
        assertEquals(1, service.buscarPorZona("CARDIO").size());
        assertEquals(1, service.buscarPorEstado("ACTIVO").size());
        assertEquals("Caminadora", service.crearEquipo(equipoDto()).getNombre());
        assertTrue(service.actualizarEquipo(1, equipoDto()).isPresent());
        assertTrue(service.actualizarEquipo(99, equipoDto()).isEmpty());
        assertEquals("INACTIVO", service.cambiarEstadoEquipo(1, "inactivo").orElseThrow().getEstado());
        assertTrue(service.eliminarEquipo(1));
        assertFalse(service.eliminarEquipo(99));
        verify(equipoRepository).deleteById(1);

        when(mantencionRepository.save(any(Mantencion.class))).thenAnswer(invocation -> {
            Mantencion mantencion = invocation.getArgument(0);
            mantencion.setId(5);
            return mantencion;
        });
        Mantencion mantencion = new Mantencion(5, equipo, LocalDate.now(), "Revisión", 10000.0, "REGISTRADA");
        when(mantencionRepository.findByEquipo_Id(1)).thenReturn(List.of(mantencion));
        when(mantencionRepository.findByEstadoIgnoreCase("REGISTRADA")).thenReturn(List.of(mantencion));

        assertEquals(1, service.crearMantencion(1, mantencionDto()).getEquipoId());
        assertEquals(1, service.listarMantencionesPorEquipo(1).size());
        assertEquals(1, service.listarMantencionesPorEstado("REGISTRADA").size());
        assertThrows(IllegalArgumentException.class, () -> service.crearMantencion(99, mantencionDto()));
    }

    private EquipoCreateDTO equipoDto() {
        EquipoCreateDTO dto = new EquipoCreateDTO();
        dto.setNombre("Caminadora");
        dto.setZona("CARDIO");
        dto.setFechaCompra(LocalDate.now());
        return dto;
    }

    private MantencionCreateDTO mantencionDto() {
        MantencionCreateDTO dto = new MantencionCreateDTO();
        dto.setFecha(LocalDate.now());
        dto.setDescripcion("Revisión");
        dto.setCosto(10000.0);
        return dto;
    }
}
