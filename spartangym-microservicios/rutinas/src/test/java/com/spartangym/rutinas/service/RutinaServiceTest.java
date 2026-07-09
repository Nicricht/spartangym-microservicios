package com.spartangym.rutinas.service;

import com.spartangym.rutinas.client.NotificacionesClient;
import com.spartangym.rutinas.client.UsuariosClient;
import com.spartangym.rutinas.dto.AsignacionRutinaCreateDTO;
import com.spartangym.rutinas.dto.EjercicioCreateDTO;
import com.spartangym.rutinas.dto.RutinaCreateDTO;
import com.spartangym.rutinas.dto.RutinaEjercicioCreateDTO;
import com.spartangym.rutinas.dto.UsuarioDTO;
import com.spartangym.rutinas.model.AsignacionRutina;
import com.spartangym.rutinas.model.Ejercicio;
import com.spartangym.rutinas.model.Rutina;
import com.spartangym.rutinas.model.RutinaEjercicio;
import com.spartangym.rutinas.repository.AsignacionRutinaRepository;
import com.spartangym.rutinas.repository.EjercicioRepository;
import com.spartangym.rutinas.repository.RutinaEjercicioRepository;
import com.spartangym.rutinas.repository.RutinaRepository;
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
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RutinaServiceTest {

    @Mock
    private RutinaRepository rutinaRepository;
    @Mock
    private EjercicioRepository ejercicioRepository;
    @Mock
    private RutinaEjercicioRepository detalleRepository;
    @Mock
    private AsignacionRutinaRepository asignacionRepository;
    @Mock
    private UsuariosClient usuariosClient;
    @Mock
    private NotificacionesClient notificacionesClient;
    @InjectMocks
    private RutinaService service;

    @Test
    void crudRutinasFunciona() {
        Rutina rutina = rutina();
        when(rutinaRepository.findAll()).thenReturn(List.of(rutina));
        when(rutinaRepository.findById(1)).thenReturn(Optional.of(rutina));
        when(rutinaRepository.findById(99)).thenReturn(Optional.empty());
        when(rutinaRepository.findByEntrenadorId(2)).thenReturn(List.of(rutina));
        when(rutinaRepository.findByNivelIgnoreCase("INICIAL")).thenReturn(List.of(rutina));
        when(rutinaRepository.findByEstadoIgnoreCase("ACTIVA")).thenReturn(List.of(rutina));
        when(rutinaRepository.save(any(Rutina.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(usuariosClient.buscarPorId(2)).thenReturn(usuario(2, "PROFESOR"));

        assertEquals(1, service.listarRutinas().size());
        assertTrue(service.buscarRutinaPorId(1).isPresent());
        assertTrue(service.buscarRutinaPorId(99).isEmpty());
        assertEquals(1, service.buscarRutinasPorEntrenador(2).size());
        assertEquals(1, service.buscarRutinasPorNivel("INICIAL").size());
        assertEquals(1, service.buscarRutinasPorEstado("ACTIVA").size());
        assertEquals("Fuerza", service.crearRutina(rutinaDto()).getNombre());
        assertTrue(service.actualizarRutina(1, rutinaDto()).isPresent());
        assertTrue(service.actualizarRutina(99, rutinaDto()).isEmpty());
        assertEquals("INACTIVA", service.desactivarRutina(1).orElseThrow().getEstado());
        assertEquals("ACTIVA", service.activarRutina(1).orElseThrow().getEstado());
        assertTrue(service.eliminarRutina(1));
        assertFalse(service.eliminarRutina(99));
        verify(rutinaRepository).deleteById(1);
    }

    @Test
    void crudEjerciciosFunciona() {
        Ejercicio ejercicio = ejercicio();
        when(ejercicioRepository.findAll()).thenReturn(List.of(ejercicio));
        when(ejercicioRepository.findById(1)).thenReturn(Optional.of(ejercicio));
        when(ejercicioRepository.findById(99)).thenReturn(Optional.empty());
        when(ejercicioRepository.findByGrupoMuscularIgnoreCase("PECHO")).thenReturn(List.of(ejercicio));
        when(ejercicioRepository.save(any(Ejercicio.class))).thenAnswer(invocation -> invocation.getArgument(0));

        assertEquals(1, service.listarEjercicios().size());
        assertTrue(service.buscarEjercicioPorId(1).isPresent());
        assertEquals(1, service.buscarEjerciciosPorGrupoMuscular("PECHO").size());
        assertEquals("Press banca", service.crearEjercicio(ejercicioDto()).getNombre());
        assertTrue(service.actualizarEjercicio(1, ejercicioDto()).isPresent());
        assertTrue(service.actualizarEjercicio(99, ejercicioDto()).isEmpty());
        assertEquals("INACTIVO", service.desactivarEjercicio(1).orElseThrow().getEstado());
        assertEquals("ACTIVO", service.activarEjercicio(1).orElseThrow().getEstado());
        assertTrue(service.eliminarEjercicio(1));
        assertFalse(service.eliminarEjercicio(99));
        verify(ejercicioRepository).deleteById(1);
    }

    @Test
    void detalleYAsignacionValidanRelacionesYUsuario() {
        Rutina rutina = rutina();
        Ejercicio ejercicio = ejercicio();
        RutinaEjercicio detalle = new RutinaEjercicio(1, rutina, ejercicio, 3, 10, 60);
        AsignacionRutina asignacion = new AsignacionRutina(1, rutina, 10, LocalDate.now(), "ACTIVA");
        when(rutinaRepository.findById(1)).thenReturn(Optional.of(rutina));
        when(ejercicioRepository.findById(1)).thenReturn(Optional.of(ejercicio));
        when(detalleRepository.save(any(RutinaEjercicio.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(detalleRepository.findByRutina_Id(1)).thenReturn(List.of(detalle));
        when(detalleRepository.findById(1)).thenReturn(Optional.of(detalle));
        when(detalleRepository.findById(99)).thenReturn(Optional.empty());
        when(asignacionRepository.save(any(AsignacionRutina.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(asignacionRepository.findByUsuarioId(10)).thenReturn(List.of(asignacion));
        when(asignacionRepository.findByUsuarioIdAndEstadoIgnoreCase(10, "ACTIVA")).thenReturn(List.of(asignacion));
        when(asignacionRepository.findById(1)).thenReturn(Optional.of(asignacion));
        when(asignacionRepository.findById(99)).thenReturn(Optional.empty());
        when(usuariosClient.buscarPorId(10)).thenReturn(usuario(10, "SOCIO"));

        assertEquals(1, service.agregarEjercicioARutina(1, detalleDto()).getRutinaId());
        assertEquals(1, service.listarEjerciciosDeRutina(1).size());
        assertTrue(service.eliminarEjercicioDeRutina(1));
        assertFalse(service.eliminarEjercicioDeRutina(99));
        assertEquals(10, service.asignarRutina(1, asignacionDto()).getUsuarioId());
        assertEquals(1, service.buscarAsignacionesPorUsuario(10).size());
        assertEquals(1, service.buscarAsignacionesActivasPorUsuario(10).size());
        assertEquals("INACTIVA", service.desactivarAsignacion(1).orElseThrow().getEstado());
        assertTrue(service.desactivarAsignacion(99).isEmpty());
    }

    @Test
    void comunicacionRemotaYRolesInvalidosSeControlan() {
        when(usuariosClient.buscarPorId(2)).thenThrow(new RuntimeException("sin conexión"));
        assertThrows(IllegalArgumentException.class, () -> service.crearRutina(rutinaDto()));

        doReturn(usuario(2, "SOCIO")).when(usuariosClient).buscarPorId(2);
        assertThrows(IllegalArgumentException.class, () -> service.crearRutina(rutinaDto()));
    }

    private Rutina rutina() {
        return new Rutina(1, "Fuerza", "Ganar fuerza", "INICIAL", 2, "ACTIVA");
    }

    private Ejercicio ejercicio() {
        return new Ejercicio(1, "Press banca", "PECHO", "Empuje con barra", "ACTIVO");
    }

    private UsuarioDTO usuario(Integer id, String rol) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(id);
        dto.setRol(rol);
        dto.setEstado("ACTIVO");
        return dto;
    }

    private RutinaCreateDTO rutinaDto() {
        RutinaCreateDTO dto = new RutinaCreateDTO();
        dto.setNombre("Fuerza");
        dto.setObjetivo("Ganar fuerza");
        dto.setNivel("INICIAL");
        dto.setEntrenadorId(2);
        return dto;
    }

    private EjercicioCreateDTO ejercicioDto() {
        EjercicioCreateDTO dto = new EjercicioCreateDTO();
        dto.setNombre("Press banca");
        dto.setGrupoMuscular("PECHO");
        dto.setDescripcion("Empuje con barra");
        return dto;
    }

    private RutinaEjercicioCreateDTO detalleDto() {
        RutinaEjercicioCreateDTO dto = new RutinaEjercicioCreateDTO();
        dto.setEjercicioId(1);
        dto.setSeries(3);
        dto.setRepeticiones(10);
        dto.setDescansoSegundos(60);
        return dto;
    }

    private AsignacionRutinaCreateDTO asignacionDto() {
        AsignacionRutinaCreateDTO dto = new AsignacionRutinaCreateDTO();
        dto.setUsuarioId(10);
        return dto;
    }
}
