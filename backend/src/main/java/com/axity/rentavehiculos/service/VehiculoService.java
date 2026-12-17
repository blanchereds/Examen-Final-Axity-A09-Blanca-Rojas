package com.axity.rentavehiculos.service;

import com.axity.rentavehiculos.entity.Vehiculo;
import com.axity.rentavehiculos.entity.Categoria;
import com.axity.rentavehiculos.repository.VehiculoRepository;
import com.axity.rentavehiculos.repository.CategoriaRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VehiculoService {

    private final VehiculoRepository repositorio;
    private final CategoriaRepository categorias;

    public VehiculoService(VehiculoRepository repositorio,
                           CategoriaRepository categorias) {
        this.repositorio = repositorio;
        this.categorias = categorias;
    }

    public List<Vehiculo> listarVehiculos() {
        return repositorio.findAll();
    }

    public List<Vehiculo> listarDisponibles() {
        return repositorio.findByEstado("DISPONIBLE");
    }

    public List<Categoria> listarCategorias() {
        return categorias.findAll();
    }

    public Vehiculo buscarVehiculo(Integer id) {
        return repositorio.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Vehiculo no encontrado"));
    }

    public Vehiculo registrarVehiculo(Vehiculo vehiculo) {
        vehiculo.setId(null);
        vehiculo.setCategoria(buscarCategoria(vehiculo.getCategoria()));
        vehiculo.setEstado("DISPONIBLE");

        return repositorio.save(vehiculo);
    }

    @Transactional
    public Vehiculo actualizarVehiculo(Integer id, Vehiculo datos) {
        Vehiculo vehiculo = repositorio.buscarParaActualizar(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND, "Vehiculo no encontrado"));


        if ("RENTADO".equals(vehiculo.getEstado())) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "El vehiculo esta rentado");
        }

        if (!"DISPONIBLE".equals(datos.getEstado())
                && !"MANTENIMIENTO".equals(datos.getEstado())) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Estado no valido");
        }

        vehiculo.setMarca(datos.getMarca());
        vehiculo.setModelo(datos.getModelo());
        vehiculo.setPlacas(datos.getPlacas());
        vehiculo.setPrecioDia(datos.getPrecioDia());
        vehiculo.setCategoria(buscarCategoria(datos.getCategoria()));
        vehiculo.setEstado(datos.getEstado());

        return repositorio.save(vehiculo);
    }

    private Categoria buscarCategoria(Categoria categoria) {
        if (categoria == null || categoria.getId() == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Selecciona una categoria");
        }

        return categorias.findById(categoria.getId())
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Categoria no encontrada"));
    }
}