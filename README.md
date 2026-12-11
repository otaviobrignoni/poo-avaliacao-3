# Controle de Vendas de Passagens Aéreas

Protótipo de sistema de console desenvolvido em Java utilizando Programação Orientada a Objetos (POO) para o gerenciamento de voos, passageiros e emissão de passagens aéreas.

## Sobre o Projeto

A companhia aérea **Sweet Flight** enfrentava problemas de inconsistência de dados devido ao registro manual de vendas em planilhas durante horários de pico. Este sistema substitui o processo manual por uma aplicação em memória, garantindo controle completo da disponibilidade de assentos.

## Funcionalidades

O sistema opera através de um menu interativo no console com as seguintes operações:

* *Cadastrar Voos:* Registro de código único, origem, destino, data/hora de partida, capacidade total de assentos e valor da tarifa.
* *Cadastrar Passageiros:* Registro de código único e nome completo.
* *Registrar Vendas:* Vinculação de um passageiro a um voo com simulação de pagamento, geração de código único de venda e registro histórico do valor pago no momento da compra.
* *Consultar Vendas:* Busca filtrada por código do voo ou código do passageiro, exibindo detalhes completos da operação e seu status (Confirmada ou Cancelada).
* *Cancelar Vendas:* Alteração do status de uma venda confirmada para cancelada, mantendo o registro no histórico e liberando imediatamente o assento no voo correspondente.
* *Exibir Resumo por Voo:* Relatório contendo total de assentos ocupados, assentos disponíveis e a soma total das vendas confirmadas.

## Regras de Negócio e Validações

* *Controle de Vagas:* Uma venda só é confirmada se o voo e o passageiro existirem, houver assentos disponíveis e o passageiro ainda não possuir passagem confirmada para aquele mesmo voo.
* *Política de Cancelamento:* Apenas vendas com status 'Confirmada' podem ser canceladas. Vendas canceladas permanecem no histórico, mas têm seus valores retirados do faturamento total do voo.
* *Integridade de Dados:* O sistema bloqueia cadastros com códigos duplicados, nomes em branco, capacidades não inteiras ou menores/iguais a zero e tarifas negativas ou nulas.
* *Tratamento de Erros:* Em caso de operação recusada, o sistema informa o motivo exato, preserva os dados já inseridos em memória e retorna ao menu correspondente à operação ou permite corrigir a entrada inválida sem interromper a execução.

## Integrantes

* Felipe de Liz Moraes
* Giovana Silva de Souza
* João Pedro Santolin Salomon
* Michel Augusto Gabiatti
* Otavio Rodrigo Pereira Brignoni

## Requisitos e Execução

* **JDK:** Java 25 (LTS).
* **Classe de entrada:** `poo.avaliacao.Main`.
* **Ferramenta de compilação:** Maven.

Na raiz do projeto, execute:

```shell
mvn compile
java -cp target/classes poo.avaliacao.Main
```

Também é possível executar diretamente pela IDE, abrindo a classe `Main.java`.

## Demonstração

### Dados do Voo

| Campo | Valor |
| --- | --- |
| Código | SF101 |
| Origem | Lages |
| Destino | Florianópolis |
| Partida | 12/12/2026 08:00 |
| Capacidade | 1 |
| Tarifa | R$ 250,00 |

### Passageiros

* Ana
* Bruno

### Roteiro

| Operação | Resultado esperado |
| --- | --- |
| Registrar venda para Ana | 0 vagas e R$ 250,00 em vendas confirmadas |
| Tentar registrar venda para Bruno | Venda recusada por lotação |
| Consultar vendas por voo e passageiro | Somente venda de Ana confirmada |
| Cancelar venda de Ana | 1 vaga disponível e R$ 0,00 em vendas confirmadas |
| Consultar vendas novamente | Venda de Ana cancelada no histórico |
| Repetir o cancelamento | Operação recusada, mantendo 1 vaga disponível |
