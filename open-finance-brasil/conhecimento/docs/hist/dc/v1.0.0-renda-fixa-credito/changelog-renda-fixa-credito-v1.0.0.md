---
id: "154763563"
titulo: "Changelog - Renda fixa Crédito - v1.0.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/154763563/Changelog+-+Renda+fixa+Cr+dito+-+v1.0.0"
atualizado: "2023-08-09"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs - Investimentos > [DC] API - Investimentos - Renda Fixa Crédito > Histórico de Especificações - [DC] Renda Fixa Crédito > v1.0.0 - Renda Fixa Crédito"
historico: true
---

# Changelog - Renda fixa Crédito - v1.0.0

**▸ GET /investments**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/links | Adicionado - “Last” |

**▸ GET /investments/{investmentId}**

| **Campo** | **O que foi alterado?** |
|---|---|

**▸ GET /investments/{investmentId}/balances**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/postFixedIndexerPercentage | Adicionado - "minLength" |
| get/responses/200/data/preFixedRate | Adicionado - "minLength" |
| get/responses/200/data/postFixedIndexerPercentage | Adicionado - "minLength" |
| get/responses/200/data/items/blockedBalance | Descrição |

**▸ GET /investments/{investmentId}/transactions**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/items/indexerPercentage | Adicionado - "minLength" |
| get/responses/200/data/items/remunerationTransactionRate | Adicionado - "minLength" |

**▸ GET /investments/{investmentId}/transactions-current**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/items/indexerPercentage | Adicionado - "minLength" |
| get/responses/200/data/items/remunerationTransactionRate | Adicionado - "minLength" |
