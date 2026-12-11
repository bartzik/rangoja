package br.udesc.ceavi.ppr.rangoja.pagamento;

import br.udesc.ceavi.ppr.rangoja.dominio.Pedido;

import java.math.BigDecimal;

/** ABSTRACT FACTORY — produto abstrato 3: aprova ou recusa o pagamento segundo as regras do provedor. */
public interface ValidadorAntifraude {
    boolean aprovar(Pedido pedido, BigDecimal valor);
    String regra();
}
