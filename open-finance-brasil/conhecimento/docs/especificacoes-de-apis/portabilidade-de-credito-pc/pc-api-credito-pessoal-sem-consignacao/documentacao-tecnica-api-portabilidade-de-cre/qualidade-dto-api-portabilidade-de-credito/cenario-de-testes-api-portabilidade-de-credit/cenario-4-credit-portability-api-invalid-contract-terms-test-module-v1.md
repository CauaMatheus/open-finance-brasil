---
id: "2034368657"
titulo: "Cenário 4: credit-portability_api_invalid-contract-terms_test-module_v1 - Crédito Pessoal sem Consignação"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2034368657/Cen+rio+4+credit-portability_api_invalid-contract-terms_test-module_v1+-+Cr+dito+Pessoal+sem+Consigna+o"
atualizado: "2026-07-31"
versao_pagina: 1
caminho: "Especificações de APIs > Portabilidade de Crédito - PC > [PC] API - Crédito Pessoal sem Consignação > Documentação Técnica - API Portabilidade de Crédito > Qualidade DTO - API Portabilidade de Crédito > Cenário de testes - API Portabilidade de Crédito"
historico: false
---

# Cenário 4: credit-portability_api_invalid-contract-terms_test-module_v1 - Crédito Pessoal sem Consignação

| **Tipo do teste** | Teste de exceção |
|---|---|
| **Descrição** | Validação de mensagens e comportamentos do sistema em situações de inconsistências no contrato de verificação de respostas. |
| **Objetivo** | Garante que o pedido de portabilidade seja rejeitado quando há inconsistências no contrato |
| **Requisito de massa** | Um contrato do tipo CREDITO_PESSOAL_CLEAN com o campo status como 'DISPONIVEL' e o campo isEligible como 'TRUE' |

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
| 9 | Chamada do endpoint POST /portabilities enviando os seguintes valores:<br>data.institution.creditor.companyCnpj = original companyCnpj<br>instalmentPeriodicity = original instalmentPeriodicity<br>proposedContract.totalNumberOfInstalments = original dueInstalments<br>contractAmount = original contractOutstandingBalance | Status 422 - Validação de resposta e código de erro esperado como 'CAMPO_INCONSISTENTE' | Etapa de criação de solicitação de portabilidade |
| 10 | Chamada do endpoint POST /portabilities enviando os seguintes valores:<br>data.institution.creditor.companyCnpj = original companyCnpj<br>instalmentPeriodicity ≠ different from original instalmentPeriodicity<br>proposedContract.totalNumberOfInstalments = original dueInstalments<br>contractAmount = original contractOutstandingBalance | Status 422 - Validação de resposta e código de erro esperado como 'PERIODICIDADE_INVALIDA' | Etapa de criação de solicitação de portabilidade |
| 11 | Chamada do endpoint POST /portabilities enviando os seguintes valores:<br>data.institution.creditor.companyCnpj = original companyCnpj<br>instalmentPeriodicity = original instalmentPeriodicity<br>proposedContract.totalNumberOfInstalments > grater then original dueInstalments<br>contractAmount = original contractOutstandingBalance | Status 422 - Validação de resposta e código de erro esperado como 'PRAZO_ACIMA_LIMITE' | Etapa de criação de solicitação de portabilidade |
| 12 | Chamada do endpoint POST /portabilities enviando os seguintes valores:<br>data.institution.creditor.companyCnpj = original companyCnpj<br>instalmentPeriodicity = original instalmentPeriodicity<br>proposedContract.totalNumberOfInstalments = original dueInstalments<br>contractAmount > grater then original contractOutstandingBalance | Status 422 - Validação de resposta e código de erro esperado como 'NAO_INFORMADO' | Etapa de criação de solicitação de portabilidade |
| 13 | Fim do teste |  |  |

## Diagrama de sequência

![ct4DS.svg](../../../../../../../assets/2034368657/ct4DS.svg)
