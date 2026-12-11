# RangoJá — Plataforma de Pedidos e Delivery

Projeto da disciplina **55PPR — Padrões de Projeto** (Engenharia de Software — UDESC CEAVI), Prof. Ivens Diego Müller.

## Integrantes

- DÉBORA BARTZIK
- DIEGO SOARES

## Como compilar e executar

Java 17 puro, sem bibliotecas externas.

**IntelliJ IDEA:** `File > Open` na pasta do projeto, depois clique com o botão direito em
`src/br/udesc/ceavi/ppr/rangoja/Main.java` e escolha **Run 'Main.main()'**.

**Terminal:**

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out br.udesc.ceavi.ppr.rangoja.Main
```

## Funcionalidades — Entrega 1 (v1.0)

| RF | Funcionalidade | Padrão |
|----|----------------|--------|
| RF01 | Cadastro de restaurante e itens de cardápio (nome, descrição, preço, categoria, tempo de preparo) | — |
| RF02 | Pedido com um ou mais itens e cálculo do subtotal | — |
| RF03 | Configuração global (taxa de serviço, raio máximo de entrega) e ids únicos `PED-000001` | Singleton |
| RF04 | Pedido conforme o canal: aplicativo, balcão (sem entrega) e telefone (taxa de atendimento de R$ 3,00) | Factory Method |
| RF05 | Pagamento por provedor (PagFácil, Banco do Vale), cada um com processador, comprovante e antifraude compatíveis | Abstract Factory |

A classe `Main` executa um roteiro que demonstra todos os requisitos e padrões, com um título por seção.

Regras implementadas:

- Taxa de serviço de 10% sobre o subtotal (configurável no Singleton).
- Pedidos com entrega são bloqueados se o cliente estiver além do raio máximo (8 km).
- Itens só podem ser adicionados ao pedido se pertencerem ao cardápio do restaurante.
- Antifraude PagFácil: até R$ 150,00 por pedido. Antifraude Banco do Vale: até R$ 500,00.

## Estrutura

```
src/br/udesc/ceavi/ppr/rangoja/
├── Main.java          ponto de montagem e roteiro de demonstração
├── dominio/           Restaurante, ItemCardapio, Pedido, ItemPedido, Cliente, CalculadoraPedido
├── config/            Singleton: ConfiguracaoPlataforma, GeradorIdPedido
├── canal/             Factory Method: CanalVenda e canais/pedidos concretos
└── pagamento/         Abstract Factory: interfaces, ServicoPagamento, pagfacil/, bancodovale/
docs/
├── padroes.md         descrição de cada padrão
└── diagrama-geral.md  diagrama de classes geral (Mermaid)
```

## Valores monetários

Usamos `BigDecimal` em todos os valores monetários, criados a partir de texto (`Moeda.de("24.90")`),
para evitar os erros de arredondamento do `double` (ex.: `0.1 + 0.2 = 0.30000000000000004`).

## Declaração de uso de IA

Usamos o Claude (Anthropic) para auxiliar na primeira versão do código e da documentação,
que o grupo revisou, testou e ajustou.
