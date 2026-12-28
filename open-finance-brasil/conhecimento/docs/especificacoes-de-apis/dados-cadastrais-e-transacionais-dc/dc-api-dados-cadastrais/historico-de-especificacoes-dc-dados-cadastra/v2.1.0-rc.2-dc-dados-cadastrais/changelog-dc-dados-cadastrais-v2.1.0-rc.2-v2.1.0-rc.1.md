---
id: "492175561"
titulo: "Changelog - [DC] Dados Cadastrais - v2.1.0-rc.2 - v2.1.0-rc.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/492175561/Changelog+-+DC+Dados+Cadastrais+-+v2.1.0-rc.2+-+v2.1.0-rc.1"
atualizado: "2024-07-18"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Dados Cadastrais > Histórico de Especificações - [DC] Dados Cadastrais > v2.1.0-rc.2 - [DC] Dados Cadastrais"
historico: true
---

# Changelog - [DC] Dados Cadastrais - v2.1.0-rc.2 - v2.1.0-rc.1

[Changelog - [DC] Dados C…](changelog-dc-dados-cadastrais-v2.1.0-rc.2-v2.1.0-rc.1.md)

## GET /personal/identifications

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/contacts/emails/items/email | Removido - "pattern" | Remoção | ^[a-z0-9.!#$&'*+\/=?^_`{\|}~-]+@[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?(?:\.[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?)*$ |  |
| get/responses/200/data/items/contacts/emails/items/email | Adicionado - "format" | Adição |  | email |

## GET /business/identifications

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/contacts/emails/items/email | Removido - "pattern" | Remoção | ^[a-z0-9.!#$&'*+\/=?^_`{\|}~-]+@[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?(?:\.[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?)*$ |  |
| get/responses/200/data/items/contacts/emails/items/email | Adicionado - "format" | Adição |  | email |
