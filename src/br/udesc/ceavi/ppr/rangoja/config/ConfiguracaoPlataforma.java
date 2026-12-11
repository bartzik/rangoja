package br.udesc.ceavi.ppr.rangoja.config;

import java.math.BigDecimal;

/**
 * SINGLETON clássico (RF03): configuração global da plataforma.
 *
 * 1. Construtor privado: ninguém de fora faz new.
 * 2. Campo static final com inicialização ANSIOSA: a JVM cria a instância uma única vez,
 *    ao carregar a classe, o que já é seguro com várias threads.
 * 3. getInstance(): devolve sempre a mesma instância.
 *
 * Os campos são volatile para que uma alteração feita por uma thread
 * seja vista imediatamente pelas demais.
 */
public final class ConfiguracaoPlataforma implements Configuracao {

    private static final ConfiguracaoPlataforma INSTANCIA = new ConfiguracaoPlataforma();

    private volatile BigDecimal taxaServicoPercentual = new BigDecimal("10");
    private volatile double raioMaximoKm = 8.0;

    private ConfiguracaoPlataforma() { }

    public static ConfiguracaoPlataforma getInstance() {
        return INSTANCIA;
    }

    @Override
    public BigDecimal taxaServicoPercentual() {
        return taxaServicoPercentual;
    }

    @Override
    public double raioMaximoKm() {
        return raioMaximoKm;
    }

    public void setTaxaServicoPercentual(BigDecimal novaTaxa) {
        if (novaTaxa.signum() < 0) {
            throw new IllegalArgumentException("Taxa de serviço não pode ser negativa");
        }
        this.taxaServicoPercentual = novaTaxa;
    }

    public void setRaioMaximoKm(double novoRaio) {
        if (novoRaio <= 0) {
            throw new IllegalArgumentException("Raio máximo deve ser positivo");
        }
        this.raioMaximoKm = novoRaio;
    }
}
