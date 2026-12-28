---
id: "979566781"
titulo: "Changelog - [DC] Contas - v2.4.2 - v2.4.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/979566781/Changelog+-+DC+Contas+-+v2.4.2+-+v2.4.1"
atualizado: "2025-05-30"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Contas > Histórico de Especificações - [DC] Contas > v2.4.2 - [DC] Contas"
historico: true
---

# Changelog - [DC] Contas - v2.4.2 - v2.4.1

[Changelog - [DC] Contas …](changelog-dc-contas-v2.4.2-v2.4.1.md)

## GET /accounts/{accountId}/transactions

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/transactionName | Alterado - "description" | Alteração | Literal usada na instituição financeira para identificar a transação. A informação apresentada precisa ser a mesma utilizada nos c... | Literal usada na instituição financeira para identificar a transação. A informação apresentada precisa ser a mesma utilizada nos ... |
| get/responses/200/data/items/transactionName | Alterado - "example" | Alteração | TRANSFCWAR5TXHCX5I9IDBHML8082N8NEO30M6LNNG7ANAYIJYRM00ZBZPU8 | Transferencia Enviada Lima Santos |

## GET /accounts/{accountId}/transactions-current

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/transactionName | Alterado - "description" | Alteração | Literal usada na instituição financeira para identificar a transação. A informação apresentada precisa ser a mesma utilizada nos c... | Literal usada na instituição financeira para identificar a transação. A informação apresentada precisa ser a mesma utilizada nos ... |
| get/responses/200/data/items/transactionName | Alterado - "example" | Alteração | TRANSFCWAR5TXHCX5I9IDBHML8082N8NEO30M6LNNG7ANAYIJYRM00ZBZPU8 | Transferencia Enviada Lima Santos |
