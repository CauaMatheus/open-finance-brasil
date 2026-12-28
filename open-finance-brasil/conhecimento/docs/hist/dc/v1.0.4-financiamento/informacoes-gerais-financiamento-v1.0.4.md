---
id: "17373895"
titulo: "Informações Gerais - Financiamento - v1.0.4"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17373895/Informa+es+Gerais+-+Financiamento+-+v1.0.4"
atualizado: "2022-10-27"
versao_pagina: 1
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs -  Operações de Crédito > [DC] API - Operações de Crédito - Financiamento > Histórico de Especificações - [DC] Financiamento > v1.0.4 - Financiamento"
historico: true
---

# Informações Gerais - Financiamento - v1.0.4

**Visão Geral**

A API Financings viabiliza o compartilhamento de informações das Operações de Crédito do tipo Financiamento.

## **Financiamentos**: (GET /financings/v1/contracts)

**Visão Geral**

Obtém dados referentes à operação de crédito de Financiamentos

Tags: [CNPJ (CNPJ Number)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioCNPJ), [CPF - Cadastro de Pessoa Física (CPF Number)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioCPF) e [Financiamento (Financing)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioFinanciamento).

**Visão de alto de nível das estruturas de dados**

![TLD_Financings_List-317a9f55.png](../../../../assets/17373362/tld_financings_list-317a9f55-4c3cd6.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Financings_List_Conceitual-78a6e363.png](../../../../assets/17373362/der_financings_list_conceitual-78a6e363-7dcad0.png)

- DER Lógico

![DER_Financings_List-c771a67f.png](../../../../assets/17373362/der_financings_list-c771a67f-6de039.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/financingsGetContracts_v1.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/example/examples_financings_contract_list.csv)

## **Financiamentos - Contrato**: (GET /financings/v1/contracts/{contractId})

**Visão Geral**

Obtém dados referentes à identificação da operação de crédito de Financiamentos

Tags: [CNPJ (CNPJ Number)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioCNPJ), [CPF - Cadastro de Pessoa Física (CPF Number)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioCPF), [Custo Efetivo Total (CET)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioCET), [Encargo (Charge)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioEncargo), [Ente Consignante (CnpjConsignee)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioEnteConsignante), [Financiamento (Financing)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioFinanciamento), [Identificador Padronizado da Operação de Crédito – Ipoc Code](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioIPOC), [Indexador (Indexer)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioIndexador), [Sistema de Amortização Constante (SAC)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioSAC), [Sistema de Amortização Misto (SAM)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioSAM), [Sistema Francês de Amortização (Price)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioPrice), [Tarifa (Fee)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioTarifa), [Taxa Efetiva (EffectiveTax)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioTaxaEfetiva) e [Taxa nominal (NominalTax)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioTaxaNominal).

**Visão de alto de nível das estruturas de dados**

![TLD_Financings_Contract-28e66d10.png](../../../../assets/17373362/tld_financings_contract-28e66d10-f9262d.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Financings-d24aedd7.png](../../../../assets/2162294819/der_financings-d24aedd7-3336a4.png)

- DER Lógico

![DER_Financings_Contract-2dad086e.png](../../../../assets/17373362/der_financings_contract-2dad086e-5dd494.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/financingsGetContractsContractId_v1.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/example/examples_financings_contract.csv)

## **Financiamentos - Garantias do Contrato**: (GET /financings/v1/contracts/{contractId}/warranties)

**Visão Geral**

Obtém dados referentes às garantias que avalizam a operação de crédito de Financiamentos contratada

Tags: [Financiamento (Financing)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioFinanciamento), [Garantia (Warranty)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioGarantia) e [Sistema de Amortização Misto (SAM)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioSAM).

**Visão de alto de nível das estruturas de dados**

![TLD_Financings_Warranties-45815cdc.png](../../../../assets/17373362/tld_financings_warranties-45815cdc-369edd.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Financings-d24aedd7.png](../../../../assets/2162294819/der_financings-d24aedd7-3336a4.png)

- DER Lógico

![DER_Financings_Warranties-d85bb514.png](../../../../assets/17373362/der_financings_warranties-d85bb514-0edc2e.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/financingsGetContractsContractIdWarranties_v1.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/example/examples_financings_warranties.csv)

## **Financiamentos - Pagamentos do Contrato**: (GET /financings/v1/contracts/{contractId}/payments)

**Visão Geral**

Obtém dados dos pagamentos referentes às operações de crédito de Financiamentos contratadas

Tags: [Encargo (Charge)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioEncargo), [Financiamento (Financing)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioFinanciamento), [Identificador Padronizado da Operação de Crédito – Ipoc Code](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioIPOC), [Saldo Devedor (Outstanding Balance)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioSaldoDevedor), [Sistema de Amortização Constante (SAC)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioSAC), [Sistema de Amortização Misto (SAM)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioSAM), [Sistema Francês de Amortização (Price)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioPrice) e [Tarifa (Fee)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioTarifa).

**Visão de alto de nível das estruturas de dados**

![TLD_Financings_Payments-38c034e2.png](../../../../assets/17373362/tld_financings_payments-38c034e2-1f6bf5.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Financings-d24aedd7.png](../../../../assets/2162294819/der_financings-d24aedd7-3336a4.png)

- DER Lógico

![DER_Financings_Payments-e2f69311.png](../../../../assets/17373362/der_financings_payments-e2f69311-863b79.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/financingsGetContractsContractIdPayments_v1.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/example/examples_financings_payments.csv)

## **Financiamentos - Parcelas do Contrato**: (GET /financings/v1/contracts/{contractId}/scheduled-instalments)

**Visão Geral**

Obtém dados referentes às parcelas / prestações da operação de crédito de Financiamentos contratadas

Tags: [Financiamento (Financing)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioFinanciamento) e [Prestação Regular (Instalment)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioPrestacaoRegular).

**Visão de alto de nível das estruturas de dados**

![TLD_Financings_Instalments-aaa0d467.png](../../../../assets/2162294819/tld_financings_instalments-aaa0d467-8510fa.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Financings-d24aedd7.png](../../../../assets/2162294819/der_financings-d24aedd7-3336a4.png)

- DER Lógico

![DER_Financings_Instalments-f7eb2f57.png](../../../../assets/2162294819/der_financings_instalments-f7eb2f57-1bd36d.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/financingsGetContractsContractIdScheduledInstalments_v1.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/example/examples_financings_scheduled_instalments.csv)
