---
id: "2034368777"
titulo: "Cenário 8: credit-portability_api_cancelled-portability_test-module_v1 - Crédito Pessoal sem Consignação"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2034368777/Cen+rio+8+credit-portability_api_cancelled-portability_test-module_v1+-+Cr+dito+Pessoal+sem+Consigna+o"
atualizado: "2026-07-31"
versao_pagina: 1
caminho: "Especificações de APIs > Portabilidade de Crédito - PC > [PC] API - Crédito Pessoal sem Consignação > Documentação Técnica - API Portabilidade de Crédito > Qualidade DTO - API Portabilidade de Crédito > Cenário de testes - API Portabilidade de Crédito"
historico: false
---

# Cenário 8: credit-portability_api_cancelled-portability_test-module_v1 - Crédito Pessoal sem Consignação

| **Tipo do teste** | Teste funcional |
|---|---|
| **Descrição** | Criação de solicitação de portabilidade e cancelamento feito pelo cliente |
| **Objetivo** | Garante que o pedido de portabilidade seja cancelado pelo cliente |
| **Requisito de massa** | - Um contrato do tipo CREDITO_PESSOAL_CLEAN com o campo status como 'DISPONIVEL' e o campo isEligible como 'TRUE'<br>- Deverá haver uma interação humana para que realize um pool para validar o estado 'CANCELLED' |

## Script

Os passos abaixo são todas as requisições que serão feitas para a jornada do teste acima. Além das requisições temos as respostas esperada para cada requisição a ser realizada para respeitar o teste especifico.

Este cenário se encontra no arquivo disponibilizado em uma página de [WIKI](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Credit-Portability-CPC-API?redirected_from=Credit-Portability-API) no Gitlab disponibilizado pela Raidiam.
Foi feita a tradução para português e criado um diagrama de sequência para auxilio no entendimento do cenário de teste.

| **Steps** | **Requisições** | **Respostas esperadas** | **Etapa da Jornada** |
|---|---|---|---|
| 1 | Chamada de endpoint POST /consents com o grupo de permissão 'Credit Operations' | Status 201 - Garantindo de status como AWAITING_AUTHORISATION | Etapa de consentimento |
| 2 | Redirecionamento para usuário autorizar o consentimento |  | Etapa de consentimento |
| 3 | Chamada de endpoint GET /consents/{consentId} | Status 200 - Garantindo de status como AUTHORISED | Etapa de consentimento |
| 4 | Chamada de endpoint GET Loans Contracts | Status 200 - Recuperando todos os contractIds com productSubType = “CREDITO_PESSOAL_CLEAN” e companyCnpj | Etapa de busca e validação de contrato |
| 5 | Chamada de endpoint GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar ao menos um com status como "DISPONIVEL" e isEligible como "TRUE" |  | Etapa de busca e validação de contrato |
| 6 | Chamada de endpoint GET Loans Contracts/{contractId} | Status 200 - Recuperando instalmentPeriodicity | Etapa de busca e validação de contrato |
| 7 | Chamada de endpoint GET Loans Contracts/{contractId}/scheduled-installments | Status 200 - Recuperando dueInstalments | Etapa de busca e validação de contrato |
| 8 | Chamada de endpoint GET Loans Contracts/{contractId}/payments | Status 200 - Recuperando contractOutstandingBalance | Etapa de busca e validação de contrato |
| 9 | Chamada do endpoint POST /portabilities enviando os seguintes valores:<br>data.institution.creditor.companyCnpj = original companyCnpj<br>instalmentPeriodicity = original instalmentPeriodicity<br>proposedContract.totalNumberOfInstalments = original dueInstalments<br>contractAmount = original contractOutstandingBalance | Status 202 - Validação de resposta de acordo com especificação | Etapa de criação de solicitação de portabilidade |
| 10 | Chamada de endpoint PATCH /portabilities/{portabilityId}/cancel enviando rejectedBy como 'USUARIO' e reason.type como 'CANCELADO_PELO_CLIENTE' | Status 200 - Validação de resposta de acordo com especificação | Etapa de cancelamento de solicitação de portabilidade |
| 11 | Rotina de tempo com a chamada de endpoint GET /portabilities/{portabilityId} por 10 minutos enquanto encontrar status igual a “RECEIVED” ou “PENDING” | Status 200 - Validação de resposta e garantia que o status seja igual "CANCELLED" e statusReason.reasonType igual a 'CANCELADO_PELO_CLIENTE' | Etapa de cancelamento de solicitação de portabilidade |
| 12 | Fim do teste |  |  |

## Diagrama de sequência

![ct8DS.svg](../../../../../../../assets/2034368777/ct8DS.svg)
