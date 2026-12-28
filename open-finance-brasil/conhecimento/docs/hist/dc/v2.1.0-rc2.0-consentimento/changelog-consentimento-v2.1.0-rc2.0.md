---
id: "128778331"
titulo: "Changelog - Consentimento - v2.1.0-rc2.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/128778331/Changelog+-+Consentimento+-+v2.1.0-rc2.0"
atualizado: "2023-06-21"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Consentimento > Documentação Técnica - API Consentimento > Histórico de Especificações - [DC] Consentimento > v2.1.0-rc2.0 - Consentimento"
historico: true
---

# Changelog - Consentimento - v2.1.0-rc2.0

**▸ POST /consents**

| **Campo** | **O que foi feito?** |
|---|---|
| post/requestBody/data/permissions | Removido - "maxItems" |
| post/requestBody/data/permissions/items | Alteração na descrição |
| post/responses/201/data/permissions | Alteração na descrição |
| post/responses/201/data/permissions | Removido - "maxItems" |

**▸ GET /consents/{consentId}**

| **Campo** | **O que foi feito?** |
|---|---|
| get/responses/200/data/permissions | Alteração na descrição |
| get/responses/200/data/permissions | Removido - "maxItems" |

**▸ DELETE /consents/{consentId}**

| **Campo** | **O que foi feito?** |
|---|---|
