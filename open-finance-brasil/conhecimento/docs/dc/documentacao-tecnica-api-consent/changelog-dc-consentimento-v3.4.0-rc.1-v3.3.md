---
id: "2089648247"
titulo: "Changelog - [DC] Consentimento - v3.4.0-rc.1 - v3.3.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2089648247/Changelog+-+DC+Consentimento+-+v3.4.0-rc.1+-+v3.3.1"
atualizado: "2026-08-27"
versao_pagina: 1
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Consentimento > Documentação Técnica - API Consentimento"
historico: false
---

# Changelog - [DC] Consentimento - v3.4.0-rc.1 - v3.3.1

## POST /consents

### Request

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| post/requestBody/data/loggedUser/properties | Adicionado - "name" | Adição |  |  |

## GET /consents/{consentId}

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses/200/data/rejection/reason/code | Alterado - "description" | Alteração | Define o código da razão pela qual o consentimento foi rejeitado.<br>- CONSENT_EXPIRED – consentimento que ultrapassou o tempo limite para autorização.<br>- CUSTOMER_MANUALLY_REJECTED – cliente efetuou a rejeição do consentimento manualmente através de interação nas instituições participantes.<br>- CUSTOMER_MANUALLY_REVOKED – cliente efetuou a revogação após a autorização do consentimento.<br>- CONSENT_MAX_DATE_REACHED – consentimento que ultrapassou o tempo limite de compartilhamento.<br>- CONSENT_TECHNICAL_ISSUE – consentimento que foi rejeitado devido a um problema técnico que impossibilita seu uso pela instituição receptora, por exemplo: falha associada a troca do AuthCode pelo AccessToken, durante o processo de Hybrid Flow.<br>- INTERNAL_SECURITY_REASON – consentimento que foi rejeitado devido as políticas de segurança aplicada pela instituição transmissora. | Define o código da razão pela qual o consentimento foi rejeitado.<br>- CONSENT_EXPIRED – consentimento que ultrapassou o tempo limite para autorização.<br>- CUSTOMER_MANUALLY_REJECTED – cliente efetuou a rejeição do consentimento manualmente através de interação nas instituições participantes.<br>- CUSTOMER_MANUALLY_REVOKED – cliente efetuou a revogação após a autorização do consentimento.<br>- CONSENT_MAX_DATE_REACHED – consentimento que ultrapassou o tempo limite de compartilhamento.<br>- CONSENT_TECHNICAL_ISSUE – consentimento que foi rejeitado devido a um problema técnico que impossibilita seu uso pela instituição receptora, por exemplo: falha associada a troca do AuthCode pelo AccessToken, durante o processo de Hybrid Flow.<br>- INTERNAL_SECURITY_REASON – consentimento que foi rejeitado devido as políticas de segurança aplicada pela instituição transmissora.<br>- CONSENT_MISSING_INFORMATION - rejeição por falta do nome do usuário PJ no CIBA. |
| get/responses/200/data/rejection/reason/code/enum | Adicionado - "CONSENT_MISSING_INFORMATION" | Adição |  |  |
