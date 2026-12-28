---
id: "154763815"
titulo: "Changelog - Títulos do Tesouro Direto - v1.0.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/154763815/Changelog+-+T+tulos+do+Tesouro+Direto+-+v1.0.0"
atualizado: "2023-08-09"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs - Investimentos > [DC] API - Investimentos - Títulos do Tesouro Direto > Histórico de Especificações - [DC] Títulos do Tesouro Direto > v1.0.0 - Títulos do Tesouro Direto"
historico: true
---

# Changelog - Títulos do Tesouro Direto - v1.0.0

**▸ GET /investments**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/links/properties | Adicionado - "last" |

**▸ GET /investments/{investmentId}**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/items/remuneration/postFixedIndexerPercentage | Adicionado - "minLength" |
| get/responses/200/data/items/remuneration/preFixedRate | Adicionado - "minLength" |

**▸ GET /investments/{investmentId}/balances**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/items/blockedBalance | Descrição |

**▸ GET /investments/{investmentId}/transactions**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/items/remunerationTransactionRate | Adicionado - "minLength" |

**▸ GET /investments/{investmentId}/transactions-current**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/items/remunerationTransactionRate | Adicionado - "minLength" |
