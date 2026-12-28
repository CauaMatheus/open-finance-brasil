---
id: "136937491"
titulo: "Informações Gerais - Pagamentos - v3.0.0-beta.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/136937491/Informa+es+Gerais+-+Pagamentos+-+v3.0.0-beta.1"
atualizado: "2023-07-05"
versao_pagina: 4
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos > Histórico de Especificações - Pagamentos > v3.0.0-beta.1 - Pagamentos"
historico: true
---

# Informações Gerais - Pagamentos - v3.0.0-beta.1

## **Visão geral**

A API tem como objetivo coletar o consentimento e realizar a iniciação de pagamento entre bancos, instituições financeiras e é acessível também à estabelecimentos comerciais participantes do Open Finance Brasil.

Os recursos estão disponíveis para pagadores que possuem registro em uma instituição detentora de conta participante do Open Finance, independentemente de serem pessoa física ou jurídica.

## **Criar consentimento para iniciação de pagamento** : (POST/payments/v3/consents)

Método para a criação do consentimento para iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/consents`

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsPostConsents_v3.csv)

## **Consultar consentimento para iniciação de pagamento** : (GET /payments/v3/consents/{consentId})

Método para consultar o consentimento para iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/consents`

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsGetConsentsConsentId_v3.csv)

## **Pix - Criar iniciação de pagamento** : (POST /payments/v3/pix/payments)

Método para a criação de uma iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/pix/payments`

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsPostPixPayments_v3.csv)

## **Pix - Consultar iniciação de pagamento** : (GET /payments/v3/pix/payments/{paymentId})

Método para consultar uma iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/pix/payments/{paymentId}`.

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsGetPixPaymentsPaymentId_v3.csv)

## **Pix - Cancelar iniciação de pagamento** : (PATCH /payments/v3/pix/payments/{paymentId})

Método para cancelar uma iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/pix/payments/{paymentId}`.

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsPatchPixPaymentsPaymentId_v3.csv)

## Páginas desta seção

- [Assinatura de Mensagem vs Idempotência - v3.0.0-beta.1 - Pagamentos](assinatura-de-mensagem-vs-idempotencia-v3.0.md)
- [Como Assinar o Payload - v3.0.0-beta.1 - Pagamentos](como-assinar-o-payload-v3.0.0-beta.1-pagamen.md)
- [Convenções de formatação e fuso horário de campos de data e hora - v3.0.0-beta.1 - Pagamentos](convencoes-de-formatacao-e-fuso-horario-de-c.md)
- [Diagrama de Sequência - v3.0.0-beta.1 - Pagamentos](diagrama-de-sequencia-v3.0.0-beta.1-pagament.md)
- [Idempotência - v3.0.0-beta.1 - Pagamentos](idempotencia-v3.0.0-beta.1-pagamentos.md)
- [Máquina de Estados - v3.0.0-beta.1 - Pagamentos](maquina-de-estados-v3.0.0-beta.1-pagamentos.md)
- [Recomendação Uso de Polling e Controle de Acesso -  v3.0.0-beta.1 - Pagamentos](recomendacao-uso-de-polling-e-controle-de-ac.md)
- [Validação de erros no funil do consentimento - v3.0.0-beta.1 - Pagamentos](validacao-de-erros-no-funil-do-consentimento.md)
- [Validação de informações no DICT - v3.0.0-beta.1 - Pagamentos](validacao-de-informacoes-no-dict-v3.0.0-beta.md)
