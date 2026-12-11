package br.udesc.ceavi.ppr.rangoja.canal;

import br.udesc.ceavi.ppr.rangoja.config.Configuracao;
import br.udesc.ceavi.ppr.rangoja.config.GeradorIdPedido;
import br.udesc.ceavi.ppr.rangoja.dominio.Cliente;
import br.udesc.ceavi.ppr.rangoja.dominio.Pedido;
import br.udesc.ceavi.ppr.rangoja.dominio.Restaurante;

/**
 * FACTORY METHOD (RF04) — CRIADOR.
 *
 * Define o fluxo fixo de abertura de pedido (abrirPedido, final) e deixa para as
 * subclasses a decisão de QUAL pedido criar (criarPedido, o método fábrica).
 * Um canal novo (ex.: WhatsApp) = uma subclasse nova; esta classe não muda.
 *
 * As dependências (gerador de ids e configuração) chegam pelo construtor.
 */
public abstract class CanalVenda {

    private final GeradorIdPedido gerador;
    private final Configuracao config;

    protected CanalVenda(GeradorIdPedido gerador, Configuracao config) {
        this.gerador = gerador;
        this.config = config;
    }

    /** O FACTORY METHOD: cada canal concreto devolve o seu tipo de pedido. */
    protected abstract Pedido criarPedido(String id, Restaurante restaurante, Cliente cliente);

    /** Fluxo fixo, igual para todos os canais. */
    public final Pedido abrirPedido(Restaurante restaurante, Cliente cliente) {
        Pedido pedido = criarPedido(gerador.proximoId(), restaurante, cliente);
        validarRaioDeEntrega(pedido);
        System.out.println("Pedido " + pedido.getId() + " aberto pelo canal " + pedido.nomeCanal());
        return pedido;
    }

    private void validarRaioDeEntrega(Pedido pedido) {
        double distancia = pedido.getCliente().getDistanciaKm();
        if (pedido.temEntrega() && distancia > config.raioMaximoKm()) {
            throw new IllegalStateException(String.format(
                    "Cliente a %.1f km: fora do raio máximo de entrega (%.1f km)",
                    distancia, config.raioMaximoKm()));
        }
    }
}
