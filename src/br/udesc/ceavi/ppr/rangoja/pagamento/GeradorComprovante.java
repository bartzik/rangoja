package br.udesc.ceavi.ppr.rangoja.pagamento;

import br.udesc.ceavi.ppr.rangoja.dominio.Pedido;

import java.math.BigDecimal;

/** ABSTRACT FACTORY — produto abstrato 2: gera o comprovante no formato do provedor. */
public interface GeradorComprovante {
    String gerar(Pedido pedido, BigDecimal valor, String codigoTransacao);
}
