---
id: "175833275"
titulo: "Changelog - Consentimento - v2.2.0-beta.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/175833275/Changelog+-+Consentimento+-+v2.2.0-beta.1"
atualizado: "2023-09-18"
versao_pagina: 3
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Consentimento > Documentação Técnica - API Consentimento > Histórico de Especificações - [DC] Consentimento > v2.2.0-beta.1 - Consentimento"
historico: true
---

# Changelog - Consentimento - v2.2.0-beta.1

**▸ POST /consents**

| **Campo** | **O que foi feito?** |
|---|---|
| post/requestBody/data/expirationDateTime | description |
| post/responses/201/data/expirationDateTime | description |

**▸ GET /consents/{consentId}**

| **Campo** | **O que foi feito?** |
|---|---|
| get/responses/200/data/expirationDateTime | description |

**▸ DELETE /consents/{consentId}**

| **Campo** | **O que foi feito?** |
|---|---|

**▸ GET /consents/{consentId}/extends**

| **Campo** | **O que foi feito?** |
|---|---|
|  | criação do endpoint |

**▸ POST /consents/{consentId}/extends**

| **Campo** | **O que foi feito?** |
|---|---|
|  | criação do endpoint |
| post/responses/422/errors/items/code | description |
| post/responses/422/errors/items/code | example |
| post/responses/422/errors/items/code/enum | Adicionado - "DEPENDE_MULTIPLA_ALCADA" |
| post/responses/422/errors/items/code/enum | Removido - "DEPENDE_MULTIPLA_ALCADA_PF" |
| post/responses/422/errors/items/code/enum | Removido - "DEPENDE_MULTIPLA_ALCADA_PJ" |
