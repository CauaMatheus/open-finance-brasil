---
id: "450625744"
titulo: "Changelog - [DC] Cartão de Crédito - v2.3.1 - v2.3.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/450625744/Changelog+-+DC+Cart+o+de+Cr+dito+-+v2.3.1+-+v2.3.0"
atualizado: "2024-06-17"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Cartão de Crédito > Histórico de Especificações - [DC] Cartão de Crédito > v2.3.1 - [DC] Cartão de Crédito"
historico: true
---

# Changelog - [DC] Cartão de Crédito - v2.3.1 - v2.3.0

[ChangeLog - [DC] Cartão …](changelog-dc-cartao-de-credito-v2.3.1-v2.3.0.md)

## GET /accounts

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## GET /accounts/{creditCardAccountId}

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## GET /accounts/{creditCardAccountId}/bills

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## GET /accounts/{creditCardAccountId}/bills/{billsId}/transactions

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/properties | Removido obrigatoriedade no campo 'transactionDate' | Remoção | required |  |

## GET /accounts/{creditCardAccountId}/limits

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## GET /accounts/{creditCardAccountId}/transactions

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/properties | Removido obrigatoriedade no campo 'transactionDate' | Remoção | required |  |

## GET /accounts/{creditCardAccountId}/transactions-current

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/properties | Removido obrigatoriedade no campo 'transactionDate' | Remoção | required |  |
