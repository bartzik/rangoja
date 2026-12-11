package br.udesc.ceavi.ppr.rangoja.config;

import java.util.concurrent.atomic.AtomicLong;

/**
 * SINGLETON clássico (RF03): gerador de identificadores únicos de pedido
 * (PED-000001, PED-000002...).
 *
 * Por que Singleton: se existissem dois geradores, ambos começariam em 1
 * e gerariam ids repetidos.
 *
 * Por que AtomicLong: o Singleton garante UM objeto, mas não garante que o
 * incremento seja seguro. Com "proximo++" em um long comum, duas threads
 * poderiam ler o mesmo valor e gerar o mesmo id.
 */
public final class GeradorIdPedido {

    private static final GeradorIdPedido INSTANCIA = new GeradorIdPedido();

    private final AtomicLong proximo = new AtomicLong(1);

    private GeradorIdPedido() { }

    public static GeradorIdPedido getInstance() {
        return INSTANCIA;
    }

    public String proximoId() {
        return String.format("PED-%06d", proximo.getAndIncrement());
    }
}
