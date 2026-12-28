---
id: "1436549594"
titulo: "Changelog - Webhook - v1.3.0 - v1.2.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1436549594/Changelog+-+Webhook+-+v1.3.0+-+v1.2.0"
atualizado: "2026-01-12"
versao_pagina: 2
caminho: "Especificações de APIs > Webhook > v1.3.0 - Webhook"
historico: false
---

# Changelog - Webhook - v1.3.0 - v1.2.0

[ChangeLog - Webhook - v1…](changelog-webhook-v1.3.0-v1.2.0.md)

[ChangeLog api_version__1…](changelog-webhook-v1.3.0-v1.2.0.md)

## Alterações na seção de orientações do swagger

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| /info | Alterado - "description" | Alteração | API de Webhook é responsável por notificar eventos definidos em cada uma das APIs que possuem a funcionalidade no Open Finance Bra... | API de Webhook é responsável por notificar eventos definidos em cada uma das APIs que possuem a funcionalidade no Open Finance Bra... |
| /info | Alterado - "version" | Alteração | 1.2.0 | 1.3.0 |

## POST /payments/{versionApi}/consents/{consentId}

### Request

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## POST /payments/{versionApi}/pix/payments/{paymentId}

### Request

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## POST /enrollments/{versionApi}/enrollments/{enrollmentId}

### Request

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| request/data/eventType | Adicionado campo “eventType” | Adição | - | - |
| header/x-authorisation-server-id | Adicionado cabeçalho “x-authorisation-server-id” | Adição | - | - |

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## POST /automatic-payments/{versionApi}/pix/recurring-payments/{recurringPaymentId}

### Request

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## POST /automatic-payments/{versionApi}/recurring-consents/{recurringConsentId}

### Request

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| request/data/eventType | Adicionado campo “eventType” | Adição | - | - |

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
