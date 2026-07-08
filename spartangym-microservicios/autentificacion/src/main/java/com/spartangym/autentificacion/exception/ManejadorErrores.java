package com.spartangym.autentificacion.exception;

import com.spartangym.autentificacion.dto.ErrorDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ManejadorErrores {

    private static final Logger log = LoggerFactory.getLogger(ManejadorErrores.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDTO> manejarValidaciones(
            MethodArgumentNotValidException ex,
            HttpServletRequest request
    ) {
        Map<String, String> errores = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error -> {
            errores.put(error.getField(), error.getDefaultMessage());
        });

        log.warn("VALIDATION_ERROR path={} fields={}", request.getRequestURI(), errores.keySet());

        ErrorDTO errorDTO = new ErrorDTO(
                LocalDateTime.now(),
                400,
                "Error de validación",
                errores,
                request.getRequestURI()
        );

        return ResponseEntity.badRequest().body(errorDTO);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorDTO> manejarErrorBaseDatos(
            DataIntegrityViolationException ex,
            HttpServletRequest request
    ) {
        Map<String, String> errores = new HashMap<>();
        log.warn("DATA_ERROR path={} message={}", request.getRequestURI(), ex.getMessage());
        errores.put("baseDatos", "No se pudo guardar el registro por una restricción de base de datos");

        ErrorDTO errorDTO = new ErrorDTO(
                LocalDateTime.now(),
                400,
                "Error de base de datos",
                errores,
                request.getRequestURI()
        );

        return ResponseEntity.badRequest().body(errorDTO);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorDTO> manejarReglaNegocio(
            IllegalArgumentException ex,
            HttpServletRequest request
    ) {
        Map<String, String> errores = new HashMap<>();
        errores.put("reglaNegocio", ex.getMessage());
        log.warn("BUSINESS_ERROR path={} message={}", request.getRequestURI(), ex.getMessage());

        ErrorDTO errorDTO = new ErrorDTO(
                LocalDateTime.now(),
                400,
                "Error de regla de negocio",
                errores,
                request.getRequestURI()
        );

        return ResponseEntity.badRequest().body(errorDTO);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDTO> manejarErrorGeneral(
            Exception ex,
            HttpServletRequest request
    ) {
        Map<String, String> errores = new HashMap<>();
        log.error("UNEXPECTED_ERROR path={} message={}", request.getRequestURI(), ex.getMessage(), ex);
        errores.put("error", "Ocurrió un error inesperado");

        ErrorDTO errorDTO = new ErrorDTO(
                LocalDateTime.now(),
                500,
                "Error interno del servidor",
                errores,
                request.getRequestURI()
        );

        return ResponseEntity.status(500).body(errorDTO);
    }
}