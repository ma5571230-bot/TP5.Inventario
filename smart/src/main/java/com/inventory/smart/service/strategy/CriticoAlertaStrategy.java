package com.inventory.smart.service.strategy;

import com.inventory.smart.config.StockConfig;
import com.inventory.smart.model.NivelAlerta;
import org.springframework.stereotype.Component;

@Component
public class CriticoAlertaStrategy implements AlertaStrategy {
    @Override
    public boolean aplica(int stock, StockConfig config) {
        return stock <= config.critico();
    }

    @Override
    public NivelAlerta obtenerNivel() {
        return NivelAlerta.CRITICO;
    }
}