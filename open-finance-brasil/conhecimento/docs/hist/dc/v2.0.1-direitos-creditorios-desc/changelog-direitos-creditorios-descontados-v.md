---
id: "17379642"
titulo: "Changelog - Direitos Creditórios Descontados - v2.0.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17379642/Changelog+-+Direitos+Credit+rios+Descontados+-+v2.0.1"
atualizado: "2023-03-22"
versao_pagina: 3
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs -  Operações de Crédito > [DC] API - Operações de Crédito - Direitos Creditórios Descontados > Histórico de Especificações -  [DC] Direitos Creditórios Descontados > v2.0.1 - Direitos Creditórios Descontados"
historico: true
---

# Changelog - Direitos Creditórios Descontados - v2.0.1

**▸ GET /contracts**

| **Campo** | **O que foi feito?** |
|---|---|
| Response code | Adicionado status code 504 |

**▸ GET /contracts/{contractId}**

| **Campo** | **O que foi feito?** |
|---|---|
| CET | Alterado pattern |
| interestRates | Alterada descrição |
| interestRates/preFixedRate | Alterado pattern |
| interestRates/postFixedRate | Alterado pattern |
| contractedFees | Alterada descrição |
| Response code | Adicionado status code 504 |

**▸ GET /contracts/{contractId}/warranties**

| **Campo** | **O que foi feito?** |
|---|---|
| Response code | Adicionado status code 504 |

**▸ GET /contracts/{contractId}/scheduled-instalments**

| **Campo** | **O que foi feito?** |
|---|---|
| Response code | Adicionado status code 504 |

**▸ GET /contracts/{contractId}/payments**

| **Campo** | **O que foi feito?** |
|---|---|
| releases/instalmentId | Alterada mandatoriedade<br>Inserida restrição |
| Response code | Adicionado status code 504 |
