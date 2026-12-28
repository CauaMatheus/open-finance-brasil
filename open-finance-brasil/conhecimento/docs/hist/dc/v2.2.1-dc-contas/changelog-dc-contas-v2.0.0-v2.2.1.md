---
id: "347340981"
titulo: "Changelog - [DC] Contas - v2.0.0 - v2.2.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/347340981/Changelog+-+DC+Contas+-+v2.0.0+-+v2.2.1"
atualizado: "2024-03-22"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Contas > Histórico de Especificações - [DC] Contas > v2.2.1 - [DC] Contas"
historico: true
---

# Changelog - [DC] Contas - v2.0.0 - v2.2.1

[ChangeLog - [DC] Contas …](changelog-dc-contas-v2.0.0-v2.2.1.md)

## Alterações na seção de orientações do swagger

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## GET /accounts

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

### GET /accounts/{accountId}

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

### GET /accounts/{accountId}/balances

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

### GET /accounts/{accountId}/transactions

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/type | Alterado - "description" | Alteração | O campo deve classificar a transação em um dos tipos descritos. O transmissor deve classificar as transações disponíveis associando-a a um dos itens do Enum listado neste campo.<br>A opção OUTROS só deve ser utilizada para os casos em que de fato a transação compartilhada não possa ser classificada como um dos itens deste Enum. | O campo deve classificar a transação em um dos tipos descritos.<br>O transmissor deve classificar as transações disponíveis associando-a a um dos itens do Enum listado neste campo.<br>A opção OUTROS só deve ser utilizada para os casos em que de fato a transação compartilhada não possa ser classificada como um dos itens deste Enum.<br>Por exemplo no caso de recebimento de pensão alimentícia. |

### GET /accounts/{accountId}/transactions-curent

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/type | Alterado - "description" | Alteração | O campo deve classificar a transação em um dos tipos descritos. O transmissor deve classificar as transações disponíveis associando-a a um dos itens do Enum listado neste campo.<br>A opção OUTROS só deve ser utilizada para os casos em que de fato a transação compartilhada não possa ser classificada como um dos itens deste Enum. | O campo deve classificar a transação em um dos tipos descritos.<br>O transmissor deve classificar as transações disponíveis associando-a a um dos itens do Enum listado neste campo.<br>A opção OUTROS só deve ser utilizada para os casos em que de fato a transação compartilhada não possa ser classificada como um dos itens deste Enum.<br>Por exemplo no caso de recebimento de pensão alimentícia. |

### GET /accounts/{accountId}/overdraft-limits

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
