package com.inventory.smart.service;

import com.inventory.smart.model.NivelAlerta;

public interface AlertaService {
    NivelAlerta evaluarNivelAlerta(int stock);
}