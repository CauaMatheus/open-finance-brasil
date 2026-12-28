---
id: "1394901401"
titulo: "Changelog - [DC] Renda Variável - v1.3.0 - v1.3.0-beta.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1394901401/Changelog+-+DC+Renda+Vari+vel+-+v1.3.0+-+v1.3.0-beta.1"
atualizado: "2025-12-19"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs - Investimentos > [DC] API - Investimentos - Renda Variável > v1.3.0 - [DC] Renda Variável"
historico: false
---

# Changelog - [DC] Renda Variável - v1.3.0 - v1.3.0-beta.1

[Changelog - [DC] Renda V…](changelog-dc-renda-variavel-v1.3.0-v1.3.0-beta.1.md)

## Alterações na seção de orientações do swagger

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| /info | Alterado - "description" | Alteração | API de informações de operações de Renda Variável Open Finance Brasil – Fase 4. API que retorna informações de operações de inves... | API de informações de operações de Renda Variável Open Finance Brasil – Fase 4. API que retorna informações de operações de inves... |

## GET /investments/{investmentId}/transactions-current

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/brokerNoteId | Alterado - "description" | Alteração | Identifica de forma única o relacionamento do cliente com o produto para cada número de nota de negociação, mantendo as regras de ... | Identifica de forma única o relacionamento do cliente com o produto para cada número de nota de negociação (`brokerNoteNumber`), m... |

## GET /investments/{investmentId}/transactions

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/brokerNoteId | Alterado - "description" | Alteração | Identifica de forma única o relacionamento do cliente com o produto para cada número de nota de negociação, mantendo as regras de ... | Identifica de forma única o relacionamento do cliente com o produto para cada número de nota de negociação (`brokerNoteNumber`), m... |
