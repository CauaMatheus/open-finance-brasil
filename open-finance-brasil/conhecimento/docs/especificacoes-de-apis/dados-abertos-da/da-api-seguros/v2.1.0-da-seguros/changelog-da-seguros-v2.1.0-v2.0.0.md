---
id: "1719173210"
titulo: "Changelog - [DA] Seguros - v2.1.0 - v2.0.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1719173210/Changelog+-+DA+Seguros+-+v2.1.0+-+v2.0.0"
atualizado: "2026-04-17"
versao_pagina: 1
caminho: "Especificações de APIs > Dados Abertos - DA > [DA] API - Seguros > v2.1.0 - [DA] Seguros"
historico: false
---

# Changelog - [DA] Seguros - v2.1.0 - v2.0.0

## GET /personals

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/participant/cnpjNumber | Alterado - "pattern" | Alteração | ^(\d{14})$ | ^[0-9A-Z]{12}[0-9]{2}$ |
| get/responses/200/data/items/society/cnpjNumber | Alterado - "pattern" | Alteração | ^(\d{14})$ | ^[0-9A-Z]{12}[0-9]{2}$ |
