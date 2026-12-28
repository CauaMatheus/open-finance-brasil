---
id: "223773369"
titulo: "Assinatura de Mensagem vs Idempotência - v4.0.0-beta.3 - [SV] Pagamentos"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/223773369/Assinatura+de+Mensagem+vs+Idempot+ncia+-+v4.0.0-beta.3+-+SV+Pagamentos"
atualizado: "2023-12-06"
versao_pagina: 2
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos > Histórico de Especificações - Pagamentos > v4.0.0-beta.3 – [SV] Pagamentos > Informações Gerais - [SV] Pagamentos - v4.0.0-beta.3"
historico: true
---

# Assinatura de Mensagem vs Idempotência - v4.0.0-beta.3 - [SV] Pagamentos

O claim jti inserido dentro do JWT da assinatura da mensagem tem como objetivo evitar ataques de repetição e não é utilizado para o controle da idempotência. Desta forma ele deverá ser gerado a cada nova requisição realizada às APIs, independentemente desta ser a requisição para a criação de uma nova operação ou ser a requisição para confirmação de execução de uma operação anterior (idempotente).

As validações referentes a assinatura de mensagens devem preceder as validações de idempotência.
