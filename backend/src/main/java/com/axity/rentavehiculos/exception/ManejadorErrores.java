package com.axity.rentavehiculos.exception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.converter.HttpMessageNotReadableException;

@RestControllerAdvice
public class ManejadorErrores {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> manejarError(ResponseStatusException e) {
        String mensaje = e.getReason() != null
                ? e.getReason()
                : "Error en la solicitud";

        return ResponseEntity.status(e.getStatusCode())
                .body(Map.of("mensaje", mensaje));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> manejarValidacion(
            MethodArgumentNotValidException e) {

        return ResponseEntity.badRequest()
                .body(Map.of("mensaje", "Revisa los campos del formulario"));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<?> manejarDatosDuplicados() {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("mensaje", "Conflicto con los datos registrados"));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<?> manejarFormatoIncorrecto() {
        return ResponseEntity.badRequest()
                .body(Map.of("mensaje", "Formato de datos incorrecto"));
    }
}