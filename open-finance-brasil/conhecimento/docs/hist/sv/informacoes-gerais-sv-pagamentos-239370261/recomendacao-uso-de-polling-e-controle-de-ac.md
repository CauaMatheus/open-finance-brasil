---
id: "239370409"
titulo: "Recomendação Uso de Polling e Controle de Acesso - v1.0.0-beta.5 - [SV] Pagamentos Automáticos"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/239370409/Recomenda+o+Uso+de+Polling+e+Controle+de+Acesso+-+v1.0.0-beta.5+-+SV+Pagamentos+Autom+ticos"
atualizado: "2023-12-14"
versao_pagina: 1
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos Automáticos > Histórico de Especificações - [SV] Pagamentos Automáticos > v1.0.0-beta.5 – [SV] Pagamentos Automáticos > Informações Gerais - [SV] Pagamentos Automáticos - v1.0.0-beta.5"
historico: true
---

# Recomendação Uso de Polling e Controle de Acesso - v1.0.0-beta.5 - [SV] Pagamentos Automáticos

**A implementação e certificação do Pix Automático está pausada no momento. O produto Transferência Inteligentes (Sweeping Accounts) continua disponível para implementação e certificação.**

A consulta via GET, para verificar o processamento da transação, pode ser efetuada a qualquer momento desde que se respeite os limites da seção "Requisitos não Funcionais". Como sugestão, é indicado que a instituição iniciadora do pagamento implemente um retry exponencial.

### Controle de acesso

O endpoint de consulta de pagamento GET /pix/payments/{​​​paymentId}​​​ deve apenas suportar acesso a partir de access_token emitido por meio de um *grant_type* do tipo `client credentials`, como opção do uso do token vinculado ao consentimento (hybrid flow). Para evitar vazamento de informação, a detentora deve validar que o pagamento consultado pertence ao `client_id` que o criou e, caso haja divergências, retorne um erro HTTP 400.
