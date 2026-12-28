---
id: "362578657"
titulo: "MQQ - Arquitetura"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/362578657/MQQ+-+Arquitetura"
atualizado: "2026-08-06"
versao_pagina: 7
caminho: "Especificações de Integração > Motor de Qualidade de Dados > MQD - Especificação Técnica"
historico: false
---

# MQQ - Arquitetura

1. Arquitetura
2. [Proxy reverso](mqd-proxy-reverso.md)
3. [Diagramas de Sequência](../mqd-diagramas-de-sequencia/_index.md)

   1. [Fluxo da Receptora](../mqd-diagramas-de-sequencia/mqd-fluxo-da-receptora.md)
   2. [Fluxo da Transmissora](../mqd-diagramas-de-sequencia/mqd-fluxo-da-transmissora.md)
   3. [Fluxo de Atualização de Configuração](../mqd-diagramas-de-sequencia/mqd-fluxo-de-atualizacao-de-configuracao.md)
   4. [Fluxo de Validação](../mqd-diagramas-de-sequencia/mqd-fluxo-de-validacao.md)
   5. [Fluxo de Envio de Resultados](../mqd-diagramas-de-sequencia/mqd-fluxo-de-envio-de-resultados.md)

## Arquitetura

Apesar de ter sido criada como um monolito, a aplicação MQD – Client foi desenvolvida com um desacoplamento em componentes, o que permitirá futuramente dividi-la em seções menores (microserviços) se necessário.

![image-20240220-204539.png](../../../assets/362578657/image-20240220-204539.png)

## Componentes

Sync Block

## Grupos de APIs Suportados

O MQD Client valida respostas de dois grupos de APIs:

Sync Block

## Convivência de Versões

O MQD suporta validação de múltiplas versões de uma mesma API simultaneamente. A instituição pode especificar a versão desejada através do header `versionHeader` na requisição ao `/ValidateResponse`. Caso não informado, a versão mais recente configurada será utilizada.

## Arquitetura Server-Side (Visão Resumida)

O lado servidor do MQD é composto por componentes Lambda na AWS que processam os relatórios enviados pelos clientes:

Sync Block

## Páginas desta seção

- [MQD - Diagramas de sequência](../mqd-diagramas-de-sequencia/_index.md)
- [MQD - Proxy reverso](mqd-proxy-reverso.md)
