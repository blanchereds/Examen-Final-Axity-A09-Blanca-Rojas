package com.axity.rentavehiculos.dto;

import jakarta.validation.constraints.NotBlank;

public record SolicitudLogin(
    @NotBlank String numeroEmpleado,
    @NotBlank String password
) {
}