package br.udesc.ceavi.ppr.rangoja.pagamento.bancodovale;

import br.udesc.ceavi.ppr.rangoja.dominio.Moeda;
import br.udesc.ceavi.ppr.rangoja.dominio.Pedido;
import br.udesc.ceavi.ppr.rangoja.pagamento.ValidadorAntifraude;

import java.math.BigDecimal;

/** Produto concreto (família Banco do Vale): recusa pagamentos acima de R$ 500,00. */
public class BancoDoValeAntifraude implements ValidadorAntifraude {

    private static final BigDecimal LIMITE = Moeda.de("500.00");

    @Override
    public boolean aprovar(Pedido pedido, BigDecimal valor) {
        return valor.compareTo(LIMITE) <= 0;
    }

    @Override
    public String regra() {
        return "Banco do Vale aceita no máximo " + Moeda.formatar(LIMITE) + " por pedido";
    }
}
