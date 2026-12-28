---
id: "1267990659"
titulo: "Informações Gerais - [DC] Financiamento - v2.4.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1267990659/Informa+es+Gerais+-+DC+Financiamento+-+v2.4.0"
atualizado: "2025-11-14"
versao_pagina: 4
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs -  Operações de Crédito > [DC] API - Operações de Crédito - Financiamento > v2.4.0 - [DC] Financiamento"
historico: false
---

# Informações Gerais - [DC] Financiamento - v2.4.0

**Visão Geral**

A API Financings viabiliza o compartilhamento de informações das Operações de Crédito do tipo Financiamento.

## **Financiamentos**: (GET /financings/v2/contracts)

**Visão Geral**

Obtém dados referentes à operação de crédito de Financiamentos

Tags: [CNPJ (CNPJ Number)](../../../../../suporte/glossario.md), [CPF - Cadastro de Pessoa Física (CPF Number)](../../../../../suporte/glossario.md) e [Financiamento (Financing)](../../../../../suporte/glossario.md).

**Visão de alto de nível das estruturas de dados**

![TLD_Financings_List-317a9f55.png](../../../../../../assets/17373362/TLD_Financings_List-317a9f55.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Financings_List_Conceitual-78a6e363.png](../../../../../../assets/17373362/DER_Financings_List_Conceitual-78a6e363.png)

- DER Lógico

![DER_Financings_List-c771a67f.png](../../../../../../assets/17373362/DER_Financings_List-c771a67f.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/financingsGetContracts_v2.4.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_financingsGetContracts_v2.4.0.csv)

## **Financiamentos - Contrato**: (GET /financings/v2/contracts/{contractId})

**Visão Geral**

Obtém dados referentes à identificação da operação de crédito de Financiamentos

Tags: [CNPJ (CNPJ Number)](../../../../../suporte/glossario.md), [CPF - Cadastro de Pessoa Física (CPF Number)](../../../../../suporte/glossario.md) , [Custo Efetivo Total (CET)](../../../../../suporte/glossario.md), [Encargo (Charge)](../../../../../suporte/glossario.md), [Ente Consignante (CnpjConsignee)](../../../../../suporte/glossario.md), [Financiamento (Financing)](../../../../../suporte/glossario.md), [Identificador Padronizado da Operação de Crédito – Ipoc Code](../../../../../suporte/glossario.md), [Indexador (Indexer)](../../../../../suporte/glossario.md), [Sistema de Amortização Constante (SAC)](../../../../../suporte/glossario.md), [Sistema de Amortização Misto (SAM)](../../../../../suporte/glossario.md), [Sistema Francês de Amortização (Price)](../../../../../suporte/glossario.md), [Tarifa (Fee)](../../../../../suporte/glossario.md), [Taxa Efetiva (EffectiveTax)](../../../../../suporte/glossario.md) e [Taxa nominal (NominalTax)](../../../../../suporte/glossario.md).

**Visão de alto de nível das estruturas de dados**

![TLD_Financings_Contract-28e66d10.png](../../../../../../assets/17373362/TLD_Financings_Contract-28e66d10.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Financings-d24aedd7.png](../../../../../../assets/2162294819/DER_Financings-d24aedd7.png)

- DER Lógico

![DER_Financings_Contract-2dad086e.png](../../../../../../assets/17373362/DER_Financings_Contract-2dad086e.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/financingsGetContractsContractId_v2.4.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_financingsGetContractsContractId_v2.4.0.csv)

## **Financiamentos - Garantias do Contrato**: (GET /financings/v2/contracts/{contractId}/warranties)

**Visão Geral**

Obtém dados referentes às garantias que avalizam a operação de crédito de Financiamentos contratada

Tags: [Financiamento (Financing)](../../../../../suporte/glossario.md), [Garantia (Warranty)](../../../../../suporte/glossario.md) e [Sistema de Amortização Misto (SAM)](../../../../../suporte/glossario.md).

**Visão de alto de nível das estruturas de dados**

![TLD_Financings_Warranties-45815cdc.png](../../../../../../assets/17373362/TLD_Financings_Warranties-45815cdc.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Financings-d24aedd7.png](../../../../../../assets/2162294819/DER_Financings-d24aedd7.png)

- DER Lógico

![DER_Financings_Warranties-d85bb514.png](../../../../../../assets/17373362/DER_Financings_Warranties-d85bb514.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/financingsGetContractsContractIdWarranties_v2.4.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_financingsGetContractsContractIdWarranties_v2.4.0.csv)

## **Financiamentos - Pagamentos do Contrato**: (GET /financings/v2/contracts/{contractId}/payments)

**Visão Geral**

Obtém dados dos pagamentos referentes às operações de crédito de Financiamentos contratadas

Tags: [Encargo (Charge)](../../../../../suporte/glossario.md), [Financiamento (Financing)](../../../../../suporte/glossario.md), [Identificador Padronizado da Operação de Crédito – Ipoc Code](../../../../../suporte/glossario.md), [Saldo Devedor (Outstanding Balance)](../../../../../suporte/glossario.md), [Sistema de Amortização Constante (SAC)](../../../../../suporte/glossario.md), [Sistema de Amortização Misto (SAM)](../../../../../suporte/glossario.md), [Sistema Francês de Amortização (Price)](../../../../../suporte/glossario.md) e [Tarifa (Fee)](../../../../../suporte/glossario.md).

**Visão de alto de nível das estruturas de dados**

![TLD_Financings_Payments-38c034e2.png](../../../../../../assets/17373362/TLD_Financings_Payments-38c034e2.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Financings-d24aedd7.png](../../../../../../assets/2162294819/DER_Financings-d24aedd7.png)

- DER Lógico

![DER_Financings_Payments-e2f69311.png](../../../../../../assets/1267990659/DER_Financings_Payments-e2f69311.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/financingsGetContractsContractIdPayments_v2.4.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_financingsGetContractsContractIdPayments_v2.4.0.csv)

## **Financiamentos - Parcelas do Contrato**: (GET /financings/v2/contracts/{contractId}/scheduled-instalments)

**Visão Geral**

Obtém dados referentes às parcelas / prestações da operação de crédito de Financiamentos contratadas

Tags: [Financiamento (Financing)](../../../../../suporte/glossario.md) e [Prestação Regular (Instalment)](../../../../../suporte/glossario.md).

**Visão de alto de nível das estruturas de dados**

![TLD_Financings_Instalments-aaa0d467.png](../../../../../../assets/2162294819/TLD_Financings_Instalments-aaa0d467.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Financings-d24aedd7.png](../../../../../../assets/2162294819/DER_Financings-d24aedd7.png)

- DER Lógico

![DER_Financings_Instalments-f7eb2f57.png](../../../../../../assets/2162294819/DER_Financings_Instalments-f7eb2f57.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/financingsGetContractsContractIdScheduledInstalments_v2.4.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_financingsGetContractsContractIdScheduledInstalments_v2.4.0.csv)
