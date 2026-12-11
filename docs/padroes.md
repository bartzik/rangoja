# Padrões de Projeto aplicados — RangoJá

Caminho base do código: `src/br/udesc/ceavi/ppr/rangoja/`

---

## 1. Singleton — configuração e gerador de ids (RF03)

### Problema

A taxa de serviço e o raio máximo de entrega precisam ser **os mesmos em todo o sistema**.
Se cada parte criasse a sua própria configuração, uma alteração feita pelo administrador
valeria só para uma cópia, e o sistema teria duas "verdades".

O mesmo vale para os ids de pedido: dois geradores começariam ambos em 1 e produziriam
ids repetidos (`PED-000001` duas vezes).

### Participantes

| Papel | Classe |
|-------|--------|
| Singleton | `config/ConfiguracaoPlataforma.java` |
| Singleton | `config/GeradorIdPedido.java` |
| Contrato usado pelos clientes | `config/Configuracao.java` |
| Ponto de montagem (único que chama `getInstance()`) | `Main.java` |

Implementação **clássica e segura para threads**:

1. construtor `private`: ninguém de fora faz `new`;
2. campo `private static final` com **inicialização ansiosa**: a JVM cria a instância
   uma única vez, ao carregar a classe, o que já é seguro com várias threads;
3. `public static getInstance()` devolve sempre a mesma instância.

No `GeradorIdPedido`, o contador é um `AtomicLong`: o Singleton garante **um objeto**,
mas não garante que o incremento seja seguro. Com `proximo++` em um `long` comum,
duas threads poderiam ler o mesmo valor e gerar o mesmo id.

Na `ConfiguracaoPlataforma`, os campos são `volatile` para que uma alteração
feita por uma thread seja vista imediatamente pelas outras.

### Diagrama

```mermaid
classDiagram
    class Configuracao {
        <<interface>>
        +taxaServicoPercentual() BigDecimal
        +raioMaximoKm() double
    }
    class ConfiguracaoPlataforma {
        -INSTANCIA$ ConfiguracaoPlataforma
        -taxaServicoPercentual BigDecimal
        -raioMaximoKm double
        -ConfiguracaoPlataforma()
        +getInstance()$ ConfiguracaoPlataforma
        +setTaxaServicoPercentual(BigDecimal)
    }
    class GeradorIdPedido {
        -INSTANCIA$ GeradorIdPedido
        -proximo AtomicLong
        -GeradorIdPedido()
        +getInstance()$ GeradorIdPedido
        +proximoId() String
    }
    class CalculadoraPedido {
        -config Configuracao
        +CalculadoraPedido(Configuracao)
        +total(Pedido) BigDecimal
    }
    Configuracao <|.. ConfiguracaoPlataforma
    CalculadoraPedido --> Configuracao : recebe no construtor
    CanalVenda --> GeradorIdPedido : recebe no construtor
    CanalVenda --> Configuracao : recebe no construtor
```

### Riscos do Singleton e como o grupo os evitou

O Singleton é considerado por muitos autores um **antipadrão** quando usado sem cuidado:

| Risco | O que significa | Como evitamos |
|-------|-----------------|---------------|
| **Dependência escondida** | Uma classe que chama `getInstance()` lá dentro não mostra, na assinatura, que depende de estado global | Nenhuma classe de negócio chama `getInstance()`. `CalculadoraPedido` e `CanalVenda` recebem `Configuracao` e `GeradorIdPedido` **pelo construtor**. Só o `Main` chama `getInstance()` |
| **Estado global** | Qualquer classe pode alterar a configuração de qualquer lugar, gerando efeitos à distância | As classes de negócio dependem da interface `Configuracao`, que **só tem leitura**; os setters existem apenas na classe concreta, usada no `Main` |
| **Dificuldade de testar** | Para testar com outra taxa seria preciso alterar o global, afetando todo o resto | Como a dependência é injetada, basta passar outra implementação de `Configuracao`. O `Main` demonstra isso com uma configuração de teste (taxa 0%), sem tocar no Singleton |
| **Mistura de responsabilidades** | A classe cuida da regra **e** de controlar a própria instância | Aceitamos esse custo nas duas classes porque elas são pequenas e só guardam dados/contador; nenhuma regra de negócio fica dentro delas |
| **Concorrência** | A versão ingênua (`if (instancia == null)`) pode criar duas instâncias com várias threads | Inicialização ansiosa + `AtomicLong` + `volatile` |

Trecho que mostra a dependência explícita (`dominio/CalculadoraPedido.java`):

```java
public class CalculadoraPedido {
    private final Configuracao config;

    public CalculadoraPedido(Configuracao config) {   // dependência visível
        this.config = config;
    }
    ...
}
```

### Alternativa descartada

- **Singleton com `enum` ou com classe *holder*:** também seguros para threads e
  recomendados por Joshua Bloch, mas o enunciado da E1 pede a forma clássica
  (construtor privado, campo `static` e `getInstance()`).
- **Versão preguiçosa com `getInstance()` `synchronized`:** descartada porque paga um
  bloqueio em toda chamada; a criação da configuração é barata, então a inicialização
  ansiosa é mais simples e não tem esse custo.
- **Não usar Singleton (só injeção, criando um objeto no `Main`):** funcionaria, mas
  nada impediria outra parte do código de criar uma segunda configuração ou um segundo
  gerador com ids repetidos. O construtor privado garante a unicidade.

---

## 2. Factory Method — pedido conforme o canal de venda (RF04)

### Problema

Cada canal de venda cria um pedido com regras diferentes:

| Canal | Entrega | Taxa do canal |
|-------|---------|---------------|
| Aplicativo | sim | R$ 0,00 |
| Balcão | não (cliente retira) | R$ 0,00 |
| Telefone | sim | R$ 3,00 (atendimento) |

Sem o padrão, o sistema teria `if (canal == BALCAO) ... else if (canal == TELEFONE) ...`
repetido em todo lugar que cria pedidos, e um canal novo (por exemplo, WhatsApp)
obrigaria a editar todos esses `if`.

O fluxo de abertura, por outro lado, é **igual** para todos: gerar o id, criar o pedido,
validar o raio de entrega e registrar. Só muda **qual** pedido é criado.

### Participantes

| Papel | Classe |
|-------|--------|
| Produto | `dominio/Pedido.java` (abstrata) |
| Produtos concretos | `canal/PedidoAplicativo.java`, `canal/PedidoBalcao.java`, `canal/PedidoTelefone.java` |
| Criador | `canal/CanalVenda.java` (abstrata) — `criarPedido(...)` é o método fábrica; `abrirPedido(...)` é o fluxo fixo (`final`) |
| Criadores concretos | `canal/CanalAplicativo.java`, `canal/CanalBalcao.java`, `canal/CanalTelefone.java` |

### Diagrama

```mermaid
classDiagram
    class CanalVenda {
        <<abstract>>
        -gerador GeradorIdPedido
        -config Configuracao
        +abrirPedido(Restaurante, Cliente) Pedido
        #criarPedido(String, Restaurante, Cliente)* Pedido
    }
    class Pedido {
        <<abstract>>
        +temEntrega()* boolean
        +taxaCanal()* BigDecimal
        +nomeCanal()* String
        +adicionarItem(ItemCardapio, int)
        +subtotal() BigDecimal
    }
    CanalVenda <|-- CanalAplicativo
    CanalVenda <|-- CanalBalcao
    CanalVenda <|-- CanalTelefone
    Pedido <|-- PedidoAplicativo
    Pedido <|-- PedidoBalcao
    Pedido <|-- PedidoTelefone
    CanalVenda ..> Pedido : usa
    CanalAplicativo ..> PedidoAplicativo : cria
    CanalBalcao ..> PedidoBalcao : cria
    CanalTelefone ..> PedidoTelefone : cria
```

### Consequências

- O cliente (`Main`) só conhece `CanalVenda` e `Pedido`; não faz `new` de pedido concreto.
- Canal novo = **duas classes novas** (criador e pedido); `CanalVenda` e o resto do sistema não mudam.
- Custo: uma subclasse de criador para cada tipo de pedido.

### Alternativa descartada

**Simple Factory** (`FabricaPedido.criar(TipoCanal)` com um `switch`): centralizaria o `new`,
mas cada canal novo obrigaria a **editar** o `switch`. Com o Factory Method, o canal novo
entra como subclasse, sem alterar código existente. Além disso, o Factory Method permite
que o criador defina um fluxo fixo (`abrirPedido`) que todos os canais seguem.

---

## 3. Abstract Factory — provedores de pagamento (RF05)

### Problema

Cada provedor de pagamento fornece um **kit** de três objetos que precisam combinar:
processador de pagamento, gerador de comprovante e validador antifraude.
Usar o processador do PagFácil com o antifraude do Banco do Vale geraria um pagamento
inconsistente.

Sem o padrão, haveria um `if (provedor == ...)` para cada uma das três peças, e trocar
só um deles por engano misturaria as famílias sem nenhum aviso.

### Participantes

| Papel | Classe |
|-------|--------|
| Fábrica abstrata | `pagamento/ProvedorPagamentoFactory.java` |
| Fábricas concretas | `pagamento/pagfacil/PagFacilFactory.java`, `pagamento/bancodovale/BancoDoValeFactory.java` |
| Produtos abstratos | `pagamento/ProcessadorPagamento.java`, `pagamento/GeradorComprovante.java`, `pagamento/ValidadorAntifraude.java` |
| Produtos concretos | `PagFacilProcessador`, `PagFacilComprovante`, `PagFacilAntifraude`; `BancoDoValeProcessador`, `BancoDoValeComprovante`, `BancoDoValeAntifraude` |
| Cliente | `pagamento/ServicoPagamento.java` (recebe a fábrica no construtor) |

Diferenças entre as famílias:

| | PagFácil | Banco do Vale |
|-|----------|---------------|
| Antifraude | até R$ 150,00 | até R$ 500,00 |
| Código da transação | `PF-000001` | `BV/PED-000001` |
| Comprovante | uma linha | recibo em caixa |

### Diagrama

```mermaid
classDiagram
    class ProvedorPagamentoFactory {
        <<interface>>
        +nomeProvedor() String
        +criarProcessador() ProcessadorPagamento
        +criarGeradorComprovante() GeradorComprovante
        +criarAntifraude() ValidadorAntifraude
    }
    class ProcessadorPagamento {
        <<interface>>
        +processar(Pedido, BigDecimal) String
    }
    class GeradorComprovante {
        <<interface>>
        +gerar(Pedido, BigDecimal, String) String
    }
    class ValidadorAntifraude {
        <<interface>>
        +aprovar(Pedido, BigDecimal) boolean
        +regra() String
    }
    class ServicoPagamento {
        -fabrica ProvedorPagamentoFactory
        +pagar(Pedido, BigDecimal) boolean
    }
    ProvedorPagamentoFactory <|.. PagFacilFactory
    ProvedorPagamentoFactory <|.. BancoDoValeFactory
    ProcessadorPagamento <|.. PagFacilProcessador
    ProcessadorPagamento <|.. BancoDoValeProcessador
    GeradorComprovante <|.. PagFacilComprovante
    GeradorComprovante <|.. BancoDoValeComprovante
    ValidadorAntifraude <|.. PagFacilAntifraude
    ValidadorAntifraude <|.. BancoDoValeAntifraude
    PagFacilFactory ..> PagFacilProcessador : cria
    PagFacilFactory ..> PagFacilComprovante : cria
    PagFacilFactory ..> PagFacilAntifraude : cria
    BancoDoValeFactory ..> BancoDoValeProcessador : cria
    BancoDoValeFactory ..> BancoDoValeComprovante : cria
    BancoDoValeFactory ..> BancoDoValeAntifraude : cria
    ServicoPagamento --> ProvedorPagamentoFactory : recebe no construtor
```

### Consequências

- **Famílias sempre consistentes:** escolhida a fábrica, as três peças são do mesmo provedor.
- **Troca de provedor em um único ponto:** o método `escolherProvedor(...)` do `Main`
  (uma Simple Factory no ponto de montagem, combinada com o Abstract Factory).
- **Provedor novo é barato:** uma fábrica e três produtos novos; `ServicoPagamento` não muda.
- **Produto novo é caro:** acrescentar, por exemplo, um `criarEstorno()` obriga a mudar a
  interface e **todas** as fábricas.

### Alternativa descartada

**Um `if` por provedor em cada peça** (ou três Simple Factories independentes, uma por produto):
nada garantiria que processador, comprovante e antifraude viessem do mesmo provedor.
Também consideramos o **Factory Method**, mas ele resolve a criação de **um** produto por
herança; aqui são **três produtos relacionados**, por isso o Abstract Factory, que agrupa a
criação da família inteira em um objeto fábrica.
