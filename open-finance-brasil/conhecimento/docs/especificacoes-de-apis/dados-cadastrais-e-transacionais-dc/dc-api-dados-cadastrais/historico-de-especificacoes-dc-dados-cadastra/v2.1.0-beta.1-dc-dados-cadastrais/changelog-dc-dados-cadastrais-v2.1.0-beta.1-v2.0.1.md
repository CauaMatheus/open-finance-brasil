---
id: "391217343"
titulo: "Changelog - [DC] Dados Cadastrais - v2.1.0-beta.1 - v2.0.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/391217343/Changelog+-+DC+Dados+Cadastrais+-+v2.1.0-beta.1+-+v2.0.1"
atualizado: "2024-05-09"
versao_pagina: 10
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Dados Cadastrais > Histórico de Especificações - [DC] Dados Cadastrais > v2.1.0-beta.1 - [DC] Dados Cadastrais"
historico: true
---

# Changelog - [DC] Dados Cadastrais - v2.1.0-beta.1 - v2.0.1

[ChangeLog - [DC] Dados C…](changelog-dc-dados-cadastrais-v2.1.0-beta.1-v2.0.1.md)

## GET /personal/identifications

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/contacts/emails/items/email | Alterado - "pattern" | Alteração | [\w\W\s]* | ^[a-z0-9.!#$&'*+\/=?^_`{\|}~-]+@[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?(?:\.[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?)*$ |

## GET /personal/qualifications

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## GET /personal/financial-relations

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/properties | Adicionado - "portabilitiesReceived" | Adição |  |  |
| get/responses/200/data/properties | Adicionado - "paychecksBankLink" | Adição |  |  |

## GET /business/identifications

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/contacts/emails/items/email | Alterado - "pattern" | Alteração | [\w\W\s]* | ^[a-z0-9.!#$&'*+\/=?^_`{\|}~-]+@[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?(?:\.[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?)*$ |

## GET /business/qualifications

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## GET /business/financial-relations

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
