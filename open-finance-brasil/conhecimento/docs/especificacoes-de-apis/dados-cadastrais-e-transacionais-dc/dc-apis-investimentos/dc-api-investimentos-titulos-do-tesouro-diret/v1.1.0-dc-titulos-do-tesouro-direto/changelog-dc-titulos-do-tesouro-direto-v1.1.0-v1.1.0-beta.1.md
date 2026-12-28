---
id: "1394933985"
titulo: "Changelog - [DC] Títulos do Tesouro Direto - v1.1.0 - v1.1.0-beta.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1394933985/Changelog+-+DC+T+tulos+do+Tesouro+Direto+-+v1.1.0+-+v1.1.0-beta.1"
atualizado: "2025-12-19"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs - Investimentos > [DC] API - Investimentos - Títulos do Tesouro Direto > v1.1.0 - [DC] Títulos do Tesouro Direto"
historico: false
---

# Changelog - [DC] Títulos do Tesouro Direto - v1.1.0 - v1.1.0-beta.1

[Changelog - [DC] Títulos…](changelog-dc-titulos-do-tesouro-direto-v1.1.0-v1.1.0-beta.1.md)

## GET /investments/{investmentId}

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/remuneration/postFixedIndexerPercentage | Alterado - "maxLength" | Alteração | 9 | 10 |
| get/responses/200/data/remuneration/postFixedIndexerPercentage | Alterado - "pattern" | Alteração | ^-?\d{1}\.\d{6}$ | ^-?\d{1,2}\.\d{6}$ |

## GET /investments/{investmentId}/balances

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/grossAmount | Alterado - "description" | Alteração | Valor do investimento anterior à dedução de impostos, taxas e tarifas (se houver), atualizado (a mercado) na data de referência. | Valor do investimento anterior à dedução de impostos, taxas e tarifas (se houver), atualizado (a mercado) na data de referência. I... |
| get/responses/200/data/netAmount | Alterado - "description" | Alteração | Valor do investimento posterior a dedução de impostos, taxas e tarifas (se houver), atualizado (a mercado) na data de referência. | Valor do investimento posterior a dedução de impostos, taxas e tarifas (se houver), atualizado (a mercado) na data de referência. ... |
