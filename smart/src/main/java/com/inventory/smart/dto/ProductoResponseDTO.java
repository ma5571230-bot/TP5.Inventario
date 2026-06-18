package com.inventory.smart.dto;

import com.inventory.smart.model.NivelAlerta;

public record ProductoResponseDTO(
    Long id,
    String nombre,
    String descripcion,
    double precio,
    int stock,
    NivelAlerta nivelAlerta,
    CategoriaDTO categoria
) {}
