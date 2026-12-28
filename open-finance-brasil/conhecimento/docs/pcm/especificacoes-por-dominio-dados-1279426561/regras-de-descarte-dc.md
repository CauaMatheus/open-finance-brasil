---
id: "1212383245"
titulo: "Regras de Descarte - DC"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1212383245/Regras+de+Descarte+-+DC"
atualizado: "2026-11-17"
versao_pagina: 4
caminho: "Especificações de Integração > Plataforma de Coleta de Métricas > Especificações por domínio > Especificações por domínio - Dados Cadastrais e Transacionais"
historico: false
---

# Regras de Descarte - DC

v 1.0.1

**Objetivo desta página**

Demonstrar funcionalmente as regras de descartes de reportes realizados na PCM. Estas regras são utilizadas para aberturas de tickets e monitoramento através do dashboard de Monitoramento Operacional.

Dica: não existe a opção de exportar as tabelas para Excel, porém pode-se selecionar o conteúdo da página com CTRL+A, copiar e colar no Excel.

# **Private API - Dados Cadastrais e Transacionais**

| **Campo** | **Regra** |
|---|---|
| additionalInfo | **Informação não enviada**<br>- **Invalid type: additionalInfo: Required:** additonalInfo não enviado; na ausência de additonalInfo, deve ser informada uma matriz vazia<br>**Conteúdo inválido**<br>- **additionalInfo should not be empty:** additonalInfo vazio; na ausência de additonalInfo, deve ser informada uma matriz vazia |
| Campos additionalInfo | **Conteúdo inválido**<br>Valida se o campo é do tipo string |
| clientOrgId | **Informação não enviada**<br>- **Invalid type: clientOrgId: Required:** campo ClientOrgId ausente<br>- **Missing property: clientOrgId:** campo clientOrgId ausente<br>**Conteúdo inválido**<br>- **clientOrgId 'xxxx' is invalid to role 'CLIENT':** clientOrgId informado é inválido para o role CLIENT<br>- **invalid format: clientOrgId: Invalid uuid:** clientOrgId não está no formato UUID<br>- **Invalid field type, clientOrgId must be a valid UUID:** clientOrgId não está no formato UUID<br>- **Requester id mismatch with clientOrgId:** clientOrgId informado no role CLIENT não é a mesma organização reportadora<br>- **invalid value: Client organization ID not in directory:** clientOrgId não cadastrado no diretório |
| clientSSId | **Informação não enviada**<br>- **Invalid type: clientSSId: Required:** campo clientSSId ausente<br>- **Missing property: clientSSId:** campo clientSSId ausente<br>**Conteúdo inválido**<br>- **invalid format: : Unrecognized key(s) in object: 'clientSSId':** conteúdo do campo clientSSId inválido<br>- **Invalid field type, clientSSId should not be empty:** campo clientSSId não pode estar vazio<br>- **Invalid format: clientSSId: Invalid uuid:** formato do clientSSId inválido, deve estar no formato UUID<br>- **Invalid value: Client SSID not found in combined org IDs:** campo clientSSId inválido, não encontrado na combinação de org IDs |
| correlationId | **Conteúdo inválido**<br>- **Invalid format: correlationId: Invalid correlationId format:** formato do correlationId inválido (não pode ter mais de 100 caracteres) |
| endpoint | **Informação não enviada**<br>- **Invalid type: endpoint: Required; validation error: undefined:** campo endpoint ausente<br>**Conteúdo inválido**<br>- **Missing property, endpoint can't be empty:** campo endpoint não pode estar vazio |
| endpointUriPrefix | **Informação não enviada**<br>- **Invalid type: endpointUriPrefix: Required:** campo endpointUriPrefix ausente<br>**Conteúdo inválido**<br>- **Invalid format: : Unrecognized key(s) in object: 'endpointUriPrefix':** conteúdo do campo endpointUriPrefix inválido |
| fapiInteractionId | **Informação não enviada**<br>- **Missing property: fapiInteractionId is required:** campo fapiInteractionId ausente<br>**Conteúdo inválido**<br>- **Invalid format: fapiInteractionId must match format “uuid”:** campo fapiInteractionId com formato inválido (UUID) ou com menos de 36 caracteres<br>- **Invalid format: : Unrecognized key(s) in object: 'fapiinteractionid':** conteúdo do campo fapiInteractionId inválido<br>- **Invalid type: fapiInteractionId mismatch. Ensure the ID is not "00000000-0000-0000-0000-000000000000.":** formato do campo fapiInteractionId inválido |
| httpMethod | **Informação não enviada**<br>- **Invalid type: httpMethod: Required:** campo httpMethod ausente<br>**Conteúdo inválido**<br>- **Invalid format: : Unrecognized key(s) in object: 'httpmethod':** conteúdo do campo httpMethod inválido<br>- **Invalid value: httpMethod: Invalid enum value. Expected ‘GET' \| 'POST' \| 'PUT' \| 'PATCH' \| 'DELETE', received 'HEAD’:** conteúdo do campo httpMethod inválido, recebido conteúdo não determinado no enum do campo |
| processTimespan | **Informação não enviada**<br>- **Invalid type: processTimespan: Required:** campo processTimespan ausente<br>**Conteúdo inválido**<br>- **Invalid value: processTimespan must be greater than zero:** campo processTimespan deve ter valor maior do que zero |
| role | **Informação não enviada**<br>- **Invalid type: role: Required** campo role ausente<br>**Conteúdo inválido**<br>- **Invalid value: role: Invalid enum value. Expected 'SERVER' \| 'CLIENT', received 'xxxx':** conteúdo do campo role inválido, recebido conteúdo não determinado no enum do campo |
| serverOrgId | **Informação não enviada**<br>- **Invalid type: serverOrgId: Required; missing property: serverOrgId:** campo serverOrgId ausente<br>- **Missing property: serverOrgId:** campo serverOrgId ausente<br>**Conteúdo inválido**<br>- **Invalid field type, serverOrgId must be a valid UUID:** serverOrgId não está no formato UUID<br>- **Requester id mismatch with serverOrgId:** serverOrgId informado no role SERVER não é a mesma organização reportadora<br>- **Requester mismatch: serverOrgId:** serverOrgId informado no role SERVER não é a mesma organização reportadora<br>- **serverOrgId 'xxxx' is invalid to role 'SERVER':** serverIrgId informado é inválido para o role SERVER |
| statusCode | **Informação não enviada**<br>- **Invalid type: statusCode: Required:** campo statusCode ausente<br>**Conteúdo inválido**<br>- **Invalid value: statusCode must be between 200 and 599:** campo statusCode com valor menor do que 200 ou maior do que 599<br>- **Missing property, statusCode can't be empty:** campo statusCode não pode estar vazio |
| timestamp | **Conteúdo inválido**<br>- **Error not mapped or not expected by validations: Report is too old:** campo timestamp com data passada de 7 dias<br>- **Invalid format: timestamp: Invalid date:** conteúdo do campo timestamp inválido<br>- **Missing property, timestamp can't be empty:** campo timestamp não pode estar vazio |
