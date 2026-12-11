package br.udesc.ceavi.ppr.rangoja.pagamento.bancodovale;

import br.udesc.ceavi.ppr.rangoja.dominio.Pedido;
import br.udesc.ceavi.ppr.rangoja.pagamento.ProcessadorPagamento;

import java.math.BigDecimal;

/** Produto concreto (família Banco do Vale): processador. Simulado. */
public class BancoDoValeProcessador implements ProcessadorPagamento {

    @Override
    public String processar(Pedido pedido, BigDecimal valor) {
        return "BV/" + pedido.getId();
    }
}
