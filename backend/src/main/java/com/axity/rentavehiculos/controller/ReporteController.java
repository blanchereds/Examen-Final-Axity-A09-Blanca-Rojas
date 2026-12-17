package com.axity.rentavehiculos.controller;

import com.axity.rentavehiculos.service.RentaService;
import com.axity.rentavehiculos.service.VehiculoService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/reportes")
public class ReporteController {

    private final RentaService rentas;
    private final VehiculoService vehiculos;

    public ReporteController(RentaService rentas,
                             VehiculoService vehiculos) {
        this.rentas = rentas;
        this.vehiculos = vehiculos;
    }

    @GetMapping
    public Map<String, Integer> obtenerReporte() {

        int totalRentas = rentas.listarRentas().size();
        int rentasActivas = rentas.listarActivas().size();

        return Map.of(
            "totalRentas", totalRentas,
            "rentasActivas", rentasActivas,
            "rentasFinalizadas", totalRentas - rentasActivas,
            "totalVehiculos", vehiculos.listarVehiculos().size(),
            "vehiculosDisponibles", vehiculos.listarDisponibles().size()
        );
    }
}