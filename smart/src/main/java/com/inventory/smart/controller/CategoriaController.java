package com.inventory.smart.controller;

import com.inventory.smart.dto.CategoriaDTO;
import com.inventory.smart.model.Categoria;
import com.inventory.smart.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public ResponseEntity<List<CategoriaDTO>> getAll() {
        List<CategoriaDTO> dtos = categoriaService.findAll().stream()
                .map(c -> new CategoriaDTO(c.getId(), c.getNombre()))
                .toList();
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDTO> getById(@PathVariable Long id) {
        Categoria c = categoriaService.findById(id);
        return ResponseEntity.ok(new CategoriaDTO(c.getId(), c.getNombre()));
    }

    @PostMapping
    public ResponseEntity<CategoriaDTO> create(@Valid @RequestBody CategoriaDTO dto) {
        Categoria nueva = new Categoria();
        nueva.setNombre(dto.nombre());
        
        Categoria guardada = categoriaService.save(nueva);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new CategoriaDTO(guardada.getId(), guardada.getNombre()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaDTO> update(@PathVariable Long id, @Valid @RequestBody CategoriaDTO dto) {
        Categoria datosNuevos = new Categoria();
        datosNuevos.setNombre(dto.nombre());
        
        Categoria actualizada = categoriaService.update(id, datosNuevos);
        return ResponseEntity.ok(new CategoriaDTO(actualizada.getId(), actualizada.getNombre()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        categoriaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
