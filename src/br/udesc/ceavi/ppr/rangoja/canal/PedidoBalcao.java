package br.udesc.ceavi.ppr.rangoja.canal;

import br.udesc.ceavi.ppr.rangoja.dominio.Cliente;
import br.udesc.ceavi.ppr.rangoja.dominio.Pedido;
import br.udesc.ceavi.ppr.rangoja.dominio.Restaurante;

import java.math.BigDecimal;

/** FACTORY METHOD — produto concreto. Balcão: o cliente retira, então não há entrega nem taxa de canal. */
public class PedidoBalcao extends Pedido {

    public PedidoBalcao(String id, Restaurante restaurante, Cliente cliente) {
        super(id, restaurante, cliente);
    }

    @Override
    public boolean temEntrega() { return false; }

    @Override
    public BigDecimal taxaCanal() { return BigDecimal.ZERO; }

    @Override
    public String nomeCanal() { return "balcão"; }
}
