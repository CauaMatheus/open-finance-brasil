---
id: "390987958"
titulo: "Changelog - [DC] Contas - v2.3.0 - v2.4.0-beta.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/390987958/Changelog+-+DC+Contas+-+v2.3.0+-+v2.4.0-beta.1"
atualizado: "2024-05-06"
versao_pagina: 4
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Contas > Histórico de Especificações - [DC] Contas > v2.4.0-beta.1 - [DC] Contas"
historico: true
---

# Changelog - [DC] Contas - v2.3.0 - v2.4.0-beta.1

[Changelog - [DC] Contas …](changelog-dc-contas-v2.3.0-v2.4.0-beta.1.md)

## GET /accounts/{accountId}/transactions

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/partieCnpjCpf | Alterado - "description" | Alteração | Identificação da pessoa envolvida na transação: pagador ou recebedor (Preencher com o CPF ou CNPJ, sem formatação). Com a IN BCB n... | Identificação da pessoa envolvida na transação: pagador ou recebedor (Preencher com o CPF ou CNPJ, sem formatação). Com a IN BCB n... |

## GET /accounts/{accountId}/transactions-curent

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/items/partieCnpjCpf | Alterado - "description" | Alteração | Identificação da pessoa envolvida na transação: pagador ou recebedor (Preencher com o CPF ou CNPJ, sem formatação). Com a IN BCB n... | Identificação da pessoa envolvida na transação: pagador ou recebedor (Preencher com o CPF ou CNPJ, sem formatação). Com a IN BCB n... |
