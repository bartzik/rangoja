package br.udesc.ceavi.ppr.rangoja.pagamento;

import br.udesc.ceavi.ppr.rangoja.dominio.Pedido;

import java.math.BigDecimal;

/** ABSTRACT FACTORY — produto abstrato 1: processa o pagamento e devolve o código da transação. */
public interface ProcessadorPagamento {
    String processar(Pedido pedido, BigDecimal valor);
}
