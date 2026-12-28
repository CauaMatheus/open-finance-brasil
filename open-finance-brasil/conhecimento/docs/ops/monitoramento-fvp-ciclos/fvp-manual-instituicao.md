---
id: "2065305387"
titulo: "FVP Manual - Instituição"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305387/FVP+Manual+-+Institui+o"
atualizado: "2026-12-02"
versao_pagina: 10
caminho: "Diretrizes Técnicas e Operacionais > Guia de Operação da Ferramenta de Validação em Produção > FVP Manual > Monitoramento FVP - Ciclos"
historico: false
---

# FVP Manual - Instituição

A FVP Manual permite que as instituições executem testes em produção em seus próprios servidores. Dentro de cada ciclo, é esperado que as instituições obtenham sucesso nos testes solicitados. Para mais informações sobre as responsabilidades de execuções, visitar a página [*”Quem executa os testes?”*](quem-executa-os-testes.md).

As instituições podem acompanhar os resultados e as responsabilidades de cada ciclo visitando a página: [Dashboard do ciclo FVP Manual Aberta no QuickSight](https://sa-east-1.quicksight.aws.amazon.com/sn/account/openfinance-brasil/dashboards/68dbb82b-76df-425f-a07f-7865067dd735/sheets/68dbb82b-76df-425f-a07f-7865067dd735_7585736a-24f7-4a87-be83-1a47937e3901).

![att_0_for_2065039718.png](../../../assets/2065305387/att_0_for_2065039718.png)

Nos ciclos da FVP Manual Aberta, se identificada ausência de sucesso na execução dos testes solicitados por parte da instituição, um ticket de notificação é direcionado à instituição via Service Desk. Para encerrá-lo, a instituição deve anexar uma evidência de sucesso no teste. O detalhamento do tratamento de falhas pode ser encontrado na página [Fluxo de ticket - Ciclo Aberto](../tratamento-de-tickets-e-falhas/ciclo-aberto.md).

Os servidores, segmentos e testes que devem obter sucesso em cada ciclo, dependem dos seguintes critérios:

- **Servidor:** Marcas (Servidor de Autorização) em que o fornecedor contratado não possua conta aberta, a responsabilidade de obtenção de sucesso é da própria instituição.
- **Segmento suportado (PF ou PJ):** Para cada segmento suportado pelo servidor, a instituição deverá obter sucesso nos testes, executando como usuário PF ou PJ, conforme aplicável.
- **APIs Publicadas:** De acordo com as APIs publicadas em cada servidor, serão exigidos sucessos nos testes relativos a essas APIs.

A lista de planos e módulos de testes da FVP em que os servidores das instituições deverão obter sucesso completo a cada ciclo, de acordo com as APIs publicadas em cada servidor:

Os detalhes e o funcionamento de cada teste solicitado, incluindo os critérios de execução e validação de cada módulo, podem ser encontrados na página: [Planos e suas configurações](../planos-e-suas-configuracoes/_index.md)

| **API / Produto** | **Plano de teste** | **Módulo de teste** |
|---|---|---|
| Pagamentos Automáticos v2.2.1 — Pix Automático | Automatic Payments API – v2.2.1 - Automatic Pix – Open FVP | fvp_automatic-payments_api_automatic-pix-semanal-core_open_test-module_v2-2-1 |
| Pagamentos Automáticos v2.2.1 — Transferências Inteligentes | Automatic Payments API – v2.2.1 - Sweeping – Open FVP | fvp_automatic-payments_api_sweeping-accounts-core_test-module_v2-2-1 |
| Dados do Cliente | Customer Data APIs – v2/v3 - Happy Path – Open FVP | fvp-customer_data_unique_happy_path_test-module |
| Pagamentos v5.0.0 | Payments API – v5.0.0 - Open FVP | fvp-payments_api_recurring-payments-custom-not-cancelled_open_test-module_v5 |
| Vínculo de Dispositivo v2.2.0 (JSR) | Enrollments API – v2.2.0 - Payments – Open FVP | fvp-enrollments_api_payments-core_open_test-module_v2-3 |
| Jornada Otimizada + Transferências Inteligentes | Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 – Open FVP | fvp-optimised-journey_sweeping_payments-balances_test-module-v1 |
| Jornada Otimizada + JSR | Optimised Journey – v1.0 - Enrollments API - v2.3.0 – Open FVP | fvp-optimised-journey_enrollments-balances_test-module-v1 |
| Jornada Otimizada + Pix Automático | Optimised Journey – v1.0 – Core – Open FVP | fvp-optimised-journey_automatic-pix_test-module-v1 |

Para mais informações sobre o a estrutura temporal dos ciclos, prazos e regras, você pode acessar na página: [Ciclos - Calendário de execução](../guia-de-operacao-da-ferramenta-d/o-que-e-ciclo-de-monitoramento.md)
