---
id: "1165623734"
titulo: "Changelog - [SV] Pagamentos - v4.0.1 - v4.0.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1165623734/Changelog+-+SV+Pagamentos+-+v4.0.1+-+v4.0.0"
atualizado: "2025-10-10"
versao_pagina: 2
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos > Histórico de Especificações - Pagamentos > v4.0.1 - [SV] Pagamentos"
historico: true
---

# Changelog - [SV] Pagamentos - v4.0.1 - v4.0.0

[Changelog - [SV] Pagamen…](changelog-sv-pagamentos-v4.0.1-v4.0.0.md)

## Alterações na seção de orientações do swagger

| **Campo** | **Antes** | **Depois** |
|---|---|---|
| version | 4.0.0 | 4.0.1 |

## POST /consents

### Request

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| post/request/body/data/creditor/name | maxLength | Alteração | 120 | 150 |

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| post/responses/201/body/data/creditor/name | maxLength | Alteração | 120 | 150 |

## GET /consents/{consentId}

### Request

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| post/responses/201/body/data/creditor/name | maxLength | Alteração | 120 | 150 |

## POST /pix/payments

### Request

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## GET /pix/payments/{paymentId}

### Request

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## PATCH pix/payments/{paymentId}

### Request

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## PATCH pix/payments/consents/{consentId}

### Request

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
