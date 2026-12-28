---
id: "1623392268"
titulo: "Cartão de Crédito - Regras de Validação"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1623392268/Cart+o+de+Cr+dito+-+Regras+de+Valida+o"
atualizado: "2026-12-09"
versao_pagina: 6
caminho: "Especificações de Integração > Plataforma de Coleta de Métricas > Especificações por domínio > Especificações por domínio - Dados Cadastrais e Transacionais > Regras de Validação - DC"
historico: false
---

# Cartão de Crédito - Regras de Validação

v 1.0.4

**Objetivo desta página**

Demonstrar funcionalmente as regras de validação de qualidade de campos básicos e additionalInfos realizados na PCM. Estas validações são utilizadas para aberturas de tickets e monitoramento através do dashboard de Monitoramento Operacional.

**Guia de leitura**

1. Nos endpoints, a referência % significa que vale para qualquer conteúdo antes ou depois, de acordo com o endpoint em questão. Por exemplo, “%/credit-cards-accounts/%” significa que vale para os endpoints “/open-banking/credit-cards-accounts/v2/accounts” e “/open-banking/credit-cards-accounts/v2/accounts/{creditCardAccountId}/limits”.

Dica: não existe a opção de exportar as tabelas para Excel, porém pode-se selecionar o conteúdo da página com CTRL+A, copiar e colar no Excel.

# **Dados Cadastrais e Transacionais**

### Cartão de Crédito

| **Campo** | **Regra** |
|---|---|
| consentId | **SE**<br>- Role = CLIENT<br>- **E** endpoint = %/credit-cards-accounts/%<br>- **E** método = GET<br>**ENTÃO**<br>- Se o consentId for nulo, retorna Nulo<br>- Se o consentId for vazio, retorna Vazio<br>- Se o REGEX do consentId não for ^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*''%/?#]+, retorna Invalido |
| tokenId | **SE**<br>- Role = CLIENT<br>- **E** endpoint = %/credit-cards-accounts/%<br>- **E** statusCode não é 4xx ou 5xx<br>**ENTÃO**<br>- Se o tokenId for nulo, retorna Nulo<br>- Se o tokenId for vazio, retorna Vazio |
