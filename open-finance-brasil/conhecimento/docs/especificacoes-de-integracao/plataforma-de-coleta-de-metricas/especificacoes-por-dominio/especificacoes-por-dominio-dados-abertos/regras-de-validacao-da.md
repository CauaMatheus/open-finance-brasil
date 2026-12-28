---
id: "1212088361"
titulo: "Regras de Validação - DA"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1212088361/Regras+de+Valida+o+-+DA"
atualizado: "2026-10-27"
versao_pagina: 5
caminho: "Especificações de Integração > Plataforma de Coleta de Métricas > Especificações por domínio > Especificações por domínio - Dados Abertos"
historico: false
---

# Regras de Validação - DA

v 1.0.2

**Objetivo desta página**

Demonstrar funcionalmente as regras de validação de qualidade de campos básicos e additionalInfos realizados na PCM. Estas validações são utilizadas para aberturas de tickets e monitoramento através do dashboard de Monitoramento Operacional.

**Guia de leitura**

1. Nos endpoints, a referência “v*x*” deve ser substituída pela versão da API que está sendo enviada. Por exemplo, para a versão 4 (v4) dos endpoints de pagamento, enviar “open-banking/automatic-payments/**v*****4***/recurring-consents/{recurringConsentId}”.
2. Nos endpoints, a referência % significa que vale para qualquer conteúdo antes ou depois, de acordo com o endpoint em questão. Por exemplo, “%/automatic-payments/v*x*/recurring-consents%” significa que vale para os endpoints “/open-banking/automatic-payments/v2/recurring-consents” e “/open-banking/automatic-payments/v2/recurring-consents/{recurringConsentId}”.

Dica: não existe a opção de exportar as tabelas para Excel, porém pode-se selecionar o conteúdo da página com CTRL+A, copiar e colar no Excel.

# Dados Abertos

| **Campo** | **Regra** |
|---|---|
| clientIp | **SE**<br>- Role = CLIENT<br>- **E** endpoint = %/opendata-unarranged/% ou %/exchange/% ou %/channels/% ou %/opendata-creditcards/% ou %/opendata-accounts/% ou %/acquiring-services/% ou %/opendata-invoicefinancings/% ou %/opendata-loans/% ou %/opendata-financings/% ou %/investments/% ou %/pension/% ou %/opendata-insurance/% ou %/opendata-capitalization/%<br>- **E** método = GET<br>**ENTÃO**<br>- Se o clientIp for nulo, retorna Nulo<br>- Se o clientIp for vazio, retorna Vazio |
| endpoint | - Se o endpoint for nulo, retorna Nulo<br>- Se o endpoint for vazio, retorna Vazio |
| httpMethod | **SE**<br>- Endpoint = %/opendata-unarranged/% ou %/exchange/% ou %/channels/% ou %/opendata-creditcards/% ou %/opendata-accounts/% ou %/acquiring-services/% ou %/opendata-invoicefinancings/% ou %/opendata-loans/% ou %/opendata-financings/% ou %/investments/% ou %/pension/% ou %/opendata-insurance/% ou %/opendata-capitalization/%<br>- **E** método = GET<br>**ENTÃO**<br>- Se o httpMethod for nulo, retorna Nulo<br>- Se o httpMethod for vazio, retorna Vazio |
| processTimespan | **SE**<br>- Endpoint = %/opendata-unarranged/% ou %/exchange/% ou %/channels/% ou %/opendata-creditcards/% ou %/opendata-accounts/% ou %/acquiring-services/% ou %/opendata-invoicefinancings/% ou %/opendata-loans/% ou %/opendata-financings/% ou %/investments/% ou %/pension/% ou %/opendata-insurance/% ou %/opendata-capitalization/%<br>- **E** método = GET<br>**ENTÃO**<br>- Se o processTimespan for nulo, retorna Nulo<br>- Se o processTimespan for vazio, retorna Vazio |
| statusCode | **SE**<br>- Endpoint = %/opendata-unarranged/% ou %/exchange/% ou %/channels/% ou %/opendata-creditcards/% ou %/opendata-accounts/% ou %/acquiring-services/% ou %/opendata-invoicefinancings/% ou %/opendata-loans/% ou %/opendata-financings/% ou %/investments/% ou %/pension/% ou %/opendata-insurance/% ou %/opendata-capitalization/%<br>- **E** método = GET<br>**ENTÃO**<br>- Se o statusCode for nulo, retorna Nulo<br>- Se o statusCode for vazio, retorna Vazio |
| timestamp | **SE**<br>- Endpoint = %/opendata-unarranged/% ou %/exchange/% ou %/channels/% ou %/opendata-creditcards/% ou %/opendata-accounts/% ou %/acquiring-services/% ou %/opendata-invoicefinancings/% ou %/opendata-loans/% ou %/opendata-financings/% ou %/investments/% ou %/pension/% ou %/opendata-insurance/% ou %/opendata-capitalization/%<br>- **E** método = GET<br>**ENTÃO**<br>- Se o timestamp for nulo, retorna Nulo<br>- Se o timestamp for vazio, retorna Vazio |
