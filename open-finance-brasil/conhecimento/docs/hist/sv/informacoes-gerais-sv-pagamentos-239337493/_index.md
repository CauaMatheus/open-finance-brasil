---
id: "239337493"
titulo: "Informações Gerais - [SV] Pagamentos - v4.0.0-beta.4"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/239337493/Informa+es+Gerais+-+SV+Pagamentos+-+v4.0.0-beta.4"
atualizado: "2023-12-14"
versao_pagina: 2
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos > Histórico de Especificações - Pagamentos > v4.0.0-beta.4 – [SV] Pagamentos"
historico: true
---

# Informações Gerais - [SV] Pagamentos - v4.0.0-beta.4

## **Visão geral**

A API tem como objetivo coletar o consentimento e realizar a iniciação de pagamento entre bancos, instituições financeiras e é acessível também à estabelecimentos comerciais participantes do Open Finance Brasil.

Os recursos estão disponíveis para pagadores que possuem registro em uma instituição detentora de conta participante do Open Finance, independentemente de serem pessoa física ou jurídica.

## **Criar consentimento para iniciação de pagamento** : (POST/payments/v4/consents)

Método para a criação do consentimento para iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/consents`

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsPostConsents_v4.csv)

## **Consultar consentimento para iniciação de pagamento** : (GET /payments/v4/consents/{consentId})

Método para consultar o consentimento para iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/consents/{consentId}`

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsGetConsentsConsentId_v4.csv)

## **Pix - Criar iniciação de pagamento** : (POST /payments/v4/pix/payments)

Método para a criação de uma iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/pix/payments`

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsPostPixPayments_v4.csv)

## **Pix - Consultar iniciação de pagamento** : (GET /payments/v4/pix/payments/{paymentId})

Método para consultar uma iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/pix/payments/{paymentId}`.

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsGetPixPaymentsPaymentId_v4.csv)

## **Pix - Cancelar iniciação de pagamento** : (PATCH /payments/v4/pix/payments/{paymentId})

Método para cancelar uma iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/pix/payments/{paymentId}`.

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsPatchPixPaymentsPaymentId_v4.csv)

## **Pix - Cancelar iniciação de pagamento** : (PATCH /payments/v4/pix/payments/consents/{consentId})

Método para cancelar todos os pagamentos referentes ao mesmo consentimento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/pix/payments/consents/{consentId}`.

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsPatchPixPaymentsConsentId_v4.csv)

## Páginas desta seção

- [Assinatura de Mensagem vs Idempotência - v4.0.0-beta.4 - [SV] Pagamentos](assinatura-de-mensagem-vs-idempotencia-v4.0.md)
- [Como Assinar o Payload - v4.0.0-beta.4 - [SV] Pagamentos](como-assinar-o-payload-v4.0.0-beta.4-sv-paga.md)
- [Convenções de formatação e fuso horário de campos de data e hora - v4.0.0-beta.4 - [SV] Pagamentos](convencoes-de-formatacao-e-fuso-horario-de-c.md)
- [Diagrama de Sequência - v4.0.0-beta.4 - [SV] Pagamentos](diagrama-de-sequencia-v4.0.0-beta.4-sv-pagam.md)
- [Idempotência - v4.0.0-beta.4 - [SV] Pagamentos](idempotencia-v4.0.0-beta.4-sv-pagamentos.md)
- [Máquina de Estados - v4.0.0-beta.4 - [SV] Pagamentos](maquina-de-estados-v4.0.0-beta.4-sv-pagament.md)
- [Recomendação Uso de Polling e Controle de Acesso - v4.0.0-beta.4 - [SV] Pagamentos](recomendacao-uso-de-polling-e-controle-de-ac.md)
- [Validação de informações no DICT - v4.0.0-beta.4 - [SV] Pagamentos](validacao-de-informacoes-no-dict-v4.0.0-beta.md)
