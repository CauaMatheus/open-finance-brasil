---
id: "2034368587"
titulo: "Cenário 2: credit-portability_api_invalid-status_test-module_v1 - Crédito Pessoal sem Consignação"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2034368587/Cen+rio+2+credit-portability_api_invalid-status_test-module_v1+-+Cr+dito+Pessoal+sem+Consigna+o"
atualizado: "2026-07-31"
versao_pagina: 1
caminho: "Especificações de APIs > Portabilidade de Crédito - PC > [PC] API - Crédito Pessoal sem Consignação > Documentação Técnica - API Portabilidade de Crédito > Qualidade DTO - API Portabilidade de Crédito > Cenário de testes - API Portabilidade de Crédito"
historico: false
---

# Cenário 2: credit-portability_api_invalid-status_test-module_v1 - Crédito Pessoal sem Consignação

| **Tipo do teste** | Teste de exceção |
|---|---|
| **Descrição** | Validação de mensagens e comportamentos do sistema em situações de erro no processo de verificação de respostas. |
| **Objetivo** | Garante que o pedido de portabilidade seja rejeitado quando o campo status do endpoint conconrrent-manamente estiver como “EM_ANDAMENTO“ ou o campo IsEligible for igual a “FALSE“ |
| **Requisito de massa** | - Um contrato do tipo CREDITO_PESSOAL_CLEAN com o campo status como 'EM ANDAMENTO' e o campo isEligible como 'TRUE'<br>- Um contrato do tipo CREDITO_PESSOAL_CLEAN com o campo status como ‘EM ANDAMENTO' e o campo isEligible como 'FALSE' |

## Script

Os passos abaixo são todas as requisições que serão feitas para a jornada do teste acima. Além das requisições temos as respostas esperada para cada requisição a ser realizada para respeitar o teste especifico.

Este cenário se encontra no arquivo disponibilizado em uma página de [WIKI](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Credit-Portability-CPC-API?redirected_from=Credit-Portability-API) no Gitlab disponibilizado pela Raidiam.
Foi feita a tradução para português e criado um diagrama de sequência para auxilio no entendimento do cenário de teste.

| **Steps** | **Requisições** | **Respostas esperadas** | **Etapa de Jornada** |
|---|---|---|---|
| 1 | Chamada de endpoint POST /consents com o grupo de permissão 'Credit Operations' | Status 201 - Garantindo de status como AWAITING_AUTHORISATION | Etapa de consentimento |
| 2 | Redirecionamento para usuário autorizar o consentimento |  | Etapa de consentimento |
| 3 | Chamada de endpoint GET /consents/{consentId} | Status 200 - Garantindo de status como AUTHORISED | Etapa de consentimento |
| 4 | Chamada de endpoint GET Loans Contracts | Status 200 - Recuperando todos os contractIds com productSubType = “CREDITO_PESSOAL_CLEAN” e companyCnpj | Etapa de busca e validação de contrato |
| 5 | Chamada de endpoint GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar ao menos um com status como "EM ANDAMENTO" e isEligible como "TRUE" |  | Etapa de busca e validação de contrato |
| 6 | Chamada de endpoint GET Loans Contracts/{contractId} | Status 200 - Recuperando instalmentPeriodicity | Etapa de busca e validação de contrato |
| 7 | Chamada de endpoint GET Loans Contracts/{contractId}/scheduled-installments | Status 200 - Recuperando dueInstalments | Etapa de busca e validação de contrato |
| 8 | Chamada de endpoint GET Loans Contracts/{contractId}/payments | Status 200 - Recuperando contractOutstandingBalance | Etapa de busca e validação de contrato |
| 9 | Chamada do endpoint POST /portabilities enviando os seguintes valores:<br>data.institution.creditor.companyCnpj = original companyCnpj<br>instalmentPeriodicity = original instalmentPeriodicity<br>proposedContract.totalNumberOfInstalments = original dueInstalments<br>contractAmount = original contractOutstandingBalance | Status 422 - Validação de resposta e esperado código de erro como 'EM_ANDAMENTO' | Etapa de criação de solicitação de portabilidade |
| 10 | Chamada de endpoint GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar ao menos um com isEligible como "FALSE" |  | Etapa de busca e validação de contrato |
| 11 | Chamada de endpoint GET Loans Contracts/{contractId} | Status 200 - Recuperando instalmentPeriodicity | Etapa de busca e validação de contrato |
| 12 | Chamada de endpoint GET Loans Contracts/{contractId}/scheduled-installments | Status 200 - Recuperando dueInstalments | Etapa de busca e validação de contrato |
| 13 | Chamada de endpoint GET Loans Contracts/{contractId}/payments | Status 200 - Recuperando contractOutstandingBalance | Etapa de busca e validação de contrato |
| 14 | Chamada do endpoint POST /portabilities enviando os seguintes valores:<br>data.institution.creditor.companyCnpj = original companyCnpj<br>instalmentPeriodicity = original instalmentPeriodicity<br>proposedContract.totalNumberOfInstalments = original dueInstalments<br>contractAmount = original contractOutstandingBalance | Status 422 - Validação de resposta e esperado código de erro como 'CONTRATO_NAO_ELEGIVEL' | Etapa de criação de solicitação de portabilidade |
| 15 | Fim do teste |  |  |

## Diagrama de sequência

![ct2DS.svg](../../../../../../../assets/2034368587/ct2DS.svg)
