package com.inventory.smart.service.strategy;

import com.inventory.smart.config.StockConfig;
import com.inventory.smart.model.NivelAlerta;
import org.springframework.stereotype.Component;

@Component
public class NormalAlertaStrategy implements AlertaStrategy {
    @Override
    public boolean aplica(int stock, StockConfig config) {
        return stock > config.minimo();
    }

    @Override
    public NivelAlerta obtenerNivel() {
        return NivelAlerta.NORMAL;
    }
}