---
id: "219512834"
titulo: "Campos regulatórios - [DC] Consentimento"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/219512834/Campos+regulat+rios+-+DC+Consentimento"
atualizado: "2023-12-06"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Consentimento"
historico: false
---

# Campos regulatórios - [DC] Consentimento

### Campos obrigatórios segundo a regulação

Os campos listados abaixo são obrigatórios por regulação de acordo com o Banco Central.​

Além disso, ao longo da especificação, o atributo x-regulatory-required indica a obrigatoriedade regulatória de cada campo dentro dos objetos.​

Para mais informações sobre preenchimento dos campos e relação com a obrigatoriedade técnica, consulte a página "Obrigatoriedade de campos" na seção "Padrões“.

| **Endpoint** | **Campos** |  | **Regulação** |
|---|---|---|---|
| POST /consents | Requisição | data.loggedUser.document.identification | RESOLUÇÃO CONJUNTA Nº 1 |
| POST /consents | Requisição | data.businessEntity.document.identification | RESOLUÇÃO CONJUNTA Nº 1 |
| POST /consents | Requisição | data.permissions | RESOLUÇÃO CONJUNTA Nº 1 |
| POST /consents | Requisição | data.expirationDateTime | RESOLUÇÃO CONJUNTA Nº 1 |
| POST /consents | Resposta | data.permissions | RESOLUÇÃO CONJUNTA Nº 1 |
| POST /consents | Resposta | data.expirationDateTime | RESOLUÇÃO CONJUNTA Nº 1 |
| GET /consents/{consentId} | Resposta | data.permissions | RESOLUÇÃO CONJUNTA Nº 1 |
| GET /consents/{consentId} | Resposta | data.consentId | RESOLUÇÃO CONJUNTA Nº 1 |
| GET /consents/{consentId} | Resposta | data.expirationDateTime | RESOLUÇÃO CONJUNTA Nº 1 |
| POST /consents/{consentId}/extends | Requisição | data.loggedUser.document.identification | RESOLUÇÃO CONJUNTA Nº 1 |
| POST /consents/{consentId}/extends | Requisição | data.businessEntity.document.identification | RESOLUÇÃO CONJUNTA Nº 1 |
| POST /consents/{consentId}/extends | Requisição | data.expirationDateTime | RESOLUÇÃO CONJUNTA Nº 1 |
| POST /consents/{consentId}/extends | Resposta | data.permissions | RESOLUÇÃO CONJUNTA Nº 1 |
| POST /consents/{consentId}/extends | Resposta | data.expirationDateTime | RESOLUÇÃO CONJUNTA Nº 1 |
| GET /consents/{consentId}/extensions | Resposta | data.loggedUser.document.identification | RESOLUÇÃO CONJUNTA Nº 1 |
| GET /consents/{consentId}/extensions | Resposta | data.expirationDateTime | RESOLUÇÃO CONJUNTA Nº 1 |
