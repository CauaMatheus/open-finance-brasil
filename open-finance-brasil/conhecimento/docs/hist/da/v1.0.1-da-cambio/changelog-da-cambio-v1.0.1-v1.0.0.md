---
id: "619348253"
titulo: "Changelog - [DA] Câmbio - v1.0.1 - v1.0.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/619348253/Changelog+-+DA+C+mbio+-+v1.0.1+-+v1.0.0"
atualizado: "2024-10-04"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Abertos - DA > [DA] API - Câmbio > Histórico de Especificações - [DA] Câmbio > v1.0.1 - [DA] Câmbio"
historico: true
---

# Changelog - [DA] Câmbio - v1.0.1 - v1.0.0

[Changelog - [DA] Câmbio …](changelog-da-cambio-v1.0.1-v1.0.0.md)

## GET /online-rates

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/links/first | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/first | Removido - "pattern" | Remoção | ^(https?:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/last | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/last | Removido - "pattern" | Remoção | ^(https?:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/next | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/next | Removido - "pattern" | Remoção | ^(https?:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/prev | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/prev | Removido - "pattern" | Remoção | ^(https?:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/self | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/self | Removido - "pattern" | Remoção | ^(https?:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/data[]/participant/urlComplementaryList​ | Adicionado - "format" | Adição |  | url |
| get/responses/200/data[]/participant/urlComplementaryList​ | Removido - "pattern" | Remoção | ^(https?:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |

## GET /vet-values

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/links/first | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/first | Removido - "pattern" | Remoção | ^(https?:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/last | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/last | Removido - "pattern" | Remoção | ^(https?:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/next | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/next | Removido - "pattern" | Remoção | ^(https?:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/prev | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/prev | Removido - "pattern" | Remoção | ^(https?:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/links/self | Alterado - "format" | Alteração | uri | url |
| get/responses/200/links/self | Removido - "pattern" | Remoção | ^(https?:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
| get/responses/200/data[]/participant/urlComplementaryList​ | Adicionado - "format" | Adição |  | url |
| get/responses/200/data[]/participant/urlComplementaryList​ | Removido - "pattern" | Remoção | ^(https?:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$ |  |
