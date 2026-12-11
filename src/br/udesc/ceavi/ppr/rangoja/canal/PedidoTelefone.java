package br.udesc.ceavi.ppr.rangoja.canal;

import br.udesc.ceavi.ppr.rangoja.dominio.Cliente;
import br.udesc.ceavi.ppr.rangoja.dominio.Moeda;
import br.udesc.ceavi.ppr.rangoja.dominio.Pedido;
import br.udesc.ceavi.ppr.rangoja.dominio.Restaurante;

import java.math.BigDecimal;

/** FACTORY METHOD — produto concreto. Telefone: tem entrega e cobra taxa de atendimento. */
public class PedidoTelefone extends Pedido {

    private static final BigDecimal TAXA_ATENDIMENTO = Moeda.de("3.00");

    public PedidoTelefone(String id, Restaurante restaurante, Cliente cliente) {
        super(id, restaurante, cliente);
    }

    @Override
    public boolean temEntrega() { return true; }

    @Override
    public BigDecimal taxaCanal() { return TAXA_ATENDIMENTO; }

    @Override
    public String nomeCanal() { return "telefone"; }
}
