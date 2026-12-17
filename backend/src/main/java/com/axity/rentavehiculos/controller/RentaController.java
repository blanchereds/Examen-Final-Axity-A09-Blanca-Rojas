package com.axity.rentavehiculos.controller;

import com.axity.rentavehiculos.dto.SolicitudRenta;
import com.axity.rentavehiculos.entity.Renta;
import com.axity.rentavehiculos.service.RentaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/rentas")
public class RentaController {

    private final RentaService servicio;

    public RentaController(RentaService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<Renta> listarRentas() {
        return servicio.listarRentas();
    }

    @GetMapping("/activas")
    public List<Renta> listarActivas() {
        return servicio.listarActivas();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Renta registrarRenta(
            @Valid @RequestBody SolicitudRenta datos,
            Principal principal) {

        return servicio.registrarRenta(datos, principal.getName());
    }

    @PutMapping("/{id}/devolucion")
    public Renta devolverRenta(
            @PathVariable Integer id,
            @RequestParam(defaultValue = "DISPONIBLE") String estadoVehiculo) {

        return servicio.devolverRenta(id, estadoVehiculo);
    }
}