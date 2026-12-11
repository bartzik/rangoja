package br.udesc.ceavi.ppr.rangoja.pagamento;

/**
 * ABSTRACT FACTORY (RF05) — fábrica abstrata.
 *
 * Cada provedor de pagamento é uma FAMÍLIA de três objetos que precisam
 * combinar entre si: processador, gerador de comprovante e validador antifraude.
 * Quem escolhe a fábrica escolhe a família inteira; não há como misturar peças.
 */
public interface ProvedorPagamentoFactory {
    String nomeProvedor();
    ProcessadorPagamento criarProcessador();
    GeradorComprovante criarGeradorComprovante();
    ValidadorAntifraude criarAntifraude();
}
