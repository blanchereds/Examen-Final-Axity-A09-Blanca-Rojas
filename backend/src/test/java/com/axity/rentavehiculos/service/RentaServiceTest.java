package com.axity.rentavehiculos.service;

import com.axity.rentavehiculos.repository.*;
import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class RentaServiceTest {

    @Mock
    private RentaRepository rentas;

    @Mock
    private ClienteRepository clientes;

    @Mock
    private VehiculoRepository vehiculos;

    @Mock
    private EmpleadoRepository empleados;

    @InjectMocks
    private RentaService servicio;

    @Test
    void calcularRentaDeTresDias() {
        BigDecimal total = servicio.calcularTotal(
            new BigDecimal("700.00"),
            LocalDate.of(2026, 12, 17),
            LocalDate.of(2026, 12, 20)
        );

        assertEquals(0, total.compareTo(new BigDecimal("2100.00")));
    }

    @Test
    void calcularRentaDelMismoDia() {
        BigDecimal total = servicio.calcularTotal(
            new BigDecimal("500.00"),
            LocalDate.of(2026, 12, 17),
            LocalDate.of(2026, 12, 17)
        );

        assertEquals(0, total.compareTo(new BigDecimal("500.00")));
    }

    @Test
    void rechazarFechaInvalida() {
        assertThrows(ResponseStatusException.class, () ->
            servicio.calcularTotal(
                new BigDecimal("500.00"),
                LocalDate.of(2026, 12, 17),
                LocalDate.of(2026, 12, 16)
            )
        );
    }
}