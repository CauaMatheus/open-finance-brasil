---
id: "277413986"
titulo: "Changelog - [DC] Consentimento - v3.0.0-rc.1 - v3.0.0-beta.3"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/277413986/Changelog+-+DC+Consentimento+-+v3.0.0-rc.1+-+v3.0.0-beta.3"
atualizado: "2024-01-31"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Consentimento > Documentação Técnica - API Consentimento > Histórico de Especificações - [DC] Consentimento > v3.0.0-rc.1 - [DC] Consentimento"
historico: true
---

# Changelog - [DC] Consentimento - v3.0.0-rc.1 - v3.0.0-beta.3

[Changelog - [DC] Consent…](changelog-dc-consentimento-v3.0.0-rc.1-v3.0.0-beta.3.md)

## GET /consents/{consentId}/extensions

### Request

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/parameters | Adicionado - "page" | Adição |  |  |
| get/parameters | Adicionado - "page-size" | Adição |  |  |

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/meta/properties | Mandatoriedade | Adição |  | required |
| get/responses/200/meta/properties | Adicionado - "totalPages" | Adição |  |  |
| get/responses/200/meta/properties | Mandatoriedade | Adição |  | required |
| get/responses/200/meta/properties | Adicionado - "totalRecords" | Adição |  |  |
