package br.udesc.ceavi.ppr.rangoja.pagamento.pagfacil;

import br.udesc.ceavi.ppr.rangoja.dominio.Pedido;
import br.udesc.ceavi.ppr.rangoja.pagamento.ProcessadorPagamento;

import java.math.BigDecimal;

/** Produto concreto (família PagFácil): processador. Simulado. */
public class PagFacilProcessador implements ProcessadorPagamento {

    @Override
    public String processar(Pedido pedido, BigDecimal valor) {
        return "PF-" + pedido.getId().replace("PED-", "");
    }
}
