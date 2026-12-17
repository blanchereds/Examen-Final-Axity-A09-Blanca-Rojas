package com.axity.rentavehiculos.repository;

import com.axity.rentavehiculos.entity.Renta;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RentaRepository extends JpaRepository<Renta, Integer> {

    List<Renta> findByEstado(String estado);
}