---
id: "320144064"
titulo: "Changelog - [SV] Pagamentos Automáticos - v1.0.0-rc.4 - v1.0.0-rc.3"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/320144064/Changelog+-+SV+Pagamentos+Autom+ticos+-+v1.0.0-rc.4+-+v1.0.0-rc.3"
atualizado: "2024-03-05"
versao_pagina: 3
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos Automáticos > Histórico de Especificações - [SV] Pagamentos Automáticos > v1.0.0-rc.4 – [SV] Pagamentos Automáticos"
historico: true
---

# Changelog - [SV] Pagamentos Automáticos - v1.0.0-rc.4 - v1.0.0-rc.3

**A implementação e certificação do Pix Automático está pausada no momento. O produto Transferência Inteligentes (Sweeping Accounts) continua disponível para implementação e certificação.**

[Changelog - [SV] Pagamen…](changelog-sv-pagamentos-automaticos-v1.0.0-rc.4-v1.0.0-rc.3.md)

## POST /pix/recurring-payment

### Request

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| post/requestBody/data/properties | Removido obrigatóriedade no campo 'ibgeTownCode' | Remoção | required |  |
| post/requestBody/data/riskSignals/automatic | Alterado - "description" | Alteração | Representa a coleta de sinais de risco com a presença do usuário [Restrição] Obrigatório de ser enviado quando a transação não oc... | Representa a coleta de sinais de risco sem a presença do usuário [Restrição] Obrigatório de ser enviado quando a transação não oc... |

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| Removido obrigatóriedade no campo 'ibgeTownCode' | Remoção | required |  |  |

## GET /pix/recurring-payments/{recurringPaymentId}

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/properties | Removido obrigatóriedade no campo 'ibgeTownCode' | Remoção | required |  |

## PATCH /pix/recurring-payments/{recurringPaymentId}

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| patch/responses/200/data/properties | Removido obrigatóriedade no campo 'ibgeTownCode' | Remoção | required |  |
