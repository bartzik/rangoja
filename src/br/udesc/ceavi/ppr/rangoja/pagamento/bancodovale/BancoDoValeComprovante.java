package br.udesc.ceavi.ppr.rangoja.pagamento.bancodovale;

import br.udesc.ceavi.ppr.rangoja.dominio.Moeda;
import br.udesc.ceavi.ppr.rangoja.dominio.Pedido;
import br.udesc.ceavi.ppr.rangoja.pagamento.GeradorComprovante;

import java.math.BigDecimal;

/** Produto concreto (família Banco do Vale): comprovante em formato de recibo. */
public class BancoDoValeComprovante implements GeradorComprovante {

    @Override
    public String gerar(Pedido pedido, BigDecimal valor, String codigoTransacao) {
        return String.join(System.lineSeparator(),
                "   +------ BANCO DO VALE ------+",
                "   | Autenticação: " + codigoTransacao,
                "   | Cliente: " + pedido.getCliente().getNome(),
                "   | Valor: " + Moeda.formatar(valor),
                "   +---------------------------+");
    }
}
