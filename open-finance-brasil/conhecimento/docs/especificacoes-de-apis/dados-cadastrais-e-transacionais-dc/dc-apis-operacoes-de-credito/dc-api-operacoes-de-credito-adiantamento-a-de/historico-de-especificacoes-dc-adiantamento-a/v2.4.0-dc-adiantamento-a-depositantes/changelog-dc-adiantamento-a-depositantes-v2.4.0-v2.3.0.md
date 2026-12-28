---
id: "784728535"
titulo: "Changelog - [DC] Adiantamento a Depositantes - v2.4.0 - v2.3.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/784728535/Changelog+-+DC+Adiantamento+a+Depositantes+-+v2.4.0+-+v2.3.0"
atualizado: "2025-01-24"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs -  Operações de Crédito > [DC] API - Operações de Crédito -  Adiantamento a Depositantes > Histórico de Especificações - [DC] Adiantamento a Depositantes > v2.4.0 - [DC] Adiantamento a Depositantes"
historico: true
---

# Changelog - [DC] Adiantamento a Depositantes - v2.4.0 - v2.3.0

[Changelog - [DC] Adianta…](changelog-dc-adiantamento-a-depositantes-v2.4.0-v2.3.0.md)

## GET /contracts/{contractId}

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/amortizationScheduledAdditionalInfo | Alterado - "pattern" | Alteração | ^(?!\s)[\w\W\s]*[^\s]$ | [\w\W\s]* |
| get/responses/200/data/instalmentPeriodicityAdditionalInfo | Alterado - "pattern" | Alteração | ^(?!\s)[\w\W\s]*[^\s]$ | [\w\W\s]* |
