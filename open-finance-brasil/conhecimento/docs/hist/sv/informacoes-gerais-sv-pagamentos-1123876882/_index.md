---
id: "1123876882"
titulo: "Informações Gerais - [SV] Pagamentos Automáticos - v2.2.0-rc.2"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1123876882/Informa+es+Gerais+-+SV+Pagamentos+Autom+ticos+-+v2.2.0-rc.2"
atualizado: "2025-09-11"
versao_pagina: 1
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos Automáticos > Histórico de Especificações - [SV] Pagamentos Automáticos > v2.2.0-rc.2 – [SV] Pagamentos Automáticos"
historico: true
---

# Informações Gerais - [SV] Pagamentos Automáticos - v2.2.0-rc.2

## **Visão geral**

A API tem como objetivo coletar o consentimento e realizar a iniciação de pagamento entre bancos, instituições financeiras e é acessível também à estabelecimentos comerciais participantes do Open Finance Brasil.

Os recursos estão disponíveis para pagadores que possuem registro em uma instituição detentora de conta participante do Open Finance, independentemente de serem pessoa física ou jurídica.

## **Conteúdo comum entre os produtos**

Para o entendimento correto do produto você deve levar em consideração as informações presentes na página [[SV] Iniciação de Pagamentos - Conteúdo comum entre os produtos](../../../sv/sv-iniciacao-de-pagamentos-conte/_index.md).

## **Criar consentimento para iniciação de pagamento** : (POST /automatic-payments/v2/recurring-consents)

Método para a criação do consentimento para iniciação de pagamento.

### Dicionário de dados

Campos de resposta do endpoint de /recurring-consents
[automaticPaymentsPostRec…](_index.md)

## **Consultar consentimento para iniciação de pagamento** : (GET /automatic-payments/v2/recurring-consents/{recurringConsentId})

Método para consultar o consentimento para iniciação de pagamento.

### Dicionário de dados

Campos de resposta do endpoint de /recurring-consents
[automaticPaymentsGetRecu…](_index.md)

## **Editar, rejeitar ou revogar consentimento para iniciação de pagamento** : (PATCH /automatic-payments/v2/recurring-consents/{recurringConsentId})

Método para consultar o consentimento para iniciação de pagamento.

### Dicionário de dados

Campos de resposta do endpoint de /recurring-consents/{recurringConsentId}
[automaticPaymentsPatchRe…](_index.md)

## **Pix - Criar iniciação de pagamento** : (POST /automatic-payments/v2/pix/recurring-payments)

Método para a criação de uma iniciação de pagamento.

### Dicionário de dados

Campos de resposta do endpoint de /pix/recurring-payments
[automaticPaymentsPostPix…](_index.md)

## **Pix - Criar nova tentativa de pagamento para Pix Automático**: (POST /automatic-payments/v2/pix/recurring-payments/{originalRecurringPaymentId}/retry)

Cria nova tentativa de pagamento para o Pix Automático.

### Dicionário de dados

Campos de resposta do endpoint de /pix/recurring-payments
[automaticPaymentsPostPix…](_index.md)

## **Pix - Consultar iniciação de pagamento** : (GET /automatic-payments/v2/pix/recurring-payments)

Método para a criação de uma iniciação de pagamento.

### Dicionário de dados

Campos de resposta do endpoint de /pix/recurring-payments

## **Pix - Consultar iniciação de pagamento** : (GET /automatic-payments/v2/pix/recurring-payments/{recurringPaymentId})

Método para consultar uma iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de /pix/recurring-payments/{recurringPaymentId}.
[automaticPaymentsGetPixR…](_index.md)

## **Pix - Cancelar iniciação de pagamento** : (PATCH /automatic-payments/v2/pix/recurring-payments/{recurringPaymentId})

Método para cancelar uma iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de /pix/recurring-payments/{recurringPaymentId}.
[automaticPaymentsPatchPi…](_index.md)

## Páginas desta seção

- [Adaptações para consultas de recursos entre as versões 1.0.0 e 2.2.0-rc.2 ou superiores da API Pagamentos Automáticos](adaptacoes-para-consultas-de-recursos-entre.md)
- [Edição do consentimento - v2.2.0-rc.2 - [SV] Pagamentos Automáticos](edicao-do-consentimento-v2.2.0-rc.2-sv-pagam.md)
- [Máquina de Estados - v2.2.0-rc.2 - [SV] Pagamentos Automáticos](maquina-de-estados-v2.2.0-rc.2-sv-pagamentos.md)
- [Tentativas Intradia e Extradia para Pix automático - v2.2.0-rc.2 - [SV] Pagamentos Automáticos](tentativas-intradia-e-extradia-para-pix-auto.md)
