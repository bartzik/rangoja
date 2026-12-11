package br.udesc.ceavi.ppr.rangoja.dominio;

import java.math.BigDecimal;

/** Item do cardápio de um restaurante (RF01). Imutável. */
public class ItemCardapio {

    private final String nome;
    private final String descricao;
    private final BigDecimal preco;
    private final Categoria categoria;
    private final int tempoPreparoMin;

    public ItemCardapio(String nome, String descricao, BigDecimal preco,
                        Categoria categoria, int tempoPreparoMin) {
        if (preco.signum() <= 0) {
            throw new IllegalArgumentException("Preço deve ser positivo: " + nome);
        }
        if (tempoPreparoMin < 0) {
            throw new IllegalArgumentException("Tempo de preparo inválido: " + nome);
        }
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.categoria = categoria;
        this.tempoPreparoMin = tempoPreparoMin;
    }

    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public BigDecimal getPreco() { return preco; }
    public Categoria getCategoria() { return categoria; }
    public int getTempoPreparoMin() { return tempoPreparoMin; }

    @Override
    public String toString() {
        return String.format("%-22s %-10s %10s  %2d min  (%s)",
                nome, categoria, Moeda.formatar(preco), tempoPreparoMin, descricao);
    }
}
