---
id: "1276740839"
titulo: "Cenário 7: payroll-credit-portability_api_user-cancelled-counteroffer-progress_test-module_v1 - CF"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1276740839/Cen+rio+7+payroll-credit-portability_api_user-cancelled-counteroffer-progress_test-module_v1+-+CF"
atualizado: "2025-12-01"
versao_pagina: 3
caminho: "Especificações de APIs > Portabilidade de Crédito - PC > [PC] API - Crédito Consignado Federal - CF > Documentação Técnica - CF > Qualidade DTO - CF > Cenários de teste - CF"
historico: false
---

# Cenário 7: payroll-credit-portability_api_user-cancelled-counteroffer-progress_test-module_v1 - CF

| **Tipo do teste** | Teste funcional |
|---|---|
| **Descrição** | Criação e cancelamento de solicitação de portabilidade |
| **Objetivo** | Garante que o cliente cancele um pedido de solicitação portabilidade após rejeitar a contraproposta ou credora não enviar uma contraproposta. |
| **Requisito de massa** | - Um contrato com a categoria CONSIGNADO_SIAPE e com o campo status como 'DISPONIVEL' e o campo isEligible como 'TRUE' |

## Script

Os passos abaixo são todas as requisições que serão feitas para a jornada do teste acima. Além das requisições temos as respostas esperada para cada requisição a ser realizada para respeitar o teste especifico.

Este cenário se encontra no arquivo disponibilizado em uma página de [WIKI](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Credit-Portability-CPC-API?redirected_from=Credit-Portability-API) no Gitlab disponibilizado pela Raidiam.
Foi feita a tradução para português e criado um diagrama de sequência para auxilio no entendimento do cenário de teste.

| **Steps** | **Requisições** | **Respostas esperadas** | **Etapa da jornada** |
|---|---|---|---|
| 1 | Chamada de endpoint POST /consents com o grupo de permissão 'Credit Operations' | Status 201 - Garantindo de status como AWAITING_AUTHORISATION | Etapa de consentimento |
| 2 | Redirecionamento para usuário autorizar o consentimento |  | Etapa de consentimento |
| 3 | Chamada de endpoint GET /consents/{consentId} | Status 200 - Garantindo de status como AUTHORISED | Etapa de consentimento |
| 4 | Chamada de endpoint GET Loans Contracts | Status 200 - Recuperando todos os contractIds com data.productSubTypeCategory = "CONSIGNADO_SIAPE" and companyCnpj | Etapa de busca e validação de contrato |
| 5 | Chamada de endpoint GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar ao menos um com status como "DISPONIVEL" e isEligible como "TRUE" |  | Etapa de busca e validação de contrato |
| 6 | Chamada de endpoint GET Loans Contracts/{contractId} | Status 200 - Recuperando instalmentPeriodicity | Etapa de busca e validação de contrato |
| 7 | Chamada de endpoint GET Loans Contracts/{contractId}/scheduled-installments | Status 200 - Recuperando dueInstalments | Etapa de busca e validação de contrato |
| 8 | Chamada de endpoint GET Loans Contracts/{contractId}/payments | Status 200 - Recuperando contractOutstandingBalance | Etapa de busca e validação de contrato |
| 9 | Chamada do endpoint POST /portabilities enviando os seguintes valores:<br>data.institution.creditor.companyCnpj = original companyCnpj<br>instalmentPeriodicity = original instalmentPeriodicity<br>proposedContract.totalNumberOfInstalments = original dueInstalments<br>contractAmount = original contractOutstandingBalance | Status 202 - Resposta de sucesso | Etapa de criação de solicitação de portabilidade |
| 10 | Serão feitas a chamadas de endpoint GET /portabilities/{portabilityId} a cada 10 minutos enquanto status estiver em "RECEIVED" ou “PENDING” | Status 200 - Validação de resposta de acordo com a especificação e data.status igual “ACCEPTED_SETTLEMENT_IN_PROGRESS” | Etapa de contraproposta e Etapa de liquidação de contrato |
| 11 | Chamada de endpoint PATCH /portabilities/{portabilityId}/cancel enviando rejectedBy como 'USUARIO' e reason.type como 'CANCELADO_PELO_CLIENTE' | Status 200 - Validação de resposta de acordo com a especificação | Etapa de cancelamento da solicitação de portabilidade |
| 12 | Chamada de endpoint GET /portabilities/{portabilityId} | Status 200 - Campo status igual a "CANCELLED" e statusReason.reasonType como "CANCELADO_PELO_CLIENTE" | Etapa de cancelamento da solicitação de portabilidade |
| 13 | Fim do teste |  |  |

## Diagrama de sequência

![ct7.svg](../../../../../../../assets/1276740839/ct7.svg)
