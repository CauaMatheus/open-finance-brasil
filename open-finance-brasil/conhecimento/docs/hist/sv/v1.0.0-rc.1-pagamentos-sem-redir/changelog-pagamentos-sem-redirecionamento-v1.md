---
id: "157450653"
titulo: "Changelog - Pagamentos sem Redirecionamento - v1.0.0-rc.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/157450653/Changelog+-+Pagamentos+sem+Redirecionamento+-+v1.0.0-rc.1"
atualizado: "2023-08-14"
versao_pagina: 2
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos sem Redirecionamento > Histórico de Especificações - [SV] Pagamento sem Redirecionamento > v1.0.0-rc.1 - Pagamentos sem Redirecionamento"
historico: true
---

# Changelog - Pagamentos sem Redirecionamento - v1.0.0-rc.1

**▸ POST /enrollments**

| **Campo** | **O que foi feito?** |
|---|---|

**▸ GET /enrollments/{enrollmentId}**

| **Campo** | **O que foi feito?** |
|---|---|

**▸ PATCH /enrollments/{enrollmentId}**

| **Campo** | **O que foi feito?** |
|---|---|

**▸ POST /enrollments/{enrollmentId}/fido-registration-options**

| **Campo** | **O que foi feito?** |
|---|---|

**▸ POST /enrollments/{enrollmentId}/fido-registration**

| **Campo** | **O que foi feito?** |
|---|---|

**▸ POST /enrollments/{enrollmentId}/fido-sign-options**

| **Campo** | **O que foi feito?** |
|---|---|

**▸ POST /enrollments/{enrollmentId}/risk-signals**

| **Campo** | **O que foi feito?** |
|---|---|
| endpoint | Endpoint criado |
| endpoint | Adicionar status code: 204<br>- 400<br>- 401<br>- 403<br>- 405<br>- 406<br>- 415<br>- 422<br>- 429<br>- 500<br>- 529<br>- default |
| /data/integrity | Novo objeto |

**▸ POST /consents/{consentId}/authorize**

| **Campo** | **O que foi feito?** |
|---|---|
| /data/fidoAssertion | Objeto criado |
