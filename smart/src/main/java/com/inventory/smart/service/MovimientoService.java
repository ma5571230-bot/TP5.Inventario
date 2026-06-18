package com.inventory.smart.service;

import com.inventory.smart.model.MovimientoInventario;
import com.inventory.smart.model.TipoMovimiento;
import java.util.List;

public interface MovimientoService {
    MovimientoInventario registrarMovimiento(Long productoId, TipoMovimiento tipo, int cantidad, String motivo);
    List<MovimientoInventario> findAll();
    List<MovimientoInventario> findByProductoId(Long productoId);
}