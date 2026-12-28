---
id: "1719042326"
titulo: "Changelog - [DA] Investimentos - v1.1.0 - v1.0.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1719042326/Changelog+-+DA+Investimentos+-+v1.1.0+-+v1.0.1"
atualizado: "2026-04-17"
versao_pagina: 1
caminho: "Especificações de APIs > Dados Abertos - DA > [DA] API - Investimentos > v1.1.0 - [DA] Investimentos"
historico: false
---

# Changelog - [DA] Investimentos - v1.1.0 - v1.0.1

## GET /bank-fixed-incomes

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/issuerInstitutionCnpjNumber | Alterado - "pattern" | Alteração | ^\d{14}$ | ^[0-9A-Z]{12}[0-9]{2}$ |
| get/responses/200/data/items/participant/cnpjNumber | Alterado - "pattern" | Alteração | ^\d{14}$ | ^[0-9A-Z]{12}[0-9]{2}$ |

## GET /credit-fixed-incomes

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/participant/cnpjNumber | Alterado - "pattern" | Alteração | ^\d{14}$ | ^[0-9A-Z]{12}[0-9]{2}$ |

## GET /funds

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/admin/cnpjNumber | Alterado - "pattern" | Alteração | ^\d{14}$ | ^[0-9A-Z]{12}[0-9]{2}$ |
| get/responses/200/data/items/cnpjNumber | Alterado - "pattern" | Alteração | ^\d{14}$ | ^[0-9A-Z]{12}[0-9]{2}$ |
| get/responses/200/data/items/fundManager/cnpjNumber | Alterado - "pattern" | Alteração | ^\d{14}$ | ^[0-9A-Z]{12}[0-9]{2}$ |
| get/responses/200/data/items/participant/cnpjNumber | Alterado - "pattern" | Alteração | ^\d{14}$ | ^[0-9A-Z]{12}[0-9]{2}$ |

## GET /treasure-titles

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/participant/cnpjNumber | Alterado - "pattern" | Alteração | ^\d{14}$ | ^[0-9A-Z]{12}[0-9]{2}$ |

## GET /variable-incomes

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/participant/cnpjNumber | Alterado - "pattern" | Alteração | ^\d{14}$ | ^[0-9A-Z]{12}[0-9]{2}$ |
