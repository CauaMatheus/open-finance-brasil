---
id: "154731101"
titulo: "Changelog - Renda Variável - v1.0.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/154731101/Changelog+-+Renda+Vari+vel+-+v1.0.0"
atualizado: "2023-08-09"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs - Investimentos > [DC] API - Investimentos - Renda Variável > Histórico de Especificações - [DC] Renda Variável > v1.0.0 - Renda Variável"
historico: true
---

# Changelog - Renda Variável - v1.0.0

**▸ Alteração na parte de orientações dentro do swagger**

| **Campo** | **O que foi alterado?** |
|---|---|
| description | Alterado - “description“ |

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
| get/responses/200/data/type | Alterado - example |

**▸ GET /investments/{investmentId}/transactions-current**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/type | Alterado - example |

**▸ GET /broker-notes/{brokerNoteId}**

| **Campo** | **O que foi alterado?** |
|---|---|
|  | Alterado - nome do endpoint |
|  | Removido - InvestimentId |
| get/responses/200/data/taxes | Alterado - description |
