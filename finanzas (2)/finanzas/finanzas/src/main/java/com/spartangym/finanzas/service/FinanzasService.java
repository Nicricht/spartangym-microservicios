package com.spartangym.finanzas.service;

import com.spartangym.finanzas.dto.*;
import com.spartangym.finanzas.model.Boleta;
import com.spartangym.finanzas.model.Deuda;
import com.spartangym.finanzas.model.Pago;
import com.spartangym.finanzas.repository.BoletaRepository;
import com.spartangym.finanzas.repository.DeudaRepository;
import com.spartangym.finanzas.repository.PagoRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class FinanzasService {

    private final PagoRepository pagoRepository;
    private final BoletaRepository boletaRepository;
    private final DeudaRepository deudaRepository;

    public FinanzasService(
            PagoRepository pagoRepository,
            BoletaRepository boletaRepository,
            DeudaRepository deudaRepository
    ) {
        this.pagoRepository = pagoRepository;
        this.boletaRepository = boletaRepository;
        this.deudaRepository = deudaRepository;
    }

    public List<PagoDTO> listarPagos() {
        List<Pago> pagos = pagoRepository.findAll();
        List<PagoDTO> respuesta = new ArrayList<>();

        for (Pago pago : pagos) {
            respuesta.add(convertirPagoADTO(pago));
        }

        return respuesta;
    }

    public Optional<PagoDTO> buscarPagoPorId(Integer id) {
        Optional<Pago> pago = pagoRepository.findById(id);

        if (pago.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(convertirPagoADTO(pago.get()));
    }

    public List<PagoDTO> buscarPagosPorUsuario(Integer usuarioId) {
        List<Pago> pagos = pagoRepository.findByUsuarioId(usuarioId);
        List<PagoDTO> respuesta = new ArrayList<>();

        for (Pago pago : pagos) {
            respuesta.add(convertirPagoADTO(pago));
        }

        return respuesta;
    }

    public List<PagoDTO> buscarPagosPorEstado(String estado) {
        List<Pago> pagos = pagoRepository.findByEstadoIgnoreCase(estado);
        List<PagoDTO> respuesta = new ArrayList<>();

        for (Pago pago : pagos) {
            respuesta.add(convertirPagoADTO(pago));
        }

        return respuesta;
    }

    public PagoDTO registrarPago(PagoCreateDTO dto) {
        PlanDTO plan = consultarPlan(dto.getPlanId());

        if (!"ACTIVO".equalsIgnoreCase(plan.getEstado())) {
            throw new IllegalArgumentException("El plan indicado no está activo");
        }

        Pago pago = new Pago();
        pago.setUsuarioId(dto.getUsuarioId());
        pago.setPlanId(dto.getPlanId());
        pago.setMonto(plan.getPrecio());
        pago.setMetodoPago(dto.getMetodoPago().toUpperCase());
        pago.setEstado("PAGADO");
        pago.setFechaPago(LocalDateTime.now());

        Pago guardado = pagoRepository.save(pago);

        crearBoleta(guardado);
        crearMembresia(guardado);
        enviarNotificacionPago(guardado, plan);

        return convertirPagoADTO(guardado);
    }

    public Optional<PagoDTO> anularPago(Integer id) {
        Optional<Pago> pagoOpt = pagoRepository.findById(id);

        if (pagoOpt.isEmpty()) {
            return Optional.empty();
        }

        Pago pago = pagoOpt.get();

        if ("ANULADO".equalsIgnoreCase(pago.getEstado())) {
            throw new IllegalArgumentException("El pago ya se encuentra anulado");
        }

        pago.setEstado("ANULADO");

        Pago actualizado = pagoRepository.save(pago);

        return Optional.of(convertirPagoADTO(actualizado));
    }

    public List<BoletaDTO> listarBoletas() {
        List<Boleta> boletas = boletaRepository.findAll();
        List<BoletaDTO> respuesta = new ArrayList<>();

        for (Boleta boleta : boletas) {
            respuesta.add(convertirBoletaADTO(boleta));
        }

        return respuesta;
    }

    public Optional<BoletaDTO> buscarBoletaPorId(Integer id) {
        Optional<Boleta> boleta = boletaRepository.findById(id);

        if (boleta.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(convertirBoletaADTO(boleta.get()));
    }

    public Optional<BoletaDTO> buscarBoletaPorPago(Integer pagoId) {
        Optional<Boleta> boleta = boletaRepository.findByPagoId(pagoId);

        if (boleta.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(convertirBoletaADTO(boleta.get()));
    }

    public List<DeudaDTO> listarDeudas() {
        List<Deuda> deudas = deudaRepository.findAll();
        List<DeudaDTO> respuesta = new ArrayList<>();

        for (Deuda deuda : deudas) {
            respuesta.add(convertirDeudaADTO(deuda));
        }

        return respuesta;
    }

    public Optional<DeudaDTO> buscarDeudaPorId(Integer id) {
        Optional<Deuda> deuda = deudaRepository.findById(id);

        if (deuda.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(convertirDeudaADTO(deuda.get()));
    }

    public List<DeudaDTO> buscarDeudasPorUsuario(Integer usuarioId) {
        List<Deuda> deudas = deudaRepository.findByUsuarioId(usuarioId);
        List<DeudaDTO> respuesta = new ArrayList<>();

        for (Deuda deuda : deudas) {
            respuesta.add(convertirDeudaADTO(deuda));
        }

        return respuesta;
    }

    public List<DeudaDTO> buscarDeudasPorEstado(String estado) {
        List<Deuda> deudas = deudaRepository.findByEstadoIgnoreCase(estado);
        List<DeudaDTO> respuesta = new ArrayList<>();

        for (Deuda deuda : deudas) {
            respuesta.add(convertirDeudaADTO(deuda));
        }

        return respuesta;
    }

    public List<DeudaDTO> buscarDeudasPendientesPorUsuario(Integer usuarioId) {
        List<Deuda> deudas = deudaRepository.findByUsuarioIdAndEstadoIgnoreCase(usuarioId, "PENDIENTE");
        List<DeudaDTO> respuesta = new ArrayList<>();

        for (Deuda deuda : deudas) {
            respuesta.add(convertirDeudaADTO(deuda));
        }

        return respuesta;
    }

    public DeudaDTO crearDeuda(DeudaCreateDTO dto) {
        Deuda deuda = new Deuda();
        deuda.setUsuarioId(dto.getUsuarioId());
        deuda.setMonto(dto.getMonto());
        deuda.setDescripcion(dto.getDescripcion());
        deuda.setFechaVencimiento(dto.getFechaVencimiento());
        deuda.setEstado("PENDIENTE");

        Deuda guardada = deudaRepository.save(deuda);

        return convertirDeudaADTO(guardada);
    }

    public Optional<DeudaDTO> pagarDeuda(Integer id) {
        Optional<Deuda> deudaOpt = deudaRepository.findById(id);

        if (deudaOpt.isEmpty()) {
            return Optional.empty();
        }

        Deuda deuda = deudaOpt.get();

        if ("PAGADA".equalsIgnoreCase(deuda.getEstado())) {
            throw new IllegalArgumentException("La deuda ya se encuentra pagada");
        }

        deuda.setEstado("PAGADA");

        Deuda actualizada = deudaRepository.save(deuda);

        return Optional.of(convertirDeudaADTO(actualizada));
    }

    public boolean eliminarDeuda(Integer id) {
        Optional<Deuda> deuda = deudaRepository.findById(id);

        if (deuda.isEmpty()) {
            return false;
        }

        deudaRepository.deleteById(id);
        return true;
    }

    private PlanDTO consultarPlan(Integer planId) {
        try {
            RestTemplate restTemplate = new RestTemplate();

            String url = "http://localhost:8084/api/v1/planes/" + planId;

            PlanDTO plan = restTemplate.getForObject(url, PlanDTO.class);

            if (plan == null) {
                throw new IllegalArgumentException("El plan indicado no existe");
            }

            return plan;

        } catch (RestClientException ex) {
            throw new IllegalArgumentException("No se pudo consultar el plan indicado");
        }
    }

    private void crearMembresia(Pago pago) {
        try {
            RestTemplate restTemplate = new RestTemplate();

            String url = "http://localhost:8084/api/v1/membresias";

            MembresiaCreateDTO dto = new MembresiaCreateDTO(
                    pago.getUsuarioId(),
                    pago.getPlanId(),
                    LocalDate.now()
            );

            restTemplate.postForObject(url, dto, Void.class);

        } catch (Exception ex) {
            System.out.println("El pago fue registrado, pero no se pudo crear la membresía: " + ex.getMessage());
        }
    }

    private void crearBoleta(Pago pago) {
        Boleta boleta = new Boleta();
        boleta.setPagoId(pago.getId());
        boleta.setFolio("BOL-" + pago.getId() + "-" + System.currentTimeMillis());
        boleta.setTotal(pago.getMonto());
        boleta.setFechaEmision(LocalDateTime.now());

        boletaRepository.save(boleta);
    }

    private void enviarNotificacionPago(Pago pago, PlanDTO plan) {
        try {
            RestTemplate restTemplate = new RestTemplate();

            String url = "http://localhost:8082/api/v1/notificaciones";

            NotificacionCreateDTO dto = new NotificacionCreateDTO(
                    pago.getUsuarioId(),
                    "Pago registrado",
                    "Tu pago por el plan " + plan.getNombre() + " fue registrado correctamente",
                    "EMAIL"
            );

            restTemplate.postForObject(url, dto, Void.class);

        } catch (Exception ex) {
            System.out.println("No se pudo enviar la notificación de pago: " + ex.getMessage());
        }
    }

    private PagoDTO convertirPagoADTO(Pago pago) {
        PagoDTO dto = new PagoDTO();
        dto.setId(pago.getId());
        dto.setUsuarioId(pago.getUsuarioId());
        dto.setPlanId(pago.getPlanId());
        dto.setMonto(pago.getMonto());
        dto.setMetodoPago(pago.getMetodoPago());
        dto.setEstado(pago.getEstado());
        dto.setFechaPago(pago.getFechaPago());

        return dto;
    }

    private BoletaDTO convertirBoletaADTO(Boleta boleta) {
        BoletaDTO dto = new BoletaDTO();
        dto.setId(boleta.getId());
        dto.setPagoId(boleta.getPagoId());
        dto.setFolio(boleta.getFolio());
        dto.setTotal(boleta.getTotal());
        dto.setFechaEmision(boleta.getFechaEmision());

        return dto;
    }

    private DeudaDTO convertirDeudaADTO(Deuda deuda) {
        DeudaDTO dto = new DeudaDTO();
        dto.setId(deuda.getId());
        dto.setUsuarioId(deuda.getUsuarioId());
        dto.setMonto(deuda.getMonto());
        dto.setDescripcion(deuda.getDescripcion());
        dto.setEstado(deuda.getEstado());
        dto.setFechaVencimiento(deuda.getFechaVencimiento());

        return dto;
    }
}