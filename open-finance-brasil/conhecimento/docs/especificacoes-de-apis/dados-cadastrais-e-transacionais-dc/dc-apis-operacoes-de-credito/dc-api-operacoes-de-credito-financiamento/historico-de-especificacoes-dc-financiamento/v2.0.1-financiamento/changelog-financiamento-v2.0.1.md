---
id: "17379603"
titulo: "Changelog - Financiamento - v2.0.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17379603/Changelog+-+Financiamento+-+v2.0.1"
atualizado: "2023-03-22"
versao_pagina: 3
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs -  Operações de Crédito > [DC] API - Operações de Crédito - Financiamento > Histórico de Especificações - [DC] Financiamento > v2.0.1 - Financiamento"
historico: true
---

# Changelog - Financiamento - v2.0.1

**▸ GET /contracts**

| **Campo** | **O que foi feito?** |
|---|---|
| Response code | Adicionado o status code 504 |

**▸ GET /contracts/{contractId}**

| **Campo** | **O que foi feito?** |
|---|---|
| CET | Alterado pattern |
| interestRates | Alterada descrição |
| interestRates/preFixedRate | Alterado pattern |
| interestRates/postFixedRate | Alterado pattern |
| contractedFees | Alterada descrição |
| Response code | Adicionado o status code 504 |

**▸ GET /contracts/{contractId}/warranties**

| **Campo** | **O que foi feito?** |
|---|---|
| Response code | Adicionado o status code 504 |

**▸ GET /contracts/{contractId}/scheduled-instalments**

| **Campo** | **O que foi feito?** |
|---|---|
| Response code | Adicionado o status code 504 |

**▸ GET /contracts/{contractId}/payments**

| **Campo** | **O que foi feito?** |
|---|---|
| releases/instalmentId | Alterada mandatoriedade<br>Inserida restrição |
| Response code | Adicionado o status code 504 |
