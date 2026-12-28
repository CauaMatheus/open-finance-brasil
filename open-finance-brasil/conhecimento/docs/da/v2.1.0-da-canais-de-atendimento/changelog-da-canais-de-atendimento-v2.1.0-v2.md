---
id: "1719042128"
titulo: "Changelog - [DA] Canais de Atendimento - v2.1.0 - v2.0.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1719042128/Changelog+-+DA+Canais+de+Atendimento+-+v2.1.0+-+v2.0.1"
atualizado: "2026-04-17"
versao_pagina: 1
caminho: "Especificações de APIs > Dados Abertos - DA > [DA] API - Canais de Atendimento > v2.1.0 - [DA] Canais de Atendimento"
historico: false
---

# Changelog - [DA] Canais de Atendimento - v2.1.0 - v2.0.1

## GET /banking-agents

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/bankingAgents/items/contractors/items/cnpjNumber | Alterado - "pattern" | Alteração | ^\d{14}$ | ^[0-9A-Z]{12}[0-9]{2}$ |
| get/responses/200/data/items/bankingAgents/items/identification/cnpjNumber | Alterado - "pattern" | Alteração | ^\d{14}$ | ^[0-9A-Z]{12}[0-9]{2}$ |
| get/responses/200/data/items/participant/cnpjNumber | Alterado - "pattern" | Alteração | ^\d{14}$ | ^[0-9A-Z]{12}[0-9]{2}$ |

## GET /branches

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/participant/cnpjNumber | Alterado - "pattern" | Alteração | ^\d{14}$ | ^[0-9A-Z]{12}[0-9]{2}$ |

## GET /electronic-channels

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/participant/cnpjNumber | Alterado - "pattern" | Alteração | ^\d{14}$ | ^[0-9A-Z]{12}[0-9]{2}$ |

## GET /phone-channels

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/participant/cnpjNumber | Alterado - "pattern" | Alteração | ^\d{14}$ | ^[0-9A-Z]{12}[0-9]{2}$ |

## GET /shared-automated-teller-machines

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/participant/cnpjNumber | Alterado - "pattern" | Alteração | ^\d{14}$ | ^[0-9A-Z]{12}[0-9]{2}$ |
