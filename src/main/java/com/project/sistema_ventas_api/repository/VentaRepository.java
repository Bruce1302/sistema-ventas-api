package com.project.sistema_ventas_api.repository;

import com.project.sistema_ventas_api.entity.Venta;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.time.LocalDateTime;
import java.util.Optional;

public interface VentaRepository extends JpaRepository<Venta, String>, JpaSpecificationExecutor<Venta> {

    Page<Venta> findAllByActivo(boolean b, Pageable pageable);

    //Para los filtros
    Page<Venta> findByFechaCreacionBetween(LocalDateTime fechaInicio, LocalDateTime fechaFin, Pageable pageable);

    Optional<Venta> findByIdempotencyKey(String idempotencyKey);
}
