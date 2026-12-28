---
id: "245760260"
titulo: "Changelog - [DC] Cartão de Crédito - v2.2.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/245760260/Changelog+-+DC+Cart+o+de+Cr+dito+-+v2.2.0"
atualizado: "2023-12-22"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Cartão de Crédito > Histórico de Especificações - [DC] Cartão de Crédito > v2.2.0 - [DC] Cartão de Crédito"
historico: true
---

# Changelog - [DC] Cartão de Crédito - v2.2.0

**▸ Alteração na parte de orientações dentro do swagger**

| **Campo** | **O que foi alterado?** |
|---|---|

**▸ GET /accounts**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/parameters/x-fapi-interaction-id | description |
| get/parameters/x-fapi-interaction-id | Adicionado - "example" |
| get/parameters/x-fapi-interaction-id | Adicionado - "format" |
| get/parameters/x-fapi-interaction-id | maxLength |
| get/parameters/x-fapi-interaction-id | pattern |
| get/parameters/x-fapi-interaction-id | required |
| get/responses/200/headers/x-fapi-interaction-id | description |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "description" |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "example" |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "format" |
| get/responses/200/headers/x-fapi-interaction-id | maxLength |
| get/responses/200/headers/x-fapi-interaction-id | pattern |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "required" |

**▸ GET /accounts/{creditCardAccountId}**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/parameters/x-fapi-interaction-id | description |
| get/parameters/x-fapi-interaction-id | Adicionado - "example" |
| get/parameters/x-fapi-interaction-id | Adicionado - "format" |
| get/parameters/x-fapi-interaction-id | maxLength |
| get/parameters/x-fapi-interaction-id | pattern |
| get/parameters/x-fapi-interaction-id | required |
| get/responses/200/headers/x-fapi-interaction-id | description |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "description" |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "example" |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "format" |
| get/responses/200/headers/x-fapi-interaction-id | maxLength |
| get/responses/200/headers/x-fapi-interaction-id | pattern |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "required" |

**▸ GET /accounts/{creditCardAccountId}/bills**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/parameters/x-fapi-interaction-id | description |
| get/parameters/x-fapi-interaction-id | Adicionado - "example" |
| get/parameters/x-fapi-interaction-id | Adicionado - "format" |
| get/parameters/x-fapi-interaction-id | maxLength |
| get/parameters/x-fapi-interaction-id | pattern |
| get/parameters/x-fapi-interaction-id | required |
| get/responses/200/headers/x-fapi-interaction-id | description |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "description" |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "example" |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "format" |
| get/responses/200/headers/x-fapi-interaction-id | maxLength |
| get/responses/200/headers/x-fapi-interaction-id | pattern |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "required" |

**▸ GET /accounts/{creditCardAccountId}/bills/{billId}/transactions**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/items/properties | Removido - "transactionDate" |
| get/responses/200/data/items/transactionDateTime | description |
| get/parameters/x-fapi-interaction-id | description |
| get/parameters/x-fapi-interaction-id | Adicionado - "example" |
| get/parameters/x-fapi-interaction-id | Adicionado - "format" |
| get/parameters/x-fapi-interaction-id | maxLength |
| get/parameters/x-fapi-interaction-id | pattern |
| get/parameters/x-fapi-interaction-id | required |
| get/responses/200/headers/x-fapi-interaction-id | description |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "description" |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "example" |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "format" |
| get/responses/200/headers/x-fapi-interaction-id | maxLength |
| get/responses/200/headers/x-fapi-interaction-id | pattern |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "required" |

**▸ GET /accounts/{creditCardAccountId}/limits**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/parameters/x-fapi-interaction-id | description |
| get/parameters/x-fapi-interaction-id | Adicionado - "example" |
| get/parameters/x-fapi-interaction-id | Adicionado - "format" |
| get/parameters/x-fapi-interaction-id | maxLength |
| get/parameters/x-fapi-interaction-id | pattern |
| get/parameters/x-fapi-interaction-id | required |
| get/responses/200/headers/x-fapi-interaction-id | description |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "description" |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "example" |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "format" |
| get/responses/200/headers/x-fapi-interaction-id | maxLength |
| get/responses/200/headers/x-fapi-interaction-id | pattern |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "required" |

**▸ GET /accounts/{creditCardAccountId}/transactions**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/items/properties | Removido - "transactionDate" |
| get/responses/200/data/items/transactionDateTime | description |
| get/parameters/x-fapi-interaction-id | description |
| get/parameters/x-fapi-interaction-id | Adicionado - "example" |
| get/parameters/x-fapi-interaction-id | Adicionado - "format" |
| get/parameters/x-fapi-interaction-id | maxLength |
| get/parameters/x-fapi-interaction-id | pattern |
| get/parameters/x-fapi-interaction-id | required |
| get/responses/200/headers/x-fapi-interaction-id | description |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "description" |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "example" |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "format" |
| get/responses/200/headers/x-fapi-interaction-id | maxLength |
| get/responses/200/headers/x-fapi-interaction-id | pattern |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "required" |

**▸ GET /accounts/{creditCardAccountId}/transactions-current**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/items/properties | Removido - "transactionDate" |
| get/responses/200/data/items/transactionDateTime | description |
| get/parameters/x-fapi-interaction-id | description |
| get/parameters/x-fapi-interaction-id | Adicionado - "example" |
| get/parameters/x-fapi-interaction-id | Adicionado - "format" |
| get/parameters/x-fapi-interaction-id | maxLength |
| get/parameters/x-fapi-interaction-id | pattern |
| get/parameters/x-fapi-interaction-id | required |
| get/responses/200/headers/x-fapi-interaction-id | description |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "description" |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "example" |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "format" |
| get/responses/200/headers/x-fapi-interaction-id | maxLength |
| get/responses/200/headers/x-fapi-interaction-id | pattern |
| get/responses/200/headers/x-fapi-interaction-id | Adicionado - "required" |
