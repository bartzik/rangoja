package br.udesc.ceavi.ppr.rangoja;

import br.udesc.ceavi.ppr.rangoja.canal.CanalAplicativo;
import br.udesc.ceavi.ppr.rangoja.canal.CanalBalcao;
import br.udesc.ceavi.ppr.rangoja.canal.CanalTelefone;
import br.udesc.ceavi.ppr.rangoja.canal.CanalVenda;
import br.udesc.ceavi.ppr.rangoja.config.Configuracao;
import br.udesc.ceavi.ppr.rangoja.config.ConfiguracaoPlataforma;
import br.udesc.ceavi.ppr.rangoja.config.GeradorIdPedido;
import br.udesc.ceavi.ppr.rangoja.dominio.CalculadoraPedido;
import br.udesc.ceavi.ppr.rangoja.dominio.Categoria;
import br.udesc.ceavi.ppr.rangoja.dominio.Cliente;
import br.udesc.ceavi.ppr.rangoja.dominio.ItemCardapio;
import br.udesc.ceavi.ppr.rangoja.dominio.Moeda;
import br.udesc.ceavi.ppr.rangoja.dominio.Pedido;
import br.udesc.ceavi.ppr.rangoja.dominio.Restaurante;
import br.udesc.ceavi.ppr.rangoja.pagamento.ProvedorPagamentoFactory;
import br.udesc.ceavi.ppr.rangoja.pagamento.ServicoPagamento;
import br.udesc.ceavi.ppr.rangoja.pagamento.bancodovale.BancoDoValeFactory;
import br.udesc.ceavi.ppr.rangoja.pagamento.pagfacil.PagFacilFactory;

import java.math.BigDecimal;
import java.util.List;

/**
 * Roteiro de demonstração da Entrega 1 (RF01 a RF05).
 *
 * Esta classe é o PONTO DE MONTAGEM: é o único lugar que chama getInstance()
 * dos Singletons e que conhece as classes concretas de canal e de provedor.
 * Todas as outras classes recebem as dependências pelo construtor.
 */
public class Main {

    public static void main(String[] args) {
        // ---------- montagem das dependências ----------
        ConfiguracaoPlataforma config = ConfiguracaoPlataforma.getInstance();
        GeradorIdPedido gerador = GeradorIdPedido.getInstance();
        CalculadoraPedido calculadora = new CalculadoraPedido(config);

        CanalVenda aplicativo = new CanalAplicativo(gerador, config);
        CanalVenda balcao = new CanalBalcao(gerador, config);
        CanalVenda telefone = new CanalTelefone(gerador, config);

        // ---------- RF01 ----------
        titulo("RF01: restaurante e cardápio");
        Restaurante restaurante = new Restaurante("Sabor do Vale", "Ibirama");
        ItemCardapio xSalada = new ItemCardapio("X-Salada", "pão, hambúrguer, queijo e salada",
                Moeda.de("24.90"), Categoria.LANCHE, 15);
        ItemCardapio marmita = new ItemCardapio("Marmita da casa", "arroz, feijão, bife e salada",
                Moeda.de("22.00"), Categoria.PRATO, 20);
        ItemCardapio pizza = new ItemCardapio("Pizza grande", "8 fatias, 2 sabores",
                Moeda.de("69.90"), Categoria.PRATO, 35);
        ItemCardapio refri = new ItemCardapio("Refrigerante lata", "350 ml",
                Moeda.de("6.50"), Categoria.BEBIDA, 0);
        ItemCardapio cuca = new ItemCardapio("Cuca de banana", "fatia",
                Moeda.de("9.00"), Categoria.SOBREMESA, 0);
        restaurante.adicionarItem(xSalada);
        restaurante.adicionarItem(marmita);
        restaurante.adicionarItem(pizza);
        restaurante.adicionarItem(refri);
        restaurante.adicionarItem(cuca);

        Restaurante confeitaria = new Restaurante("Confeitaria Doce Alto Vale", "Timbó");
        ItemCardapio tortaAlema = new ItemCardapio("Torta alemã", "fatia",
                Moeda.de("14.00"), Categoria.SOBREMESA, 0);
        ItemCardapio cafe = new ItemCardapio("Café passado", "xícara 200 ml",
                Moeda.de("5.00"), Categoria.BEBIDA, 3);
        confeitaria.adicionarItem(tortaAlema);
        confeitaria.adicionarItem(cafe);

        for (Restaurante r : List.of(restaurante, confeitaria)) {
            System.out.println(r.getNome() + " (" + r.getCidade() + ")");
            r.getCardapio().forEach(item -> System.out.println("   " + item));
        }

        // ---------- RF03: Singleton ----------
        titulo("RF03: Singleton (configuração e gerador de ids)");
        ConfiguracaoPlataforma a = ConfiguracaoPlataforma.getInstance();
        ConfiguracaoPlataforma b = ConfiguracaoPlataforma.getInstance();
        System.out.println("a == b ? " + (a == b));
        a.setTaxaServicoPercentual(new BigDecimal("12"));
        System.out.println("Taxa alterada por a; vista por b: " + b.taxaServicoPercentual() + "%");
        a.setTaxaServicoPercentual(new BigDecimal("10")); // volta ao padrão
        System.out.println("Taxa restaurada: " + b.taxaServicoPercentual() + "% | raio máximo: "
                + b.raioMaximoKm() + " km");
        System.out.println("Gerador é único? " + (gerador == GeradorIdPedido.getInstance()));

        // ---------- RF04 + RF02: Factory Method ----------
        titulo("RF04 + RF02: pedidos por canal de venda (Factory Method)");
        Cliente ana = new Cliente("Ana", "(47) 99999-0001", 2.5);
        Cliente bruno = new Cliente("Bruno", "(47) 99999-0002", 0.0);
        Cliente carla = new Cliente("Carla", "(47) 99999-0003", 6.0);
        Cliente davi = new Cliente("Davi", "(47) 99999-0004", 15.0);

        Pedido pedidoApp = aplicativo.abrirPedido(restaurante, ana);
        pedidoApp.adicionarItem(xSalada, 2);
        pedidoApp.adicionarItem(refri, 2);

        Pedido pedidoBalcao = balcao.abrirPedido(restaurante, bruno);
        pedidoBalcao.adicionarItem(marmita, 1);
        pedidoBalcao.adicionarItem(cuca, 1);

        Pedido pedidoTelefone = telefone.abrirPedido(restaurante, carla);
        pedidoTelefone.adicionarItem(pizza, 4);
        pedidoTelefone.adicionarItem(refri, 4);

        System.out.println();
        System.out.println(calculadora.resumo(pedidoApp));
        System.out.println(calculadora.resumo(pedidoBalcao));
        System.out.println(calculadora.resumo(pedidoTelefone));

        System.out.println();
        System.out.println("Tentando adicionar item de outro restaurante ao " + pedidoApp.getId() + ":");
        try {
            pedidoApp.adicionarItem(tortaAlema, 1);
        } catch (IllegalArgumentException e) {
            System.out.println("   Bloqueado: " + e.getMessage());
        }

        System.out.println("Tentando abrir pedido pelo aplicativo para cliente a 15 km:");
        try {
            aplicativo.abrirPedido(restaurante, davi);
        } catch (IllegalStateException e) {
            System.out.println("   Bloqueado: " + e.getMessage());
        }

        // Injeção de dependência: a MESMA calculadora funciona com outra configuração,
        // sem tocar no estado global do Singleton (útil para testes).
        System.out.println();
        System.out.println("Calculadora com configuração de teste (taxa 0%), sem mexer no Singleton:");
        CalculadoraPedido calculadoraTeste = new CalculadoraPedido(configuracaoDeTeste());
        System.out.println("   Total de " + pedidoApp.getId() + " com taxa 0%: "
                + Moeda.formatar(calculadoraTeste.total(pedidoApp))
                + " | Singleton continua com " + config.taxaServicoPercentual() + "%");

        // ---------- RF05: Abstract Factory ----------
        titulo("RF05: pagamento por provedor (Abstract Factory)");
        new ServicoPagamento(escolherProvedor("PAGFACIL"))
                .pagar(pedidoApp, calculadora.total(pedidoApp));
        System.out.println();
        new ServicoPagamento(escolherProvedor("BANCODOVALE"))
                .pagar(pedidoBalcao, calculadora.total(pedidoBalcao));
        System.out.println();

        // Pedido alto: o antifraude do PagFácil recusa; o do Banco do Vale aprova.
        BigDecimal totalTelefone = calculadora.total(pedidoTelefone);
        boolean aprovado = new ServicoPagamento(escolherProvedor("PAGFACIL"))
                .pagar(pedidoTelefone, totalTelefone);
        if (!aprovado) {
            System.out.println("   Tentando outro provedor...");
            new ServicoPagamento(escolherProvedor("BANCODOVALE"))
                    .pagar(pedidoTelefone, totalTelefone);
        }

        titulo("Fim da demonstração da Entrega 1");
    }

    /**
     * Escolhe a fábrica a partir de um texto (como viria de um menu ou arquivo de configuração).
     * Este switch é o ÚNICO lugar que conhece as fábricas concretas: uma Simple Factory
     * no ponto de montagem, combinada com o Abstract Factory.
     */
    private static ProvedorPagamentoFactory escolherProvedor(String codigo) {
        return switch (codigo) {
            case "PAGFACIL" -> new PagFacilFactory();
            case "BANCODOVALE" -> new BancoDoValeFactory();
            default -> throw new IllegalArgumentException("Provedor desconhecido: " + codigo);
        };
    }

    /** Configuração alternativa, só para mostrar que a dependência pode ser trocada. */
    private static Configuracao configuracaoDeTeste() {
        return new Configuracao() {
            @Override
            public BigDecimal taxaServicoPercentual() { return BigDecimal.ZERO; }

            @Override
            public double raioMaximoKm() { return 100.0; }
        };
    }

    private static void titulo(String texto) {
        System.out.println();
        System.out.println("=== " + texto + " ===");
    }
}
