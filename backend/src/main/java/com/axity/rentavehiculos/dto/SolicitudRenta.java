package com.axity.rentavehiculos.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record SolicitudRenta(
    @NotNull Integer clienteId,
    @NotNull Integer vehiculoId,
    @NotNull LocalDate fechaFin
) {
}