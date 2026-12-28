---
id: "1212219393"
titulo: "Qualidade de Dados"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1212219393/Qualidade+de+Dados"
atualizado: "2026-12-08"
versao_pagina: 4
caminho: "Especificações de Integração > Plataforma de Coleta de Métricas > Gestão Operacional > Notificações via ticket"
historico: false
---

# Qualidade de Dados

v 1.0.1

## **Objetivo**

Apontar os casos em que a qualidade dos dados dos reportes enviados pelas organizações dentro de um determinado período não cumpriu as regras definidas.

Para melhor visualização dos dados, é possível consultar os detalhes no Dashboard de Monitoramento Operacional - Aba Qualidade de Reportes

## **Escopo**

São analisados os dados (comuns e additionalinfo) dos reportes de Dados Transacionais e Cadastrais (fases 2 e 4b) e Dados de Pagamentos (Fase 3), Hybridflow, Segurança, Portabilidade de Crédito, Estados de Pagamento e Estoque de Consentimentos.

## **Terminologia**

Os termos abaixo estão no contexto da Plataforma de Coleta de Métricas, que por sua vez está no contexto do Open Finance Brasil.

**Client e Server**

Em uma interação, a parte que solicita os dados é chamada de *client*, ao passo que a parte que devolve os dados é *server*. Portanto, supondo que A faça uma consulta em B pelos dados de uma conta, esses dados serão transmitidos por quem recebeu a solicitação, e recebidos por quem a fez. Neste caso, A é o *client* e B é o *server*.

## **Motivos da crítica de qualidade**

Os motivos de crítica de qualidade de um reporte dependem de regras específicas para cada campo de cada API. As regras de validação para cada campo podem ser consultadas em em cada domínio: [Especificações por domínio](../../especificacoes-por-dominio/_index.md)

## **Arquivo de evidências**

Todo ticket aberto possui anexado um arquivo de evidências, onde são listados até 5 fapiInteractionId para cada caso encontrado por dia, para facilitar a investigação das causas pelas organizações.

**Campos do arquivo de qualidade (**`[<domínio>]-qualidade-de-dados-mr`**, para clients, payments, security, credit-portability e hybridflow)**

- orgid, organisationname, parent_orgid: informações da organização que enviou os dados (parent_orgid quando existir)ts_to_date_gmt: data GMT do reporte
- role: role do reporte (client ou server)
- endpoint, httpmethod, statuscode, api_family, api_version: identificação do reporte enviado
- clientorgid e serverorgid: dados das organizações envolvidas na comunicação
- message: mensagem da crítica
- fapi_ids: lista de fapiInteractionId criticados. No caso de Hybridflow, são os reportId relacionados

**Estados de Pagamento**

- organisationid, organisationname, parent_orgid: informações da organização que enviou os dados
- data_ref: data de referência do reporte
- clientorgid_status, qtd_paymentid_status, paymenttype_status, rejectionreason_status, cancellationreason_status, paymentstatus_status, consentid_status, paymentid_status: crítica de qualidade encontrada em cada campo
- evidencias_consentid_qtd_paymentid: evidências de consentId relacionadas à quantidade de paymentId
- evidencias_reports: reportId de exemplo

**Estoque de Consentimentos**

- id_org, organisationname: organização que enviou os dados
- mensagem: motivo da crítica de qualidade
- data_referencia: data de referência
- nm_role: role da organização no consentimento
- org_invalida: organização inválida identificada no estoque
- qtd_unico: quantidade de consentimentos únicos afetados
- total_ativo: total de consentimentos ativos
