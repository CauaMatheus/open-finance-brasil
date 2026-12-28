---
id: "164560916"
titulo: "Informações Gerais - [SV] Pagamentos - v2.1.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/164560916/Informa+es+Gerais+-+SV+Pagamentos+-+v2.1.0"
atualizado: "2023-12-06"
versao_pagina: 8
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos > Histórico de Especificações - Pagamentos > v2.1.0 – [SV] Pagamentos (Piloto JSR)"
historico: true
---

# Informações Gerais - [SV] Pagamentos - v2.1.0

O conteúdo criado nessa página deve ser utilizado pelas instituições que forem participar do desenvolvimento do piloto da jornada sem redirecionamento. Caso a instituição não tenha se voluntariado a participar seguir com a implementação da versão 3.0.0.

## **Visão geral**

A API tem como objetivo coletar o consentimento e realizar a iniciação de pagamento entre bancos, instituições financeiras e é acessível também à estabelecimentos comerciais participantes do Open Finance Brasil.

Os recursos estão disponíveis para pagadores que possuem registro em uma instituição detentora de conta participante do Open Finance, independentemente de serem pessoa física ou jurídica.

## **Criar consentimento para iniciação de pagamento** : (POST/payments/v2/consents)

Método para a criação do consentimento para iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/consents`

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsPostConsents_v2.csv)

## **Consultar consentimento para iniciação de pagamento** : (GET /payments/v2/consents/{consentId})

Método para consultar o consentimento para iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/consents`

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsGetConsentsConsentId_v2.csv)

## **Pix - Criar iniciação de pagamento** : (POST /payments/v2/pix/payments)

Método para a criação de uma iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/pix/payments`

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsPostPixPayments_v2.csv)

## **Pix - Consultar iniciação de pagamento** : (GET /payments/v2/pix/payments/{paymentId})

Método para consultar uma iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/pix/payments/{paymentId}`.

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsGetPixPaymentsPaymentId_v2.csv)

## **Pix - Cancelar iniciação de pagamento** : (PATCH /payments/v2/pix/payments/{paymentId})

Método para cancelar uma iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/pix/payments/{paymentId}`.

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/paymentsPatchPixPaymentsPaymentId_v2.csv)

## Páginas desta seção

- [Assinatura de Mensagem vs Idempotência - v2.1.0 - [SV] Pagamentos](assinatura-de-mensagem-vs-idempotencia-v2.1.md)
- [Como Assinar o Payload - v2.1.0 - [SV] Pagamentos](como-assinar-o-payload-v2.1.0-sv-pagamentos.md)
- [Convenções de formatação e fuso horário de campos de data e hora - v2.1.0 - [SV] Pagamentos](convencoes-de-formatacao-e-fuso-horario-de-c.md)
- [Diagrama de Sequência - v2.1.0 - [SV] Pagamentos](diagrama-de-sequencia-v2.1.0-sv-pagamentos.md)
- [Idempotência - v2.1.0 - [SV] Pagamentos](idempotencia-v2.1.0-sv-pagamentos.md)
- [Máquina de Estados - v2.1.0 - [SV] Pagamentos](maquina-de-estados-v2.1.0-sv-pagamentos.md)
- [Recomendação Uso de Polling e Controle de Acesso - v2.1.0 - [SV] Pagamentos](recomendacao-uso-de-polling-e-controle-de-ac.md)
- [Validação de informações no DICT - v2.1.0 - [SV] Pagamentos](validacao-de-informacoes-no-dict-v2.1.0-sv-p.md)
