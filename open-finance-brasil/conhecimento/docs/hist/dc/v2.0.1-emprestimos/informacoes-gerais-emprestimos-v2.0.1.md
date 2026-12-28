---
id: "17372685"
titulo: "Informações Gerais - Empréstimos - v2.0.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17372685/Informa+es+Gerais+-+Empr+stimos+-+v2.0.1"
atualizado: "2022-10-27"
versao_pagina: 1
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs -  Operações de Crédito > [DC] API - Operações de Crédito -  Empréstimos > Histórico das Especificações - [DC] Empréstimos > v2.0.1 - Empréstimos"
historico: true
---

# Informações Gerais - Empréstimos - v2.0.1

**Visão Geral**

A API Loans viabiliza o compartilhamento de informações das Operações de Crédito do tipo Empréstimo.

## **Empréstimos**: (GET /loans/v2/contracts)

**Visão Geral**

Obtém a lista de contratos de empréstimos mantidos pelos clientes da instituição transmissora.

Tags: [CNPJ (CNPJ Number)](../../../geral/suporte/glossario.md), [Custo Efetivo Total (CET)](../../../geral/suporte/glossario.md), [Empréstimo (Loan)](../../../geral/suporte/glossario.md), [Encargo (Charge)](../../../geral/suporte/glossario.md), [Ente Consignante (CnpjConsignee)](../../../geral/suporte/glossario.md), [Identificador padronizado da operação de crédito – Ipoc Code](../../../geral/suporte/glossario.md), [Indexador (Indexer)](../../../geral/suporte/glossario.md), [Sistema de Amortização Constante (SAC)](../../../geral/suporte/glossario.md), [Sistema Francês de Amortização (Price)](../../../geral/suporte/glossario.md), [Tarifa (Fee)](../../../geral/suporte/glossario.md), [Taxa Efetiva (EffectiveTax)](../../../geral/suporte/glossario.md) e [Taxa nominal (NominalTax)](../../../geral/suporte/glossario.md).

**Visão de alto de nível das estruturas de dados**

![TLD_Loans_List-2dca2a73.png](../../../../assets/89784321/tld_loans_list-2dca2a73-1b17fa.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Loans_List_Conceitual-1a77830e.png](../../../../assets/89784321/der_loans_list_conceitual-1a77830e-928a8d.png)

- DER Lógico

![DER_Loans_List_Logico-b44dc150.png](../../../../assets/89784321/der_loans_list_logico-b44dc150-a542e2.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/loansGetContracts_v2.csv)

[Fazer download dos exemplos](../../../../assets/9961490/loansgetcontracts-4a976e.csv)

## **Empréstimos - Contrato**: (GET /loans/v2/contracts/{contractId})

**Visão Geral**

Obtém dados referentes à identificação da operação de crédito de Empréstimos

Tags: [CNPJ (CNPJ Number)](../../../geral/suporte/glossario.md), [Custo Efetivo Total (CET)](../../../geral/suporte/glossario.md), [Empréstimo (Loan)](../../../geral/suporte/glossario.md), [Encargo (Charge)](../../../geral/suporte/glossario.md), [Ente Consignante (CnpjConsignee)](../../../geral/suporte/glossario.md), [Identificador padronizado da operação de crédito – Ipoc Code](../../../geral/suporte/glossario.md), [Indexador (Indexer)](../../../geral/suporte/glossario.md), [Sistema de Amortização Constante (SAC)](../../../geral/suporte/glossario.md), [Sistema Francês de Amortização (Price)](../../../geral/suporte/glossario.md), [Tarifa (Fee)](../../../geral/suporte/glossario.md), [Taxa Efetiva (EffectiveTax)](../../../geral/suporte/glossario.md) e [Taxa nominal (NominalTax)](../../../geral/suporte/glossario.md).

**Visão de alto de nível das estruturas de dados**

![TLD_Loans_Contract-fad2d027.png](../../../../assets/89784321/tld_loans_contract-fad2d027-ad309c.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Loans-14b4a0b8.png](../../../../assets/89784321/der_loans-14b4a0b8-066285.png)

- DER Lógico

![DER_Loans_Contract-a02d96d4.png](../../../../assets/89784321/der_loans_contract-a02d96d4-f348e9.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/loansGetContractsContractId_v2.csv)

[Fazer download dos exemplos](../../../../assets/9961490/loansgetcontractscontractid-612be1.csv)

## **Empréstimos - Garantias do Contrato**: (GET /loans/v2/contracts/{contractId}/warranties)

**Visão Geral**

Obtém dados referentes às garantias que avalizam a operação de crédito de Empréstimos contratada

Tags: [Empréstimo (Loan)](../../../geral/suporte/glossario.md) e [Garantia (Warranty)](../../../geral/suporte/glossario.md).

**Visão de alto de nível das estruturas de dados**

![TLD_Loans_Warranties-9d79de56.png](../../../../assets/89784321/tld_loans_warranties-9d79de56-6e4c44.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Loans-14b4a0b8.png](../../../../assets/89784321/der_loans-14b4a0b8-066285.png)

- DER Lógico

![DER_Loans_Warranties-fa9fed2b.png](../../../../assets/89784321/der_loans_warranties-fa9fed2b-03ee81.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/loansGetContractsContractIdWarranties_v2.csv)

[Fazer download dos exemplos](../../../../assets/9961490/loansgetcontractscontractidwarranties-d4e1eb.csv)

## **Empréstimos - Pagamentos do Contrato**: (GET /loans/v2/contracts/{contractId}/payments)

**Visão Geral**

Obtém dados dos pagamentos referentes às operações de crédito de Empréstimos contratadas

Tags: [Empréstimo (Loan)](../../../geral/suporte/glossario.md), [Encargo (Charge)](../../../geral/suporte/glossario.md), [Saldo Devedor (Outstanding Balance)](../../../geral/suporte/glossario.md) e [Tarifa (Fee)](../../../geral/suporte/glossario.md).

**Visão de alto de nível das estruturas de dados**

![TLD_Loans_Payments-d4bed1ea.png](../../../../assets/89784321/tld_loans_payments-d4bed1ea-e006a6.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Loans-14b4a0b8.png](../../../../assets/89784321/der_loans-14b4a0b8-066285.png)

- DER Lógico

![DER_Loans_Payments-018c7f0b.png](../../../../assets/89784321/der_loans_payments-018c7f0b-ef60de.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/loansGetContractsContractIdPayments_v2.csv)

[Fazer download dos exemplos](../../../../assets/9961490/loansgetcontractscontractidpayments-f9113c.csv)

## **Empréstimos - Parcelas do Contrato**: (GET /loans/v2/contracts/{contractId}/scheduled-instalments)

**Visão Geral**

Obtém dados referentes às parcelas / prestações da operação de crédito de Empréstimos contratadas

Tags: [Empréstimo (Loan)](../../../geral/suporte/glossario.md) e [Prestação Regular (Instalment)](../../../geral/suporte/glossario.md).

**Visão de alto de nível das estruturas de dados**

![TLD_Loans_Instalments-6076accf.png](../../../../assets/89784321/tld_loans_instalments-6076accf-e4a1b5.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Loans-14b4a0b8.png](../../../../assets/89784321/der_loans-14b4a0b8-066285.png)

- DER Lógico

![DER_Loans_Instalments-a5bde7e6.png](../../../../assets/89784321/der_loans_instalments-a5bde7e6-cd58c8.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/loansGetContractsContractIdScheduledInstalments_v2.csv)

[Fazer download dos exemplos](../../../../assets/9961490/loansgetcontractscontractidscheduledinstalments-dd89c1.csv)
