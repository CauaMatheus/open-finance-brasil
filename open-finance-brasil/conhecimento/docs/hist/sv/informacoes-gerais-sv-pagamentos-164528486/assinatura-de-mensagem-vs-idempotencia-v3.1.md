---
id: "164528706"
titulo: "Assinatura de Mensagem vs Idempotência - v3.1.0 - [SV] Pagamentos"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/164528706/Assinatura+de+Mensagem+vs+Idempot+ncia+-+v3.1.0+-+SV+Pagamentos"
atualizado: "2023-12-06"
versao_pagina: 3
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos > Histórico de Especificações - Pagamentos > v3.1.0 – [SV] Pagamentos (Piloto JSR) > Informações Gerais - [SV] Pagamentos - v3.1.0"
historico: true
---

# Assinatura de Mensagem vs Idempotência - v3.1.0 - [SV] Pagamentos

O conteúdo criado nessa página deve ser utilizado pelas instituições que forem participar do desenvolvimento do piloto da jornada sem redirecionamento. Caso a instituição não tenha se voluntariado a participar seguir com a implementação da versão 3.0.0.

O claim jti inserido dentro do JWT da assinatura da mensagem tem como objetivo evitar ataques de repetição e não é utilizado para o controle da idempotência. Desta forma ele deverá ser gerado a cada nova requisição realizada às APIs, independentemente desta ser a requisição para a criação de uma nova operação ou ser a requisição para confirmação de execução de uma operação anterior (idempotente).

As validações referentes a assinatura de mensagens devem preceder as validações de idempotência.
