---
id: "2065305445"
titulo: "Testes de longa duração"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305445/Testes+de+longa+dura+o"
atualizado: "2026-08-14"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > Guia de Operação da Ferramenta de Validação em Produção > FVP Manual > Monitoramento FVP - Ciclos > FVP Manual - Fornecedor"
historico: false
---

# Testes de longa duração

Presentes exclusivamente na FVP Manual - Testes Restritos, podendo ser solicitado em ciclos, têm como objetivo validar comportamentos e etapas que ocorrem em dias posteriores à execução inicial (liquidação de pagamentos futuros, tentativas de retry etc.). Como exigem validações em dias subsequentes, o sucesso na etapa inicial não significa que o teste foi concluído;

Os tickets só serão encerrados após a conclusão bem-sucedida de todas as etapas. O detalhamento do tratamento de falhas nos testes de longa duração pode ser encontrado na página: [Fluxo de ticket – Testes de longa duração](../../tratamento-de-tickets-e-falhas/fluxo-de-ticket-testes-de-longa-duracao/_index.md).

## **Como funcionam os testes agendados – longa duração**

- **Execução assíncrona:** execuções de acompanhamento em datas futuras ocorrem automaticamente, sem intervenção do usuário.
- **Persistência:** client_id, consent_id, payment_id e refresh tokens são armazenados de forma segura entre execuções para garantir a continuidade do fluxo.
- **Temporização de negócio:** alinhada às linhas do tempo reais dos pagamentos (ex.: D+2, D+3), com possíveis janelas específicas (ex.: 21:00–23:59 BRT).
- **Salvaguardas automáticas:** acompanhamentos só são agendados se o fluxo inicial for concluído com sucesso.
- **Visibilidade:** a estrutura pode visualizar as execuções agendadas, sua origem e status (agendado, executado, cancelado).

## **Software Statements utilizados nos testes agendados**

Os clients criados a partir dos Software Statements abaixo devem ser mantidos no Servidor de Autorização da instituição e NÃO devem ser deletados nem modificados, pois o mesmo ClientId será utilizado em novos testes:

- 44ffd907-2318-496b-ad91-07bbb0a836da
- 25402dd0-7553-477b-b635-b9ce79da18f2

*Caso a instituição realize a deleção acidental dos Clients atrelados aos Software Statements mencionados, será necessária a exclusão desse mesmo Client também do lado da ferramenta FVP. Mais informações podem ser encontradas na página:* [*Fluxo de deleção de Client.*](../../tratamento-de-tickets-e-falhas/fluxo-de-ticket-testes-de-longa-duracao/delecao-de-clients.md)

Para identificação dos testes Agendados - Longa duração, seguem abaixo os módulos de produtos executados, contendo de 2 a 3 etapas por teste:

- Testes de validação da liquidação de Pix Automático:

  - Teste 1 de 2: automatic-payments_api_automatic-pix-scheduling_1-2_test-module_v2-2
  - Teste 2 de 2: automatic-payments_api_automatic-pix-scheduling_2-2_test-module_v2-2
- Testes de validação de retrys de Pix Automático:

  - Teste 1 de 3: automatic-payments_api_automatic-pix-scheduling-retry_1-3_test-module_v2-2
  - Teste 2 de 3: automatic-payments_api_automatic-pix-scheduling-retry_2-3_test-module_v2-2
  - Teste 3 de 3: automatic-payments_api_automatic-pix-scheduling-retry_3-3_test-module_v2-2
- Testes de validação de Pagamentos Agendados:

  - Teste 1 de 2: payments_api_scheduled-pix-verification_1-2_test-module_v4
  - Teste 2 de 2: payments_api_scheduled-pix-verification_2-2_test-module_v4
- Testes de validação de JSR - Jornada Sem Redirecionamento - Pagamentos Agendados:

  - Teste 1 de 2: enrollments_api_payments_scheduled-pix-verification_1-2_test-module_v4
  - Teste 2 de 2: enrollments_api_payments_scheduled-pix-verification_2-2_test-module_v4
- Testes de validação de JSR - Jornada Sem Redirecionamento - Pagamentos Automáticos:

  - Teste 1 de 2: enrollments_api_automatic-payments_automatic-pix-scheduling_1-2_test-module_v2-2
  - Teste 2 de 2: enrollments_api_automatic-payments_automatic-pix-scheduling_2-2_test-module_v2-2
- Testes de validação de Portabilidade de Crédito:

  - Teste 1 de 3: credit-portability_api_accepted_settlement_1-3_test-module_v1
  - Teste 2 de 3: credit-portability_api_accepted_settlement_2-3_test-module_v1
  - Teste 3 de 3: credit-portability_api_accepted_settlement_3-3_test-module_v1

Os detalhes e o funcionamento de cada teste solicitado, incluindo os critérios de execução e validação de cada módulo, podem ser encontrados na página: [Planos e suas configurações](../planos-e-suas-configuracoes/_index.md)

## Suporte e Dúvidas Adicionais

Caso a instituição tenha dúvidas ou apontamentos de irregularidades, aconselhamos que realizem a abertura de um ticket de Solicitação de Informações via Service Desk: Solicitação de Serviço → Solicitação de Informações → Conformidade → Ferramenta de Validação em Produção (FVP).
