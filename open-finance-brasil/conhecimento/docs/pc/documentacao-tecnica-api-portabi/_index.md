---
id: "2030141936"
titulo: "Documentação Técnica - API Portabilidade de Crédito"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2030141936/Documenta+o+T+cnica+-+API+Portabilidade+de+Cr+dito"
atualizado: "2026-08-06"
versao_pagina: 4
caminho: "Especificações de APIs > Portabilidade de Crédito - PC > [PC] API - Crédito Pessoal sem Consignação"
historico: false
---

# Documentação Técnica - API Portabilidade de Crédito

## **Visão geral**

A API de Portabilidade de Crédito permite que usuários transfiram suas operações de crédito e arrendamento mercantil entre instituições financeiras em busca de melhores condições para o Open Finance Brasil.

## **Conteúdo comum entre os produtos**

Para o entendimento correto do produto você deve levar em consideração as informações presentes na página [[PC] API - Portabilidade de Crédito - CPC](https://openfinancebrasil.atlassian.net/wiki/pages/createpage.action?spaceKey=draftof&title=%5BPC%5D%20API%20-%20Cr%C3%A9dito%20Pessoal%20Clean%20-%20CPC&linkCreation=true&fromPageId=1320747009).

## **Realiza pedido de portabilidade de crédito**: (POST /portabilities)

Realiza pedido de portabilidade de crédito para um determinado contrato junto a instituição credora. Solicitação de portabilidade de crédito via OFB.

### Dicionário de dados

Campos de resposta do endpoint de /portabilities.

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/draft-openapi/dictionary/creditPortabilityPostPortabilities_v1.0.0.csv)

## **Consulta portabilidade de crédito através da propriedade portabilityId**: (GET /portabilities/{portabilityId})

Endpoint responsável por consultar pedidos de portabilidade de crédito.

Cada portabilityId deve respeitar o prazo de consulta. Fortemente recomendado que ocorra a cada 2 horas, entre 8h e 18h, em dias úteis. As consultas também podem ser realizadas de forma esporádica, conforme ação do usuário (neste caso, sem restrição de dia e horário).

### Dicionário de dados

Campos de resposta do endpoint de /portabilities/{portabilityId}.

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/draft-openapi/dictionary/creditPortabilityGetPortabilitiesByPortabilityId_v1.0.0.csv)

## **Comunica a respeito do cancelamento da portabilidade de crédito**: (PATCH /portabilities/{portabilityId}/cancel)

Comunica a Instituição Credora a respeito do cancelamento da portabilidade de crédito.

### Dicionário de dados

Campos de resposta do endpoint de /portabilities/{portabilityId}/cancel.

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/draft-openapi/dictionary/creditPortabilityPatchPortabilitiesPortabilityIdCancel_v1.0.0.csv)

## **Consultar contrato de portabilidade de crédito**: (GET /credit-operations/{contractId}/portability-eligibility)

Informa se um contrato pertencente a um determinado cliente estará habilitado para a realização do pedido de portabilidade de crédito considerando a regra de só existir um pedido de portabilidade para um determinado contrato.

### Dicionário de dados

Campos de resposta do endpoint de /credit-operations/{contractId}/portability-eligibility.

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/draft-openapi/dictionary/creditPortabilityGetCreditOperationsContratIdPortabilityEligibility_v1.0.0.csv)

## **Obtém os dados necessários para realização do pagamento da operação via TED**: (GET /account-data)

Método responsável por recuperar informações de contas para realização do pagamento via TED.

### Dicionário de dados

Campos de resposta do endpoint de /account-data.

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/draft-openapi/dictionary/creditPortabilityGetAccountData_v1.0.0.csv)

## **Comunica a Instituição Credora a respeito da liquidação da portabilidade de crédito**: (POST /portabilities/{portabilityId}/payment)

Comunica a Instituição Credora a respeito da liquidação da portabilidade de crédito.

### **Dicionário de dados**

Campos de resposta do endpoint de /portabilities/{portabilityId}/payment.

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/draft-openapi/dictionary/creditPortabilityPostPortabilitiesPortabilityIdPayment_v1.0.0.csv)

## Páginas desta seção

- [Changelog - API Portabilidade de Crédito - v1.1.0 - v1.0.0](changelog-api-portabilidade-de-credito-v1.1.md)
- [Como assinar o payload - API Portabilidade de Crédito](como-assinar-o-payload-api-portabilidade-de.md)
- [Idempotência - API Portabilidade de Crédito](idempotencia-api-portabilidade-de-credito.md)
- [Máquina de Estados - API Portabilidade de Crédito](maquina-de-estados-api-portabilidade-de-cred.md)
- [Qualidade DTO - API Portabilidade de Crédito](../qualidade-dto-api-portabilidade/_index.md)
- [Swagger - API Portabilidade de Crédito v1.1.0](swagger-api-portabilidade-de-credito-v1.1.0.md)
