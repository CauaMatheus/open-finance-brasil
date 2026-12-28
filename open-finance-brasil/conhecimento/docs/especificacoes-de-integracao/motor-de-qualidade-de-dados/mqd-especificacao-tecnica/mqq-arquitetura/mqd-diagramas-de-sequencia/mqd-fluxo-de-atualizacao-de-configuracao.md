---
id: "362578786"
titulo: "MQD - Fluxo de Atualização de Configuração"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/362578786/MQD+-+Fluxo+de+Atualiza+o+de+Configura+o"
atualizado: "2026-08-06"
versao_pagina: 8
caminho: "Especificações de Integração > Motor de Qualidade de Dados > MQD - Especificação Técnica > MQQ - Arquitetura > MQD - Diagramas de sequência"
historico: false
---

# MQD - Fluxo de Atualização de Configuração

Este fluxo representa o processo de atualização de configuração do MQD Client.

![image-20240220-210734.png](../../../../../../assets/362578786/image-20240220-210734.png)

## Passos

Sync Block

## O que é sincronizado

O objeto `ConfigurationSettings` recebido no passo 6 contém:

Sync Block

### Estrutura de APIGroupSettings

```
{
  "group": "Dados do Cliente",
  "base_path": "ParameterData//DC",
  "api_list": [
    {
      "api": "Contas",
      "base_path": "accounts",
      "version": "2.4.2",
      "endpoint_base": "/accounts/v2"
    }
  ]
}
```

### Grupos de APIs suportados atualmente

Sync Block

### Taxas de Amostragem por Throughput

O MQD classifica endpoints por volume de tráfego e aplica taxas de amostragem diferenciadas:

Sync Block

> Nota: As taxas padrão são 100% (validação total). O servidor central pode ajustar esses valores conforme necessidade operacional.

## Esquema de Definições de Configuração

O objeto recebido pelo cliente no momento da atualização da configuração está definido abaixo.

![image-20240220-210751.png](../../../../../../assets/362578786/image-20240220-210751.png)

## Frequência de Sincronização

O CONFIGURATION_MANAGER executa a sincronização:

- Na **inicialização** do container
- **Periodicamente** a cada **6 horas** (intervalo padrão configurado)

Se a versão recebida for igual à versão local, nenhum download adicional de schemas é feito (apenas a verificação de versão consome rede).

## Fluxo de Decisão

```
Inicialização / Timer
       │
       ▼
  Solicita token (passos 0-3)
       │
       ▼
  GET /settings (passos 4-7)
       │
       ▼
  Versão diferente? ─── NÃO ──→ Fim (nada a fazer)
       │
      SIM
       │
       ▼
  Baixa schemas novos (passos 9-12)
       │
       ▼
  Atualiza configuração local (passo 13)
       │
       ▼
  Recarrega regras de validação
       │
       ▼
  Fim
```
