package br.udesc.ceavi.ppr.rangoja.pagamento.bancodovale;

import br.udesc.ceavi.ppr.rangoja.pagamento.GeradorComprovante;
import br.udesc.ceavi.ppr.rangoja.pagamento.ProcessadorPagamento;
import br.udesc.ceavi.ppr.rangoja.pagamento.ProvedorPagamentoFactory;
import br.udesc.ceavi.ppr.rangoja.pagamento.ValidadorAntifraude;

/** ABSTRACT FACTORY — fábrica concreta da família Banco do Vale. */
public class BancoDoValeFactory implements ProvedorPagamentoFactory {

    @Override
    public String nomeProvedor() { return "Banco do Vale"; }

    @Override
    public ProcessadorPagamento criarProcessador() { return new BancoDoValeProcessador(); }

    @Override
    public GeradorComprovante criarGeradorComprovante() { return new BancoDoValeComprovante(); }

    @Override
    public ValidadorAntifraude criarAntifraude() { return new BancoDoValeAntifraude(); }
}
