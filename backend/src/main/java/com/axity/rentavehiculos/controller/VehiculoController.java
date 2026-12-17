package com.axity.rentavehiculos.controller;

import com.axity.rentavehiculos.entity.Vehiculo;
import com.axity.rentavehiculos.entity.Categoria;
import com.axity.rentavehiculos.service.VehiculoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.List;

@RestController
@RequestMapping("/api/vehiculos")
public class VehiculoController {

    private final VehiculoService servicio;

    public VehiculoController(VehiculoService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<Vehiculo> listarVehiculos() {
        return servicio.listarVehiculos();
    }

    @GetMapping("/disponibles")
    public List<Vehiculo> listarDisponibles() {
        return servicio.listarDisponibles();
    }

    @GetMapping("/categorias")
    public List<Categoria> listarCategorias() {
        return servicio.listarCategorias();
    }

    @GetMapping("/{id}")
    public Vehiculo buscarVehiculo(@PathVariable Integer id) {
        return servicio.buscarVehiculo(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Vehiculo registrarVehiculo(@Valid @RequestBody Vehiculo vehiculo) {
        return servicio.registrarVehiculo(vehiculo);
    }

    @PutMapping("/{id}")
    public Vehiculo actualizarVehiculo(
            @PathVariable Integer id,
            @Valid @RequestBody Vehiculo vehiculo) {
        return servicio.actualizarVehiculo(id, vehiculo);
    }
}