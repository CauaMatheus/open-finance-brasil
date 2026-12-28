---
id: "1719042684"
titulo: "Changelog - [DA] Direitos Creditórios Descontados​ - v1.1.0 - v1.0.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1719042684/Changelog+-+DA+Direitos+Credit+rios+Descontados+-+v1.1.0+-+v1.0.1"
atualizado: "2026-04-17"
versao_pagina: 1
caminho: "Especificações de APIs > Dados Abertos - DA > [DA] API - Direitos Creditórios Descontados​ > v1.1.0 - [DA] Direitos Creditórios Descontados​"
historico: false
---

# Changelog - [DA] Direitos Creditórios Descontados​ - v1.1.0 - v1.0.1

## GET /personals-invoice-financings

### response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/participant/cnpjNumber | Alterado - "pattern" | Alteração | ^\d{14}$ | ^[0-9A-Z]{12}[0-9]{2}$ |

## GET /business-invoice-financings

### response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/participant/cnpjNumber | Alterado - "pattern" | Alteração | ^\d{14}$ | ^[0-9A-Z]{12}[0-9]{2}$ |
