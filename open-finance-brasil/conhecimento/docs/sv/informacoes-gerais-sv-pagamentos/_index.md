---
id: "1767146135"
titulo: "Informações Gerais - [SV] Pagamentos - v5.0.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1767146135/Informa+es+Gerais+-+SV+Pagamentos+-+v5.0.0"
atualizado: "2026-05-05"
versao_pagina: 1
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos > v5.0.0 - [SV] Pagamentos"
historico: false
---

# Informações Gerais - [SV] Pagamentos - v5.0.0

## **Visão geral**

A API tem como objetivo coletar o consentimento e realizar a iniciação de pagamento entre bancos, instituições financeiras e é acessível também à estabelecimentos comerciais participantes do Open Finance Brasil.

Os recursos estão disponíveis para pagadores que possuem registro em uma instituição detentora de conta participante do Open Finance, independentemente de serem pessoa física ou jurídica.

## **Criar consentimento para iniciação de pagamento** : (POST/payments/v5/consents)

Método para a criação do consentimento para iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/consents`

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsPostConsents_v4.csv)

## **Consultar consentimento para iniciação de pagamento** : (GET /payments/v5/consents/{consentId})

Método para consultar o consentimento para iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/consents/{consentId}`

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsGetConsentsConsentId_v4.csv)

## **Pix - Criar iniciação de pagamento** : (POST /payments/v5/pix/payments)

Método para a criação de uma iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/pix/payments`

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsPostPixPayments_v4.csv)

## **Pix - Consultar iniciação de pagamento** : (GET /payments/v5/pix/payments/{paymentId})

Método para consultar uma iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/pix/payments/{paymentId}`.

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsGetPixPaymentsPaymentId_v4.csv)

## **Pix - Cancelar iniciação de pagamento** : (PATCH /payments/v5/pix/payments/{paymentId})

Método para cancelar uma iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/pix/payments/{paymentId}`.

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsPatchPixPaymentsPaymentId_v4.csv)

## **Pix - Consultar iniciação de pagamento a partir do consentimento** : (GET /payments/v5/consents/{consentId}/pix/payments)

Método para cancelar todos os pagamentos referentes ao mesmo consentimento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/pix/payments/consents/{consentId}`.

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsPatchPixPaymentsConsentId_v4.csv)

## **Pix - Cancelar iniciação de pagamento** : (PATCH /payments/v5/consents/{consentId}/pix/payments)

Método para cancelar todos os pagamentos referentes ao mesmo consentimento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/pix/payments/consents/{consentId}`.

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsPatchPixPaymentsConsentId_v4.csv)

## Páginas desta seção

- [Adaptações para Consultas de Recursos na API Pagamentos entre Versões 4.0.1 e 5.0.0](adaptacoes-para-consultas-de-recursos-na-api.md)
- [Diagrama de Sequência - v5.0.0 - [SV] Pagamentos](diagrama-de-sequencia-v5.0.0-sv-pagamentos.md)
- [Escopo da API de Pagamentos - v5.0.0 - [SV] Pagamentos](escopo-da-api-de-pagamentos-v5.0.0-sv-pagame.md)
- [Máquina de Estados - v5.0.0 - [SV] Pagamentos](maquina-de-estados-v5.0.0-sv-pagamentos.md)
- [Validação de informações no DICT - v5.0.0 - [SV] Pagamentos](validacao-de-informacoes-no-dict-v5.0.0-sv-p.md)
