---
id: "157418361"
titulo: "Changelog - Adiantamento a Depositantes - v2.1.0-rc.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/157418361/Changelog+-+Adiantamento+a+Depositantes+-+v2.1.0-rc.1"
atualizado: "2023-08-14"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs -  Operações de Crédito > [DC] API - Operações de Crédito -  Adiantamento a Depositantes > Histórico de Especificações - [DC] Adiantamento a Depositantes > v2.1.0-rc.1 - Adiantamento a Depositantes"
historico: true
---

# Changelog - Adiantamento a Depositantes - v2.1.0-rc.1

**▸ GET /contracts**

| **Campo** | **O que foi alterado?** |
|---|---|

**▸ GET /contracts/{contractId}**

| **Campo** | **O que foi alterado?** |
|---|---|
| /data/contractAmount | Mandatoriedade |
| /data/contractAmount | Descrição |

**▸ GET /contracts/{contractId}/payments**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/releases/paymentId | Mandatoriedade |
| get/responses/200/data/releases/paymentId | Descrição |

**▸ GET /contracts/{contractId}/sheduled-instalments**

| **Campo** | **O que foi alterado?** |
|---|---|

**▸ GET /contracts/{contractId}/warranties**

| **Campo** | **O que foi alterado?** |
|---|---|
| /data/currency | Mandatoriedade |
| /data/warrantAmount | Mandatoriedade |
