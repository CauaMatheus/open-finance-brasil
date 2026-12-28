---
id: "979206642"
titulo: "Changelog - [DC] Títulos do Tesouro Direto - v1.0.2 - v1.0.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/979206642/Changelog+-+DC+T+tulos+do+Tesouro+Direto+-+v1.0.2+-+v1.0.1"
atualizado: "2025-05-30"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs - Investimentos > [DC] API - Investimentos - Títulos do Tesouro Direto > Histórico de Especificações - [DC] Títulos do Tesouro Direto > v1.0.2 - [DC] Títulos do Tesouro Direto"
historico: true
---

# Changelog - [DC] Títulos do Tesouro Direto - v1.0.2 - v1.0.1

[Changelog - [DC] Títulos…](changelog-dc-titulos-do-tesouro-direto-v1.0.2-v1.0.1.md)

## GET /investments/{investmentId}/balances

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/quantity | Alterado - "pattern" | Alteração | ^\d{1,15}\.\d{2,8}$ | ^\d{1,15}\.\d{2,8}$ |
