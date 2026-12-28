---
id: "1005420674"
titulo: "Idempotência - API Portabilidade de Crédito - v1.0.0-beta.3"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1005420674/Idempot+ncia+-+API+Portabilidade+de+Cr+dito+-+v1.0.0-beta.3"
atualizado: "2026-08-06"
versao_pagina: 2
caminho: "Especificações de APIs > Portabilidade de Crédito - PC > [PC] API - Crédito Pessoal sem Consignação > Histórico de Especificações - API Portabilidade de Crédito > v1.0.0-beta.3 - API Portabilidade de Crédito > Informações Gerais - API Portabilidade de Crédito - v1.0.0-beta.3"
historico: true
---

# Idempotência - API Portabilidade de Crédito - v1.0.0-beta.3

- APIs que implementam o conceito de idempotência oferecem maior confiabilidade ao processo e mitigam problemas de inconsistência de informações ou duplicidade de registros. No entanto, aumentam a complexidade da implementação, tornando essencial sua consideração desde a etapa de arquitetura e design do sistema até a codificação.
- Na portabilidade de crédito, existem dois fluxos distintos: a solicitação via Open Finance Brasil (OFB) e via Registradora. Conforme especificado no PRD, o processo de portabilidade ocorre por meio de fluxos assíncronos, com espaçamentos de dias úteis. Isso permite que a Instituição Credora identifique solicitações duplicadas e mantenha o registro mais antigo, alinhado ao escopo regulatório e à gestão de simultaneidade.
