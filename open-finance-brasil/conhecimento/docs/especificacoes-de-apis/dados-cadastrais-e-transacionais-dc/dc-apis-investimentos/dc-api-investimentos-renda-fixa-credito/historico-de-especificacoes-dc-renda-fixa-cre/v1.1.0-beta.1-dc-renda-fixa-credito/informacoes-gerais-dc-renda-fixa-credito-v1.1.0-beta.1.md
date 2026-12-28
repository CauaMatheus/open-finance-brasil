---
id: "1115521082"
titulo: "Informações Gerais - [DC] Renda Fixa Crédito - v1.1.0-beta.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1115521082/Informa+es+Gerais+-+DC+Renda+Fixa+Cr+dito+-+v1.1.0-beta.1"
atualizado: "2025-09-08"
versao_pagina: 4
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs - Investimentos > [DC] API - Investimentos - Renda Fixa Crédito > Histórico de Especificações - [DC] Renda Fixa Crédito > v1.1.0-beta.1 - [DC] Renda Fixa Crédito"
historico: true
---

# Informações Gerais - [DC] Renda Fixa Crédito - v1.1.0-beta.1

## **Product List:** (GET /credit-fixed-incomes/v1/investments)

**Visão Geral**

Obtém a lista de operações de Renda Fixa Crédito mantidas pelo cliente na instituição transmissora e para as quais ele tenha fornecido consentimento.

**Visão de alto de nível das estruturas de dados**

![GET_ProductList_visaoAltoNivel.png](../../../../../../../assets/1528758301/GET_ProductList_visaoAltoNivel.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![GET_ProductList_DER_conceitual.png](../../../../../../../assets/1528758301/GET_ProductList_DER_conceitual.png)

- DER Lógico

![GET_ProductList_DER_logico.png](../../../../../../../assets/1528758301/GET_ProductList_DER_logico.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditFixedIncomesGetInvestments_v1.1.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_creditFixedIncomesGetInvestments_v1.csv)

## **Product Identification:** (GET /credit-fixed-incomes/v1/investments/{investmentId})

**Visão Geral**

Obtém os dados da operação de Renda Fixa Crédito identificada por investmentId.

**Visão de alto de nível das estruturas de dados**

![GET_ProductIdentification_visaoAltoNivel.png](../../../../../../../assets/1528758301/GET_ProductIdentification_visaoAltoNivel.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_conceitual_credito-v4.png](../../../../../../../assets/1394868241/DER_conceitual_credito-v4.png)

- DER Lógico

![GET_ProductIdentification_DER_logico.png](../../../../../../../assets/1528758301/GET_ProductIdentification_DER_logico.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditFixedIncomesGetInvestmentsInvestmentId_v1.1.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_creditFixedIncomesGetInvestmentsInvestmentId_v1.csv)

## **Balances:** (GET /credit-fixed-incomes/v1/investments/{investmentId}/balances)

**Visão Geral**

Obtém a posição da operação de Renda Fixa Crédito identificada por investmentId.

**Visão de alto de nível das estruturas de dados**

![GET_Balances_visaoAltoNivel.png](../../../../../../../assets/1528758301/GET_Balances_visaoAltoNivel.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_conceitual_credito-v4.png](../../../../../../../assets/1394868241/DER_conceitual_credito-v4.png)

- DER Lógico

![GET_Balances_DER_logico.png](../../../../../../../assets/1528758301/GET_Balances_DER_logico.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditFixedIncomesGetInvestmentsInvestmentIdBalances_v1.1.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_creditFixedIncomesGetInvestmentsInvestmentIdBalances_v1.csv)

## **Transactions:** (GET /credit-fixed-incomes/v1/investments/{investmentId}/transactions)

**Visão Geral**

Obtém as movimentações da operação de Renda Fixa Crédito identificada por investmentId.

**Visão de alto de nível das estruturas de dados**

![GET_Transactions_visaoAltoNivel.png](../../../../../../../assets/1528758301/GET_Transactions_visaoAltoNivel.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_conceitual_credito-v4.png](../../../../../../../assets/1394868241/DER_conceitual_credito-v4.png)

- DER Lógico

![image-20230427-164630.png](../../../../../../../assets/1394868241/image-20230427-164630.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditFixedIncomesGetInvestmentsInvestmentIdTransactions_v1.1.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_creditFixedIncomesGetInvestmentsInvestmentIdTransactions_v1.csv)

## **Transactions Current:** (GET /credit-fixed-incomes/v1/investments/{investmentId}/transactions-current)

**Visão Geral**

Obtém as movimentações recentes da operação de Fundos de Investimento identificada por investmentId. O período a ser considerado para apresentação de movimentações será de até 7 dias - 7 dias anteriores da consulta, incluindo o dia da consulta (D-6).

**Visão de alto de nível das estruturas de dados**

![GET_Transactions_visaoAltoNivel.png](../../../../../../../assets/1528758301/GET_Transactions_visaoAltoNivel.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_conceitual_credito-v4.png](../../../../../../../assets/1394868241/DER_conceitual_credito-v4.png)

- DER Lógico

![image-20230427-164720.png](../../../../../../../assets/1394868241/image-20230427-164720.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditFixedIncomesGetInvestmentsInvestmentIdTransactionsCurrent_v1.1.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_creditFixedIncomesGetInvestmentsInvestmentIdTransactionsCurrent_v1.csv)
