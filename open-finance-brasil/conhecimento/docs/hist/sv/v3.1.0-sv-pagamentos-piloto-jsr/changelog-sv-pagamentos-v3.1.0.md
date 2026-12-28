---
id: "164528786"
titulo: "Changelog - [SV] Pagamentos - v3.1.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/164528786/Changelog+-+SV+Pagamentos+-+v3.1.0"
atualizado: "2023-12-06"
versao_pagina: 4
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos > Histórico de Especificações - Pagamentos > v3.1.0 – [SV] Pagamentos (Piloto JSR)"
historico: true
---

# Changelog - [SV] Pagamentos - v3.1.0

O conteúdo criado nessa página deve ser utilizado pelas instituições que forem participar do desenvolvimento do piloto da jornada sem redirecionamento. Caso a instituição não tenha se voluntariado a participar seguir com a implementação da versão 3.0.0.

**▸ Alteração na parte de orientações dentro do swagger**

| **Campo** | **O que foi feito?** |
|---|---|
| OpenId | Removido |

**▸ POST /consents**

| **Campo** | **O que foi feito?** |
|---|---|

**▸ GET /consents/{consentId}**

| **Campo** | **O que foi feito?** |
|---|---|

**▸ POST /pix/payments**

| **Campo** | **O que foi feito?** |
|---|---|
| request/data/consentId | Campo adicionado |
| response/201/data/consentId | Restrição adicionada |
| Security | Novo schema ao security |

**▸ GET /pix/payments/{paymentId}**

| **Campo** | **O que foi feito?** |
|---|---|

**▸ PATCH pix/payments/{paymentId}/**

| **Campo** | **O que foi feito?** |
|---|---|
