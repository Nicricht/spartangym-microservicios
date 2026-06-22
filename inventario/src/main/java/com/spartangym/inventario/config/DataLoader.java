package com.spartangym.inventario.config;

import com.spartangym.inventario.model.Equipo;
import com.spartangym.inventario.model.Mantencion;
import com.spartangym.inventario.model.Producto;
import com.spartangym.inventario.repository.EquipoRepository;
import com.spartangym.inventario.repository.MantencionRepository;
import com.spartangym.inventario.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.List;

@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner cargarDatosInventario(
            ProductoRepository productoRepository,
            EquipoRepository equipoRepository,
            MantencionRepository mantencionRepository
    ) {
        return args -> {

            System.out.println("=======================================");
            System.out.println("Cargando datos iniciales - MS Inventario");
            System.out.println("Microservicio: spartan-inventario");
            System.out.println("Base de datos: db_spartangym_inventario");
            System.out.println("=======================================");

            if (productoRepository.count() == 0) {
                Producto p1 = new Producto();
                p1.setNombre("Proteína Whey Chocolate");
                p1.setCategoria("Suplemento");
                p1.setStockActual(5);
                p1.setStockMinimo(10);
                p1.setPrecioVenta(29990.0);
                p1.setEstado("ACTIVO");

                Producto p2 = new Producto();
                p2.setNombre("Bebida isotónica azul");
                p2.setCategoria("Bebida");
                p2.setStockActual(30);
                p2.setStockMinimo(10);
                p2.setPrecioVenta(1990.0);
                p2.setEstado("ACTIVO");

                Producto p3 = new Producto();
                p3.setNombre("Barra energética de maní");
                p3.setCategoria("Alimento");
                p3.setStockActual(8);
                p3.setStockMinimo(15);
                p3.setPrecioVenta(1200.0);
                p3.setEstado("ACTIVO");

                Producto p4 = new Producto();
                p4.setNombre("Guantes de entrenamiento");
                p4.setCategoria("Accesorio");
                p4.setStockActual(12);
                p4.setStockMinimo(5);
                p4.setPrecioVenta(9990.0);
                p4.setEstado("ACTIVO");

                Producto p5 = new Producto();
                p5.setNombre("Toalla deportiva SpartanGym");
                p5.setCategoria("Accesorio");
                p5.setStockActual(20);
                p5.setStockMinimo(8);
                p5.setPrecioVenta(5990.0);
                p5.setEstado("ACTIVO");

                Producto p6 = new Producto();
                p6.setNombre("Creatina monohidratada");
                p6.setCategoria("Suplemento");
                p6.setStockActual(3);
                p6.setStockMinimo(10);
                p6.setPrecioVenta(19990.0);
                p6.setEstado("ACTIVO");

                Producto p7 = new Producto();
                p7.setNombre("Botella deportiva");
                p7.setCategoria("Accesorio");
                p7.setStockActual(25);
                p7.setStockMinimo(10);
                p7.setPrecioVenta(4990.0);
                p7.setEstado("ACTIVO");

                productoRepository.saveAll(List.of(p1, p2, p3, p4, p5, p6, p7));

                System.out.println("Productos cargados correctamente en MS Inventario.");
            }

            if (equipoRepository.count() == 0) {
                Equipo e1 = new Equipo();
                e1.setNombre("Press banca");
                e1.setZona("Musculación");
                e1.setEstado("ACTIVO");
                e1.setFechaCompra(LocalDate.of(2025, 3, 10));

                Equipo e2 = new Equipo();
                e2.setNombre("Caminadora");
                e2.setZona("Cardio");
                e2.setEstado("EN_MANTENCION");
                e2.setFechaCompra(LocalDate.of(2024, 11, 20));

                Equipo e3 = new Equipo();
                e3.setNombre("Bicicleta estática");
                e3.setZona("Cardio");
                e3.setEstado("ACTIVO");
                e3.setFechaCompra(LocalDate.of(2025, 1, 15));

                Equipo e4 = new Equipo();
                e4.setNombre("Máquina de poleas");
                e4.setZona("Musculación");
                e4.setEstado("DAÑADO");
                e4.setFechaCompra(LocalDate.of(2023, 8, 5));

                Equipo e5 = new Equipo();
                e5.setNombre("Rack de sentadillas");
                e5.setZona("Pesas libres");
                e5.setEstado("ACTIVO");
                e5.setFechaCompra(LocalDate.of(2024, 6, 18));

                Equipo e6 = new Equipo();
                e6.setNombre("Elíptica");
                e6.setZona("Cardio");
                e6.setEstado("INACTIVO");
                e6.setFechaCompra(LocalDate.of(2022, 9, 12));

                equipoRepository.saveAll(List.of(e1, e2, e3, e4, e5, e6));

                System.out.println("Equipos cargados correctamente en MS Inventario.");
            }

            if (mantencionRepository.count() == 0) {
                List<Equipo> equipos = equipoRepository.findAll();

                Equipo caminadora = buscarEquipoPorNombre(equipos, "Caminadora");
                Equipo maquinaPoleas = buscarEquipoPorNombre(equipos, "Máquina de poleas");
                Equipo pressBanca = buscarEquipoPorNombre(equipos, "Press banca");

                if (caminadora != null) {
                    Mantencion m1 = new Mantencion();
                    m1.setEquipoId(caminadora.getId());
                    m1.setFecha(LocalDate.of(2026, 6, 10));
                    m1.setDescripcion("Revisión de motor y calibración de velocidad.");
                    m1.setCosto(45000.0);
                    m1.setEstado("REGISTRADA");

                    mantencionRepository.save(m1);
                }

                if (maquinaPoleas != null) {
                    Mantencion m2 = new Mantencion();
                    m2.setEquipoId(maquinaPoleas.getId());
                    m2.setFecha(LocalDate.of(2026, 6, 12));
                    m2.setDescripcion("Cambio de cable principal por desgaste.");
                    m2.setCosto(35000.0);
                    m2.setEstado("REGISTRADA");

                    mantencionRepository.save(m2);
                }

                if (pressBanca != null) {
                    Mantencion m3 = new Mantencion();
                    m3.setEquipoId(pressBanca.getId());
                    m3.setFecha(LocalDate.of(2026, 6, 15));
                    m3.setDescripcion("Ajuste preventivo de pernos y revisión del respaldo.");
                    m3.setCosto(15000.0);
                    m3.setEstado("FINALIZADA");

                    mantencionRepository.save(m3);
                }

                System.out.println("Mantenciones cargadas correctamente en MS Inventario.");
            }

            System.out.println("DataLoader de Inventario finalizado.");
        };
    }

    private Equipo buscarEquipoPorNombre(List<Equipo> equipos, String nombre) {
        for (Equipo equipo : equipos) {
            if (equipo.getNombre().equalsIgnoreCase(nombre)) {
                return equipo;
            }
        }

        return null;
    }
}