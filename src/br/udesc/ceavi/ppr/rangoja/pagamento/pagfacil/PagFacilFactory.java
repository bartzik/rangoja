package br.udesc.ceavi.ppr.rangoja.pagamento.pagfacil;

import br.udesc.ceavi.ppr.rangoja.pagamento.GeradorComprovante;
import br.udesc.ceavi.ppr.rangoja.pagamento.ProcessadorPagamento;
import br.udesc.ceavi.ppr.rangoja.pagamento.ProvedorPagamentoFactory;
import br.udesc.ceavi.ppr.rangoja.pagamento.ValidadorAntifraude;

/** ABSTRACT FACTORY — fábrica concreta da família PagFácil. */
public class PagFacilFactory implements ProvedorPagamentoFactory {

    @Override
    public String nomeProvedor() { return "PagFácil"; }

    @Override
    public ProcessadorPagamento criarProcessador() { return new PagFacilProcessador(); }

    @Override
    public GeradorComprovante criarGeradorComprovante() { return new PagFacilComprovante(); }

    @Override
    public ValidadorAntifraude criarAntifraude() { return new PagFacilAntifraude(); }
}
