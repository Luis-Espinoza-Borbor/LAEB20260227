package com.espinoza.LAEB20260227_orden_produccion.repository;

import com.espinoza.LAEB20260227_orden_produccion.entity.OrdenProduccion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrdenProduccionRepository extends JpaRepository<OrdenProduccion, Long> {
}