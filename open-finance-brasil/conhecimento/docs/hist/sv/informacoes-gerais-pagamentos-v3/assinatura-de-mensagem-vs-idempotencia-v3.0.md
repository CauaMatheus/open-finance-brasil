---
id: "136937685"
titulo: "Assinatura de Mensagem vs Idempotência - v3.0.0-beta.1 - Pagamentos"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/136937685/Assinatura+de+Mensagem+vs+Idempot+ncia+-+v3.0.0-beta.1+-+Pagamentos"
atualizado: "2023-07-05"
versao_pagina: 1
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos > Histórico de Especificações - Pagamentos > v3.0.0-beta.1 - Pagamentos > Informações Gerais - Pagamentos - v3.0.0-beta.1"
historico: true
---

# Assinatura de Mensagem vs Idempotência - v3.0.0-beta.1 - Pagamentos

O claim jti inserido dentro do JWT da assinatura da mensagem tem como objetivo evitar ataques de repetição e não é utilizado para o controle da idempotência. Desta forma ele deverá ser gerado a cada nova requisição realizada às APIs, independentemente desta ser a requisição para a criação de uma nova operação ou ser a requisição para confirmação de execução de uma operação anterior (idempotente).

As validações referentes a assinatura de mensagens devem preceder as validações de idempotência.
