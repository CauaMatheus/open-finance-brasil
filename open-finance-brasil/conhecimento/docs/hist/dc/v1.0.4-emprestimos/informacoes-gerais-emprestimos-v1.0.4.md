---
id: "17373009"
titulo: "Informações Gerais - Empréstimos - v1.0.4"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17373009/Informa+es+Gerais+-+Empr+stimos+-+v1.0.4"
atualizado: "2022-10-27"
versao_pagina: 1
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs -  Operações de Crédito > [DC] API - Operações de Crédito -  Empréstimos > Histórico das Especificações - [DC] Empréstimos > v1.0.4 - Empréstimos"
historico: true
---

# Informações Gerais - Empréstimos - v1.0.4

**Visão Geral**

A API Loans viabiliza o compartilhamento de informações das Operações de Crédito do tipo Empréstimo.

## **Empréstimos**: (GET /loans/v1/contracts)

**Visão Geral**

Obtém a lista de contratos de empréstimos mantidos pelos clientes da instituição transmissora.

Tags: [CNPJ (CNPJ Number)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioCNPJ), [Custo Efetivo Total (CET)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioCET), [Empréstimo (Loan)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioEmprestimo), [Encargo (Charge)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioEncargo), [Ente Consignante (CnpjConsignee)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioEnteConsignante), [Identificador padronizado da operação de crédito – Ipoc Code](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioIPOC), [Indexador (Indexer)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioIndexador), [Sistema de Amortização Constante (SAC)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioSAC), [Sistema Francês de Amortização (Price)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioPrice), [Tarifa (Fee)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioTarifa), [Taxa Efetiva (EffectiveTax)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioTaxaEfetiva) e [Taxa nominal (NominalTax)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioTaxaNominal).

**Visão de alto de nível das estruturas de dados**

![TLD_Loans_List-2dca2a73.png](../../../../assets/89784321/tld_loans_list-2dca2a73-1b17fa.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Loans_List_Conceitual-1a77830e.png](../../../../assets/89784321/der_loans_list_conceitual-1a77830e-928a8d.png)

- DER Lógico

![DER_Loans_List_Logico-b44dc150.png](../../../../assets/89784321/der_loans_list_logico-b44dc150-a542e2.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/loansGetContracts_v1.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/example/examples_loans_contract_list.csv)

## **Empréstimos - Contrato**: (GET /loans/v1/contracts/{contractId})

**Visão Geral**

Obtém dados referentes à identificação da operação de crédito de Empréstimos

Tags: [CNPJ (CNPJ Number)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioCNPJ), [Custo Efetivo Total (CET)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioCET), [Empréstimo (Loan)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioEmprestimo), [Encargo (Charge)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioEncargo), [Ente Consignante (CnpjConsignee)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioEnteConsignante), [Identificador padronizado da operação de crédito – Ipoc Code](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioIPOC), [Indexador (Indexer)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioIndexador), [Sistema de Amortização Constante (SAC)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioSAC), [Sistema Francês de Amortização (Price)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioPrice), [Tarifa (Fee)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioTarifa), [Taxa Efetiva (EffectiveTax)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioTaxaEfetiva) e [Taxa nominal (NominalTax)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioTaxaNominal).

**Visão de alto de nível das estruturas de dados**

![TLD_Loans_Contract-fad2d027.png](../../../../assets/89784321/tld_loans_contract-fad2d027-ad309c.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Loans-14b4a0b8.png](../../../../assets/89784321/der_loans-14b4a0b8-066285.png)

- DER Lógico

![DER_Loans_Contract-a02d96d4.png](../../../../assets/89784321/der_loans_contract-a02d96d4-f348e9.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/loansGetContractsContractId_v1.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/example/examples_loans_contract.csv)

## **Empréstimos - Garantias do Contrato**: (GET /loans/v1/contracts/{contractId}/warranties)

**Visão Geral**

Obtém dados referentes às garantias que avalizam a operação de crédito de Empréstimos contratada

Tags: [Empréstimo (Loan)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioEmprestimo) e [Garantia (Warranty)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioGarantia).

**Visão de alto de nível das estruturas de dados**

![TLD_Loans_Warranties-9d79de56.png](../../../../assets/89784321/tld_loans_warranties-9d79de56-6e4c44.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Loans-14b4a0b8.png](../../../../assets/89784321/der_loans-14b4a0b8-066285.png)

- DER Lógico

![DER_Loans_Warranties-fa9fed2b.png](../../../../assets/89784321/der_loans_warranties-fa9fed2b-03ee81.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/loansGetContractsContractIdWarranties_v1.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/example/examples_loans_warranties.csv)

## **Empréstimos - Pagamentos do Contrato**: (GET /loans/v1/contracts/{contractId}/payments)

**Visão Geral**

Obtém dados dos pagamentos referentes às operações de crédito de Empréstimos contratadas

Tags: [Empréstimo (Loan)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioEmprestimo), [Encargo (Charge)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioEncargo), [Saldo Devedor (Outstanding Balance)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioSaldoDevedor) e [Tarifa (Fee)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioTarifa).

**Visão de alto de nível das estruturas de dados**

![TLD_Loans_Payments-d4bed1ea.png](../../../../assets/89784321/tld_loans_payments-d4bed1ea-e006a6.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Loans-14b4a0b8.png](../../../../assets/89784321/der_loans-14b4a0b8-066285.png)

- DER Lógico

![DER_Loans_Payments-018c7f0b.png](../../../../assets/89784321/der_loans_payments-018c7f0b-ef60de.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/loansGetContractsContractIdPayments_v1.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/example/examples_loans_payments.csv)

## **Empréstimos - Parcelas do Contrato**: (GET /loans/v1/contracts/{contractId}/scheduled-instalments)

**Visão Geral**

Obtém dados referentes às parcelas / prestações da operação de crédito de Empréstimos contratadas

Tags: [Empréstimo (Loan)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioEmprestimo) e [Prestação Regular (Instalment)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioPrestacaoRegular).

**Visão de alto de nível das estruturas de dados**

![TLD_Loans_Instalments-6076accf.png](../../../../assets/89784321/tld_loans_instalments-6076accf-e4a1b5.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Loans-14b4a0b8.png](../../../../assets/89784321/der_loans-14b4a0b8-066285.png)

- DER Lógico

![DER_Loans_Instalments-a5bde7e6.png](../../../../assets/89784321/der_loans_instalments-a5bde7e6-cd58c8.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/loansGetContractsContractIdScheduledInstalments_v1.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/example/examples_loans_scheduled_instalments.csv)
