---
id: "154730665"
titulo: "Changelog - Renda fixa Bancária - v1.0.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/154730665/Changelog+-+Renda+fixa+Banc+ria+-+v1.0.0"
atualizado: "2023-08-09"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs - Investimentos > [DC] API - Investimentos - Renda Fixa Bancária > Histórico de Especificações - [DC] Renda Fixa Bancária > v1.0.0 - Renda Fixa Bancária"
historico: true
---

# Changelog - Renda fixa Bancária - v1.0.0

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
| get/responses/200/data/items/blockedBalance | Descrição |

**▸ GET /investments/{investmentId}/transactions**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/items/indexerPercentage | "minLength" |
| get/responses/200/data/items/remunerationTransactionRate | "minLength" |

**▸ GET /investments/{investmentId}/transactions-current**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/items/indexerPercentage | "minLength" |
| get/responses/200/data/items/remunerationTransactionRate | "minLength" |
