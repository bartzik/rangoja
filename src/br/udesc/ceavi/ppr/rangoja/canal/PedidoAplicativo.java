package br.udesc.ceavi.ppr.rangoja.canal;

import br.udesc.ceavi.ppr.rangoja.dominio.Cliente;
import br.udesc.ceavi.ppr.rangoja.dominio.Pedido;
import br.udesc.ceavi.ppr.rangoja.dominio.Restaurante;

import java.math.BigDecimal;

/** FACTORY METHOD — produto concreto. Aplicativo: tem entrega e não cobra taxa de canal. */
public class PedidoAplicativo extends Pedido {

    public PedidoAplicativo(String id, Restaurante restaurante, Cliente cliente) {
        super(id, restaurante, cliente);
    }

    @Override
    public boolean temEntrega() { return true; }

    @Override
    public BigDecimal taxaCanal() { return BigDecimal.ZERO; }

    @Override
    public String nomeCanal() { return "aplicativo"; }
}
