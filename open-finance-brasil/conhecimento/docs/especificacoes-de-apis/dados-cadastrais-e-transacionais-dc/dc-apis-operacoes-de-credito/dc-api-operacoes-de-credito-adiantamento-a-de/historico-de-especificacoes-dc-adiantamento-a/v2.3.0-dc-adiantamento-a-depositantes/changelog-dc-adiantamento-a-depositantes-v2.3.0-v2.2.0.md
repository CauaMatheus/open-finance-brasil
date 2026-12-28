---
id: "691962055"
titulo: "Changelog - [DC] Adiantamento a Depositantes - v2.3.0 - v2.2.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/691962055/Changelog+-+DC+Adiantamento+a+Depositantes+-+v2.3.0+-+v2.2.0"
atualizado: "2024-11-13"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs -  Operações de Crédito > [DC] API - Operações de Crédito -  Adiantamento a Depositantes > Histórico de Especificações - [DC] Adiantamento a Depositantes > v2.3.0 - [DC] Adiantamento a Depositantes"
historico: true
---

# Changelog - [DC] Adiantamento a Depositantes - v2.3.0 - v2.2.0

[Changelog - [DC] Adianta…](changelog-dc-adiantamento-a-depositantes-v2.3.0-v2.2.0.md)

## GET /contracts

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/brandName | Alterado - "pattern" | Alteração | [\w\W\s]* | ^(?!\s)[\w\W\s]*[^\s]$ |

## GET /contracts/{contractId}

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/CET | Alterado - "pattern" | Alteração | ^\d{1,2}\.\d{6}$ | ^\d{1,6}\.\d{6}$ |
| get/responses/200/data/CET | Alterado - "maxLength" | Alteração | 9 | 13 |
| get/responses/200/data/contractedFinanceCharges/items/chargeRate | Alterado - "pattern" | Alteração | ^[01]\.\d{6}$ | ^\d{1}\.\d{6}$ |
| get/responses/200/data/amortizationScheduledAdditionalInfo | Alterado - "pattern" | Alteração | [\w\W\s]* | ^(?!\s)[\w\W\s]*[^\s]$ |
| get/responses/200/data/contractedFees/items/feeCode | Alterado - "pattern" | Alteração | [\w\W\s]* | ^(?!\s)[\w\W\s]*[^\s]$ |
| get/responses/200/data/contractedFees/items/feeName | Alterado - "pattern" | Alteração | [\w\W\s]* | ^(?!\s)[\w\W\s]*[^\s]$ |
| get/responses/200/data/contractedFinanceCharges/items/chargeAdditionalInfo | Alterado - "pattern" | Alteração | [\w\W\s]* | ^(?!\s)[\w\W\s]*[^\s]$ |
| get/responses/200/data/instalmentPeriodicityAdditionalInfo | Alterado - "pattern" | Alteração | [\w\W\s]* | ^(?!\s)[\w\W\s]*[^\s]$ |
| get/responses/200/data/interestRates/items/additionalInfo | Alterado - "pattern" | Alteração | [\w\W\s]* | ^(?!\s)[\w\W\s]*[^\s]$ |
| get/responses/200/data/interestRates/items/referentialRateIndexerAdditionalInfo | Alterado - "pattern" | Alteração | [\w\W\s]* | ^(?!\s)[\w\W\s]*[^\s]$ |
| get/responses/200/data/productName | Alterado - "pattern" | Alteração | [\w\W\s]* | ^(?!\s)[\w\W\s]*[^\s]$ |

## GET /contracts/{contractId}/payments

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/releases/items/overParcel/charges/items/chargeAdditionalInfo | Alterado - "pattern" | Alteração | [\w\W\s]* | ^(?!\s)[\w\W\s]*[^\s]$ |
| get/responses/200/data/releases/items/overParcel/fees/items/feeCode | Alterado - "pattern" | Alteração | [\w\W\s]* | ^(?!\s)[\w\W\s]*[^\s]$ |
| get/responses/200/data/releases/items/overParcel/fees/items/feeName | Alterado - "pattern" | Alteração | [\w\W\s]* | ^(?!\s)[\w\W\s]*[^\s]$ |

## GET /contracts/{contractId}/scheduled-instalments

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/contractRemainingNumber | Alterado - "maximum" | Alteração | 999 | 999999 |
