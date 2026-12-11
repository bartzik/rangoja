package br.udesc.ceavi.ppr.rangoja.canal;

import br.udesc.ceavi.ppr.rangoja.config.Configuracao;
import br.udesc.ceavi.ppr.rangoja.config.GeradorIdPedido;
import br.udesc.ceavi.ppr.rangoja.dominio.Cliente;
import br.udesc.ceavi.ppr.rangoja.dominio.Pedido;
import br.udesc.ceavi.ppr.rangoja.dominio.Restaurante;

/** FACTORY METHOD — criador concreto: pedidos feitos pelo aplicativo. */
public class CanalAplicativo extends CanalVenda {

    public CanalAplicativo(GeradorIdPedido gerador, Configuracao config) {
        super(gerador, config);
    }

    @Override
    protected Pedido criarPedido(String id, Restaurante restaurante, Cliente cliente) {
        return new PedidoAplicativo(id, restaurante, cliente);
    }
}
