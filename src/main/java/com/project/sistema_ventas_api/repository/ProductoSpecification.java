package com.project.sistema_ventas_api.repository;

import com.project.sistema_ventas_api.entity.Producto;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import java.util.ArrayList;
import java.util.List;

public class ProductoSpecification {

    public static Specification<Producto> filtrarProductos(
            List<String> categorias,
            List<String> nivelesStock,
            Integer stockMin,
            Integer stockMax) {

        return (root, query, cb) -> {
            List<Predicate> predicados = new ArrayList<>();

            //Siempre filtrar solo productos activos (Soft Delete)
            predicados.add(cb.isTrue(root.get("activo")));

            //Filtro de categorias
            if (categorias != null && !categorias.isEmpty())
                predicados.add(root.get("categoria").get("id").in(categorias));

            // Filtro por checkboxes de nivel de stock
            if (nivelesStock != null && !nivelesStock.isEmpty() && nivelesStock.size() < 3)
            {
                List<Predicate> predicadosNiveles = new ArrayList<>();

                if (nivelesStock.contains("BAJO"))
                    predicadosNiveles.add(cb.lessThanOrEqualTo(root.get("stock"), 15));

                if (nivelesStock.contains("MEDIO"))
                {
                    predicadosNiveles.add(cb.and(
                            cb.greaterThan(root.get("stock"), 15),
                            cb.lessThan(root.get("stock"), 30)
                    ));
                }

                if (nivelesStock.contains("ALTO"))
                    predicadosNiveles.add(cb.greaterThanOrEqualTo(root.get("stock"), 30));


                predicados.add(cb.or(predicadosNiveles.toArray(new Predicate[0])));
            }

            // Filtro por rango manual (Mayor a / Menor a / Ambos)
            if (stockMin != null)
                predicados.add(cb.greaterThanOrEqualTo(root.get("stock"), stockMin));

            if (stockMax != null)
                predicados.add(cb.lessThanOrEqualTo(root.get("stock"), stockMax));


            return cb.and(predicados.toArray(new Predicate[0]));
        };
    }
}
