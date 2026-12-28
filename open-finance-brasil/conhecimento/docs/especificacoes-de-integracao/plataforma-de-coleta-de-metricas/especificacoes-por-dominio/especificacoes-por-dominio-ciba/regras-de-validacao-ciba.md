---
id: "2235236362"
titulo: "Regras de Validação - CIBA"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2235236362/Regras+de+Valida+o+-+CIBA"
atualizado: "2026-12-22"
versao_pagina: 4
caminho: "Especificações de Integração > Plataforma de Coleta de Métricas > Especificações por domínio > Especificações por domínio - CIBA"
historico: false
---

# Regras de Validação - CIBA

v 1.0.2

**Objetivo desta página**

Demonstrar funcionalmente as regras de validação de qualidade de campos realizadas na PCM para os reportes CIBA. Estas validações são utilizadas para aberturas de tickets e monitoramento através do dashboard de Monitoramento Operacional.

**Guia de leitura**

1. Nos endpoints, a referência “v*x*” deve ser substituída pela versão da API que está sendo enviada. Por exemplo, para a versão 2 (v2) do endpoint de bc-authorize, enviar “/report-api/**v*****2***/ciba/client/bc-authorize”.
2. Nos endpoints, a referência % significa que vale para qualquer conteúdo antes ou depois, de acordo com o endpoint em questão. Por exemplo, “%/server/cb” significa que vale para o endpoint “/report-api/v2/ciba/server/cb”.

Dica: não existe a opção de exportar as tabelas para Excel, porém pode-se selecionar o conteúdo da página com CTRL+A, copiar e colar no Excel.

# CIBA

| **Campo** | **Regra** |
|---|---|
| authReqId | **SE**<br>- Endpoint = %/server/notification, %/server/approval, %/client/bc-authorize, %/client/cb ou %/server/cb, %/server/bc-authorize<br>- **E** o campo error não for informado<br>**ENTÃO**<br>- Se o authReqId for nulo, retorna Nulo<br>- Se o authReqId for vazio, retorna Vazio |
| clientOrgId | **SE**<br>- Role = CLIENT<br>- **E** endpoint = %/client/bc-authorize ou %/client/cb<br>**ENTÃO**<br>- Se o clientOrgId for nulo, retorna Nulo<br>- Se o clientOrgId for vazio, retorna Vazio<br>- Se o REGEX do clientOrgId não for ^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$, retorna Invalido |
| consentId | **SE**<br>- Endpoint = %/client/bc-authorize, %/server/bc-authorize, %/client/cb, %/server/cb, %/server/notification ou %/server/approval<br>**ENTÃO**<br>- Se o consentId for nulo, retorna Nulo<br>- Se o consentId for vazio, retorna Vazio<br>- Se o REGEX do consentId não for ^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$, retorna Invalido |
| consentWasApproved | **SE**<br>- Role = SERVER<br>- **E** endpoint = %/server/approval<br>**ENTÃO**<br>- Se o consentWasApproved for nulo, retorna Nulo<br>- Se o consentWasApproved for vazio, retorna Vazio<br>- Se o consentWasApproved não for TRUE ou FALSE, retorna Invalido |
| error | **SE**<br>- Endpoint = %/client/bc-authorize, %/server/bc-authorize, %/client/cb ou %/server/cb<br>- **E** o campo authReqId não for informado<br>**ENTÃO**<br>- Se o error for nulo, retorna Nulo<br>- Se o error for vazio, retorna Vazio |
| httpMethod | **SE**<br>- Endpoint = %/client/bc-authorize, %/server/bc-authorize, %/client/cb, %/server/cb<br>**ENTÃO**<br>- Se o httpMethod for nulo, retorna Nulo<br>- Se o httpMethod for vazio, retorna Vazio<br>- Se o httpMethod não for POST, GET, PATCH ou DELETE, retorna Invalido |
| loginHint | **SE**<br>- Role = CLIENT<br>- **E** endpoint = %/client/bc-authorize<br>**ENTÃO**<br>- Se o loginHint for nulo, retorna Nulo<br>- Se o loginHint for vazio, retorna Vazio<br>- Se o REGEX do loginHint não for ^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$, retorna Invalido |
| notificationTimeStamp | **SE**<br>- Role = SERVER<br>- **E** endpoint = %/server/notification ou %/server/approval<br>**ENTÃO**<br>- Se o notificationTimeStamp for nulo, retorna Nulo<br>- Se o notificationTimeStamp for vazio, retorna Vazio |
| os | **SE**<br>- Endpoint = %/client/bc-authorize, %/server/bc-authorize, %/client/cb ou %/server/cb<br>**ENTÃO**<br>- Se o os vier preenchido e não for ANDROID, IOS, LINUX, MACOS, OTHER, UNIX ou WINDOWS, retorna Invalido |
| platform | **SE**<br>- Endpoint = %/client/bc-authorize, %/server/bc-authorize, %/client/cb ou %/server/cb<br>**ENTÃO**<br>- Se o platform vier preenchido e não for APP ou BROWSER, retorna Invalido |
| serverOrgId | **SE**<br>- Role = SERVER<br>- **E** endpoint = %/server/bc-authorize, %/server/cb, %/server/notification ou %/server/approval<br>**ENTÃO**<br>- Se o serverOrgId for nulo, retorna Nulo<br>- Se o serverOrgId for vazio, retorna Vazio<br>- Se o REGEX não for ^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$, retorna Invalido |
| statusCode | **SE**<br>- Endpoint = %/client/bc-authorize, %/server/bc-authorize, %/client/cb, %/server/cb<br>**ENTÃO**<br>- Se o statusCode for nulo, retorna Nulo<br>- Se o statusCode for vazio, retorna Vazio<br>- Se o statusCode for menor do que 200 ou maior do que 599, retorna Invalido |
| timestamp | **SE**<br>- Endpoint = %/client/bc-authorize, %/server/bc-authorize, %/client/cb, %/server/cb, %/server/notification ou %/server/approval<br>**ENTÃO**<br>- Se o timestamp for nulo, retorna Nulo<br>- Se o timestamp for vazio, retorna Vazio |
