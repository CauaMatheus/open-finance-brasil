---
id: "1622016022"
titulo: "Recursos - Regras de Validação"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1622016022/Recursos+-+Regras+de+Valida+o"
atualizado: "2026-10-27"
versao_pagina: 5
caminho: "Especificações de Integração > Plataforma de Coleta de Métricas > Especificações por domínio > Especificações por domínio - Dados Cadastrais e Transacionais > Regras de Validação - DC"
historico: false
---

# Recursos - Regras de Validação

v 1.0.4

**Objetivo desta página**

Demonstrar funcionalmente as regras de validação de qualidade de campos básicos e additionalInfos realizados na PCM. Estas validações são utilizadas para aberturas de tickets e monitoramento através do dashboard de Monitoramento Operacional.

**Guia de leitura**

1. Nos endpoints, a referência “v*x*” deve ser substituída pela versão da API que está sendo enviada. Por exemplo, para a versão 4 (v4) dos endpoints de pagamento, enviar “open-banking/automatic-payments/**v*****4***/recurring-consents/{recurringConsentId}”.
2. Nos endpoints, a referência % significa que vale para qualquer conteúdo antes ou depois, de acordo com o endpoint em questão. Por exemplo, “%/automatic-payments/v*x*/recurring-consents%” significa que vale para os endpoints “/open-banking/automatic-payments/v2/recurring-consents” e “/open-banking/automatic-payments/v2/recurring-consents/{recurringConsentId}”.

Dica: não existe a opção de exportar as tabelas para Excel, porém pode-se selecionar o conteúdo da página com CTRL+A, copiar e colar no Excel.

# **Dados Cadastrais e Transacionais**

### Recursos

| **Campo** | **Regra** |
|---|---|
| consentId | **SE**<br>- Role = CLIENT<br>- **E** endpoint = %/resources/%<br>- **E** método = GET<br>**ENTÃO**<br>- Se o consentId for nulo, retorna Nulo<br>- Se o consentId for vazio, retorna Vazio<br>- Se o REGEX do consentId não for ^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*''%/?#]+, retorna Invalido |
| statusSummary | **SE**<br>- Role = CLIENT<br>- **E** endpoint = %/resources/%<br>- **E** método = GET<br>- **E** statusCode = 200<br>**ENTÃO**<br>- Se available, unavailable, temporary_unavailable e pending_authorisation forem nulos, retorna Nulo<br>- Se available, unavailable, temporary_unavailable e pending_authorisation forem vazios, retorna Vazio |
| tokenId | **SE**<br>- Role = CLIENT<br>- **E** endpoint = %/resources/%<br>- **E** statusCode não é 4xx ou 5xx<br>**ENTÃO**<br>- Se o tokenId for nulo, retorna Nulo<br>- Se o tokenId for vazio, retorna Vazio |
