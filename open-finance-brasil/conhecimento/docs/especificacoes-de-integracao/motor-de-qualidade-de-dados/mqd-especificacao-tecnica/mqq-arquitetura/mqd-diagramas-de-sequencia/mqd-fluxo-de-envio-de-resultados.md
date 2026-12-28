---
id: "362578754"
titulo: "MQD - Fluxo de Envio de Resultados"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/362578754/MQD+-+Fluxo+de+Envio+de+Resultados"
atualizado: "2026-08-06"
versao_pagina: 6
caminho: "Especificações de Integração > Motor de Qualidade de Dados > MQD - Especificação Técnica > MQQ - Arquitetura > MQD - Diagramas de sequência"
historico: false
---

# MQD - Fluxo de Envio de Resultados

Este fluxo representa o processo de envio de resultados (relatórios) executado na aplicação MQD Client.

![image-20240220-210313.png](../../../../../../assets/362578754/image-20240220-210313.png)

## Passos

Sync Block

## Gatilhos de Envio

O envio de relatórios é disparado por dois critérios (o que ocorrer primeiro):

Sync Block

## Esquema de Report Enviado

![image-20240220-210334.png](../../../../../../assets/362578754/image-20240220-210334.png)

O report contém:

- Identificação da organização (SERVER_ORG_ID)
- Período de referência (início e fim da janela)
- Lista de endpoints validados com contagem de requisições e erros
- Detalhes de erros por campo/propriedade (até um limite configurado)

## Retentativas

Em caso de falha no envio:

- O relatório é mantido em memória para reenvio
- Novos resultados continuam sendo acumulados
- Na próxima janela de tempo, os relatórios pendentes são reenviados
