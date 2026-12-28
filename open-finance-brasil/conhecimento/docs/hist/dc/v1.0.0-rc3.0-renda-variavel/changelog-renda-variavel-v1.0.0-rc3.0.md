---
id: "144900689"
titulo: "Changelog - Renda Variável - v1.0.0-rc3.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/144900689/Changelog+-+Renda+Vari+vel+-+v1.0.0-rc3.0"
atualizado: "2023-07-19"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs - Investimentos > [DC] API - Investimentos - Renda Variável > Histórico de Especificações - [DC] Renda Variável > v1.0.0-rc3.0 - Renda Variável"
historico: true
---

# Changelog - Renda Variável - v1.0.0-rc3.0

**▸ Alteração na parte de orientações dentro do swagger**

| **Campo** | **O que foi alterado?** |
|---|---|
| description | Alterado - “description” |
| description | Alterado - “description” |

**▸ GET /investments**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/items/investmentId | Alterado - “description” |

**▸ GET /investments/{investmentId}**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/issuerInstitutionCnpjNumber | Alterado - “description” |
| get/responses/200/data/issuerInstitutionCnpjNumber | mandatoriedade |
| get/parameters/investmentId | Alterado - “description” |

**▸ GET /investments/{investmentId}/balances**

| **Campo** | **O que foi alterado?** |
|---|---|
| get | Alterado - “description” |
| get/responses/200/data/items/closingPrice/amount | Alterado - “maxLength” |
| get/responses/200/data/items/closingPrice/amount | Alterado - “pattern” |
| get/parameters/investmentId | Alterado - “description” |

**▸ GET /investments/{investmentId}/transactions**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/items/transactionUnitPrice/amount | Alterado - “maxLength” |
| get/responses/200/data/items/transactionUnitPrice/amount | Alterado - “pattern” |
| get/parameters/investmentId | Alterado - “description” |

**▸ GET /investments/{investmentId}/transactions-current**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/items/transactionUnitPrice/amount | Alterado - “maxLength” |
| get/responses/200/data/items/transactionUnitPrice/amount | Alterado - “pattern” |
| get/parameters/investmentId | Alterado - “description” |

**▸ GET /investments/{investmentId}/broker-notes/{brokerNoteId})**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/parameters/investmentId | Alterado - “description” |
