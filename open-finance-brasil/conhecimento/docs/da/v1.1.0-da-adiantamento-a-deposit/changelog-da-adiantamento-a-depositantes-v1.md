---
id: "1719173653"
titulo: "Changelog - [DA] Adiantamento a Depositantes - v1.1.0 -v1.0.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1719173653/Changelog+-+DA+Adiantamento+a+Depositantes+-+v1.1.0+-v1.0.1"
atualizado: "2026-04-17"
versao_pagina: 1
caminho: "Especificações de APIs > Dados Abertos - DA > [DA] API - Adiantamento a Depositantes > v1.1.0 - [DA] Adiantamento a Depositantes"
historico: false
---

# Changelog - [DA] Adiantamento a Depositantes - v1.1.0 -v1.0.1

## GET /personals-unarranged-account-overdraft

### response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/participant/cnpjNumber | Alterado - "pattern" | Alteração | ^\d{14}$ | ^[0-9A-Z]{12}[0-9]{2}$ |

## GET /business-unarranged-account-overdraft

### response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/participant/cnpjNumber | Alterado - "pattern" | Alteração | ^\d{14}$ | ^[0-9A-Z]{12}[0-9]{2}$ |
