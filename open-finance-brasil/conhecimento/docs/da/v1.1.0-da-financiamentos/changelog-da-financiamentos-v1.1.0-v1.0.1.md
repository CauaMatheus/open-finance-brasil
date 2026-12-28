---
id: "1719173558"
titulo: "Changelog - [DA] Financiamentos - v1.1.0 - v1.0.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1719173558/Changelog+-+DA+Financiamentos+-+v1.1.0+-+v1.0.1"
atualizado: "2026-04-17"
versao_pagina: 1
caminho: "Especificações de APIs > Dados Abertos - DA > [DA] API - Financiamentos > v1.1.0 - [DA] Financiamentos"
historico: false
---

# Changelog - [DA] Financiamentos - v1.1.0 - v1.0.1

## GET /business-financings

### response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/participant/cnpjNumber | Alterado - "pattern" | Alteração | ^\d{14}$ | ^[0-9A-Z]{12}[0-9]{2}$ |

## GET /personal-financings

### response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/participant/cnpjNumber | Alterado - "pattern" | Alteração | ^\d{14}$ | ^[0-9A-Z]{12}[0-9]{2}$ |
