---
id: "1622016015"
titulo: "Consentimento - Regras de Validação"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1622016015/Consentimento+-+Regras+de+Valida+o"
atualizado: "2026-12-31"
versao_pagina: 17
caminho: "Especificações de Integração > Plataforma de Coleta de Métricas > Especificações por domínio > Especificações por domínio - Dados Cadastrais e Transacionais > Regras de Validação - DC"
historico: false
---

# Consentimento - Regras de Validação

v 1.0.9

**Objetivo desta página**

Demonstrar funcionalmente as regras de validação de qualidade de campos básicos e additionalInfos realizados na PCM. Estas validações são utilizadas para aberturas de tickets e monitoramento através do dashboard de Monitoramento Operacional.

**Guia de leitura**

1. Nos endpoints, a referência “v*x*” deve ser substituída pela versão da API que está sendo enviada. Por exemplo, para a versão 4 (v4) dos endpoints de pagamento, enviar “open-banking/automatic-payments/**v*****4***/recurring-consents/{recurringConsentId}”.
2. Nos endpoints, a referência % significa que vale para qualquer conteúdo antes ou depois, de acordo com o endpoint em questão. Por exemplo, “%/automatic-payments/v*x*/recurring-consents%” significa que vale para os endpoints “/open-banking/automatic-payments/v2/recurring-consents” e “/open-banking/automatic-payments/v2/recurring-consents/{recurringConsentId}”.

Dica: não existe a opção de exportar as tabelas para Excel, porém pode-se selecionar o conteúdo da página com CTRL+A, copiar e colar no Excel.

**IMPORTANTE: as regras destacadas em verde são válidas apenas durante o período de adequação à próxima release.**

# **Dados Cadastrais e Transacionais**

### Consentimento

| **Campo** | **Regra** |
|---|---|
| authorisationFlowIntent | **SE**<br>- Role = CLIENT<br>- **E** endpoint = %consents/v*x*/consents<br>- **E** método = POST<br>**ENTÃO**<br>- Se authorisationFlowIntent for nulo, retorna Nulo<br>- Se authorisationFlowIntent for vazio, retorna Vazio<br>- Se authorisationFlowIntent não for HYBRID_FLOW ou CIBA, retorna Inválido |
| companyProfileInfo | **SE**<br>- Role = CLIENT<br>- **E** personType = PJ ou PESSOA_JURIDICA<br>- **E** endpoint = %consents/v*x*/consents<br>- **E** método = POST<br>**ENTÃO**<br>- Se naturezaJuridica e porteEmpresa forem simultaneamente nulos ou vazios, retorna Nulo/Vazio<br>- Se naturezaJuridica for nulo ou vazio e porteEmpresa estiver preenchido, retorna Incompleto - sem Natureza Juridica<br>- Se naturezaJuridica estiver preenchido e porteEmpresa estiver nulo ou vazio, retorna Incompleto - sem Porte da Empresa |
| consentId | **SE**<br>- Role = CLIENT<br>- **E** endpoint = %/consents/%<br>- **E** não é método POST com statusCode 4xx e 5xx<br>**ENTÃO**<br>- Se o consentId for nulo, retorna Nulo<br>- Se o consentId for vazio, retorna Vazio<br>- Se o REGEX do consentId não for ^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*''%/?#]+, retorna Invalido |
| dropReason | **SE**<br>- Role = SERVER<br>- **E** endpoint = %/consents/v*x*/consents<br>- **E** método = POST<br>**ENTÃO**<br>- Se o dropReason for nulo, retorna Nulo<br>- Se o dropReason for vazio, retorna Vazio<br>- Se o dropReason não for CREDENTIAL_UNAVAILABLE, NONE, NO_CREDENTIAL, NO_AUTHORITY ou NO_AUTHORITY_PERSON_MISMATCH retorna Invalido |
| expirationDateTime | **SE**<br>- Role = CLIENT<br>- **E** endpoint = %/consents/v*x*/consents/%<br>- **E** método = POST ou GET<br>- **E** statusCode não for 4xx e 5xx<br>**ENTÃO**<br>- Se o expirationDateTime estiver ausente ou nulo, não há crítica (consentimento com prazo indeterminado)<br>- Se o expirationDateTime for vazio, retorna Vazio |
| journeyIsLinked | **SE**<br>- Role = CLIENT<br>- **E** endpoint = %/consents/v*x*/consents ou %/consents/v*x*/consents/{consentId}<br>- **E** método = POST ou GET<br>**ENTÃO**<br>- Se o journeyIsLinked for nulo, retorna Nulo<br>- Se o journeyIsLinked for vazio, retorna Vazio<br>- Se o journeyIsLinked não for true ou false, retorna Invalido |
| personType | **SE**<br>- Role = CLIENT<br>- **E** endpoint = %/consents<br>- **E** método = POST<br>**ENTÃO**<br>- Se o personType for nulo, retorna Nulo<br>- Se o personType for vazio, retorna Vazio<br>- Se o personType não for PF, PJ, PESSOA_NATURAL ou PESSOA_JURIDICA, retorna Invalido |
| rejectedBy | **SE**<br>- Role = CLIENT<br>- **E** endpoint = %/consents/v*x*/consents/%<br>- **E** método = GET<br>- **E** statusCode não for 4xx e 5xx<br>- **E** status = REJECTED<br>**ENTÃO**<br>- Se o rejectedBy for nulo, retorna Nulo<br>- Se o rejectedBy for vazio, retorna Vazio<br>- Se o rejectedBy não for USER, ASPSP ou TPP, retorna Invalido |
| rejectionReasonCode | **SE**<br>- Role = CLIENT<br>- **E** endpoint = %/consents/v*x*/consents/%<br>- **E** método = GET<br>- **E** statusCode não for 4xx e 5xx<br>- **E** status = REJECTED<br>**ENTÃO**<br>- Se o rejectionReasonCode for nulo, retorna Nulo<br>- Se o rejectionReasonCode for vazio, retorna Vazio<br>- Se o rejectionReasonCode não for CONSENT_EXPIRED, CUSTOMER_MANUALLY_REJECTED, CUSTOMER_MANUALLY_REVOKED, CONSENT_MAX_DATE_REACHED, CONSENT_TECHNICAL_ISSUE, INTERNAL_SECURITY_REASON ou CONSENT_MISSING_INFORMATION, retorna Invalido |
| status | **SE**<br>- Role = CLIENT<br>- **E** endpoint = %/consents/{consentId}<br>- **E** método = GET<br>- **E** statusCode não é 4xx ou 5xx<br>**ENTÃO**<br>- Se o status for nulo, retorna Nulo<br>- Se o status for vazio, retorna Vazio<br>- Se o status não for AWAITING_AUTHORISATION, AUTHORISED ou REJECTED retorna Invalido |
| tokenId | **SE**<br>- Role = CLIENT<br>- **E** endpoint = %/consents/%<br>- **E** statusCode não é 4xx ou 5xx<br>**ENTÃO**<br>- Se o tokenId for nulo, retorna Nulo<br>- Se o tokenId for vazio, retorna Vazio |
