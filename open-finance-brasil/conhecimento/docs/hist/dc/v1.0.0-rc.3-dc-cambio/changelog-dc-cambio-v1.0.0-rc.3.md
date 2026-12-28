---
id: "234226028"
titulo: "Changelog - [DC] Câmbio - v1.0.0-rc.3"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/234226028/Changelog+-+DC+C+mbio+-+v1.0.0-rc.3"
atualizado: "2023-12-07"
versao_pagina: 3
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Câmbio > Histórico de Especificações - [DC] Câmbio > v1.0.0-rc.3 - [DC] Câmbio"
historico: true
---

# Changelog - [DC] Câmbio - v1.0.0-rc.3

**▸ GET /operations**

| **Campo** | **O que foi alterado?** |
|---|---|

**▸ GET /operations/{investmentId}**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/links/properties | Removido - "first" |
| get/responses/200/links/properties | Removido - "last" |
| get/responses/200/links/properties | Removido - "next" |
| get/responses/200/links/properties | Removido - "prev" |
| get/responses/200/data/properties | Adicionado - "foreignPartie" |
| get/responses/200/data/foreignPartieCountryCode | description |
| get/responses/200/data/foreignPartieCountryCode | Mandatoriedade |
| get/responses/200/data/foreignPartieCountryCode | Movido para - "get/responses/200/data/foreignPartie/items" |
| get/responses/200/data/foreignPartieName | description |
| get/responses/200/data/foreignPartieName | Mandatoriedade |
| get/responses/200/data/foreignPartieName | Movido para - "get/responses/200/data/foreignPartie/items" |
| get/responses/200/data/relationshipCode | description |
| get/responses/200/data/relationshipCode | Mandatoriedade |
| get/responses/200/data/relationshipCode | Movido para - "get/responses/200/data/foreignPartie/items" |

**▸ GET /operations/{operationId}/events**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/properties | Adicionado - "foreignPartie" |
| get/responses/200/data/foreignPartieCountryCode | description |
| get/responses/200/data/foreignPartieCountryCode | Mandatoriedade |
| get/responses/200/data/foreignPartieCountryCode | Movido para - "get/responses/200/data/foreignPartie/items" |
| get/responses/200/data/foreignPartieName | description |
| get/responses/200/data/foreignPartieName | Mandatoriedade |
| get/responses/200/data/foreignPartieName | Movido para - "get/responses/200/data/foreignPartie/items" |
| get/responses/200/data/relationshipCode | description |
| get/responses/200/data/relationshipCode | Mandatoriedade |
| get/responses/200/data/relationshipCode | Movido para - "get/responses/200/data/foreignPartie/items" |
