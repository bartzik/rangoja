package br.udesc.ceavi.ppr.rangoja.pagamento;

import br.udesc.ceavi.ppr.rangoja.dominio.Moeda;
import br.udesc.ceavi.ppr.rangoja.dominio.Pedido;

import java.math.BigDecimal;

/**
 * ABSTRACT FACTORY — CLIENTE.
 *
 * Recebe a fábrica pelo construtor e só conhece as INTERFACES dos produtos.
 * Não há nenhum new de classe concreta nem if por provedor aqui dentro.
 */
public class ServicoPagamento {

    private final ProvedorPagamentoFactory fabrica;

    public ServicoPagamento(ProvedorPagamentoFactory fabrica) {
        this.fabrica = fabrica;
    }

    /** @return true se o pagamento foi aprovado */
    public boolean pagar(Pedido pedido, BigDecimal valor) {
        ValidadorAntifraude antifraude = fabrica.criarAntifraude();
        ProcessadorPagamento processador = fabrica.criarProcessador();
        GeradorComprovante comprovante = fabrica.criarGeradorComprovante();

        System.out.println("Pagando " + pedido.getId() + " (" + Moeda.formatar(valor)
                + ") via " + fabrica.nomeProvedor());

        if (!antifraude.aprovar(pedido, valor)) {
            System.out.println("   RECUSADO pelo antifraude: " + antifraude.regra());
            return false;
        }
        String codigo = processador.processar(pedido, valor);
        System.out.println(comprovante.gerar(pedido, valor, codigo));
        return true;
    }
}
