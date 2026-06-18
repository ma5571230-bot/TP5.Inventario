package com.inventory.smart.service;

import com.inventory.smart.config.StockConfig;
import com.inventory.smart.model.NivelAlerta;
import com.inventory.smart.service.strategy.AlertaStrategy;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AlertaServiceImpl implements AlertaService {

    private final List<AlertaStrategy> strategies;
    private final StockConfig stockConfig;

    // Spring inyecta automáticamente todos los componentes que implementan AlertaStrategy
    public AlertaServiceImpl(List<AlertaStrategy> strategies, StockConfig stockConfig) {
        this.strategies = strategies;
        this.stockConfig = stockConfig;
    }

    @Override
    public NivelAlerta evaluarNivelAlerta(int stock) {
        return strategies.stream()
                .filter(strategy -> strategy.aplica(stock, stockConfig))
                .map(AlertaStrategy::obtenerNivel)
                .findFirst()
                .orElse(NivelAlerta.NORMAL);
    }
}
