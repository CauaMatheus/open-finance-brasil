---
id: "1212285004"
titulo: "Regras de Validação - SG"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1212285004/Regras+de+Valida+o+-+SG"
atualizado: "2026-10-27"
versao_pagina: 6
caminho: "Especificações de Integração > Plataforma de Coleta de Métricas > Especificações por domínio > Especificações por domínio - Segurança"
historico: false
---

# Regras de Validação - SG

v 1.0.3

**Objetivo desta página**

Demonstrar funcionalmente as regras de validação de qualidade de campos básicos e additionalInfos realizados na PCM. Estas validações são utilizadas para aberturas de tickets e monitoramento através do dashboard de Monitoramento Operacional.

**Guia de leitura**

1. Nos endpoints, a referência “v*x*” deve ser substituída pela versão da API que está sendo enviada. Por exemplo, para a versão 4 (v4) dos endpoints de pagamento, enviar “open-banking/automatic-payments/**v*****4***/recurring-consents/{recurringConsentId}”.
2. Nos endpoints, a referência % significa que vale para qualquer conteúdo antes ou depois, de acordo com o endpoint em questão. Por exemplo, “%/automatic-payments/v*x*/recurring-consents%” significa que vale para os endpoints “/open-banking/automatic-payments/v2/recurring-consents” e “/open-banking/automatic-payments/v2/recurring-consents/{recurringConsentId}”.

Dica: não existe a opção de exportar as tabelas para Excel, porém pode-se selecionar o conteúdo da página com CTRL+A, copiar e colar no Excel.

# Segurança

| **Campo** | **Regra** |
|---|---|
| consentId | **SE**<br>- Role = CLIENT<br>- **E** endpoint = %/token<br>- **E** método = POST<br>- **E** statusCode não é 4xx ou 5xx<br>- **E** grantType = AUTHORIZATION_CODE ou REFRESH_TOKEN<br>**ENTÃO**<br>- Se o consentId e enrollmentId forem ambos vazios ou nulos, retorna Obrigatorio o preenchimento ou do consentId ou do enrollmentId<br>- Se o REGEX do consentId não bater com ^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*''%/?#]+, retorna Invalido |
| enrollmentId | **SE**<br>- Role = CLIENT<br>- **E** endpoint = %/token<br>- **E** método = POST<br>- **E** statusCode não é 4xx ou 5xx<br>- **E** grantType = AUTHORIZATION_CODE ou REFRESH_TOKEN<br>**ENTÃO**<br>- Se o consentId e enrollmentId forem ambos vazios ou nulos, retorna Obrigatorio o preenchimento ou do consentId ou do enrollmentId |
| grantType | **SE**<br>- Role = CLIENT<br>- **E** endpoint = %/token<br>- **E** método = POST<br>**ENTÃO**<br>- Se o grantType for nulo, retorna Nulo<br>- Se o grantType for vazio, retorna Vazio<br>- Se o grantType não for AUTHORIZATION_CODE, REFRESH_TOKEN ou CLIENT_CREDENTIALS, retorna Invalido |
| tokenId | **SE**<br>- Role = CLIENT<br>- **E** endpoint = %/token<br>- **E** método = POST<br>- **E** statusCode = 200<br>**ENTÃO**<br>- Se o tokenId for nulo, retorna Nulo<br>- Se o tokenId for vazio, retorna Vazio |
| webhookEnable | **SE**<br>- Role = CLIENT<br>- **E** endpoint = %/register<br>- **E** método = POST ou PUT<br>- **OU** endpoint = %/register/{clientId}<br>- E método = PUT<br>**ENTÃO**<br>- Se o webhookEnable for nulo, retorna Nulo<br>- Se o webhookEnable for vazio, retorna Vazio<br>- Se o webhookEnable não for TRUE ou FALSE, retorna Invalido |
