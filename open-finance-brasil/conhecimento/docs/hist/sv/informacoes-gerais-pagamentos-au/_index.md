---
id: "198410603"
titulo: "Informações Gerais - Pagamentos Automáticos - v1.0.0-beta.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/198410603/Informa+es+Gerais+-+Pagamentos+Autom+ticos+-+v1.0.0-beta.1"
atualizado: "2023-10-20"
versao_pagina: 4
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos Automáticos > Histórico de Especificações - [SV] Pagamentos Automáticos > v1.0.0-beta.1 – Pagamentos Automáticos"
historico: true
---

# Informações Gerais - Pagamentos Automáticos - v1.0.0-beta.1

## **Visão geral**

A API tem como objetivo coletar o consentimento e realizar a iniciação de pagamento entre bancos, instituições financeiras e é acessível também à estabelecimentos comerciais participantes do Open Finance Brasil.

Os recursos estão disponíveis para pagadores que possuem registro em uma instituição detentora de conta participante do Open Finance, independentemente de serem pessoa física ou jurídica.

## **Criar consentimento para iniciação de pagamento** : (POST /automatic-payments/v1/recurring-consents)

Método para a criação do consentimento para iniciação de pagamento.

### Dicionário de dados

Campos de resposta do endpoint de /recurring-consents

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/automaticPaymentsPostRecurringConsents_v1.csv)

## **Consultar consentimento para iniciação de pagamento** : (GET /automatic-payments/v1/recurring-consents/{consentId})

Método para consultar o consentimento para iniciação de pagamento.

### Dicionário de dados

Campos de resposta do endpoint de /recurring-consents

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/automaticPaymentsGetRecurringConsentsConsentId_v1.csv)

## **Consultar consentimento para iniciação de pagamento** : (PATCH /automatic-payments/v1/recurring-consents/{consentId})

Método para consultar o consentimento para iniciação de pagamento.

### Dicionário de dados

Campos de resposta do endpoint de /recurring-consents

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/automaticPaymentsPatchRecurringConsentsConsentId_v1.csv)

## **Pix - Criar iniciação de pagamento** : (POST /automatic-payments/v1/pix/recurring-payments)

Método para a criação de uma iniciação de pagamento.

### Dicionário de dados

Campos de resposta do endpoint de /pix/recurring-payments

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/automaticPaymentsPostPixRecurringPayments_v1.csv)

## **Pix - Criar iniciação de pagamento** : (GET /automatic-payments/v1/pix/recurring-payments)

Método para a criação de uma iniciação de pagamento.

### Dicionário de dados

Campos de resposta do endpoint de /pix/recurring-payments

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/automaticPaymentsGetPixRecurringPayments_v1.csv)

## **Pix - Consultar iniciação de pagamento** : (GET /automatic-payments/v1/pix/recurring-payments/{paymentId})

Método para consultar uma iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de /pix/recurring-payments/{paymentId}.

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/automaticPaymentsGetPixRecurringPaymentsPaymentId_v1.csv)

## **Pix - Cancelar iniciação de pagamento** : (PATCH /automatic-payments/v1/pix/recurring-payments/{paymentId})

Método para cancelar uma iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de /pix/recurring-payments/{paymentId}.

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/automaticPaymentsPatchPixRecurringPaymentsPaymentId_v1.csv)

## Páginas desta seção

- [Assinatura de Mensagem vs Idempotência - v1.0.0-beta.1 - Pagamentos Automáticos](assinatura-de-mensagem-vs-idempotencia-v1.0.md)
- [Como Assinar o Payload - v1.0.0-beta.1 - Pagamentos Automáticos](como-assinar-o-payload-v1.0.0-beta.1-pagamen.md)
- [Convenções de formatação e fuso horário de campos de data e hora - v1.0.0-beta.1 - Pagamentos Automáticos](convencoes-de-formatacao-e-fuso-horario-de-c.md)
- [Edição do consentimento - v1.0.0-beta.1 - Pagamentos Automáticos](edicao-do-consentimento-v1.0.0-beta.1-pagame.md)
- [Idempotência - v1.0.0-beta.1 - Pagamentos Automáticos](idempotencia-v1.0.0-beta.1-pagamentos-automa.md)
- [Máquina de Estados - v1.0.0-beta.1 - Pagamentos Automáticos](maquina-de-estados-v1.0.0-beta.1-pagamentos.md)
- [Recomendação Uso de Polling e Controle de Acesso - v1.0.0-beta.1 - Pagamentos Automáticos](recomendacao-uso-de-polling-e-controle-de-ac.md)
