---
id: "362578884"
titulo: "MQD - Fluxo da Receptora"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/362578884/MQD+-+Fluxo+da+Receptora"
atualizado: "2026-08-06"
versao_pagina: 6
caminho: "Especificações de Integração > Motor de Qualidade de Dados > MQD - Especificação Técnica > MQQ - Arquitetura > MQD - Diagramas de sequência"
historico: false
---

# MQD - Fluxo da Receptora

Este fluxo representa o processo de enfileramento de messagens e integração com o MQD na visão da RECEPTORA.

![receptora_fluxo_API.png](../../../../../../assets/362578967/receptora_fluxo_API.png)

## Passos

Sync Block

## Headers da Requisição

Sync Block

## Exemplo de Requisição

```
curl --location --request POST 'http://localhost:8080/ValidateResponse' \
--header 'serverOrgId: c73bcdcc-2669-4bf6-81d3-e4ae73fb11fd' \
--header 'endpointName: /loans/v2/contracts/{contractId}/payments' \
--header 'x-fapi-interaction-id: 241e202-e8f0-5f5a-9651-ebc257371e24' \
--header 'Content-Type: application/json' \
--data '{
  "data": {
    "paidInstalments": 73,
    "contractOutstandingBalance": "1000.0400",
    "releases": [
      {
        "paymentId": "XlthLXpBLVowLTldW2EtekEtWjAtOVwtXXswLDk5fSQ",
        "isOverParcelPayment": true,
        "instalmentId": "WGx0aExYcEJMVm93TFRsZFcyRXRla0V0V2pBdE9Wd3RYWH",
        "paidDate": "2021-05-21",
        "currency": "BRL",
        "paidAmount": "1000.0400",
        "overParcel": {
          "fees": [
            {
              "feeName": "Reavaliação periódica do bem",
              "feeCode": "aval_bem",
              "feeAmount": "100000.0400"
            }
          ],
          "charges": [
            {
              "chargeType": "JUROS_REMUNERATORIOS_POR_ATRASO",
              "chargeAdditionalInfo": "Informações adicionais",
              "chargeAmount": "1000.0400"
            }
          ]
        }
      }
    ]
  },
  "links": {
    "self": "https://api.banco.com.br/open-banking/api/v1/resource",
    "first": "https://api.banco.com.br/open-banking/api/v1/resource",
    "prev": "https://api.banco.com.br/open-banking/api/v1/resource",
    "next": "https://api.banco.com.br/open-banking/api/v1/resource",
    "last": "https://api.banco.com.br/open-banking/api/v1/resource"
  },
  "meta": {
    "totalRecords": 1,
    "totalPages": 1,
    "requestDateTime": "2021-05-21T08:30:00Z"
  }
}'
```

**Referência de endpoints aceitos:** [Tabela de endpoints validados pelo MQD](https://file+.vscode-resource.vscode-cdn.net/c%3A/code/ofb/mqd/mqd-architecture/docs/confluence-updates/link-tabela-endpoints)
