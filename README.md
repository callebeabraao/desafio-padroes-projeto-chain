# Chain of Responsibility em Java Puro

Projeto do desafio final de **Padrões de Projeto** (DIO), focado em um único padrão.

## O padrão

**Chain of Responsibility** permite que uma requisição passe por uma cadeia de
objetos até que um deles a trate. Quem envia não precisa saber quem vai processar,
e cada handler tem uma única responsabilidade.

## Cenário: aprovação de reembolsos por alçada

| Aprovador   | Limite (R$) |
|-------------|-------------|
| Atendente   | 100         |
| Supervisor  | 1.000       |
| Gerente     | 10.000      |
| Diretor     | 50.000      |

Acima de R$ 50.000 a solicitação é rejeitada.

## Estrutura

```
src/br/com/dio/chain/
├── Solicitacao.java   # record com os dados do pedido
├── Aprovador.java     # handler abstrato (guarda o próximo da cadeia)
├── Atendente.java     # handlers concretos
├── Supervisor.java
├── Gerente.java
├── Diretor.java
└── Main.java          # monta a cadeia e executa os cenários
```

## Como executar (Java 17+)

```bash
javac -d out src/br/com/dio/chain/*.java
java -cp out br.com.dio.chain.Main
```

## Ideias para evoluir

- Adicionar um novo nível sem alterar os existentes (princípio Aberto/Fechado)
- Registrar histórico de aprovações em uma lista
- Trocar o limite fixo por regras por categoria de despesa
- Escrever testes com JUnit 5
