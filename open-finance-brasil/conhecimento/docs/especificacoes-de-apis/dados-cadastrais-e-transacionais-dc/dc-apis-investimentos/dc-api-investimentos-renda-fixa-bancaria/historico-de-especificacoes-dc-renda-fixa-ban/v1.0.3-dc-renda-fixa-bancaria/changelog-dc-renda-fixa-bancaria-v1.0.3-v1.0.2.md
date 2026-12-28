---
id: "360743084"
titulo: "Changelog - [DC] Renda fixa Bancária - v1.0.3 - v1.0.2"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/360743084/Changelog+-+DC+Renda+fixa+Banc+ria+-+v1.0.3+-+v1.0.2"
atualizado: "2024-04-05"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs - Investimentos > [DC] API - Investimentos - Renda Fixa Bancária > Histórico de Especificações - [DC] Renda Fixa Bancária > v1.0.3 - [DC] Renda Fixa Bancária"
historico: true
---

# Changelog - [DC] Renda fixa Bancária - v1.0.3 - v1.0.2

[ChangeLog - [DC] Renda F…](changelog-dc-renda-fixa-bancaria-v1.0.3-v1.0.2.md)

## Alterações na seção de orientações do swagger

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## GET /investments

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## GET /investments/{investmentId}

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## GET /investments/{investmentId}/balances

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## GET /investments/{investmentId}/transactions

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/indexerPercentage | Alterado - "description" | Alteração | Percentual máximo do indexador acordado com o cliente na contratação.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'ENTRADA'. | Percentual máximo do indexador acordado com o cliente na contratação.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'ENTRADA' e se tratar de produto pós-fixado ou híbrido. |
| get/responses/200/data/items/remunerationTransactionRate | Alterado - "description" | Alteração | Taxa de remuneração da transação.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'ENTRADA'. | Taxa de remuneração da transação.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'ENTRADA' e se tratar de produto prefixado ou híbrido. |

## GET /investments/{investmentId}/transactions-current

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/indexerPercentage | Alterado - "description" | Alteração | Percentual máximo do indexador acordado com o cliente na contratação.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'ENTRADA'. | Percentual máximo do indexador acordado com o cliente na contratação.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'ENTRADA' e se tratar de produto pós-fixado ou híbrido. |
| get/responses/200/data/items/remunerationTransactionRate | Alterado - "description" | Alteração | Taxa de remuneração da transação.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'ENTRADA'. | Taxa de remuneração da transação.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'ENTRADA' e se tratar de produto prefixado ou híbrido. |
