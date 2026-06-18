package com.inventory.smart.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inventory.smart.dto.MovimientoRequestDTO;
import com.inventory.smart.model.MovimientoInventario;
import com.inventory.smart.model.TipoMovimiento;
import com.inventory.smart.service.MovimientoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/movimientos")
public class MovimientoController {

    private final MovimientoService movimientoService;

    public MovimientoController(MovimientoService movimientoService) {
        this.movimientoService = movimientoService;
    }

    @PostMapping("/producto/{productoId}")
    public ResponseEntity<MovimientoInventario> registrar(
            @PathVariable Long productoId,
            @Valid @RequestBody MovimientoRequestDTO dto) {
        
        TipoMovimiento tipo = TipoMovimiento.valueOf(dto.tipo().toUpperCase());
        
        MovimientoInventario nuevoMovimiento = movimientoService.registrarMovimiento(
                productoId, 
                tipo, 
                dto.cantidad(), 
                dto.motivo()
        );
        
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoMovimiento);
    }

    @GetMapping
    public ResponseEntity<List<MovimientoInventario>> getAll() {
        return ResponseEntity.ok(movimientoService.findAll());
    }

    @GetMapping("/producto/{productoId}")
    public ResponseEntity<List<MovimientoInventario>> getByProducto(@PathVariable Long productoId) {
        return ResponseEntity.ok(movimientoService.findByProductoId(productoId));
    }
}