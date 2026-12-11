package br.udesc.ceavi.ppr.rangoja.dominio;

import br.udesc.ceavi.ppr.rangoja.config.Configuracao;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Calcula os valores do pedido.
 * Recebe a Configuracao (interface) pelo construtor: a dependência fica VISÍVEL,
 * em vez de buscar o Singleton escondido com getInstance() aqui dentro.
 */
public class CalculadoraPedido {

    private static final BigDecimal CEM = new BigDecimal("100");

    private final Configuracao config;

    public CalculadoraPedido(Configuracao config) {
        this.config = config;
    }

    public BigDecimal taxaServico(Pedido pedido) {
        return pedido.subtotal()
                .multiply(config.taxaServicoPercentual())
                .divide(CEM, 2, RoundingMode.HALF_UP);
    }

    public BigDecimal total(Pedido pedido) {
        return pedido.subtotal()
                .add(taxaServico(pedido))
                .add(pedido.taxaCanal());
    }

    /** Resumo do pedido para o console. */
    public String resumo(Pedido pedido) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Pedido %s | canal: %s | cliente: %s | restaurante: %s%n",
                pedido.getId(), pedido.nomeCanal(), pedido.getCliente().getNome(),
                pedido.getRestaurante().getNome()));
        for (ItemPedido item : pedido.getItens()) {
            sb.append("   ").append(item).append(System.lineSeparator());
        }
        sb.append(String.format("   Subtotal: %s | Serviço (%s%%): %s | Taxa do canal: %s%n",
                Moeda.formatar(pedido.subtotal()), config.taxaServicoPercentual().toPlainString(),
                Moeda.formatar(taxaServico(pedido)), Moeda.formatar(pedido.taxaCanal())));
        sb.append(String.format("   Entrega: %s | TOTAL: %s",
                pedido.temEntrega() ? "sim" : "não (retirada no balcão)",
                Moeda.formatar(total(pedido))));
        return sb.toString();
    }
}
