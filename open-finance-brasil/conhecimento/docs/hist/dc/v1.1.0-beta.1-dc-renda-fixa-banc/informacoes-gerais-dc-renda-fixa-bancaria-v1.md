---
id: "1115619346"
titulo: "Informações Gerais - [DC] Renda Fixa Bancária - v1.1.0-beta.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1115619346/Informa+es+Gerais+-+DC+Renda+Fixa+Banc+ria+-+v1.1.0-beta.1"
atualizado: "2025-09-08"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs - Investimentos > [DC] API - Investimentos - Renda Fixa Bancária > Histórico de Especificações - [DC] Renda Fixa Bancária > v1.1.0-beta.1 - [DC] Renda Fixa Bancária"
historico: true
---

# Informações Gerais - [DC] Renda Fixa Bancária - v1.1.0-beta.1

**Visão Geral**

A API bank-fixed-incomes viabiliza o compartilhamento dos dados dos produtos de investimentos de renda fixa bancária como; listagem dos produtos, detalhe do produto, posição do produto e movimentações históricas e recentes do produto do cliente.

## **Product List:** (GET /bank-fixed-incomes/v1/investments)

**Visão Geral**

Obtém a lista de operações de Renda Fixa Bancária mantidas pelo cliente na instituição transmissora e para as quais ele tenha fornecido consentimento.

**Visão de alto de nível das estruturas de dados**

![GET_ProductList_visaoAltoNivel.png](../../../../assets/1394966545/get_productlist_visaoaltonivel-9cf5da.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![GET_ProductList_DER_conceitual.png](../../../../assets/1394966545/get_productlist_der_conceitual-971d6d.png)

- DER Lógico

![GET_ProductList_DER_logico.png](../../../../assets/1394966545/get_productlist_der_logico-8d8fc5.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/banktFixedIncomesGetInvestments_v1.1.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_bankFixedIncomesGetInvestments_v1.csv)

## **Product Identification:** (GET /bank-fixed-incomes/v1/investments/{investmentId})

**Visão Geral**

Obtém os dados da operação de Renda Fixa Bancária identificada por investmentId.

**Visão de alto de nível das estruturas de dados**

![GET_ProductIdentification_visaoAltoNivel.png](../../../../assets/1394966545/get_productidentification_visaoaltonivel-c0059e.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_conceitual_bancaria-v4.png](../../../../assets/1394966545/der_conceitual_bancaria-v4-f05e61.png)

- DER Lógico

![GET_ProductIdentification_DER_logica.png](../../../../assets/1394966545/get_productidentification_der_logica-7b8a9b.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/banktFixedIncomesGetInvestmentsInvestmentId_v1.1.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_bankFixedIncomesGetInvestmentsInvestmentId_v1.csv)

## **Balances:** (GET /bank-fixed-incomes/v1/investments/{investmentId}/balances)

**Visão Geral**

Obtém a posição da operação de Renda Fixa Bancária identificada por investmentId.

**Visão de alto de nível das estruturas de dados**

![GET_Balances_visaoAltoNivel.png](../../../../assets/1394966545/get_balances_visaoaltonivel-7ed21b.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_conceitual_bancaria-v4.png](../../../../assets/1394966545/der_conceitual_bancaria-v4-f05e61.png)

- DER Lógico

![GET_Balances_DER_logico.png](../../../../assets/1394966545/get_balances_der_logico-600d8d.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/banktFixedIncomesGetInvestmentsInvestmentIdBalances_v1.1.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_bankFixedIncomesGetInvestmentsInvestmentIdBalances_v1.csv)

## **Transactions:** (GET /bank-fixed-incomes/v1/investments/{investmentId}/transactions)

**Visão Geral**

Obtém as movimentações da operação de Renda Fixa Bancária identificada por investmentId.

**Visão de alto de nível das estruturas de dados**

![GET_Transactions_visaoAltoNivel.png](../../../../assets/1394966545/get_transactions_visaoaltonivel-77bb0b.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_conceitual_bancaria-v4.png](../../../../assets/1394966545/der_conceitual_bancaria-v4-f05e61.png)

- DER Lógico

![image-20230427-165914.png](../../../../assets/1394835473/image-20230427-165914.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/banktFixedIncomesGetInvestmentsInvestmentIdTransactions_v1.1.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_bankFixedIncomesGetInvestmentsInvestmentIdTransactions_v1.csv)

## **Transactions Current:** (GET /bank-fixed-incomes/v1/investments/{investmentId}/transactions-current)

**Visão Geral**

Obtém as movimentações recentes da operação de Fundos de Investimento identificada por investmentId. O período a ser considerado para apresentação de movimentações será de até 7 dias - 7 dias anteriores da consulta, incluindo o dia da consulta (D-6).

**Visão de alto de nível das estruturas de dados**

![GET_Transactions_visaoAltoNivel.png](../../../../assets/1394966545/get_transactions_visaoaltonivel-77bb0b.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_conceitual_bancaria-v4.png](../../../../assets/1394966545/der_conceitual_bancaria-v4-f05e61.png)

- DER Lógico

![image-20230427-170009.png](../../../../assets/1394835473/image-20230427-170009.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/banktFixedIncomesGetInvestmentsInvestmentIdTransactionsCurrent_v1.1.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_banktFixedIncomesGetInvestmentsInvestmentIdTransactionsCurrent_v1.csv)
