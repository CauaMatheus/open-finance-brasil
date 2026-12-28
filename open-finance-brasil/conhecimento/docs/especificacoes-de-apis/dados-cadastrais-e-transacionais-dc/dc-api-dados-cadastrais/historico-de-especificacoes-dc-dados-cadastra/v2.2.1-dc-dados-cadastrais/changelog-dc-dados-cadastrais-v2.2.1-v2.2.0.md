---
id: "887914703"
titulo: "Changelog - [DC] Dados Cadastrais - v2.2.1 - v2.2.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/887914703/Changelog+-+DC+Dados+Cadastrais+-+v2.2.1+-+v2.2.0"
atualizado: "2025-03-24"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Dados Cadastrais > Histórico de Especificações - [DC] Dados Cadastrais > v2.2.1 - [DC] Dados Cadastrais"
historico: true
---

# Changelog - [DC] Dados Cadastrais - v2.2.1 - v2.2.0

[Changelog - [DC] Dados C…](changelog-dc-dados-cadastrais-v2.2.1-v2.2.0.md)

## GET /business/qualifications

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/economicActivities/items/code | Removido - "maxLength" | Remoção | 7 |  |
| get/responses/200/data/economicActivities/items/code | Removido - "minLength" | Remoção | 2 |  |
| get/responses/200/data/economicActivities/items/code | Alterado - "description" | Alteração | Traz o código do ramo da atividade principal da empresa consultada, segundo padrão CNAE (Classificação Nacional de Atividades Econ... | Traz o código do ramo da atividade principal da empresa consultada, segundo padrão CNAE (Classificação Nacional de Atividades Econ... |
| get/responses/200/data/economicActivities/items/code | Alterado - "example" | Alteração | 8599604 | 0600001 |
