package br.udesc.ceavi.ppr.rangoja.config;

import java.math.BigDecimal;

/**
 * Contrato da configuração da plataforma (RF03).
 * As classes de negócio dependem desta INTERFACE, não do Singleton concreto:
 * assim é possível injetar outra implementação (por exemplo, em um teste).
 */
public interface Configuracao {
    BigDecimal taxaServicoPercentual();
    double raioMaximoKm();
}
