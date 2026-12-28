---
id: "387514991"
titulo: "Changelog - [DC] Cartão de Crédito - v2.3.0 - v2.2.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/387514991/Changelog+-+DC+Cart+o+de+Cr+dito+-+v2.3.0+-+v2.2.1"
atualizado: "2024-05-03"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Cartão de Crédito > Histórico de Especificações - [DC] Cartão de Crédito > v2.3.0 - [DC] Cartão de Crédito"
historico: true
---

# Changelog - [DC] Cartão de Crédito - v2.3.0 - v2.2.1

[Changelog - [DC] Cartão …](changelog-dc-cartao-de-credito-v2.3.0-v2.2.1.md)

## GET /accounts/{creditCardAccountId}/limits

### Request

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/parameters | Removido - "pagination-key" | Remoção |  |  |

## GET /accounts/{creditCardAccountId}/transactions

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/billPostDate | Alterado - "description" | Alteração | Data em que a transação foi inserida na fatura | Data em que a transação foi inserida na fatura. Preencher o campo com a data dummy: 0001-01-01, apenas para os casos nos quais ain... |

## GET /accounts/{creditCardAccountId}/transactions-current

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/billPostDate | Alterado - "description" | Alteração | Data em que a transação foi inserida na fatura | Data em que a transação foi inserida na fatura. Preencher o campo com a data dummy: 0001-01-01, apenas para os casos nos quais ain... |
