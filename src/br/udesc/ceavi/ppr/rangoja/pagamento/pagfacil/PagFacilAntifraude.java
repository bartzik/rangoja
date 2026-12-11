package br.udesc.ceavi.ppr.rangoja.pagamento.pagfacil;

import br.udesc.ceavi.ppr.rangoja.dominio.Moeda;
import br.udesc.ceavi.ppr.rangoja.dominio.Pedido;
import br.udesc.ceavi.ppr.rangoja.pagamento.ValidadorAntifraude;

import java.math.BigDecimal;

/** Produto concreto (família PagFácil): recusa pagamentos acima de R$ 150,00. */
public class PagFacilAntifraude implements ValidadorAntifraude {

    private static final BigDecimal LIMITE = Moeda.de("150.00");

    @Override
    public boolean aprovar(Pedido pedido, BigDecimal valor) {
        return valor.compareTo(LIMITE) <= 0;
    }

    @Override
    public String regra() {
        return "PagFácil aceita no máximo " + Moeda.formatar(LIMITE) + " por pedido";
    }
}
