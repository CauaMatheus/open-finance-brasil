---
id: "405995765"
titulo: "Changelog - [SV] Vínculo de dispositivo - v1.3.1 - v1.3.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/405995765/Changelog+-+SV+V+nculo+de+dispositivo+-+v1.3.1+-+v1.3.0"
atualizado: "2024-05-15"
versao_pagina: 2
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos sem Redirecionamento > Histórico de Especificações - [SV] Pagamento sem Redirecionamento > v1.3.1 - [SV] Vínculo de dispositivo"
historico: true
---

# Changelog - [SV] Vínculo de dispositivo - v1.3.1 - v1.3.0

[Changelog - [SV] Vínculo…](changelog-sv-vinculo-de-dispositivo-v1.3.1-v1.3.0.md)

## GET /enrollments/{enrollmentId}

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| /data/cancellation/reason/rejectionReason​ | Alterado - "description" | Alteração | REJEITADO_TEMPO_EXPIRADO_AUTHORISATION ​ | REJEITADO_TEMPO_EXPIRADO_RISK_SIGNALS |

## PATCH /enrollments/{enrollmentId}

### Resquest

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| /data/cancellation/reason/rejectionReason​ | Alterado - "description" | Alteração | REJEITADO_TEMPO_EXPIRADO_AUTHORISATION ​ | REJEITADO_TEMPO_EXPIRADO_RISK_SIGNALS |

## POST /enrollments/{enrollmentId}/fido-registration-options

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| post/responses/201/data/challenge | Alterado - "description" | Alteração | Sequência de bytes aleatórios gerados pelo servidor FIDO2. Deve ser o valor em formato base64url. | Sequência de bytes aleatórios gerados pelo servidor FIDO2. Deve ser o valor em formato base64url sem padding. |

## POST /enrollments/{enrollmentId}/fido-sign-options

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| post/responses/201/data/challenge | Alterado - "description" | Alteração | Sequência de bytes aleatórios gerados pelo servidor FIDO2, codificados em base64. | Sequência de bytes aleatórios gerados pelo servidor FIDO2. Deve ser o valor em formato base64url sem padding. |
