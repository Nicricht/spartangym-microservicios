package com.spartangym.clase.service;

import com.spartangym.clase.dto.ClaseCreateDTO;
import com.spartangym.clase.dto.HorarioClaseCreateDTO;
import com.spartangym.clase.model.Clase;
import com.spartangym.clase.model.HorarioClase;
import com.spartangym.clase.repository.ClaseRepository;
import com.spartangym.clase.repository.HorarioClaseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalTime;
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
class ClaseServiceTest {

    @Mock
    private ClaseRepository claseRepository;
    @Mock
    private HorarioClaseRepository horarioRepository;
    @InjectMocks
    private ClaseService service;

    @Test
    void consultasYCrudDeClaseFuncionan() {
        Clase clase = clase();
        when(claseRepository.findAll()).thenReturn(List.of(clase));
        when(claseRepository.findById(1)).thenReturn(Optional.of(clase));
        when(claseRepository.findById(99)).thenReturn(Optional.empty());
        when(claseRepository.findByCategoriaIgnoreCase("CARDIO")).thenReturn(List.of(clase));
        when(claseRepository.findByInstructorId(2)).thenReturn(List.of(clase));
        when(claseRepository.findByEstadoIgnoreCase("ACTIVA")).thenReturn(List.of(clase));
        when(claseRepository.findByNombreIgnoreCase("Spinning")).thenReturn(Optional.empty());
        when(claseRepository.save(any(Clase.class))).thenAnswer(invocation -> invocation.getArgument(0));

        assertEquals(1, service.listarClases().size());
        assertTrue(service.buscarClasePorId(1).isPresent());
        assertTrue(service.buscarClasePorId(99).isEmpty());
        assertEquals(1, service.buscarPorCategoria("CARDIO").size());
        assertEquals(1, service.buscarPorInstructor(2).size());
        assertEquals(1, service.buscarPorEstado("ACTIVA").size());

        assertEquals("Spinning", service.crearClase(dtoClase()).getNombre());
        assertTrue(service.actualizarClase(1, dtoClase()).isPresent());
        assertTrue(service.actualizarClase(99, dtoClase()).isEmpty());
        assertEquals("INACTIVA", service.desactivarClase(1).orElseThrow().getEstado());
        assertEquals("ACTIVA", service.activarClase(1).orElseThrow().getEstado());
        assertTrue(service.eliminarClase(1));
        assertFalse(service.eliminarClase(99));
        verify(claseRepository).deleteById(1);
    }

    @Test
    void disponibilidadYCuposAplicanReglasDeNegocio() {
        Clase clase = clase();
        when(claseRepository.findById(1)).thenReturn(Optional.of(clase));
        when(claseRepository.findById(99)).thenReturn(Optional.empty());
        when(claseRepository.save(any(Clase.class))).thenAnswer(invocation -> invocation.getArgument(0));

        assertTrue(service.obtenerDisponibilidad(1).orElseThrow().getDisponible());
        assertTrue(service.obtenerDisponibilidad(99).isEmpty());
        assertEquals(9, service.descontarCupo(1).orElseThrow().getCuposDisponibles());
        assertEquals(10, service.liberarCupo(1).orElseThrow().getCuposDisponibles());

        clase.setEstado("INACTIVA");
        assertThrows(IllegalArgumentException.class, () -> service.descontarCupo(1));
        clase.setEstado("ACTIVA");
        clase.setCuposDisponibles(0);
        assertThrows(IllegalArgumentException.class, () -> service.descontarCupo(1));
    }

    @Test
    void horariosValidanClaseYOrdenDeHoras() {
        Clase clase = clase();
        HorarioClaseCreateDTO dto = horario();
        when(claseRepository.findById(1)).thenReturn(Optional.of(clase));
        when(claseRepository.findById(99)).thenReturn(Optional.empty());
        when(horarioRepository.save(any(HorarioClase.class))).thenAnswer(invocation -> {
            HorarioClase horario = invocation.getArgument(0);
            horario.setId(5);
            return horario;
        });
        HorarioClase horario = new HorarioClase(5, clase, dto.getFecha(), dto.getHoraInicio(), dto.getHoraFin(), "Sala 1", "ACTIVO");
        when(horarioRepository.findByClase_Id(1)).thenReturn(List.of(horario));
        when(horarioRepository.findByFecha(dto.getFecha())).thenReturn(List.of(horario));

        assertEquals(1, service.crearHorario(1, dto).getClaseId());
        assertEquals(1, service.listarHorariosPorClase(1).size());
        assertEquals(1, service.listarHorariosPorFecha(dto.getFecha()).size());
        assertThrows(IllegalArgumentException.class, () -> service.crearHorario(99, dto));
        dto.setHoraFin(dto.getHoraInicio());
        assertThrows(IllegalArgumentException.class, () -> service.crearHorario(1, dto));
    }

    private Clase clase() {
        return new Clase(1, "Spinning", "Cardio", "CARDIO", 2, 10, 10, "ACTIVA");
    }

    private ClaseCreateDTO dtoClase() {
        ClaseCreateDTO dto = new ClaseCreateDTO();
        dto.setNombre("Spinning");
        dto.setDescripcion("Cardio");
        dto.setCategoria("CARDIO");
        dto.setInstructorId(2);
        dto.setCapacidadMaxima(10);
        return dto;
    }

    private HorarioClaseCreateDTO horario() {
        HorarioClaseCreateDTO dto = new HorarioClaseCreateDTO();
        dto.setFecha(LocalDate.now().plusDays(1));
        dto.setHoraInicio(LocalTime.of(10, 0));
        dto.setHoraFin(LocalTime.of(11, 0));
        dto.setSala("Sala 1");
        return dto;
    }
}
