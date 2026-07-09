package com.spartangym.inventario.service;

import com.spartangym.inventario.dto.EquipoCreateDTO;
import com.spartangym.inventario.dto.EquipoDTO;
import com.spartangym.inventario.dto.MantencionCreateDTO;
import com.spartangym.inventario.dto.MantencionDTO;
import com.spartangym.inventario.model.Equipo;
import com.spartangym.inventario.model.Mantencion;
import com.spartangym.inventario.repository.EquipoRepository;
import com.spartangym.inventario.repository.MantencionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EquipoService {

    private static final Logger log = LoggerFactory.getLogger(EquipoService.class);

    private final EquipoRepository equipoRepository;
    private final MantencionRepository mantencionRepository;

    public EquipoService(
            EquipoRepository equipoRepository,
            MantencionRepository mantencionRepository
    ) {
        this.equipoRepository = equipoRepository;
        this.mantencionRepository = mantencionRepository;
    }

    public List<EquipoDTO> listarEquipos() {
        return convertirEquipos(equipoRepository.findAll());
    }

    public Optional<EquipoDTO> buscarEquipoPorId(Integer id) {
        return equipoRepository.findById(id).map(this::convertirEquipoADTO);
    }

    public List<EquipoDTO> buscarPorZona(String zona) {
        return convertirEquipos(equipoRepository.findByZonaIgnoreCase(zona));
    }

    public List<EquipoDTO> buscarPorEstado(String estado) {
        return convertirEquipos(equipoRepository.findByEstadoIgnoreCase(estado));
    }

    public EquipoDTO crearEquipo(EquipoCreateDTO dto) {
        Equipo equipo = new Equipo();
        aplicarDatosEquipo(equipo, dto);
        equipo.setEstado("ACTIVO");

        Equipo guardado = equipoRepository.save(equipo);
        log.info("EQUIPO_CREATED equipoId={} nombre={}", guardado.getId(), guardado.getNombre());
        return convertirEquipoADTO(guardado);
    }

    public Optional<EquipoDTO> actualizarEquipo(Integer id, EquipoCreateDTO dto) {
        Optional<Equipo> equipoOpt = equipoRepository.findById(id);

        if (equipoOpt.isEmpty()) {
            return Optional.empty();
        }

        Equipo equipo = equipoOpt.get();
        aplicarDatosEquipo(equipo, dto);

        return Optional.of(convertirEquipoADTO(equipoRepository.save(equipo)));
    }

    public Optional<EquipoDTO> cambiarEstadoEquipo(Integer id, String estado) {
        Optional<Equipo> equipoOpt = equipoRepository.findById(id);

        if (equipoOpt.isEmpty()) {
            return Optional.empty();
        }

        Equipo equipo = equipoOpt.get();
        equipo.setEstado(estado.toUpperCase());

        return Optional.of(convertirEquipoADTO(equipoRepository.save(equipo)));
    }

    public boolean eliminarEquipo(Integer id) {
        if (!equipoRepository.existsById(id)) {
            return false;
        }

        equipoRepository.deleteById(id);
        return true;
    }

    public MantencionDTO crearMantencion(Integer equipoId, MantencionCreateDTO dto) {
        Optional<Equipo> equipo = equipoRepository.findById(equipoId);
        if (equipo.isEmpty()) {
            throw new IllegalArgumentException("El equipo indicado no existe");
        }

        Mantencion mantencion = new Mantencion();
        mantencion.setEquipo(equipo.get());
        mantencion.setFecha(dto.getFecha());
        mantencion.setDescripcion(dto.getDescripcion());
        mantencion.setCosto(dto.getCosto());
        mantencion.setEstado("REGISTRADA");

        Mantencion guardada = mantencionRepository.save(mantencion);
        log.info("MANTENCION_CREATED mantencionId={} equipoId={}", guardada.getId(), equipoId);
        return convertirMantencionADTO(guardada);
    }

    public List<MantencionDTO> listarMantencionesPorEquipo(Integer equipoId) {
        return convertirMantenciones(mantencionRepository.findByEquipo_Id(equipoId));
    }

    public List<MantencionDTO> listarMantencionesPorEstado(String estado) {
        return convertirMantenciones(mantencionRepository.findByEstadoIgnoreCase(estado));
    }

    private void aplicarDatosEquipo(Equipo equipo, EquipoCreateDTO dto) {
        equipo.setNombre(dto.getNombre());
        equipo.setZona(dto.getZona());
        equipo.setFechaCompra(dto.getFechaCompra());
    }

    private List<EquipoDTO> convertirEquipos(List<Equipo> equipos) {
        List<EquipoDTO> respuesta = new ArrayList<>();

        for (Equipo equipo : equipos) {
            respuesta.add(convertirEquipoADTO(equipo));
        }

        return respuesta;
    }

    private EquipoDTO convertirEquipoADTO(Equipo equipo) {
        return new EquipoDTO(
                equipo.getId(),
                equipo.getNombre(),
                equipo.getZona(),
                equipo.getEstado(),
                equipo.getFechaCompra()
        );
    }

    private List<MantencionDTO> convertirMantenciones(List<Mantencion> mantenciones) {
        List<MantencionDTO> respuesta = new ArrayList<>();

        for (Mantencion mantencion : mantenciones) {
            respuesta.add(convertirMantencionADTO(mantencion));
        }

        return respuesta;
    }

    private MantencionDTO convertirMantencionADTO(Mantencion mantencion) {
        return new MantencionDTO(
                mantencion.getId(),
                mantencion.getEquipo().getId(),
                mantencion.getFecha(),
                mantencion.getDescripcion(),
                mantencion.getCosto(),
                mantencion.getEstado()
        );
    }
}
