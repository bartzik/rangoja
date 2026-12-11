package br.udesc.ceavi.ppr.rangoja.pagamento.pagfacil;

import br.udesc.ceavi.ppr.rangoja.dominio.Moeda;
import br.udesc.ceavi.ppr.rangoja.dominio.Pedido;
import br.udesc.ceavi.ppr.rangoja.pagamento.GeradorComprovante;

import java.math.BigDecimal;

/** Produto concreto (família PagFácil): comprovante em uma linha. */
public class PagFacilComprovante implements GeradorComprovante {

    @Override
    public String gerar(Pedido pedido, BigDecimal valor, String codigoTransacao) {
        return String.format("   [PagFácil] Comprovante %s | pedido %s | %s | APROVADO",
                codigoTransacao, pedido.getId(), Moeda.formatar(valor));
    }
}
