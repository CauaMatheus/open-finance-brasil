---
id: "157417692"
titulo: "Changelog - Cartão de Crédito - v2.1.0-rc.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/157417692/Changelog+-+Cart+o+de+Cr+dito+-+v2.1.0-rc.1"
atualizado: "2023-08-14"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Cartão de Crédito > Histórico de Especificações - [DC] Cartão de Crédito > v2.1.0-rc.1 - Cartão de Crédito"
historico: true
---

# Changelog - Cartão de Crédito - v2.1.0-rc.1

**▸ Alteração na parte de orientações dentro do swagger**

| **Campo** | **O que foi alterado?** |
|---|---|
| description | Alterado - “description“ |

**▸ GET /accounts**

| **Campo** | **O que foi alterado?** |
|---|---|

**▸ GET /accounts/{creditCardAccountId}**

| **Campo** | **O que foi alterado?** |
|---|---|

**▸ GET /accounts/{creditCardAccountId}/bills**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/items/financeCharges/type | Alterado - “description“ |

**▸ GET /accounts/{creditCardAccountId}/bills/{billId}/transactions**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/items/chargeIdentificator | Alterado - “description“ |
| get/responses/200/data/items/chargeIdentificator | Alterado - “example“ |
| get/responses/200/data/items/chargeIdentificator | Adicionado - "format" |
| get/responses/200/data/items/chargeIdentificator | Removido - "maxLength" |
| get/responses/200/data/items/chargeIdentificator | Adicionado - "maximum" |
| get/responses/200/data/items/chargeIdentificator | Adicionado - "minimum" |
| get/responses/200/data/items/chargeIdentificator | Removido - "pattern" |
| get/responses/200/data/items/chargeIdentificator | Alterado - “type“ |
| get/responses/200/data/items/transactionName | Alterado - “description“ |
| get/responses/200/data/items/transactionName | Alterado - “maxLength“ |
| get/responses/200/data/items/properties | Removido - "transactionDate" |
| get/responses/200/data/items/properties | Adicionado - "transactionDateTime" |
| get/responses/200/data/items/transactionId | Alterado - “description“ |
| get/responses/200/data/items/transactionId | Alterado - “Mandatoriedade“ |

**▸ GET /accounts/{creditCardAccountId}/limits**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/items/isLimitFlexible | Alterado - “description“ |
| get/responses/200/data/items/limitAmount/properties | Adicionado - "limitAmountReason" |
| get/responses/200/data/items/limitAmount | Alterado - “description“ |
| get/responses/200/data/items/properties | Adicionado - "customizedLimitAmount" |
| get/responses/200/data/items/properties | Removido - "usedAmountCurrency" |

**▸ GET /accounts/{creditCardAccountId}/transactions**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/items/billId | Alterado - “description“ |
| get/responses/200/data/items/chargeIdentificator | Alterado - “description“ |
| get/responses/200/data/items/chargeIdentificator | Alterado - “example“ |
| get/responses/200/data/items/chargeIdentificator | Adicionado - "format" |
| get/responses/200/data/items/chargeIdentificator | Removido - "maxLength" |
| get/responses/200/data/items/chargeIdentificator | Adicionado - "maximum" |
| get/responses/200/data/items/chargeIdentificator | Adicionado - "minimum" |
| get/responses/200/data/items/chargeIdentificator | Removido - "pattern" |
| get/responses/200/data/items/chargeIdentificator | Alterado - “type“ |
| get/responses/200/data/items/transactionId | Alterado - “Mandatoriedade“ |
| get/responses/200/data/items/transactionId | Alterado - “description“ |
| get/responses/200/data/items/transactionName | Alterado - “description“ |
| get/responses/200/data/items/transactionName | Alterado - “maxLength“ |
| get/responses/200/data/items/properties | Removido - "transactionDate" |
| get/responses/200/data/items/properties | Adicionado - "transactionDateTime" |

**▸ GET /accounts/{creditCardAccountId}/transactions-current**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/items/billId | Alterado - “description“ |
| get/responses/200/data/items/chargeIdentificator | Alterado - “description“ |
| get/responses/200/data/items/chargeIdentificator | Alterado - “example“ |
| get/responses/200/data/items/chargeIdentificator | Adicionado - "format" |
| get/responses/200/data/items/chargeIdentificator | Removido - "maxLength" |
| get/responses/200/data/items/chargeIdentificator | Adicionado - "maximum" |
| get/responses/200/data/items/chargeIdentificator | Adicionado - "minimum" |
| get/responses/200/data/items/chargeIdentificator | Removido - "pattern" |
| get/responses/200/data/items/chargeIdentificator | Alterado - “type“ |
| get/responses/200/data/items/transactionId | Alterado - “Mandatoriedade“ |
| get/responses/200/data/items/transactionId | Alterado - “description“ |
| get/responses/200/data/items/transactionName | Alterado - “description“ |
| get/responses/200/data/items/transactionName | Alterado - “maxLength“ |
| get/responses/200/data/items/properties | Removido - "transactionDate" |
| get/responses/200/data/items/properties | Adicionado - "transactionDateTime" |
