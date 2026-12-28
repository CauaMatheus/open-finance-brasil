---
id: "142671891"
titulo: "Informações Gerais - Pagamentos - v3.0.0-beta.2"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/142671891/Informa+es+Gerais+-+Pagamentos+-+v3.0.0-beta.2"
atualizado: "2023-07-14"
versao_pagina: 2
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos > Histórico de Especificações - Pagamentos > v3.0.0-beta.2 - Pagamentos"
historico: true
---

# Informações Gerais - Pagamentos - v3.0.0-beta.2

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

- [Assinatura de Mensagem vs Idempotência - v3.0.0-beta.2 - Pagamentos](assinatura-de-mensagem-vs-idempotencia-v3.0.md)
- [Como Assinar o Payload - v3.0.0-beta.2 - Pagamentos](como-assinar-o-payload-v3.0.0-beta.2-pagamen.md)
- [Convenções de formatação e fuso horário de campos de data e hora - v3.0.0-beta.2 - Pagamentos](convencoes-de-formatacao-e-fuso-horario-de-c.md)
- [Diagrama de Sequência - v3.0.0-beta.2 - Pagamentos](diagrama-de-sequencia-v3.0.0-beta.2-pagament.md)
- [Idempotência - v3.0.0-beta.2 - Pagamentos](idempotencia-v3.0.0-beta.2-pagamentos.md)
- [Máquina de Estados - v3.0.0-beta.2 - Pagamentos](maquina-de-estados-v3.0.0-beta.2-pagamentos.md)
- [Recomendação Uso de Polling e Controle de Acesso -  v3.0.0-beta.2 - Pagamentos](recomendacao-uso-de-polling-e-controle-de-ac.md)
- [Validação de informações no DICT - v3.0.0-beta.2 - Pagamentos](validacao-de-informacoes-no-dict-v3.0.0-beta.md)
