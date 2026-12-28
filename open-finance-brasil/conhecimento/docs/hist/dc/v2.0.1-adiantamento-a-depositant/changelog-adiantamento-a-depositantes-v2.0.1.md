---
id: "17379759"
titulo: "Changelog - Adiantamento a Depositantes - v2.0.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17379759/Changelog+-+Adiantamento+a+Depositantes+-+v2.0.1"
atualizado: "2023-03-22"
versao_pagina: 3
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs -  Operações de Crédito > [DC] API - Operações de Crédito -  Adiantamento a Depositantes > Histórico de Especificações - [DC] Adiantamento a Depositantes > v2.0.1 - Adiantamento a Depositantes"
historico: true
---

# Changelog - Adiantamento a Depositantes - v2.0.1

**▸ GET /contracts**

| **Campo** | **O que foi feito?** |
|---|---|
| Response code | Adicionado status code 504 |

**▸ GET /contracts/{contractId}**

| **Campo** | **O que foi feito?** |
|---|---|
| CET | Alterado pattern<br>Removido obrigatoriedade |
| interestRates | Alterada descrição |
| interestRates/preFixedRate | Alterado pattern |
| interestRates/postFixedRate | Alterado pattern |
| contractedFees | Alterada descrição |
| Response code | Adicionado status code 504 |

**▸ GET /contracts/{contractId}/payments**

| **Campo** | **O que foi feito?** |
|---|---|
| releases/instalmentId | Alterada mandatoriedade<br>Inserida restrição |
| Response code | Adicionado status code 504 |

**▸ GET /contracts/{contractId}/sheduled-instalments**

| **Campo** | **O que foi feito?** |
|---|---|
| Response code | Adicionado status code 504 |

**▸ GET /contracts/{contractId}/warranties**

| **Campo** | **O que foi feito?** |
|---|---|
| Response code | Adicionado status code 504 |
