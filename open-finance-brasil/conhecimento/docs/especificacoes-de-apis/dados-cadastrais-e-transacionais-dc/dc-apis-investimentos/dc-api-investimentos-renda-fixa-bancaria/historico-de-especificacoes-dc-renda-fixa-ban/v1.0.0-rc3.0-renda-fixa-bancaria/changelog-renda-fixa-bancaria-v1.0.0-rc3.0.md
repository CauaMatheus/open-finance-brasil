---
id: "144900262"
titulo: "Changelog - Renda fixa Bancária - v1.0.0-rc3.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/144900262/Changelog+-+Renda+fixa+Banc+ria+-+v1.0.0-rc3.0"
atualizado: "2023-07-19"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs - Investimentos > [DC] API - Investimentos - Renda Fixa Bancária > Histórico de Especificações - [DC] Renda Fixa Bancária > v1.0.0-rc3.0 - Renda Fixa Bancária"
historico: true
---

# Changelog - Renda fixa Bancária - v1.0.0-rc3.0

**▸ GET /investments**

| **Campo** | **O que foi alterado?** |
|---|---|

**▸ GET /investments/{investmentId}**

| **Campo** | **O que foi alterado?** |
|---|---|

**▸ GET /investments/{investmentId}/balances**

| **Campo** | **O que foi alterado?** |
|---|---|
| get | Alterado - “description” |
| get/responses/200/data/blockedBalance | Alterado - “description” |
| get/responses/200/data/incomeTax | Alterado - “description” |

**▸ GET /investments/{investmentId}/transactions**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/transactionType | Descrição |

**▸ GET /investments/{investmentId}/transactions-current**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/transactionType | Descrição |
