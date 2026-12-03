package com.project.sistema_ventas_api.repository;

import com.project.sistema_ventas_api.entity.Venta;
import com.project.sistema_ventas_api.enums.MetodoPago;
import com.project.sistema_ventas_api.enums.TipoComprobante;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class VentaSpecification {

    public static Specification<Venta> filtrarVentas(

            LocalDateTime fechaInicio,
            LocalDateTime fechaFin,
            List<TipoComprobante> tiposComprobante,
            List<MetodoPago> metodosPago,
            List<String> usuarioIds) {

        return (root, query, cb) -> {
            List<Predicate> predicados = new ArrayList<>();
            predicados.add(cb.isTrue(root.get("activo")));

            // Filtro por rango de fechas
            if (fechaInicio != null)
                predicados.add(cb.greaterThanOrEqualTo(root.get("fechaCreacion"), fechaInicio));

            if (fechaFin != null)
                predicados.add(cb.lessThanOrEqualTo(root.get("fechaCreacion"), fechaFin));

            // Filtro por tipo de comprobante
            if (tiposComprobante != null && !tiposComprobante.isEmpty() && tiposComprobante.size() < 3)
                predicados.add(root.get("tipoComprobante").in(tiposComprobante));

            //Filtro por metodo de pago
            if (metodosPago != null && !metodosPago.isEmpty() && metodosPago.size() < 3)
                predicados.add(root.get("metodoPago").in(metodosPago));

            // Filtro por usuario / cajero
            if (usuarioIds != null && !usuarioIds.isEmpty())
                predicados.add(root.get("usuario").get("id").in(usuarioIds));

            return cb.and(predicados.toArray(new Predicate[0]));
        };
    }
}
