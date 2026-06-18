package com.inventory.smart.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProductoRequestDTO(
    @NotBlank(message = "El nombre del producto es obligatorio.")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres.")
    String nombre,
    
    @Size(max = 255, message = "La descripción no puede superar los 255 caracteres.")
    String descripcion,
    
    @Min(value = 0, message = "El precio no puede ser negativo.")
    double precio,
    
    @Min(value = 0, message = "El stock inicial no puede ser negativo.")
    int stockInicial,
    
    @NotNull(message = "El ID de la categoría es obligatorio.")
    Long categoriaId
) {}
