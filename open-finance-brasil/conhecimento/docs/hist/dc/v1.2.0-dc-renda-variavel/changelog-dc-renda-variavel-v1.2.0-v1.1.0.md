---
id: "492208549"
titulo: "Changelog - [DC] Renda Variável - v1.2.0 - v1.1.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/492208549/Changelog+-+DC+Renda+Vari+vel+-+v1.2.0+-+v1.1.0"
atualizado: "2024-07-18"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs - Investimentos > [DC] API - Investimentos - Renda Variável > Histórico de Especificações - [DC] Renda Variável > v1.2.0 - [DC] Renda Variável"
historico: true
---

# Changelog - [DC] Renda Variável - v1.2.0 - v1.1.0

[Changelog - [DC] Renda V…](changelog-dc-renda-variavel-v1.2.0-v1.1.0.md)

## GET /investments

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/links/first | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/first | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/last | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/last | Alterado - "description" | Alteração | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta. | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| get/responses/200/links/last | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%.\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/next | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/next | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/prev | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/prev | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/self | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/self | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |

## GET /investments/{investmentId}

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/links/first | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/first | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/last | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/last | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/next | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/next | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/prev | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/prev | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/self | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/self | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |

## GET /investments/{investmentId}/balances

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data | Adicionado - "minItems" | Adição |  | 1 |
| get/responses/200/data | Adicionado - "maxItems" | Adição |  | 1 |
| get/responses/200/links/first | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/first | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/last | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/last | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/next | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/next | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/prev | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/prev | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/self | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/self | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |

## GET /investments/{investmentId}/transactions

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/links/first | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/first | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/next | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/next | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/prev | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/prev | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/self | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/self | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |

## GET /investments/{investmentId}/transactions-current

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/links/first | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/first | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/next | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/next | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/prev | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/prev | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/self | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/self | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |

## GET /broker-notes/{brokerNoteId}

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/links/first | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/first | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/last | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/last | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/next | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/next | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/prev | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/prev | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/self | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/self | Removido - "pattern" | Remoção | ^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
