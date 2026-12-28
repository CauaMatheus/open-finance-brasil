---
id: "1115783593"
titulo: "Changelog - [DC] Recursos - v3.1.0-beta.1 - v3.0.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1115783593/Changelog+-+DC+Recursos+-+v3.1.0-beta.1+-+v3.0.0"
atualizado: "2025-09-08"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Recursos > Histórico de Especificações -  [DC] Recursos > v3.1.0-beta.1 - [DC] Recursos"
historico: true
---

# Changelog - [DC] Recursos - v3.1.0-beta.1 - v3.0.0

[Changelog - [DC] Recurso…](changelog-dc-recursos-v3.1.0-beta.1-v3.0.0.md)

## GET /resources

### Request

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/parameters/x-customer-user-agent | Alterado - "pattern" | Alteração | [\w\W\s]* | ^[^\s](.*[^\s])?$ |
| get/parameters/x-customer-user-agent | Alterado - "maxLength" | Alteração | 100 | 255 |
| get/parameters/x-fapi-customer-ip-address | Alterado - "pattern" | Alteração | [\w\W\s]* | ^[^\s](.*[^\s])?$ |
| get/parameters/x-fapi-customer-ip-address | Alterado - "maxLength" | Alteração | 100 | 255 |

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses | Adicionado - "422" | Adição |  |  |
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
| get/responses/200/headers | Adicionado - "x-v" | Adição |  |  |
| get/responses/202/headers | Adicionado - "x-v" | Adição |  |  |
