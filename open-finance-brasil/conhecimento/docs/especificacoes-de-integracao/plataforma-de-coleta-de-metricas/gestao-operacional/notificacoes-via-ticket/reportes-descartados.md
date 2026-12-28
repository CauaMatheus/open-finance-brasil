---
id: "1212088347"
titulo: "Reportes Descartados"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1212088347/Reportes+Descartados"
atualizado: "2026-12-09"
versao_pagina: 6
caminho: "Especificações de Integração > Plataforma de Coleta de Métricas > Gestão Operacional > Notificações via ticket"
historico: false
---

# Reportes Descartados

v 1.0.2

## **Objetivo**

Apontar os casos em que os reportes enviados pelas organizações dentro de um determinado período foram descartados e seus motivos.

Para melhor visualização dos dados, é possível consultar os detalhes no Dashboard de Monitoramento Operacional - Aba Reportes Descartados.

## **Escopo**

São analisados os descartes dos reportes de Dados Transacionais e Cadastrais (fases 2 e 4b), Dados de Pagamentos (Fase 3), Hybridflow, Segurança, Portabilidade de Crédito, Estados de Pagamentos e Endpoints Inválidos (Unlisted).

## **Terminologia**

Os termos abaixo estão no contexto da Plataforma de Coleta de Métricas, que por sua vez está no contexto do Open Finance Brasil.

**Client e Server**

Em uma interação, a parte que solicita os dados é chamada de *client*, ao passo que a parte que devolve os dados é *server*. Portanto, supondo que A faça uma consulta em B pelos dados de uma conta, esses dados serão transmitidos por quem recebeu a solicitação, e recebidos por quem a fez. Neste caso, A é o *client* e B é o *server*.

## **Motivos de descartes**

Os motivos de descarte de um reporte dependem de regras específicas para cada campo de cada API. As regras de descarte para cada campo podem ser consultadas em em cada domínio: [Especificações por domínio](../../especificacoes-por-dominio/_index.md).

## **Descarte do reporte**

O processo de identificação e descarte do reporte pode ser encontrado em [Processamento](../../integracao-tecnica/especificacoes-de-reporte/processamento.md)

## **Arquivo de evidências**

Todo ticket aberto possui anexado um arquivo de evidências, onde são listados até 5 fapiInteractionId para cada caso encontrado por dia, para facilitar a investigação das causas pelas organizações.

**Campos do arquivo de evidências**

- role, orgid, nome: informações da organização que enviou os dados (em `unlisted`, o id vem em `organisationid`; em `paymentstatus` e `hybridflow`, o campo role não é gerado)
- parent_orgid: id da organização-mãe (conglomerado)
- data_referencia: data GMT do envio do reporte
- data_descartado: data em que foi feito o descarte do reporte
- status: status do reporte descartado **[confirmar]**
- serverorgid e clientorgid: dados das organizações envolvidas na comunicação (não gerados em `paymentstatus` e `unlisted`)
- api_family, api_version, endpoint, httpmethod, statuscode: identificação do reporte enviado (em Hybridflow, httpmethod e statuscode não são gerados; em `paymentstatus`, nenhum desses campos é gerado)
- os, osversion: sistema operacional e versão informados no reporte (somente Hybridflow) **[confirmar]**
- error1, error2, error3, error4, error5, error6: motivo pelo qual o reporte foi descartado. São apresentados em até 6 campos separados porque é possível que o reporte tenha sido descartado por mais de um motivo; cada motivo é demonstrado separadamente
- evidencias_de_fapi_discarded: lista de até 5 fapiInteractionId descartados pelos motivos apresentados em cada linha (em `unlisted`, a coluna se chama evidencias_de_fapiinteractionid_discarded)
- evidencias_de_reportid_discarded: lista de até 5 reportId descartados pelos motivos apresentados em cada linha. No caso de Hybridflow e Estados de Pagamento, é a única coluna de evidências

**Referências**

Fluxo de pareamento de reportes na PCM

[Processamento](../../integracao-tecnica/especificacoes-de-reporte/processamento.md)
