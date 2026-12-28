---
id: "312049890"
titulo: "Assinatura de Mensagem vs Idempotência - v1.0.0-rc.3 - [SV] Pagamentos Automáticos"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/312049890/Assinatura+de+Mensagem+vs+Idempot+ncia+-+v1.0.0-rc.3+-+SV+Pagamentos+Autom+ticos"
atualizado: "2024-02-27"
versao_pagina: 1
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos Automáticos > Histórico de Especificações - [SV] Pagamentos Automáticos > v1.0.0-rc.3 – [SV] Pagamentos Automáticos > Informações Gerais - [SV] Pagamentos Automáticos - v1.0.0-rc.3"
historico: true
---

# Assinatura de Mensagem vs Idempotência - v1.0.0-rc.3 - [SV] Pagamentos Automáticos

**A implementação e certificação do Pix Automático está pausada no momento. O produto Transferência Inteligentes (Sweeping Accounts) continua disponível para implementação e certificação.**

O claim jti inserido dentro do JWT da assinatura da mensagem tem como objetivo evitar ataques de repetição e não é utilizado para o controle da idempotência. Desta forma ele deverá ser gerado a cada nova requisição realizada às APIs, independentemente desta ser a requisição para a criação de uma nova operação ou ser a requisição para confirmação de execução de uma operação anterior (idempotente).

As validações referentes a assinatura de mensagens devem preceder as validações de idempotência.
