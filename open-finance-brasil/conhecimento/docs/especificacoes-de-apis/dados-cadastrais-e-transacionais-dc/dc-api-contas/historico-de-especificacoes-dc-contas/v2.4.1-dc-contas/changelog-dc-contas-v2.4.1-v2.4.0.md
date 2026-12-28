---
id: "578584760"
titulo: "Changelog - [DC] Contas - v2.4.1 - v2.4.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/578584760/Changelog+-+DC+Contas+-+v2.4.1+-+v2.4.0"
atualizado: "2024-09-13"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Contas > Histórico de Especificações - [DC] Contas > v2.4.1 - [DC] Contas"
historico: true
---

# Changelog - [DC] Contas - v2.4.1 - v2.4.0

[ChangeLog - [DC] Contas …](changelog-dc-contas-v2.4.1-v2.4.0.md)

## GET /accounts

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## GET /accounts/{accountId}

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## GET /accounts{accountId}/balances

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## GET /accounts/{accountId}/transactions

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/transactionName | Alterado - "description" | Alteração | Literal usada na instituição financeira para identificar a transação. A informação apresentada precisa ser a mesma utilizada nos canais eletrônicos da instituição (extrato). | Literal usada na instituição financeira para identificar a transação. A informação apresentada precisa ser a mesma utilizada nos canais eletrônicos da instituição (extrato). Em casos onde a descrição da transação é apresentada com múltiplas linhas, todas as linhas devem ser enviadas (concatenadas) neste atributo, não sendo obrigatória a concatenação das informações já enviadas em outros atributos (ex: valor, data) do mesmo endpoint. |

## GET /accounts/{accountId}/transactions-current

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/transactionName | Alterado - "description" | Alteração | Literal usada na instituição financeira para identificar a transação. A informação apresentada precisa ser a mesma utilizada nos canais eletrônicos da instituição (extrato). | Literal usada na instituição financeira para identificar a transação. A informação apresentada precisa ser a mesma utilizada nos canais eletrônicos da instituição (extrato). Em casos onde a descrição da transação é apresentada com múltiplas linhas, todas as linhas devem ser enviadas (concatenadas) neste atributo, não sendo obrigatória a concatenação das informações já enviadas em outros atributos (ex: valor, data) do mesmo endpoint. |

## GET /accounts/{accountId}/overdraft-limits

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
