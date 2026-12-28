---
id: "267059422"
titulo: "Informações Gerais - [DA] Adiantamento a Depositantes - v1.0.0-rc.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/267059422/Informa+es+Gerais+-+DA+Adiantamento+a+Depositantes+-+v1.0.0-rc.1"
atualizado: "2024-01-22"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Abertos - DA > [DA] API - Adiantamento a Depositantes > Histórico de Especificações - [DA] Adiantamento a Depositantes > v1.0.0-rc.1 - [DA] Adiantamento a Depositantes"
historico: true
---

# Informações Gerais - [DA] Adiantamento a Depositantes - v1.0.0-rc.1

## **Contexto sobre a API**

A API Adiantamento à Depositantes foi derivada da API Produtos e Serviços, esta especificação inclui todos os artefatos relevantes para a Especificação de API Adiantamento à Depositantes para pessoa natural e pessoa jurídica de dados abertos.

### **Adiantamento a Depositante (Unarranged Account Overdraft)**

O valor que o banco libera na conta-corrente do cliente, em casos excepcionais, o valor necessário para cobrir algum saque, pagamento, débito automático ou cheque, quando o saldo disponível não é suficiente.

## Prefixo

- Prefixo dos endpoints: /opendata-unarranged/v1

## **Lista de Endpoints**

- Contas pessoa Jurídica: GET /business-unarranged-account-overdraft

- Contas Pessoa Natural: GET /personal-unarranged-account-overdraft

## **Visão de alto nível**

![unarranged.png](../../../../../../assets/1719173610/unarranged.png)

## **Dicionário de dados**

[Fazer download do dicionário de dados pessoa natural](https://openbanking-brasil.github.io/openapi/dictionary/getPersonalUnarrangedAccountOverdraft_v1.csv)

[Fazer download do dicionário de dados pessoa jurídica](https://openbanking-brasil.github.io/openapi/dictionary/getBusinessUnarrangedAccountOverdraft_v1.csv)
