package com.axity.rentavehiculos.service;

import com.axity.rentavehiculos.entity.Cliente;
import com.axity.rentavehiculos.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repositorio;

    public ClienteService(ClienteRepository repositorio) {
        this.repositorio = repositorio;
    }

    public List<Cliente> listarClientes() {
        return repositorio.findAll();
    }

    public Cliente registrarCliente(Cliente cliente) {
        cliente.setId(null);
        return repositorio.save(cliente);
    }

    public Cliente buscarCliente(Integer id) {
        return repositorio.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Cliente no encontrado"));
    }

    public Cliente actualizarCliente(Integer id, Cliente datos) {
        Cliente cliente = buscarCliente(id);

        cliente.setNombreCompleto(datos.getNombreCompleto());
        cliente.setDireccion(datos.getDireccion());
        cliente.setFechaNacimiento(datos.getFechaNacimiento());
        cliente.setTelefono(datos.getTelefono());

        return repositorio.save(cliente);
    }
}