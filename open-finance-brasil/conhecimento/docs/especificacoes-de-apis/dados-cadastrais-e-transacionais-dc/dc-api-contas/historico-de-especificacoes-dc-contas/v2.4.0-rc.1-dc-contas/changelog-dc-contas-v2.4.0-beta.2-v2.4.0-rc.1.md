---
id: "480575736"
titulo: "Changelog - [DC] Contas - v2.4.0-beta.2 - v2.4.0-rc.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/480575736/Changelog+-+DC+Contas+-+v2.4.0-beta.2+-+v2.4.0-rc.1"
atualizado: "2024-07-10"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Contas > Histórico de Especificações - [DC] Contas > v2.4.0-rc.1 - [DC] Contas"
historico: true
---

# Changelog - [DC] Contas - v2.4.0-beta.2 - v2.4.0-rc.1

[Changelog - [DC] Contas …](changelog-dc-contas-v2.4.0-beta.2-v2.4.0-rc.1.md)

## GET /accounts

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## GET /accounts/{accountId}

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## GET /accounts/{accountId}/balances

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## GET /accounts/{accountId}/transactions

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/partiePersonType | Alterado - "description" | Alteração | Identificação do Tipo de Pessoa da pessoa envolvida na transação.<br>Pessoa Natural - Informar CPF no campo “payerCnpjCpf”.<br>Pessoa Jurídica - Informar CNPJ no campo “payerCnpjCpf”. | Identificação do Tipo de Pessoa da pessoa envolvida na transação.<br>Pessoa Natural - Informar CPF no campo “partieCnpjCpf”.<br>Pessoa Jurídica - Informar CNPJ no campo “partieCnpjCpf”. |

## GET /accounts/{accountId}/transactions-curent

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/partiePersonType | Alterado - "description" | Alteração | Identificação do Tipo de Pessoa da pessoa envolvida na transação.<br>Pessoa Natural - Informar CPF no campo “payerCnpjCpf”.<br>Pessoa Jurídica - Informar CNPJ no campo “payerCnpjCpf”. | Identificação do Tipo de Pessoa da pessoa envolvida na transação.<br>Pessoa Natural - Informar CPF no campo “partieCnpjCpf”.<br>Pessoa Jurídica - Informar CNPJ no campo “partieCnpjCpf”. |

## GET /accounts/{accountId}/overdraft-limits

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
