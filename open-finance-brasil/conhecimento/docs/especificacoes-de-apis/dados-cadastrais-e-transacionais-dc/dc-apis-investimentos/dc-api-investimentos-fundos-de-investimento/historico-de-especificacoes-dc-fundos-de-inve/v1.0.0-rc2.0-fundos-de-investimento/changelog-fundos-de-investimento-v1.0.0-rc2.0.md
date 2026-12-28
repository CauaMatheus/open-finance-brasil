---
id: "124257083"
titulo: "Changelog - Fundos de Investimento - v1.0.0-rc2.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/124257083/Changelog+-+Fundos+de+Investimento+-+v1.0.0-rc2.0"
atualizado: "2023-06-14"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs - Investimentos > [DC] API - Investimentos - Fundos de Investimento > Histórico de Especificações - [DC] Fundos de Investimento > v1.0.0-rc2.0 - Fundos de Investimento"
historico: true
---

# Changelog - Fundos de Investimento - v1.0.0-rc2.0

Esta é a primeira versão da API e não há base de comparação com versões anteriores, motivo pelo qual a página de changelog está vazia.

**▸ GET /investments**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/parameters/page-size | description |
| get/parameters/page-size | minimum |

**▸ GET /investments/{investmentId}**

| **Campo** | **O que foi alterado?** |
|---|---|

**▸ GET /investments/{investmentId}/balances**

| **Campo** | **O que foi alterado?** |
|---|---|

**▸ GET /investments/{investmentId}/transactions**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/parameters/page-size | description |
| get/parameters/page-size | minimum |
| get/responses/200/data/items/properties | Removido - "transactionNetValue" |
| get/responses/200/data/items/transactionGrossValue | description |
| get/responses/200/data/items/transactionNetValue | description |
| get/responses/200/data/items/type | description |

**▸ GET /investments/{investmentId}/transactions-current**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/parameters/page-size | description |
| get/parameters/page-size | minimum |
| get/responses/200/data/items/properties | Removido - "transactionNetValue" |
| get/responses/200/data/items/transactionGrossValue | description |
| get/responses/200/data/items/transactionNetValue | description |
| get/responses/200/data/items/type | description |
