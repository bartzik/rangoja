# Diagrama de classes geral — Entrega 1

```mermaid
classDiagram
    direction LR

    %% ---------- domínio ----------
    class Restaurante {
        -nome String
        -cidade String
        +adicionarItem(ItemCardapio)
        +possuiItem(ItemCardapio) boolean
    }
    class ItemCardapio {
        -nome String
        -descricao String
        -preco BigDecimal
        -categoria Categoria
        -tempoPreparoMin int
    }
    class Categoria {
        <<enumeration>>
        LANCHE
        PRATO
        BEBIDA
        SOBREMESA
    }
    class Cliente {
        -nome String
        -telefone String
        -distanciaKm double
    }
    class Pedido {
        <<abstract>>
        -id String
        +adicionarItem(ItemCardapio, int)
        +subtotal() BigDecimal
        +temEntrega()* boolean
        +taxaCanal()* BigDecimal
    }
    class ItemPedido {
        -quantidade int
        +subtotal() BigDecimal
    }
    class CalculadoraPedido {
        +taxaServico(Pedido) BigDecimal
        +total(Pedido) BigDecimal
    }

    Restaurante "1" *-- "*" ItemCardapio : cardápio
    ItemCardapio --> Categoria
    Pedido "1" *-- "1..*" ItemPedido
    ItemPedido --> ItemCardapio
    Pedido --> Restaurante
    Pedido --> Cliente
    CalculadoraPedido ..> Pedido

    %% ---------- Singleton ----------
    class Configuracao {
        <<interface>>
    }
    class ConfiguracaoPlataforma {
        <<Singleton>>
    }
    class GeradorIdPedido {
        <<Singleton>>
    }
    Configuracao <|.. ConfiguracaoPlataforma
    CalculadoraPedido --> Configuracao

    %% ---------- Factory Method ----------
    class CanalVenda {
        <<abstract>>
        +abrirPedido(Restaurante, Cliente) Pedido
        #criarPedido()* Pedido
    }
    CanalVenda <|-- CanalAplicativo
    CanalVenda <|-- CanalBalcao
    CanalVenda <|-- CanalTelefone
    Pedido <|-- PedidoAplicativo
    Pedido <|-- PedidoBalcao
    Pedido <|-- PedidoTelefone
    CanalVenda --> GeradorIdPedido
    CanalVenda --> Configuracao
    CanalVenda ..> Pedido : cria

    %% ---------- Abstract Factory ----------
    class ProvedorPagamentoFactory {
        <<interface>>
    }
    class ServicoPagamento {
        +pagar(Pedido, BigDecimal) boolean
    }
    ProvedorPagamentoFactory <|.. PagFacilFactory
    ProvedorPagamentoFactory <|.. BancoDoValeFactory
    ServicoPagamento --> ProvedorPagamentoFactory
    ServicoPagamento ..> Pedido
```

Os diagramas detalhados de cada padrão estão em [padroes.md](padroes.md).
