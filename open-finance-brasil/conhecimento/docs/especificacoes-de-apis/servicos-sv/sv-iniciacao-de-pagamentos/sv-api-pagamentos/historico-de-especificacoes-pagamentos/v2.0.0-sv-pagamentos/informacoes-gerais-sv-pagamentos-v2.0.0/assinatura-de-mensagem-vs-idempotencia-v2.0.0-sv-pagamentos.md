---
id: "24182973"
titulo: "Assinatura de Mensagem vs Idempotência - v2.0.0 - [SV] Pagamentos"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/24182973/Assinatura+de+Mensagem+vs+Idempot+ncia+-+v2.0.0+-+SV+Pagamentos"
atualizado: "2023-12-06"
versao_pagina: 3
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos > Histórico de Especificações - Pagamentos > v2.0.0 - [SV] Pagamentos > Informações Gerais - [SV] Pagamentos - v2.0.0"
historico: true
---

# Assinatura de Mensagem vs Idempotência - v2.0.0 - [SV] Pagamentos

O claim jti inserido dentro do JWT da assinatura da mensagem tem como objetivo evitar ataques de repetição e não é utilizado para o controle da idempotência. Desta forma ele deverá ser gerado a cada nova requisição realizada às APIs, independentemente desta ser a requisição para a criação de uma nova operação ou ser a requisição para confirmação de execução de uma operação anterior (idempotente).

As validações referentes a assinatura de mensagens devem preceder as validações de idempotência.
