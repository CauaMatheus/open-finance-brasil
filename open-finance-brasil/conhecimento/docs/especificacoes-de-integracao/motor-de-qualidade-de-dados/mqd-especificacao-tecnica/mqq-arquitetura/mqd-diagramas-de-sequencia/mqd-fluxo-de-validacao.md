---
id: "362578818"
titulo: "MQD - Fluxo de Validação"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/362578818/MQD+-+Fluxo+de+Valida+o"
atualizado: "2026-08-06"
versao_pagina: 6
caminho: "Especificações de Integração > Motor de Qualidade de Dados > MQD - Especificação Técnica > MQQ - Arquitetura > MQD - Diagramas de sequência"
historico: false
---

# MQD - Fluxo de Validação

Este fluxo representa o processo de validação executado na aplicação MQD Client.

![fluxo_Validation.png](../../../../../../assets/362578818/fluxo_Validation.png)

## Passos

Sync Block

## Seleção de Versão

O VALIDATOR seleciona o JSON Schema com base na seguinte prioridade:

1. Se o header `versionHeader` foi informado → usa a versão especificada
2. Se não informado → usa a versão mais recente configurada para aquele endpoint

## O que é validado

| Aspecto | Validado? |
|---|---|
| Tipos de dados (string, number, boolean, array, object) | ✅ Sim |
| Campos obrigatórios (required) | ✅ Sim |
| Padrões regex (pattern) | ✅ Sim |
| Limites de tamanho (maxLength, minLength, minItems, maxItems) | ✅ Sim |
| Valores permitidos (enum) | ✅ Sim |
| Propriedades não permitidas (additionalProperties: false) | ✅ Sim |
| Regras de negócio (ex: data vencimento > data atual) | ❌ Não |
| Consistência entre campos | ❌ Não |
| Validação de valores numéricos contra limites de negócio | ❌ Não |
