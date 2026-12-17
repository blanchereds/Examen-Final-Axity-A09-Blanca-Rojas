package com.axity.rentavehiculos.controller;

import com.axity.rentavehiculos.entity.Cliente;
import com.axity.rentavehiculos.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService servicio;

    public ClienteController(ClienteService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<Cliente> listarClientes() {
        return servicio.listarClientes();
    }

    @GetMapping("/{id}")
    public Cliente buscarCliente(@PathVariable Integer id) {
        return servicio.buscarCliente(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Cliente registrarCliente(@Valid @RequestBody Cliente cliente) {
        return servicio.registrarCliente(cliente);
    }

    @PutMapping("/{id}")
    public Cliente actualizarCliente(
            @PathVariable Integer id, 
            @Valid @RequestBody Cliente cliente) {
        return servicio.actualizarCliente(id, cliente);
    }
}