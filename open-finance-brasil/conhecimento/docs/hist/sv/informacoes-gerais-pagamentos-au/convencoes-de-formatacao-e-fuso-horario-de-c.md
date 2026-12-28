---
id: "198410755"
titulo: "Convenções de formatação e fuso horário de campos de data e hora - v1.0.0-beta.1 - Pagamentos Automáticos"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/198410755/Conven+es+de+formata+o+e+fuso+hor+rio+de+campos+de+data+e+hora+-+v1.0.0-beta.1+-+Pagamentos+Autom+ticos"
atualizado: "2023-10-18"
versao_pagina: 1
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos Automáticos > Histórico de Especificações - [SV] Pagamentos Automáticos > v1.0.0-beta.1 – Pagamentos Automáticos > Informações Gerais - Pagamentos Automáticos - v1.0.0-beta.1"
historico: true
---

# Convenções de formatação e fuso horário de campos de data e hora - v1.0.0-beta.1 - Pagamentos Automáticos

**Date**
Campos onde o tipo é string($date), o formato utilizado é AAAA-MM-DD.
Exemplo: 2022-12-01, esse formato é especificado pela RFC-3339.
Seu fuso horário atual é o horário de Brasília UTC-3.

**DateTime**
Campos onde o tipo é string($date-time), o formato utilizado é AAAA-MM-DDTHH:MM:SSZ, onde T e Z são marcações, representando T a divisão entre data e horário e Z o timezone UTC.
Exemplo: 2022-12-01T08:30:00Z, esse formato é especificado pela RFC-3339.
Seu fuso horário atual é o UTC.

*Existem algumas inconsistências nas descrições de alguns campos no swagger da API de Serviços - Iniciação de Pagamentos, porém ao implementar leve em consideração as informações aqui registradas.*
