---
id: "602702049"
titulo: "Changelog - [DC] Empréstimos - v2.3.0 - v2.2.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/602702049/Changelog+-+DC+Empr+stimos+-+v2.3.0+-+v2.2.0"
atualizado: "2024-09-26"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs -  Operações de Crédito > [DC] API - Operações de Crédito -  Empréstimos > Histórico das Especificações - [DC] Empréstimos > v2.3.0 - [DC] Empréstimos"
historico: true
---

# Changelog - [DC] Empréstimos - v2.3.0 - v2.2.0

[Changelog - [DC] Emprést…](changelog-dc-emprestimos-v2.3.0-v2.2.0.md)

## GET /contracts/{contractId}

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/CET | Alterado - "pattern" | Alteração | ^\d{1,2}\.\d{6}$ | ^\d{1,6}\.\d{6}$ |
| get/responses/200/data/CET | Alterado - "maxLength" | Alteração | 9 | 13 |
