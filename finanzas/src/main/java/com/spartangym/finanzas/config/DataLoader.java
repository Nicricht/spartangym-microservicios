package com.spartangym.finanzas.config;

import com.spartangym.finanzas.model.Boleta;
import com.spartangym.finanzas.model.Deuda;
import com.spartangym.finanzas.model.Pago;
import com.spartangym.finanzas.repository.BoletaRepository;
import com.spartangym.finanzas.repository.DeudaRepository;
import com.spartangym.finanzas.repository.PagoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner cargarDatosIniciales(
            PagoRepository pagoRepository,
            BoletaRepository boletaRepository,
            DeudaRepository deudaRepository
    ) {
        return args -> {

            if (pagoRepository.count() == 0) {

                Pago pago1 = new Pago();
                pago1.setUsuarioId(1);
                pago1.setPlanId(1);
                pago1.setMonto(29990.0);
                pago1.setMetodoPago("TARJETA");
                pago1.setEstado("PAGADO");
                pago1.setFechaPago(LocalDateTime.now().minusDays(5));

                Pago pago2 = new Pago();
                pago2.setUsuarioId(2);
                pago2.setPlanId(2);
                pago2.setMonto(49990.0);
                pago2.setMetodoPago("TRANSFERENCIA");
                pago2.setEstado("PAGADO");
                pago2.setFechaPago(LocalDateTime.now().minusDays(3));

                Pago pago3 = new Pago();
                pago3.setUsuarioId(3);
                pago3.setPlanId(3);
                pago3.setMonto(19990.0);
                pago3.setMetodoPago("EFECTIVO");
                pago3.setEstado("ANULADO");
                pago3.setFechaPago(LocalDateTime.now().minusDays(1));

                Pago pagoGuardado1 = pagoRepository.save(pago1);
                Pago pagoGuardado2 = pagoRepository.save(pago2);
                Pago pagoGuardado3 = pagoRepository.save(pago3);

                Boleta boleta1 = new Boleta();
                boleta1.setPagoId(pagoGuardado1.getId());
                boleta1.setFolio("BOL-000001");
                boleta1.setTotal(pagoGuardado1.getMonto());
                boleta1.setFechaEmision(LocalDateTime.now().minusDays(5));

                Boleta boleta2 = new Boleta();
                boleta2.setPagoId(pagoGuardado2.getId());
                boleta2.setFolio("BOL-000002");
                boleta2.setTotal(pagoGuardado2.getMonto());
                boleta2.setFechaEmision(LocalDateTime.now().minusDays(3));

                Boleta boleta3 = new Boleta();
                boleta3.setPagoId(pagoGuardado3.getId());
                boleta3.setFolio("BOL-000003");
                boleta3.setTotal(pagoGuardado3.getMonto());
                boleta3.setFechaEmision(LocalDateTime.now().minusDays(1));

                boletaRepository.save(boleta1);
                boletaRepository.save(boleta2);
                boletaRepository.save(boleta3);
            }

            if (deudaRepository.count() == 0) {

                Deuda deuda1 = new Deuda();
                deuda1.setUsuarioId(1);
                deuda1.setMonto(29990.0);
                deuda1.setEstado("PENDIENTE");
                deuda1.setFechaVencimiento(LocalDate.now().plusDays(10));

                Deuda deuda2 = new Deuda();
                deuda2.setUsuarioId(2);
                deuda2.setMonto(15000.0);
                deuda2.setEstado("PENDIENTE");
                deuda2.setFechaVencimiento(LocalDate.now().plusDays(15));

                Deuda deuda3 = new Deuda();
                deuda3.setUsuarioId(3);
                deuda3.setMonto(49990.0);
                deuda3.setEstado("PAGADA");
                deuda3.setFechaVencimiento(LocalDate.now().minusDays(5));

                deudaRepository.save(deuda1);
                deudaRepository.save(deuda2);
                deudaRepository.save(deuda3);
            }

            System.out.println("Datos iniciales cargados correctamente en MS Finanzas");
        };
    }
}