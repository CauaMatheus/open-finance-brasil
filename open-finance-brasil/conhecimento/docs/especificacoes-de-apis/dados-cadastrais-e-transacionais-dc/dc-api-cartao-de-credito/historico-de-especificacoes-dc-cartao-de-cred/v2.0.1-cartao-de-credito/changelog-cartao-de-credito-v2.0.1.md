---
id: "17379525"
titulo: "Changelog - Cartão de Crédito - v2.0.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17379525/Changelog+-+Cart+o+de+Cr+dito+-+v2.0.1"
atualizado: "2023-03-22"
versao_pagina: 3
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Cartão de Crédito > Histórico de Especificações - [DC] Cartão de Crédito > v2.0.1 - Cartão de Crédito"
historico: true
---

# Changelog - Cartão de Crédito - v2.0.1

**▸ GET /accounts**

| **Campo** | **O que foi feito?** |
|---|---|
| Response code | Adicionado o status code 504 |

**▸ GET /accounts/{creditCardAccountId}**

| **Campo** | **O que foi feito?** |
|---|---|
| Response code | Adicionado o status code 504 |

**▸ GET /accounts/{creditCardAccountId}/bills**

| **Campo** | **O que foi feito?** |
|---|---|
| financeCharges/amount | Alterado maxLength |
| billTotalAmount/amount | Alterado maxLength |
| Response code | Adicionado o status code 504 |

**▸ GET /accounts/{creditCardAccountId}/bills/{billId}/transactions**

| **Campo** | **O que foi feito?** |
|---|---|
| amount | Alterada descrição |
| brazilianAmount | Alterada descrição |
| paymentType | Alterada mandatoriedade<br>Inserida restrição |
| feeType | Alterada descrição |
| otherCreditsType | Alterada descrição |
| Response code | Adicionado o status code 504 |

**▸ GET /accounts/{creditCardAccountId}/limits**

| **Campo** | **O que foi feito?** |
|---|---|
| Header | Adicionado pagination-key |
| Response code | Adicionado o status code 504 |

**▸ GET /accounts/{creditCardAccountId}/transactions**

| **Campo** | **O que foi feito?** |
|---|---|
| amount | Alterada descrição |
| brazilianAmount | Alterada descrição |
| paymentType | Alterada mandatoriedade<br>Inserida restrição |
| feeType | Alterada descrição |
| otherCreditsType | Alterada descrição |
| Response code | Adicionado o status code 504 |

**▸ GET /accounts/{creditCardAccountId}/transactions-current**

| **Campo** | **O que foi feito?** |
|---|---|
| amount | Alterada descrição |
| brazilianAmount | Alterada descrição |
| paymentType | Alterada mandatoriedade<br>Inserida restrição |
| feeType | Alterada descrição |
| otherCreditsType | Alterada descrição |
| Response code | Adicionado o status code 504 |
