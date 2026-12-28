---
id: "387514732"
titulo: "Changelog - [DA] Previdência- v2.0.0-rc.1 - v2.0.0-beta.2"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/387514732/Changelog+-+DA+Previd+ncia-+v2.0.0-rc.1+-+v2.0.0-beta.2"
atualizado: "2024-04-30"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Abertos - DA > [DA] API - Previdência > Histórico de Especificações - [DA] Previdência > v2.0.0-rc.1 - [DA] Previdência"
historico: true
---

# Changelog - [DA] Previdência- v2.0.0-rc.1 - v2.0.0-beta.2

[Changelog - [DA] Previdê…](changelog-da-previdencia-v2.0.0-rc.1-v2.0.0-beta.2.md)

## GET /risk-coverages

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/society/products/items/coverages/items/attributes/properties | Adicionado obrigatóriedade no campo 'excludedRisks' | Adição |  | required |
| get/responses/200/data/items/society/products/items/coverages/items/attributes/properties | Removido obrigatóriedade no campo 'excludedRisksURL' | Remoção | required |  |
| get/responses/200/data/items/society/products/items/coverages/items/attributes/x-regulatory-required | Removido - "excludedRisksURL" | Remoção | x-regulatory-required |  |
