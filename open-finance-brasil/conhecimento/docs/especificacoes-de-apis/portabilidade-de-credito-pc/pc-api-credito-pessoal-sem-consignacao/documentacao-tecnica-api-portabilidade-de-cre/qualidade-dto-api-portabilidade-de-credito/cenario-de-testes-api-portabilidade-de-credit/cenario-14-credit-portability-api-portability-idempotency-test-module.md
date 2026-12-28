---
id: "2034368957"
titulo: "Cenário 14: credit-portability_api_portability-idempotency_test-module_v1 - Crédito Pessoal sem Consignação"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2034368957/Cen+rio+14+credit-portability_api_portability-idempotency_test-module_v1+-+Cr+dito+Pessoal+sem+Consigna+o"
atualizado: "2026-07-31"
versao_pagina: 1
caminho: "Especificações de APIs > Portabilidade de Crédito - PC > [PC] API - Crédito Pessoal sem Consignação > Documentação Técnica - API Portabilidade de Crédito > Qualidade DTO - API Portabilidade de Crédito > Cenário de testes - API Portabilidade de Crédito"
historico: false
---

# Cenário 14: credit-portability_api_portability-idempotency_test-module_v1 - Crédito Pessoal sem Consignação

| **Tipo do teste** | Teste de exceção |
|---|---|
| **Descrição** | Validação de mensagens e comportamentos do sistema em situações de inconsistências na credencial de verificação de respostas. |
| **Objetivo** | Garantir que há validações de idempotência |
| **Requisito de massa** | Um contrato do tipo CREDITO_PESSOAL_CLEAN com o campo status como 'DISPONIVEL' e o campo isEligible como 'TRUE' |

## Script

Os passos abaixo são todas as requisições que serão feitas para a jornada do teste acima. Além das requisições temos as respostas esperada para cada requisição a ser realizada para respeitar o teste especifico.

Este cenário se encontra no arquivo disponibilizado em uma página de [WIKI](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Credit-Portability-CPC-API?redirected_from=Credit-Portability-API) no Gitlab disponibilizado pela Raidiam.
Foi feita a tradução para português e criado um diagrama de sequência para auxilio no entendimento do cenário de teste.

| **Steps** | **Requisições** | **Respostas esperadas** |
|---|---|---|
| 1 | Chamada de endpoint POST /consents com o grupo de permissão 'Credit Operations' | Status 201 - Garantindo de status como AWAITING_AUTHORISATION |
| 2 | Redirecionamento para usuário autorizar o consentimento |  |
| 3 | Chamada de endpoint GET /consents/{consentId} | Status 200 - Garantindo de status como AUTHORISED |
| 4 | Chamada de endpoint GET Loans Contracts | Status 200 - Recuperando todos os contractIds com productSubType = “CREDITO_PESSOAL_CLEAN” e companyCnpj |
| 5 | Chamada de endpoint GET /credit-operations/{contractId}/portability-eligibility com x-fapi-interaction-id válido, para cada contractId até encontrar ao menos um com status como "DISPONIVEL" e isEligible como "TRUE" |  |
| 6 | Chamada de endpoint GET Loans Contracts/{contractId} | Status 200 - Recuperando instalmentPeriodicity |
| 7 | Chamada de endpoint GET Loans Contracts/{contractId}/scheduled-installments | Status 200 - Recuperando dueInstalments |
| 8 | Chamada de endpoint GET Loans Contracts/{contractId}/payments | Status 200 - Recuperando contractOutstandingBalance |
| 9 | Chamada de endpoint POST /portabilities utilizando os seguintes valores:<br>data.institution.creditor.companyCnpj = original companyCnpj<br>instalmentPeriodicity = original instalmentPeriodicity<br>proposedContract.totalNumberOfInstalments = original dueInstalments<br>contractAmount = original contractOutstandingBalance |  |
| 10 | Chamada de endpoint POST /portabilities com o mesmo x-idempotency-key e payload da requisição anterior | Status 202 - Validação de resposta de acordo com especificação |
| 11 | Chamada de endpoint POST /portabilities com o mesmo x-idempotency-key mas com payload diferente da requisição anterior | Status 422 - Validação de mensagem de erro como 'ERRO_IDEMPOTENCIA' |
| 12 | Fim do teste |  |

## Diagrama de sequência

![ct14DS.svg](../../../../../../../assets/2034368957/ct14DS.svg)
