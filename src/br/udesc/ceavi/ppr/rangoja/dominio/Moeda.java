package br.udesc.ceavi.ppr.rangoja.dominio;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;

/** Utilitário para criar e exibir valores monetários com BigDecimal. */
public final class Moeda {

    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    private Moeda() { }

    /** Cria um valor a partir de texto ("12.90"), evitando o erro de arredondamento do double. */
    public static BigDecimal de(String valor) {
        return new BigDecimal(valor).setScale(2, RoundingMode.HALF_UP);
    }

    /** Formata no padrão brasileiro: R$ 1.234,50. */
    public static String formatar(BigDecimal valor) {
        return String.format(PT_BR, "R$ %,.2f", valor);
    }
}
