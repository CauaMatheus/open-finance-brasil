---
id: "1558675457"
titulo: "SLA de Envio - Estados de Pagamento - SV"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1558675457/SLA+de+Envio+-+Estados+de+Pagamento+-+SV"
atualizado: "2026-12-18"
versao_pagina: 8
caminho: "Especificações de Integração > Plataforma de Coleta de Métricas > Gestão Operacional > Notificações via ticket"
historico: false
---

# SLA de Envio - Estados de Pagamento - SV

v 1.0.2

## **Objetivo**

Apontar os casos em que o envio dos reportes pelas organizações não ocorreu dentro do SLA de D+1 até às 08:00 (horário de Brasília, equivalente a 11:00 UTC).

## **Escopo**

São analisados envios dos reportes de Estados de Pagamento.

## **Terminologia**

Os termos abaixo estão no contexto da Plataforma de Coleta de Métricas, que por sua vez está no contexto do Open Finance Brasil.

**Client e Server**

Em uma interação, a parte que solicita os dados é chamada de *client*, ao passo que a parte que devolve os dados é *server*. Portanto, supondo que A faça uma consulta em B pelos dados de uma conta, esses dados serão transmitidos por quem recebeu a solicitação, e recebidos por quem a fez. Neste caso, A é o *client* e B é o *server*.

## **Forma de avaliação do percentual de SLA**

Diariamente são apurados os reportes que não cumpriram o SLA de envio da seguinte forma:

1. Contam-se todos os reportes de uma determinada referência, enviados pela organização que foram recebidos pela PCM após D+1 às 08:00 (horário de Brasília, equivalente a 11:00 UTC)

Em um exemplo prático:

- Apuração em 03/08/2025 para o Banco X
- Quantidade de reportes de 01/08/2025 enviados pelo Banco X após 02/08/2025 às 08:00 (horário de Brasília) = 2
- Neste exemplo, o Banco X receberá um ticket de não cumprimento do SLA

## **Pontos importantes**

- Todos os prazos de SLA usam o horário de Brasília (UTC-3). 08:00 em Brasília equivale a 11:00 UTC.
- Diferentemente do cálculo de SLA de 95% até D+1 08:00 (horário de Brasília, equivalente a 11:00 UTC), não existe pareamento para reportes de Estado de Pagamento e, por consequência, não existem reportes “faltantes” na visão de contraparte.
- Não existe um percentual mínimo, envio recebimento de reporte fora do SLA de D+1 às 08:00 (horário de Brasília, equivalente a 11:00 UTC) provoca a emissão de ticket.
- A apuração ocorre em D+2 e considera os reportes recebidos pela PCM até aquele momento. Reportes recebidos depois não entram no ticket da referência.

## **Arquivo de evidências**

Todo ticket aberto possui anexado um arquivo de evidências, onde são listados até 5 reportId para cada caso encontrado por dia, para facilitar a investigação das causas pelas organizações.

 Nome do arquivo: `[paymentstatus]-sla - <organização> - <dd-mm-aaaa>.csv`

**Campos do arquivo de evidências**

- orgid: id da organização reportadora do reporte
- organisationname: nome da organização reportadora do reporte
- parent_orgid: id da organização-mãe (conglomerado)
- data_ref: data de referência do reporte (eventDateTime)
- qtd_reportes_fora_sla: quantidade de reportes enviados fora do SLA de D+1 às 08:00 (horário de Brasília, equivalente a 11:00 UTC)
- evidencias_reports: até 5 reportId de exemplo
