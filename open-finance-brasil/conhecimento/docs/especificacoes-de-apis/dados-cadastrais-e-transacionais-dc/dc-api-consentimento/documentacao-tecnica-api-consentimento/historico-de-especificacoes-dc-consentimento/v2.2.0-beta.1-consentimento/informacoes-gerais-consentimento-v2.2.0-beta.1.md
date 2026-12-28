---
id: "175833211"
titulo: "Informações Gerais - Consentimento - v2.2.0-beta.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/175833211/Informa+es+Gerais+-+Consentimento+-+v2.2.0-beta.1"
atualizado: "2023-09-18"
versao_pagina: 3
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Consentimento > Documentação Técnica - API Consentimento > Histórico de Especificações - [DC] Consentimento > v2.2.0-beta.1 - Consentimento"
historico: true
---

# Informações Gerais - Consentimento - v2.2.0-beta.1

## **Visão Geral**

A API Consents viabiliza a criação, consulta e revogação dos consentimentos para a dados cadastrais e transacionais. (customer-data) do [Open Finance Brasil](https://openfinancebrasil.org.br/).

## **Criar novo pedido de consentimento :** (*POST /consents/v2/consents)*

Método para a criação de um novo consentimento.

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/consentsPostConsents_v2.csv)

[Fazer download dos exemplos](../../../../../../../assets/714440726/consents.csv)

## **Obter detalhes do consentimento identificado por consentId** : (*GET* /consents/v2/consents/{consentId})

Método para obter detalhes do consentimento identificado por consentId.

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/consentsGetConsentsConsentId_v2.csv)

[Fazer download dos exemplos](../../../../../../../assets/101482514/consents_consentId.csv)

## **Deletar / Revogar o consentimento identificado por consentId** : (*DELETE* /consents/v2/consents/{consentId})

Método para deletar / revogar o consentimento identificado por consentId.
