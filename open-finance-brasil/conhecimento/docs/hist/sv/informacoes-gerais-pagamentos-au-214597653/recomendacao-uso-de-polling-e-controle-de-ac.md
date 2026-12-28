---
id: "214597781"
titulo: "Recomendação Uso de Polling e Controle de Acesso - v1.0.0-beta.2 - Pagamentos Automáticos"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/214597781/Recomenda+o+Uso+de+Polling+e+Controle+de+Acesso+-+v1.0.0-beta.2+-+Pagamentos+Autom+ticos"
atualizado: "2023-11-10"
versao_pagina: 1
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos Automáticos > Histórico de Especificações - [SV] Pagamentos Automáticos > v1.0.0-beta.2 – Pagamentos Automáticos > Informações Gerais - Pagamentos Automáticos - v1.0.0-beta.2"
historico: true
---

# Recomendação Uso de Polling e Controle de Acesso - v1.0.0-beta.2 - Pagamentos Automáticos

A consulta via GET, para verificar o processamento da transação, pode ser efetuada a qualquer momento desde que se respeite os limites da seção "Requisitos não Funcionais". Como sugestão, é indicado que a instituição iniciadora do pagamento implemente um retry exponencial.

### Controle de acesso

O endpoint de consulta de pagamento GET /pix/payments/{​​​paymentId}​​​ deve apenas suportar acesso a partir de access_token emitido por meio de um *grant_type* do tipo `client credentials`, como opção do uso do token vinculado ao consentimento (hybrid flow). Para evitar vazamento de informação, a detentora deve validar que o pagamento consultado pertence ao `client_id` que o criou e, caso haja divergências, retorne um erro HTTP 400.
