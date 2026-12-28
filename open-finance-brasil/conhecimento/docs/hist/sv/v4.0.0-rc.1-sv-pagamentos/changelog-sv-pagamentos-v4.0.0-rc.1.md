---
id: "264307162"
titulo: "Changelog - [SV] Pagamentos - v4.0.0-rc.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/264307162/Changelog+-+SV+Pagamentos+-+v4.0.0-rc.1"
atualizado: "2024-01-18"
versao_pagina: 3
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos > Histórico de Especificações - Pagamentos > v4.0.0-rc.1 – [SV] Pagamentos"
historico: true
---

# Changelog - [SV] Pagamentos - v4.0.0-rc.1

**▸ Alteração na parte de orientações dentro do swagger**

| **Campo** | **O que foi feito?** |
|---|---|
| Descrição da x-fapi-interaction-id | Alterado - descrição |
| Header | Alterado |
| Descrição da x-fapi-interaction-id | Adicionado - "example" |
| Descrição da x-fapi-interaction-id | Adicionado - "format” |
| Descrição da x-fapi-interaction-id | Alterado - “maxLength” |
| Descrição da x-fapi-interaction-id | Alterado - “pattern” |

**▸ POST /consents**

| **Campo** | **O que foi feito?** |
|---|---|
| 201/header/x-fapi-interaction-id | Adicionado - "description" |
| 201/header/x-fapi-interaction-id | Adicionado - "example" |
| 201/header/x-fapi-interaction-id | Adicionado - "format” |
| 201/header/x-fapi-interaction-id | Alterado - “maxLength” |
| 201/header/x-fapi-interaction-id | Alterado - “pattern” |

**▸ GET /consents/{consentId}**

| **Campo** | **O que foi feito?** |
|---|---|
| 200/header/x-fapi-interaction-id | Adicionado - "description" |
| 200/header/x-fapi-interaction-id | Adicionado - "example" |
| 200/header/x-fapi-interaction-id | Adicionado - "format” |
| 200/header/x-fapi-interaction-id | Alterado - “maxLength” |
| 200/header/x-fapi-interaction-id | Alterado - “pattern” |

**▸ POST /pix/payments**

| **Campo** | **O que foi feito?** |
|---|---|
| 201/header/x-fapi-interaction-id | Adicionado - "description" |
| 201/header/x-fapi-interaction-id | Adicionado - "example" |
| 201/header/x-fapi-interaction-id | Adicionado - "format” |
| 201/header/x-fapi-interaction-id | Alterado - “maxLength” |
| 201/header/x-fapi-interaction-id | Alterado - “pattern” |
| post/responses/201/links/self | description |

**▸ GET /pix/payments/{paymentId}**

| **Campo** | **O que foi feito?** |
|---|---|
| 200/header/x-fapi-interaction-id | Adicionado - "description" |
| 200/header/x-fapi-interaction-id | Adicionado - "example" |
| 200/header/x-fapi-interaction-id | Adicionado - "format” |
| 200/header/x-fapi-interaction-id | Alterado - “maxLength” |
| 200/header/x-fapi-interaction-id | Alterado - “pattern” |

**▸ PATCH pix/payments/{paymentId}/**

| **Campo** | **O que foi feito?** |
|---|---|
| 200/header/x-fapi-interaction-id | Adicionado - "description" |
| 200/header/x-fapi-interaction-id | Adicionado - "example" |
| 200/header/x-fapi-interaction-id | Adicionado - "format” |
| 200/header/x-fapi-interaction-id | Alterado - “maxLength” |
| 200/header/x-fapi-interaction-id | Alterado - “pattern” |

**▸ PATCH pix/payments/consents/{consentId}**

| **Campo** | **O que foi feito?** |
|---|---|
| 200/header/x-fapi-interaction-id | Adicionado - "description" |
| 200/header/x-fapi-interaction-id | Adicionado - "example" |
| 200/header/x-fapi-interaction-id | Adicionado - "format” |
| 200/header/x-fapi-interaction-id | Alterado - “maxLength” |
| 200/header/x-fapi-interaction-id | Alterado - “pattern” |
