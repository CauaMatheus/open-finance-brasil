---
id: "242123127"
titulo: "Changelog - Comum (Discovery) - v2.0.0-beta.2"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/242123127/Changelog+-+Comum+Discovery+-+v2.0.0-beta.2"
atualizado: "2023-12-19"
versao_pagina: 2
caminho: "Especificações de APIs > Relatórios e Métricas > API Comum (Discovery) > Histórico de Especificações -  API Comum > v2.0.0-beta.2 - API Comum (Discovery)"
historico: true
---

# Changelog - Comum (Discovery) - v2.0.0-beta.2

**▸ Alteração na parte de orientações dentro do swagger**

| **Campo** | **O que foi alterado?** |
|---|---|
| servers | url |

**▸ GET /status**

| **Campo** | **O que foi alterado?** |
|---|---|
| get | description |
| get | summary |
| get/responses/200 | description |
| get/responses/200/data/status/items/code | description |
| get/responses/200/data/status/items/explanation | pattern |
| get/responses/200/data/status/items/unavailableEndpoints | example |
| get/responses/200/links/first | example |
| get/responses/200/links/last | example |
| get/responses/200/links/next | Adicionado - "example" |
| get/responses/200/links/prev | Adicionado - "example" |
| get/responses/200/links/self | example |

**▸ GET /outages**

| **Campo** | **O que foi alterado?** |
|---|---|
| get/responses/200/data/items | Adicionado - "type" |
| get/responses/200/data/items/duration | Adicionado - "pattern" |
| get/responses/200/data/items/explanation | description |
| get/responses/200/data/items/explanation | Adicionado - "pattern" |
| get/responses/200/data/items/outageTime | Adicionado - "pattern" |
| get/responses/200/links/first | example |
| get/responses/200/links/last | example |
| get/responses/200/links/next | Adicionado - "example" |
| get/responses/200/links/prev | Adicionado - "example" |
| get/responses/200/links/self | example |
