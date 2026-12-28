---
id: "414941552"
titulo: "Changelog - [DA] Seguros - v2.0.0 - v2.0.0-rc.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/414941552/Changelog+-+DA+Seguros+-+v2.0.0+-+v2.0.0-rc.1"
atualizado: "2024-05-22"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Abertos - DA > [DA] API - Seguros > Histórico de Especificações - [DA] Seguros > v2.0.0 - [DA] Seguros"
historico: true
---

# Changelog - [DA] Seguros - v2.0.0 - v2.0.0-rc.1

[ChangeLog - [DA] Seguros…](changelog-da-seguros-v2.0.0-v2.0.0-rc.1.md)

## GET /personals

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/participant/urlComplementaryList | Removido - "pattern" | Remoção | ^((https?:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*))$ |  |
| get/responses/200/data/items/participant/urlComplementaryList | Adicionado - "format" | Adição |  | url |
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
