---
id: "1276740614"
titulo: "Cenário 2: payroll-credit-portability_api_contract-invalid-terms_test-module_v1 - CF"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1276740614/Cen+rio+2+payroll-credit-portability_api_contract-invalid-terms_test-module_v1+-+CF"
atualizado: "2025-12-01"
versao_pagina: 2
caminho: "Especificações de APIs > Portabilidade de Crédito - PC > [PC] API - Crédito Consignado Federal - CF > Documentação Técnica - CF > Qualidade DTO - CF > Cenários de teste - CF"
historico: false
---

# Cenário 2: payroll-credit-portability_api_contract-invalid-terms_test-module_v1 - CF

| **Tipo do teste** | Teste de exceção |
|---|---|
| **Descrição** | Validação de mensagens e comportamentos do sistema em situações de erro no processo de verificação de respostas. |
| **Objetivo** | Garante que o pedido de portabilidade não será criado devido a erros no contrato. |
| **Requisito de massa** | - Um contrato com a categoria CONSIGNADO_SIAPE e com o campo status como 'DISPONIVEL' e o campo isEligible como 'TRUE' |

## Script

Os passos abaixo são todas as requisições que serão feitas para a jornada do teste acima. Além das requisições temos as respostas esperada para cada requisição a ser realizada para respeitar o teste especifico.

Este cenário se encontra no arquivo disponibilizado em uma página de [WIKI](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Credit-Portability-CPC-API?redirected_from=Credit-Portability-API) no Gitlab disponibilizado pela Raidiam.
Foi feita a tradução para português e criado um diagrama de sequência para auxilio no entendimento do cenário de teste.

| **Steps** | **Requisições** | **Respostas esperadas** | **Etapa da jornada** |
|---|---|---|---|
| 1 | Chamada de endpoint POST /consents com o grupo de permissão 'Credit Operations' | Status 201 - Garantindo de status como AWAITING_AUTHORISATION | Etapa de Consentimento |
| 2 | Redirecionamento para usuário autorizar o consentimento |  | Etapa de Consentimento |
| 3 | Chamada de endpoint GET /consents/{consentId} | Status 200 - Garantindo de status como AUTHORISED | Etapa de Consentimento |
| 4 | Chamada de endpoint GET Loans Contracts | Status 200 - Recuperando todos os contractIds com data.productSubTypeCategory = "CONSIGNADO_SIAPE" and companyCnpj | Etapa de busca e validação de contrato |
| 5 | Chamada de endpoint GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar ao menos um com status como "DISPONIVEL" e isEligible como "TRUE" |  | Etapa de busca e validação de contrato |
| 6 | Chamada de endpoint GET Loans Contracts/{contractId} | Status 200 - Recuperando instalmentPeriodicity | Etapa de busca e validação de contrato |
| 7 | Chamada de endpoint GET Loans Contracts/{contractId}/scheduled-installments | Status 200 - Recuperando dueInstalments | Etapa de busca e validação de contrato |
| 8 | Chamada de endpoint GET Loans Contracts/{contractId}/payments | Status 200 - Recuperando contractOutstandingBalance | Etapa de busca e validação de contrato |
| 9 | Chamada de endpoint POST /portabilities enviando os seguintes valores:<br>data.institution.creditor.companyCnpj ≠ different from original companyCnpj<br>instalmentPeriodicity = original instalmentPeriodicity<br>proposedContract.totalNumberOfInstalments = original dueInstalments<br>contractAmount = original contractOutstandingBalance | Status 422 - Esperando código de erro como "CAMPO_INCONSISTENTE" | Etapa de criação de solicitação de portabilidade |
| 10 | Chamada de endpoint POST /portabilities enviando os seguintes valores:<br>data.institution.creditor.companyCnpj = original companyCnpj<br>instalmentPeriodicity ≠ different from original instalmentPeriodicity<br>proposedContract.totalNumberOfInstalments = original dueInstalments<br>contractAmount = original contractOutstandingBalance | Status 422 - Esperando código de erro como "PERIODICIDADE_INVALIDA" | Etapa de criação de solicitação de portabilidade |
| 11 | Chamada de endpoint POST /portabilities enviando os seguintes valores:<br>data.institution.creditor.companyCnpj = original companyCnpj<br>instalmentPeriodicity = original instalmentPeriodicity<br>proposedContract.totalNumberOfInstalments > grater then original dueInstalments<br>contractAmount = original contractOutstandingBalance | Status 422 - Esperando código de erro como "PRAZO_ACIMA_LIMITE" | Etapa de criação de solicitação de portabilidade |
| 12 | Chamada de endpoint POST /portabilities enviando os seguintes valores:<br>data.institution.creditor.companyCnpj = original companyCnpj<br>instalmentPeriodicity = original instalmentPeriodicity<br>proposedContract.totalNumberOfInstalments = original dueInstalments<br>contractAmount > grater then original contractOutstandingBalance | Status 422 - Esperando código de erro como 'VALOR_DIVERGENTE" | Etapa de criação de solicitação de portabilidade |
| 13 | Fim do teste |  |  |

## Diagrama de sequência

![ct2.svg](../../../../../../../assets/1276740614/ct2.svg)
