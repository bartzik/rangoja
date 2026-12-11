package br.udesc.ceavi.ppr.rangoja.dominio;

import java.math.BigDecimal;

/** Um item do cardápio com a quantidade pedida (RF02). */
public class ItemPedido {

    private final ItemCardapio item;
    private final int quantidade;

    public ItemPedido(ItemCardapio item, int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }
        this.item = item;
        this.quantidade = quantidade;
    }

    public BigDecimal subtotal() {
        return item.getPreco().multiply(BigDecimal.valueOf(quantidade));
    }

    public ItemCardapio getItem() { return item; }
    public int getQuantidade() { return quantidade; }

    @Override
    public String toString() {
        return String.format("%dx %-22s %10s", quantidade, item.getNome(), Moeda.formatar(subtotal()));
    }
}
