---
id: "628195644"
titulo: "Convenções de formatação e fuso horário de campos de data e hora - v2.0.0-beta.1 - [SV] Pagamentos Automáticos"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/628195644/Conven+es+de+formata+o+e+fuso+hor+rio+de+campos+de+data+e+hora+-+v2.0.0-beta.1+-+SV+Pagamentos+Autom+ticos"
atualizado: "2024-10-11"
versao_pagina: 1
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos Automáticos > Histórico de Especificações - [SV] Pagamentos Automáticos > v2.0.0-beta.1 – [SV] Pagamentos Automáticos > Informações Gerais - [SV] Pagamentos Automáticos - v2.0.0-beta.1"
historico: true
---

# Convenções de formatação e fuso horário de campos de data e hora - v2.0.0-beta.1 - [SV] Pagamentos Automáticos

**Date**
Campos onde o tipo é string($date), o formato utilizado é AAAA-MM-DD.
Exemplo: 2022-12-01, esse formato é especificado pela RFC-3339.
Seu fuso horário atual é o horário de Brasília UTC-3.

**DateTime**
Campos onde o tipo é string($date-time), o formato utilizado é AAAA-MM-DDTHH:MM:SSZ, onde T e Z são marcações, representando T a divisão entre data e horário e Z o timezone UTC.
Exemplo: 2022-12-01T08:30:00Z, esse formato é especificado pela RFC-3339.
Seu fuso horário atual é o UTC.

*Existem algumas inconsistências nas descrições de alguns campos no swagger da API de Serviços - Iniciação de Pagamentos, porém ao implementar leve em consideração as informações aqui registradas.*
