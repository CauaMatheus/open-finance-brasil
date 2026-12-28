---
id: "784728358"
titulo: "Informações Gerais - [DC] Adiantamento a Depositantes - v2.4.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/784728358/Informa+es+Gerais+-+DC+Adiantamento+a+Depositantes+-+v2.4.0"
atualizado: "2025-01-24"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs -  Operações de Crédito > [DC] API - Operações de Crédito -  Adiantamento a Depositantes > Histórico de Especificações - [DC] Adiantamento a Depositantes > v2.4.0 - [DC] Adiantamento a Depositantes"
historico: true
---

# Informações Gerais - [DC] Adiantamento a Depositantes - v2.4.0

**Visão Geral**

A API Unarranged-accounts-overdraft viabiliza o compartilhamento de informações das Operações de Crédito do tipo Adiantamento a Depositantes.

## **Adiantamento a Depositantes**: (GET /unarranged-accounts-overdraft/v2/contracts)

**Visão Geral**

Obtém dados referentes à operação de crédito de Adiantamento a Depositantes

Tags: [Adiantamento a Depositante (Unarranged Account Overdraft)](../../../../../../suporte/glossario.md) e [Identificador padronizado da operação de crédito – Ipoc Code](../../../../../../suporte/glossario.md).

**Visão de alto de nível das estruturas de dados**

![TLD_UnarrangedAccountsOverdraft_List-11e82848.png](../../../../../../../assets/17374226/TLD_UnarrangedAccountsOverdraft_List-11e82848.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_UnarrangedAccOverdraft_List_Conceitual-7cb78532.png](../../../../../../../assets/17374226/DER_UnarrangedAccOverdraft_List_Conceitual-7cb78532.png)

- DER Lógico

![DER_UnarrangedAccountOverdraft_List-62c962b2.png](../../../../../../../assets/17374226/DER_UnarrangedAccountOverdraft_List-62c962b2.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/unarrangedAccountsOverdraftGetContracts_v2.4.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_unarrangedAccountsOverdraftGetContracts_v2.4.0.csv)

## **Adiantamento a Depositantes - Contrato**: (GET /unarranged-accounts-overdraft/v2/contracts/{contractId})

**Visão Geral**

Obtém dados referentes à identificação da operação de crédito de Adiantamento a Depositantes

Tags: [Adiantamento a Depositante (Unarranged Account Overdraft)](../../../../../../suporte/glossario.md), [Custo Efetivo Total (CET)](../../../../../../suporte/glossario.md), [Encargo (Charge)](../../../../../../suporte/glossario.md), [Identificador padronizado da operação de crédito – Ipoc Code](../../../../../../suporte/glossario.md), [Indexador (Indexer)](../../../../../../suporte/glossario.md), [Sistema de Amortização Constante (SAC)](../../../../../../suporte/glossario.md), [Sistema Francês de Amortização (Price)](../../../../../../suporte/glossario.md), [Tarifa (Fee)](../../../../../../suporte/glossario.md), [Taxa Efetiva (EffectiveTax)](../../../../../../suporte/glossario.md) e [Taxa nominal (NominalTax)](../../../../../../suporte/glossario.md).

**Visão de alto de nível das estruturas de dados**

![TLD_UnarrangedAccountsOverdraft_Contract-b511db56.png](../../../../../../../assets/17374226/TLD_UnarrangedAccountsOverdraft_Contract-b511db56.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_UnarrangedAccountsOverdraft-1f5fe687.png](../../../../../../../assets/17374226/DER_UnarrangedAccountsOverdraft-1f5fe687.png)

- DER Lógico

![DER_UnarrangedAccountsOverdraft_Contract-cf6c3b8d.png](../../../../../../../assets/17374226/DER_UnarrangedAccountsOverdraft_Contract-cf6c3b8d.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/unarrangedAccountsOverdraftGetContractsContractId_v2.4.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_unarrangedAccountsOverdraftGetContractsContractId_v2.4.0.csv)

## **Adiantamento a Depositantes - Garantias do Contrato**: (GET /unarranged-accounts-overdraft/v2/contracts/{contractId}/warranties)

**Visão Geral**

Obtém dados referentes às garantias que avalizam a operação de crédito de Adiantamento a Depositantes contratada

Tags: [Adiantamento a Depositante (Unarranged Account Overdraft)](../../../../../../suporte/glossario.md) e [Garantia (Warranty)](../../../../../../suporte/glossario.md).

**Visão de alto de nível das estruturas de dados**

![TLD_UnarrangedAccountsOverdraft_Warranties-9db6e796.png](../../../../../../../assets/17374226/TLD_UnarrangedAccountsOverdraft_Warranties-9db6e796.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_UnarrangedAccountsOverdraft-1f5fe687.png](../../../../../../../assets/17374226/DER_UnarrangedAccountsOverdraft-1f5fe687.png)

- DER Lógico

![DER_UnarrangedAccountsOverdraft_Warranties-9ff37998.png](../../../../../../../assets/17374226/DER_UnarrangedAccountsOverdraft_Warranties-9ff37998.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/unarrangedAccountsOverdraftGetContractsContractIdWarranties_v2.4.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_unarrangedAccountsOverdraftGetContractsContractIdWarranties_v2.4.0.csv)

## **Adiantamento a Depositantes - Pagamentos do Contrato**: (GET /unarranged-accounts-overdraft/v2/contracts/{contractId}/payments)

**Visão Geral**

Obtém dados dos pagamentos referentes às operações de crédito de Adiantamento a Depositantes contratadas

Tags: [Adiantamento a Depositante (Unarranged Account Overdraft)](../../../../../../suporte/glossario.md), [Encargo (Charge)](../../../../../../suporte/glossario.md), [Saldo Devedor (Outstanding Balance)](../../../../../../suporte/glossario.md) e [Tarifa (Fee)](../../../../../../suporte/glossario.md).

**Visão de alto de nível das estruturas de dados**

![TLD_UnarrangedAccountsOverdraft_Payments-19ca5a52.png](../../../../../../../assets/17374226/TLD_UnarrangedAccountsOverdraft_Payments-19ca5a52.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_UnarrangedAccountsOverdraft-1f5fe687.png](../../../../../../../assets/17374226/DER_UnarrangedAccountsOverdraft-1f5fe687.png)

- DER Lógico

![DER_UnarrangedAccountsOverdraft_Payments-f5bdbe9f.png](../../../../../../../assets/1268121617/DER_UnarrangedAccountsOverdraft_Payments-f5bdbe9f.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/unarrangedAccountsOverdraftGetContractsContractIdPayments_v2.4.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_unarrangedAccountsOverdraftGetContractsContractIdPayments_v2.4.0.csv)

## **Adiantamento a Depositantes - Parcelas do Contrato**: (GET /unarranged-accounts-overdraft/v2/contracts/{contractId}/scheduled-instalments)

**Visão Geral**

Obtém dados referentes às parcelas / prestações da operação de crédito de Adiantamento a Depositantes contratadas

Tags: [Adiantamento a Depositante (Unarranged Account Overdraft)](../../../../../../suporte/glossario.md).

**Visão de alto de nível das estruturas de dados**

![TLD_UnarrangedAccountsOverdraft_Instalments-13550441.png](../../../../../../../assets/17374226/TLD_UnarrangedAccountsOverdraft_Instalments-13550441.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_UnarrangedAccountsOverdraft-1f5fe687.png](../../../../../../../assets/17374226/DER_UnarrangedAccountsOverdraft-1f5fe687.png)

- DER Lógico

![DER_UnarrangedAccountsOverdraft_Instalments-92c17364.png](../../../../../../../assets/17374226/DER_UnarrangedAccountsOverdraft_Instalments-92c17364.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/unarrangedAccountsOverdraftGetContractsContractIdScheduledInstalments_v2.4.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_unarrangedAccountsOverdraftGetContractsContractIdScheduledInstalments_v2.4.0.csv)
