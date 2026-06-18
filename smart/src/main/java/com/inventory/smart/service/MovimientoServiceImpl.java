package com.inventory.smart.service;

import com.inventory.smart.exception.InsufficientStockException;
import com.inventory.smart.exception.ResourceNotFoundException;
import com.inventory.smart.model.MovimientoInventario;
import com.inventory.smart.model.Producto;
import com.inventory.smart.model.TipoMovimiento;
import com.inventory.smart.repository.MovimientoRepository;
import com.inventory.smart.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class MovimientoServiceImpl implements MovimientoService {

    private final MovimientoRepository movimientoRepository;
    private final ProductoRepository productoRepository;

    public MovimientoServiceImpl(MovimientoRepository movimientoRepository, ProductoRepository productoRepository) {
        this.movimientoRepository = movimientoRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    public MovimientoInventario registrarMovimiento(Long productoId, TipoMovimiento tipo, int cantidad, String motivo) {
        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new ResourceNotFoundException("No se puede registrar movimiento. No existe el producto con ID: " + productoId));

        int stockResultante;

        // Bloqueamos por producto para garantizar consistencia en la validación
        synchronized (producto) {
            if (tipo == TipoMovimiento.SALIDA) {
                if (producto.getStock() < cantidad) {
                    throw new InsufficientStockException("Stock insuficiente para el producto '" + producto.getNombre() + 
                            "'. Stock disponible: " + producto.getStock() + ", Solicitado: " + cantidad);
                }
                stockResultante = producto.decrementarStock(cantidad);
            } else {
                stockResultante = producto.incrementarStock(cantidad);
            }
        }

        MovimientoInventario movimiento = new MovimientoInventario();
        movimiento.setProductoId(productoId);
        movimiento.setTipo(tipo);
        movimiento.setCantidad(cantidad);
        movimiento.setStockResultante(stockResultante);
        movimiento.setMotivo(motivo);
        movimiento.setFecha(LocalDateTime.now());

        return movimientoRepository.save(movimiento);
    }

    @Override
    public List<MovimientoInventario> findAll() {
        return movimientoRepository.findAll();
    }

    @Override
    public List<MovimientoInventario> findByProductoId(Long productoId) {
        if (!productoRepository.existsById(productoId)) {
            throw new ResourceNotFoundException("No se pueden listar movimientos. No existe el producto con ID: " + productoId);
        }
        return movimientoRepository.findByProductoId(productoId);
    }
}