package br.udesc.ceavi.ppr.rangoja.dominio;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Pedido (RF02). É o PRODUTO do Factory Method (RF04):
 * cada canal de venda cria a sua subclasse, com as próprias regras.
 */
public abstract class Pedido {

    private final String id;
    private final Restaurante restaurante;
    private final Cliente cliente;
    private final List<ItemPedido> itens = new ArrayList<>();

    protected Pedido(String id, Restaurante restaurante, Cliente cliente) {
        this.id = id;
        this.restaurante = restaurante;
        this.cliente = cliente;
    }

    /** Regra do canal: o pedido é entregue ao cliente? */
    public abstract boolean temEntrega();

    /** Regra do canal: taxa adicional cobrada pelo canal (ex.: atendimento por telefone). */
    public abstract BigDecimal taxaCanal();

    /** Nome do canal, para exibição. */
    public abstract String nomeCanal();

    public void adicionarItem(ItemCardapio item, int quantidade) {
        if (!restaurante.possuiItem(item)) {
            throw new IllegalArgumentException(
                    item.getNome() + " não pertence ao cardápio de " + restaurante.getNome());
        }
        itens.add(new ItemPedido(item, quantidade));
    }

    public BigDecimal subtotal() {
        return itens.stream()
                .map(ItemPedido::subtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public String getId() { return id; }
    public Restaurante getRestaurante() { return restaurante; }
    public Cliente getCliente() { return cliente; }
    public List<ItemPedido> getItens() { return Collections.unmodifiableList(itens); }
}
