package com.axity.rentavehiculos.service;

import com.axity.rentavehiculos.dto.SolicitudRenta;
import com.axity.rentavehiculos.entity.*;
import com.axity.rentavehiculos.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.math.BigDecimal;
import java.util.List;

@Service
public class RentaService {

    private final RentaRepository rentas;
    private final ClienteRepository clientes;
    private final VehiculoRepository vehiculos;
    private final EmpleadoRepository empleados;

    public RentaService(RentaRepository rentas,
                        ClienteRepository clientes,
                        VehiculoRepository vehiculos,
                        EmpleadoRepository empleados) {
        this.rentas = rentas;
        this.clientes = clientes;
        this.vehiculos = vehiculos;
        this.empleados = empleados;
    }

    public List<Renta> listarRentas() {
        return rentas.findAll();
    }

    public List<Renta> listarActivas() {
        return rentas.findByEstado("ACTIVA");
    }

    public BigDecimal calcularTotal(BigDecimal precioDia,
            LocalDate inicio, LocalDate fin) {

        if (fin.isBefore(inicio)) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Fecha de fin no valida");
        }

        long dias = ChronoUnit.DAYS.between(inicio, fin);

        if (dias == 0) {
            dias = 1;
        }

        return precioDia.multiply(BigDecimal.valueOf(dias));
    }

    @Transactional
    public Renta registrarRenta(SolicitudRenta datos,
                               String numeroEmpleado) {

        Cliente cliente = clientes.findById(datos.clienteId())
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Cliente no encontrado"));

        Empleado empleado = empleados.findByNumeroEmpleado(numeroEmpleado)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Empleado no encontrado"));

        Vehiculo vehiculo = vehiculos.buscarParaActualizar(datos.vehiculoId())
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Vehiculo no encontrado"));

        if (!"DISPONIBLE".equals(vehiculo.getEstado())) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Vehiculo no disponible");
        }

        LocalDate inicio = LocalDate.now();

        Renta renta = new Renta();
        renta.setCliente(cliente);
        renta.setEmpleado(empleado);
        renta.setVehiculo(vehiculo);
        renta.setFechaInicio(inicio);
        renta.setFechaFin(datos.fechaFin());
        renta.setEstado("ACTIVA");
        renta.setTotal(calcularTotal(
            vehiculo.getPrecioDia(), inicio, datos.fechaFin()));

        vehiculo.setEstado("RENTADO");
        vehiculos.save(vehiculo);

        return rentas.save(renta);
    }

    @Transactional
    public Renta devolverRenta(Integer id, String estadoVehiculo) {

        Renta renta = rentas.buscarParaActualizar(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Renta no encontrada"));

        if (!"ACTIVA".equals(renta.getEstado())) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "La renta ya finalizo");
        }

        if (!"DISPONIBLE".equals(estadoVehiculo)
                && !"MANTENIMIENTO".equals(estadoVehiculo)) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Estado no valido");
        }

        Vehiculo vehiculo = vehiculos
            .buscarParaActualizar(renta.getVehiculo().getId())
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Vehiculo no encontrado"));

        renta.setFechaDevolucion(LocalDate.now());
        renta.setEstado("FINALIZADA");

        vehiculo.setEstado(estadoVehiculo);
        vehiculos.save(vehiculo);

        return rentas.save(renta);
    }
}