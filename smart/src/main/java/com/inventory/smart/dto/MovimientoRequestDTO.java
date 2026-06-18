package com.inventory.smart.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MovimientoRequestDTO(
    @NotNull(message = "El tipo de movimiento (ENTRADA/SALIDA) es obligatorio.")
    String tipo,
    
    @Min(value = 1, message = "La cantidad del movimiento debe ser mayor o igual a 1.")
    int cantidad,
    
    @NotBlank(message = "El motivo del movimiento es obligatorio.")
    String motivo
) {}
