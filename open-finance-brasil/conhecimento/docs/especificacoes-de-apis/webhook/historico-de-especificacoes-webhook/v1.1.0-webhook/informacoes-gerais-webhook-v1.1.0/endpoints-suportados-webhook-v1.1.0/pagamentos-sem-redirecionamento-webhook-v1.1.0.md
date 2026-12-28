---
id: "161448066"
titulo: "Pagamentos sem redirecionamento - Webhook - v1.1.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/161448066/Pagamentos+sem+redirecionamento+-+Webhook+-+v1.1.0"
atualizado: "2023-09-13"
versao_pagina: 3
caminho: "Especificações de APIs > Webhook > Histórico de Especificações - Webhook > v1.1.0 - Webhook > Informações Gerais - Webhook - v1.1.0 > Endpoints suportados - Webhook - v1.1.0"
historico: true
---

# Pagamentos sem redirecionamento - Webhook - v1.1.0

## Jornada sem redirecionamento

### Notificação sobre a vinculação da conta

- Os eventos que acionarão notificações na máquina de estados do vínculo de conta da jornada sem redirecionamento serão os status REJECTED e REVOKED;

![webhook-maq-estados-vinculacao.png](../../../../../../../assets/1436549234/webhook-maq-estados-vinculacao.png)

- No diagrama de exemplo abaixo, é possível identificar como será o comportamento para a consulta do vínculo da conta entre a iniciadora de pagamentos e a detentora de contas;

![image-20230817-175443.png](../../../../../../../assets/1436549234/image-20230817-175443.png)
