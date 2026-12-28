---
id: "2065305416"
titulo: "FVP Manual - Fornecedor"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305416/FVP+Manual+-+Fornecedor"
atualizado: "2026-12-02"
versao_pagina: 6
caminho: "Diretrizes Técnicas e Operacionais > Guia de Operação da Ferramenta de Validação em Produção > FVP Manual > Monitoramento FVP - Ciclos"
historico: false
---

# FVP Manual - Fornecedor

A FVP Manual - Testes Restritos permite que o fornecedor execute testes nos servidores das instituições em produção. Caso o fornecedor contratado possua conta aberta na instituição, ele será o responsável pela execução do ciclo na FVP Manual. Para mais informações, acesse a página: [Responsabilidades de execução — Restritos e Abertos](../monitoramento-fvp-ciclos/quem-executa-os-testes.md).

Nos ciclos da FVP Manual Restrito, se identificada falha na execução do fornecedor de um teste solicitado, um ticket com as evidências é direcionado à instituição via Service Desk. Para encerrá-lo, uma reexecução com sucesso deve ser obtida exclusivamente pelo fornecedor. O detalhamento do tratamento de falhas pode ser encontrado na página [Fluxo Reexecução e contestação](../tratamento-de-tickets-e-falhas/reexecucao-e-contestacao.md).

As instituições podem acompanhar os resultados e as responsabilidades de cada ciclo visitando a página: [Dashboard do ciclo FVP Manual Aberta no QuickSight](https://sa-east-1.quicksight.aws.amazon.com/sn/account/openfinance-brasil/dashboards/68dbb82b-76df-425f-a07f-7865067dd735/sheets/68dbb82b-76df-425f-a07f-7865067dd735_7585736a-24f7-4a87-be83-1a47937e3901).

![att_0_for_2065039758.png](../../../assets/2065305416/att_0_for_2065039758.png)

*Abaixo, conforme discussão e definição do Squad Sandbox, está detalhado o ciclo vigente da FVP Manual - Testes Restritos, relativo ao ciclo de **Dezembro de 2026**:*

*Os detalhes e o funcionamento de cada teste solicitado, incluindo os critérios de execução e validação de cada módulo, podem ser encontrados na página:* [*Planos e suas configurações.*](../planos-e-suas-configuracoes/_index.md)

| **Produto/API** | **Plano de teste** | **Módulo de teste** |
|---|---|---|
| Pagamentos Automáticos v2.2.1 — Pix Automático | Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP | automatic-payments_api_automatic-pix-scheduling_1-2_test-module_v2-2-1 |
| Vínculo de Dispositivo v2.2.0 + Pagamentos v5 | Enrollments API - v2.3.0 - Payments Scheduling - Restricted FVP | enrollments_api_payments_scheduled-pix-verification_1-2_test-module_v5 |
| Pagamentos Automáticos v2.2.1 — Transferências Inteligentes | Automatic Payments API – v2.2.1 - Sweeping – Open FVP | fvp_automatic-payments_api_sweeping-accounts-core_test-module_v2-2-1 |
| Dados do Cliente | Customer Data APIs – v2/v3 - Happy Path – Open FVP | fvp-customer_data_unique_happy_path_test-module |
| Jornada Otimizada + Pix Automático | Optimised Journey – v1.0 – Core – Open FVP | fvp-optimised-journey_automatic-pix_test-module-v1 |
| Jornada Otimizada + JSR | Optimised Journey – v1.0 - Enrollments API - v2.3.0 – Open FVP | fvp-optimised-journey_enrollments-balances_test-module-v1 |
| Jornada Otimizada + Transferências Inteligentes | Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 – Open FVP | fvp-optimised-journey_sweeping_payments-balances_test-module-v1 |
| Pagamentos v5.0 | Payments API – v5.0 - Open FVP | fvp-payments_api_recurring-payments-custom-not-cancelled_open_test-module_v5 |

Para mais informações sobre o a estrutura temporal dos ciclos, prazos e regras de reexecução, você pode acessar na página: [Ciclos - Calendário de execução](../guia-de-operacao-da-ferramenta-d/o-que-e-ciclo-de-monitoramento.md)

## Suporte e Dúvidas Adicionais

Caso a instituição tenha dúvidas ou apontamentos de irregularidades, aconselhamos que realizem a abertura de um ticket de Solicitação de Informações via Service Desk: Solicitação de Serviço → Solicitação de Informações → Conformidade → Ferramenta de Validação em Produção (FVP).

## Páginas desta seção

- [Testes de longa duração](testes-de-longa-duracao.md)
