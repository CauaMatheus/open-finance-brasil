---
id: "157418188"
titulo: "Informações Gerais - Adiantamento a Depositantes - v2.1.0-rc.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/157418188/Informa+es+Gerais+-+Adiantamento+a+Depositantes+-+v2.1.0-rc.1"
atualizado: "2023-08-14"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs -  Operações de Crédito > [DC] API - Operações de Crédito -  Adiantamento a Depositantes > Histórico de Especificações - [DC] Adiantamento a Depositantes > v2.1.0-rc.1 - Adiantamento a Depositantes"
historico: true
---

# Informações Gerais - Adiantamento a Depositantes - v2.1.0-rc.1

**Visão Geral**

A API Unarranged-accounts-overdraft viabiliza o compartilhamento de informações das Operações de Crédito do tipo Adiantamento a Depositantes.

## **Adiantamento a Depositantes**: (GET /unarranged-accounts-overdraft/v2/contracts)

**Visão Geral**

Obtém dados referentes à operação de crédito de Adiantamento a Depositantes

Tags: [Adiantamento a Depositante (Unarranged Account Overdraft)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Adiantamento-a-Depositante-(Unarranged-Account-Overdraft)) e [Identificador padronizado da operação de crédito – Ipoc Code](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Identificador-Padronizado-da-Opera%C3%A7%C3%A3o-de-Cr%C3%A9dito-%E2%80%93-Ipoc-Code).

**Visão de alto de nível das estruturas de dados**

![TLD_UnarrangedAccountsOverdraft_List-11e82848.png](../../../../assets/17374226/tld_unarrangedaccountsoverdraft_list-11e82848-da499a.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_UnarrangedAccOverdraft_List_Conceitual-7cb78532.png](../../../../assets/17374226/der_unarrangedaccoverdraft_list_conceitual-7cb78-1f8ffd.png)

- DER Lógico

![DER_UnarrangedAccountOverdraft_List-62c962b2.png](../../../../assets/17374226/der_unarrangedaccountoverdraft_list-62c962b2-25b622.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/unarrangedAccountsOverdraftGetContracts_v2.csv)

[Fazer download dos exemplos](../../../../assets/9961672/unarrangedaccountsoverdraftgetcontracts-c49043.csv)

## **Adiantamento a Depositantes - Contrato**: (GET /unarranged-accounts-overdraft/v2/contracts/{contractId})

**Visão Geral**

Obtém dados referentes à identificação da operação de crédito de Adiantamento a Depositantes

Tags: [Adiantamento a Depositante (Unarranged Account Overdraft)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Adiantamento-a-Depositante-(Unarranged-Account-Overdraft)), [Custo Efetivo Total (CET)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Custo-Efetivo-Total-(CET)), [Encargo (Charge)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Encargo-(Charge)), [Identificador padronizado da operação de crédito – Ipoc Code](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Identificador-Padronizado-da-Opera%C3%A7%C3%A3o-de-Cr%C3%A9dito-%E2%80%93-Ipoc-Code), [Indexador (Indexer)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Indexador-(Indexer)), [Sistema de Amortização Constante (SAC)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Sistema-de-Amortiza%C3%A7%C3%A3o-Constante-(SAC)), [Sistema Francês de Amortização (Price)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Sistema-Franc%C3%AAs-de-Amortiza%C3%A7%C3%A3o-(Price)), [Tarifa (Fee)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Tarifa-(Fee)), [Taxa Efetiva (EffectiveTax)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Taxa-Efetiva-(EffectiveTax)) e [Taxa nominal (NominalTax)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Taxa-nominal-(NominalTax)).

**Visão de alto de nível das estruturas de dados**

![TLD_UnarrangedAccountsOverdraft_Contract-b511db56.png](../../../../assets/17374226/tld_unarrangedaccountsoverdraft_contract-b511db5-03563d.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_UnarrangedAccountsOverdraft-1f5fe687.png](../../../../assets/17374226/der_unarrangedaccountsoverdraft-1f5fe687-235545.png)

- DER Lógico

![DER_UnarrangedAccountsOverdraft_Contract-cf6c3b8d.png](../../../../assets/17374226/der_unarrangedaccountsoverdraft_contract-cf6c3b8-e23720.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/unarrangedAccountsOverdraftGetContractsContractId_v2.csv)

[Fazer download dos exemplos](../../../../assets/9961672/unarrangedaccountsoverdraftgetcontractscontracti-c5803f.csv)

## **Adiantamento a Depositantes - Garantias do Contrato**: (GET /unarranged-accounts-overdraft/v2/contracts/{contractId}/warranties)

**Visão Geral**

Obtém dados referentes às garantias que avalizam a operação de crédito de Adiantamento a Depositantes contratada

Tags: [Adiantamento a Depositante (Unarranged Account Overdraft)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Adiantamento-a-Depositante-(Unarranged-Account-Overdraft)) e [Garantia (Warranty)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Garantia-(Warranty)).

**Visão de alto de nível das estruturas de dados**

![TLD_UnarrangedAccountsOverdraft_Warranties-9db6e796.png](../../../../assets/17374226/tld_unarrangedaccountsoverdraft_warranties-9db6e-1e2e02.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_UnarrangedAccountsOverdraft-1f5fe687.png](../../../../assets/17374226/der_unarrangedaccountsoverdraft-1f5fe687-235545.png)

- DER Lógico

![DER_UnarrangedAccountsOverdraft_Warranties-9ff37998.png](../../../../assets/17374226/der_unarrangedaccountsoverdraft_warranties-9ff37-7f9e43.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/unarrangedAccountsOverdraftGetContractsContractIdWarranties_v2.csv)

[Fazer download dos exemplos](../../../../assets/9961672/unarrangedaccountsoverdraftgetcontractscontracti-ab66d0.csv)

## **Adiantamento a Depositantes - Pagamentos do Contrato**: (GET /unarranged-accounts-overdraft/v2/contracts/{contractId}/payments)

**Visão Geral**

Obtém dados dos pagamentos referentes às operações de crédito de Adiantamento a Depositantes contratadas

Tags: [Adiantamento a Depositante (Unarranged Account Overdraft)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Adiantamento-a-Depositante-(Unarranged-Account-Overdraft)), [Encargo (Charge)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Encargo-(Charge)), [Saldo Devedor (Outstanding Balance)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Saldo-Devedor-(Outstanding-Balance)) e [Tarifa (Fee)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Tarifa-(Fee)).

**Visão de alto de nível das estruturas de dados**

![TLD_UnarrangedAccountsOverdraft_Payments-19ca5a52.png](../../../../assets/17374226/tld_unarrangedaccountsoverdraft_payments-19ca5a5-f9f6c6.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_UnarrangedAccountsOverdraft-1f5fe687.png](../../../../assets/17374226/der_unarrangedaccountsoverdraft-1f5fe687-235545.png)

- DER Lógico

![DER_UnarrangedAccountsOverdraft_Payments-f5bdbe9f.png](../../../../assets/1268121617/der_unarrangedaccountsoverdraft_payments-f5bdbe9-47308a.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/unarrangedAccountsOverdraftGetContractsContractIdPayments_v2.csv)

[Fazer download dos exemplos](../../../../assets/9961672/unarrangedaccountsoverdraftgetcontractscontracti-ffcd4d.csv)

## **Adiantamento a Depositantes - Parcelas do Contrato**: (GET /unarranged-accounts-overdraft/v2/contracts/{contractId}/scheduled-instalments)

**Visão Geral**

Obtém dados referentes às parcelas / prestações da operação de crédito de Adiantamento a Depositantes contratadas

Tags: [Adiantamento a Depositante (Unarranged Account Overdraft)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Adiantamento-a-Depositante-(Unarranged-Account-Overdraft)).

**Visão de alto de nível das estruturas de dados**

![TLD_UnarrangedAccountsOverdraft_Instalments-13550441.png](../../../../assets/17374226/tld_unarrangedaccountsoverdraft_instalments-1355-f8a17e.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_UnarrangedAccountsOverdraft-1f5fe687.png](../../../../assets/17374226/der_unarrangedaccountsoverdraft-1f5fe687-235545.png)

- DER Lógico

![DER_UnarrangedAccountsOverdraft_Instalments-92c17364.png](../../../../assets/17374226/der_unarrangedaccountsoverdraft_instalments-92c1-dfe74b.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/unarrangedAccountsOverdraftGetContractsContractIdScheduledInstalments_v2.csv)

[Fazer download dos exemplos](../../../../assets/9961672/unarrangedaccountsoverdraftgetcontractscontracti-e39992.csv)
