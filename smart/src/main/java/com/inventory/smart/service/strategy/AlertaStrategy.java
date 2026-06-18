package com.inventory.smart.service.strategy;

import com.inventory.smart.config.StockConfig;
import com.inventory.smart.model.NivelAlerta;

public interface AlertaStrategy {
    boolean aplica(int stock, StockConfig config);
    NivelAlerta obtenerNivel();
}
