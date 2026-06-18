package com.inventory.smart.repository;

import com.inventory.smart.model.MovimientoInventario;
import java.util.List;

public interface MovimientoRepository extends IGenericRepository<MovimientoInventario, Long> {
    List<MovimientoInventario> findByProductoId(Long productoId);
}