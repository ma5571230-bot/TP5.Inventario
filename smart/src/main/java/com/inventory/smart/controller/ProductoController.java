package com.inventory.smart.controller;

import com.inventory.smart.dto.CategoriaDTO;
import com.inventory.smart.dto.ProductoRequestDTO;
import com.inventory.smart.dto.ProductoResponseDTO;
import com.inventory.smart.model.NivelAlerta;
import com.inventory.smart.model.Producto;
import com.inventory.smart.service.AlertaService;
import com.inventory.smart.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService;
    private final AlertaService alertaService;

    public ProductoController(ProductoService productoService, AlertaService alertaService) {
        this.productoService = productoService;
        this.alertaService = alertaService;
    }

    @GetMapping
    public ResponseEntity<List<ProductoResponseDTO>> getAll() {
        List<ProductoResponseDTO> dtos = productoService.findAll().stream()
                .map(this::mapToResponseDTO)
                .toList();
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> getById(@PathVariable Long id) {
        Producto p = productoService.findById(id);
        return ResponseEntity.ok(mapToResponseDTO(p));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<ProductoResponseDTO>> buscar(@RequestParam String q) {
        List<ProductoResponseDTO> dtos = productoService.buscarPorNombre(q).stream()
                .map(this::mapToResponseDTO)
                .toList();
        return ResponseEntity.ok(dtos);
    }

    @PostMapping
    public ResponseEntity<ProductoResponseDTO> create(@Valid @RequestBody ProductoRequestDTO dto) {
        Producto nuevo = new Producto();
        nuevo.setNombre(dto.nombre());
        nuevo.setDescripcion(dto.descripcion());
        nuevo.setPrecio(dto.precio());
        // El constructor/inicializador del servicio se encargará del stock inicial seguro
        
        // Creamos una instancia temporal con el stock inicial para pasársela al save
        Producto productoAAsignar = new Producto(null, dto.nombre(), dto.descripcion(), dto.precio(), dto.stockInicial(), null);

        Producto guardado = productoService.save(productoAAsignar, dto.categoriaId());
        return ResponseEntity.status(HttpStatus.CREATED).body(mapToResponseDTO(guardado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> update(@PathVariable Long id, @Valid @RequestBody ProductoRequestDTO dto) {
        Producto datosNuevos = new Producto();
        datosNuevos.setNombre(dto.nombre());
        datosNuevos.setDescripcion(dto.descripcion());
        datosNuevos.setPrecio(dto.precio());

        Producto actualizado = productoService.update(id, datosNuevos, dto.categoriaId());
        return ResponseEntity.ok(mapToResponseDTO(actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // Método helper privado para mapear la entidad a DTO y calcular la alerta en vuelo
    private ProductoResponseDTO mapToResponseDTO(Producto p) {
        NivelAlerta nivel = alertaService.evaluarNivelAlerta(p.getStock());
        
        CategoriaDTO catDTO = null;
        if (p.getCategoria() != null) {
            catDTO = new CategoriaDTO(p.getCategoria().getId(), p.getCategoria().getNombre());
        }

        return new ProductoResponseDTO(
                p.getId(),
                p.getNombre(),
                p.getDescripcion(),
                p.getPrecio(),
                p.getStock(),
                nivel,
                catDTO
        );
    }
}
