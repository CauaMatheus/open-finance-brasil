---
id: "1378386007"
titulo: "Changelog - [DC] Consentimento - v3.3.1 - v3.3.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1378386007/Changelog+-+DC+Consentimento+-+v3.3.1+-+v3.3.0"
atualizado: "2025-12-15"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Consentimento > Documentação Técnica - API Consentimento > Histórico de Especificações - [DC] Consentimento > v3.3.1 - [DC] Consentimento"
historico: true
---

# Changelog - [DC] Consentimento - v3.3.1 - v3.3.0

[Changelog - [DC] Consent…](changelog-dc-consentimento-v3.3.1-v3.3.0.md)

## POST /consents

### Request

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| post/requestBody/data/expirationDateTime | Alterado - "description" | Alteração | Data e hora de expiração da permissão. Reflete a data limite de validade do consentimento. Uma string com data e hora conforme esp... | Data e hora de expiração da permissão. Reflete a data limite de validade do consentimento. Uma string com data e hora conforme esp... |

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| post/responses/201/data/expirationDateTime | Alterado - "description" | Alteração | Data e hora de expiração da permissão. Reflete a data limite de validade do consentimento. Uma string com data e hora conforme esp... | Data e hora de expiração da permissão. Reflete a data limite de validade do consentimento. Uma string com data e hora conforme esp... |

## POST /consents/{consentId}/extends

### Request

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| post/requestBody/data/expirationDateTime | Alterado - "description" | Alteração | Data e hora de expiração da permissão. Reflete a data limite de validade do consentimento. Uma string com data e hora conforme esp... | Data e hora de expiração da permissão. Reflete a data limite de validade do consentimento. Uma string com data e hora conforme esp... |

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| post/responses/201/data/expirationDateTime | Alterado - "description" | Alteração | Data e hora de expiração da permissão. Reflete a data limite de validade do consentimento. Uma string com data e hora conforme esp... | Data e hora de expiração da permissão. Reflete a data limite de validade do consentimento. Uma string com data e hora conforme esp... |
