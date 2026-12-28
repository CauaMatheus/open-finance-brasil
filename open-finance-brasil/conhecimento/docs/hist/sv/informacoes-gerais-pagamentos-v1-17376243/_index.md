---
id: "17376243"
titulo: "Informações Gerais - Pagamentos - v1.1.0-rc1.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17376243/Informa+es+Gerais+-+Pagamentos+-+v1.1.0-rc1.0"
atualizado: "2022-10-27"
versao_pagina: 1
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos > Histórico de Especificações - Pagamentos > v1.1.0-rc1.0 - Pagamentos"
historico: true
---

# Informações Gerais - Pagamentos - v1.1.0-rc1.0

## **Visão Geral**

A API tem como objetivo coletar o consentimento e realizar a iniciação de pagamento entre bancos e instituições financeiras e acessível também à estabelecimentos comerciais participantes do Open Finance Brasil.

Os recursos estão disponíveis para pagadores que possuem vínculo com uma instituição detentora de conta participante do Open Finance, independentemente de serem pessoa física ou jurídica.

## **Criar consentimento para iniciação de pagamento:** (POST /payments/v1/consents)

Método para a criação do consentimento para iniciação de pagamento.

Para consultar os payloads correspondentes ao tipo do pagamento PIX, [acesse aqui.](orientacoes-v1.1.0-rc1.0.md)

### **Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/paymentsPostConsents_v1.csv)

## **Consultar consentimento para iniciação de pagamento**: (GET /payments/v1/consents/{consentId})

Método para consultar o consentimento para iniciação de pagamento.

### **Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/paymentsGetConsentsConsentId_v1.csv)

## **Revogar consentimento de pagamento**: (PATCH /payments/v1/consents/{consentId})

Método para revogação do consentimento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/consents`

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/paymentsPatchPixPayments_v1.csv)

## **Pix - Criar iniciação de pagamento**: (POST /payments/v1/pix/payments)

Método para a criação de uma iniciação de pagamento.

### **Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/paymentsPostPixPayments_v1.csv)

## **Pix - Consultar iniciação de pagamento**: (GET /payments/v1/pix/payments/{paymentId})

Método para consultar uma iniciação de pagamento.

### **Dicionário de dados**

Campos de resposta do endpoint de `/pix/payments`.

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/paymentsGetPixPaymentsPaymentId_v1.csv)

## Páginas desta seção

- [Assinatura de Mensagem vs Idempotência - Pagamentos - v1.1.0-rc1.0](assinatura-de-mensagem-vs-idempotencia-pagam.md)
- [Como Assinar o Payload - Pagamentos - v1.1.0-rc1.0](como-assinar-o-payload-pagamentos-v1.1.0-rc1.md)
- [Diagrama de Sequência - Pagamentos - v1.1.0-rc1.0](diagrama-de-sequencia-pagamentos-v1.1.0-rc1.md)
- [Idempotência - Pagamentos - v1.1.0-rc1.0](idempotencia-pagamentos-v1.1.0-rc1.0.md)
- [Máquina de Estados  - Pagamentos - v1.1.0-rc1.0](maquina-de-estados-pagamentos-v1.1.0-rc1.0.md)
- [Orientações - v1.1.0-rc1.0](orientacoes-v1.1.0-rc1.0.md)
- [Recomendação Uso de Polling e Controle de Acesso - Pagamentos - v1.1.0-rc1.0](recomendacao-uso-de-polling-e-controle-de-ac.md)
