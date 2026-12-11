package br.udesc.ceavi.ppr.rangoja.dominio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Restaurante com o seu cardápio (RF01). */
public class Restaurante {

    private final String nome;
    private final String cidade;
    private final List<ItemCardapio> cardapio = new ArrayList<>();

    public Restaurante(String nome, String cidade) {
        this.nome = nome;
        this.cidade = cidade;
    }

    public void adicionarItem(ItemCardapio item) {
        cardapio.add(item);
    }

    public boolean possuiItem(ItemCardapio item) {
        return cardapio.contains(item);
    }

    public String getNome() { return nome; }
    public String getCidade() { return cidade; }

    /** Devolve uma visão somente leitura: ninguém altera o cardápio por fora. */
    public List<ItemCardapio> getCardapio() {
        return Collections.unmodifiableList(cardapio);
    }
}
