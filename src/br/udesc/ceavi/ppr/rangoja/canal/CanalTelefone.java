package br.udesc.ceavi.ppr.rangoja.canal;

import br.udesc.ceavi.ppr.rangoja.config.Configuracao;
import br.udesc.ceavi.ppr.rangoja.config.GeradorIdPedido;
import br.udesc.ceavi.ppr.rangoja.dominio.Cliente;
import br.udesc.ceavi.ppr.rangoja.dominio.Pedido;
import br.udesc.ceavi.ppr.rangoja.dominio.Restaurante;

/** FACTORY METHOD — criador concreto: pedidos feitos por telefone. */
public class CanalTelefone extends CanalVenda {

    public CanalTelefone(GeradorIdPedido gerador, Configuracao config) {
        super(gerador, config);
    }

    @Override
    protected Pedido criarPedido(String id, Restaurante restaurante, Cliente cliente) {
        return new PedidoTelefone(id, restaurante, cliente);
    }
}
