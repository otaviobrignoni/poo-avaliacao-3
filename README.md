#  Controle de Vendas de Passagens Aéreas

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
* *Tratamento de Erros:* Em caso de operação recusada, o sistema informa o motivo exato, preserva os dados já inseridos em memória e retorna ao menu principal sem interromper a execução.

