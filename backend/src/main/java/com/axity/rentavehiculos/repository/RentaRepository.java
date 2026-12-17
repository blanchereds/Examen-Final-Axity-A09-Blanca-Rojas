package com.axity.rentavehiculos.repository;

import com.axity.rentavehiculos.entity.Renta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;

public interface RentaRepository extends JpaRepository<Renta, Integer> {

    List<Renta> findByEstado(String estado);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT r FROM Renta r WHERE r.id = :id")
    Optional<Renta> buscarParaActualizar(@Param("id") Integer id);
}
