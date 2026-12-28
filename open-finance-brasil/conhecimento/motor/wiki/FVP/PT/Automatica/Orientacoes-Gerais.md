---
title: FVP Automática - Orientações Gerais
---

[← FVP Automática](FVP/PT/Automatica)

# FVP Automática - Orientações Gerais

O que a FVP Automática espera da sua instituição e o que ela faz com o seu servidor de autorização: quando roda, quais clients limpar, como os tickets se comportam e quais exceções estão em vigor. As regras oficiais da estrutura do Open Finance estão nas referências, ao final da página.

## Quando a FVP Automática roda

A FVP Automática roda de segunda a sexta, às 04:00 UTC (01:00 BRT), contra
os servidores de autorização cadastrados no Diretório de produção, exceto os
que estão fora das execuções (veja as exceções abaixo). Nas
últimas semanas, cada execução terminou entre 07:45 e 09:45 BRT. Sábado e
domingo não há execução e os tickets não recebem nota.

Os servidores não são testados todos ao mesmo tempo: em uma mesma execução,
o primeiro contato com cada servidor acontece em horários diferentes, entre
01:00 e cerca de 09:00 BRT. Por isso o seu servidor precisa estar disponível,
com o well-known correto publicado no Diretório, durante toda essa janela.

## Os clients que a FVP registra e a limpeza

A cada execução, a FVP registra um client por Software Statement no seu
servidor (DCR) e o apaga ao final. Quando o DELETE é recusado, ou a execução
é interrompida, o client fica para trás. Na execução seguinte, o seu servidor
recusa o novo registro por já existir um client daquele Software Statement,
os módulos de DCR falham e um ticket é aberto.

Por isso, verifique todo dia útil se sobrou algum client destes Software
Statements e apague o que encontrar. Faça a limpeza fora da janela entre
00:59 e 11:59 BRT, de segunda a sexta. Limpar durante a execução pode apagar
um client que um módulo ainda está usando. No sábado e no domingo não há
execução.

<details><summary>7 Software Statements para limpar</summary>

| Software Statement | Ferramenta | Identificação |
|---|---|---|
| `bcc3ba64-faf5-456c-a162-8fef7ee67170` | FVP Manual | Manual |
| `d52c9049-a67b-432f-bdde-fe613099f83b` | FVP Manual | Portabilidade de Crédito |
| `bc97b8f0-cae0-4f2f-9978-d93f0e56a833` | FVP Automática | Soluti, módulo de DCR happy-flow |
| `70ee2970-038b-44d6-9300-d3af3a890154` | FVP Automática | Soluti |
| `21ef921f-7d9f-4fa5-afae-d24545d6c880` | FVP Automática | Serpro |
| `f61e3065-ca7b-4982-8ff5-86dff43ece63` | FVP Automática e FVP Manual | Certisign |
| `47aafce9-280f-44e3-a2fe-d89a42d60982` | FVP Automática | Valid |

</details>

<details><summary>Com qual Software Statement cada módulo se apresenta</summary>

| Software Statement | Módulos da FVP Automática |
|---|---|
| `70ee2970-038b-44d6-9300-d3af3a890154` | Todos os de DCR, exceto os citados abaixo, e todos os de consentimentos, pagamentos, pagamentos automáticos, vínculos, jornada otimizada e portabilidade de crédito |
| `bc97b8f0-cae0-4f2f-9978-d93f0e56a833` | Só o happy-flow de DCR (`dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_happy-flow_test-module`) |
| `f61e3065-ca7b-4982-8ff5-86dff43ece63` | `dcr_api_fvp-brcac-ae-support-certisign_test-module` |

O módulo `dcr_api_fvp-sandbox-credentials_test-module` usa um certificado de
sandbox e espera ser recusado, então não deixa client. Os módulos de
diretório só leem o diretório e não registram client. Valid não
apareceu na execução de referência, de 03/12/2026, e segue na lista por
precaução.

</details>

A lista inclui os dois Software Statements da FVP Manual porque a rotina de
limpeza da sua instituição é uma só.

Nunca apague os clients destes dois Software Statements:
`44ffd907-2318-496b-ad91-07bbb0a836da` (pagamentos) e
`25402dd0-7553-477b-b635-b9ce79da18f2` (portabilidade de crédito). Eles são
dos testes de longa duração da FVP Manual, que reutilizam o mesmo
`client_id` entre execuções.

## O que o seu servidor precisa aceitar

- Um client por Software Statement. Um segundo DCR com o mesmo Software Statement precisa ser recusado, e o módulo `dcr_api_fvp-multiple-clients_test-module` confere isso.
- Certificados BRCAC de mais de uma autoridade certificadora. A FVP se apresenta com certificados emitidos por autoridades diferentes, hoje a AC SOLUTI e a AC Certisign.

## Chamados no Service Desk

Cada servidor de autorização pode ter dois tickets da FVP Automática, um de
cada tipo, e nunca mais de um aberto por tipo:

- Teste Automático Cadastro Diretório, para as falhas dos módulos de cadastro no Diretório.
- Teste Automático DCR, para as falhas de DCR e também as de produto.

O ticket é aberto, atualizado e encerrado pela própria FVP Automática, com
base em cada execução. Veja como reconhecer cada mensagem:

| Situação | O que você vê no ticket | O que fazer |
|---|---|---|
| Falha encontrada | "Seguem os resultados dos testes ... nos quais identificamos falha(s) no seu servidor de autorização." | Abra o link de evidências e corrija os módulos listados. |
| A falha continua | A mesma mensagem, como nova nota, a cada execução de segunda a sexta. | Siga corrigindo. Só uma execução da FVP Automática encerra o ticket. |
| Servidor indisponível ou well-known inválido | "identificamos indisponibilidade do seu Authorization Server ou formatação incorreta do seu well-known" | Deixe o servidor disponível e o well-known do Diretório correto a partir das 01:00 BRT. |
| Tudo passou | "constatamos que seu Authorization Server obteve sucesso em todos os módulos. Por isso, encerramos este ticket." | Nada. |
| Só restaram módulos em manutenção | "os únicos módulos ainda com falha estão em manutenção e não são atribuíveis ao seu Authorization Server" | Nada. Essas falhas não são do seu servidor. |
| Só restaram módulos dispensados para o seu servidor | "os únicos módulos ainda com falha estão dispensados de notificação para o seu servidor de autorização" | Nada. Veja as exceções abaixo. |
| O servidor saiu do Diretório | Uma nota em inglês: "This ticket has been closed because it’s related to an authorization server that no longer exists." | Nada. |

Cada nota de falha traz a data da execução, o link de evidências e os
módulos que falharam. A nota de servidor indisponível traz só a data, e a de
sucesso traz a data e o link. Quando há módulos em manutenção ou
dispensados, a nota lista esses módulos em um bloco à parte, com a
orientação de desconsiderá-los naquela execução. Em sábado e domingo nenhuma nota é escrita.

Um ticket da FVP Automática só é atualizado ou encerrado por uma execução da
FVP Automática. Reexecutar pelo Automatic FVP Mirror não muda o ticket.

Dúvidas sobre o resultado não são respondidas no ticket de notificação. Para
questionar um resultado, abra um novo ticket (contestação).

## Reexecutar pelo Automatic FVP Mirror

O plano [Automatic FVP Mirror](FVP/PT/Manual/Immediate/Automatic-FVP-Mirror),
na FVP Manual, roda parte dos módulos da FVP Automática quando você quiser.
Use para reproduzir uma falha e conferir a correção antes da próxima
execução automática. Passar no Mirror não garante passar na FVP Automática.

**Atenção:** uma execução no Mirror nunca abre, atualiza ou encerra um
ticket da FVP Automática, qualquer que seja o resultado. Só a próxima
execução da FVP Automática, de segunda a sexta às 01:00 BRT, muda o ticket.

## Como acessar os logs

O link de evidências vem em cada nota do ticket. Para abri-lo, entre com um
usuário do Diretório de produção vinculado a uma organização. Um usuário sem
vínculo com nenhuma organização recebe a mensagem "Not associated with
organisation".

A sessão é curta. Se a página levar você de volta ao login do Diretório,
entre de novo e o log abre normalmente.

Como a ferramenta funciona em geral está em
[Como a ferramenta funciona](FVP/PT/How-it-works).

## Exceções em vigor

Há três tipos de exceção, com efeitos diferentes:

- Servidores fora das execuções: o servidor não é testado.
- Módulos em manutenção: a falha do módulo não abre nem mantém ticket para nenhuma instituição.
- Módulos dispensados para um servidor: a mesma coisa, só para aquele servidor.

Um módulo em manutenção ou dispensado continua sendo executado, e a falha
aparece na nota em um bloco à parte. Ela só deixa de abrir ou manter o
ticket.

<details><summary>Servidores fora das execuções</summary>

| Instituição | Motivo | Até | Referência |
|---|---|---|---|
| Porto Bank e Porto Bank PJ | Waiver do Banco Central | 31/03/2027 | [#2898](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2898) |
| Ifood Pago | Waiver do Banco Central | 28/02/2027 | [#2917](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2917) |

</details>

<details><summary>Módulos em manutenção</summary>

| Módulo | Desde |
|---|---|
| `directory_api_server-scope-family-coverage_test-module` | 14/08/2026 |
| `directory_api_server-pf-pj-flags_test-module` | 30/10/2026 |
| `fvp-consents_api_pf-pj-support_test-module_v3-3-1` | 30/10/2026 |

</details>

<details><summary>Módulos dispensados para um servidor</summary>

| Instituição | Módulo | Issue |
|---|---|---|
| Itaú Emps | `fvp_consents_api_bad-logged_test-module_v3-3-1` | [#2925](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2925) |
| Itaú Emps | `fvp-consents_api_extension-invalid-status_test-module_v3-3-1` | [#2925](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2925) |
| Itaú Emps | `fvp-consents_api_negative_test-module_v3-3-1` | [#2925](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2925) |
| Itaú Emps | `fvp-consents_api_bad-consents_test-module_v3-3-1` | [#2925](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2925) |
| Itaú Emps | `fvp-consents_api_permission-groups_test-module_v3-3-1` | [#2925](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2925) |
| Itaú Emps | `fvp-optimised-journey_invalid-permissions_test-module-v1` | [#2925](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2925) |
| Citibank | `fvp-optimised-journey_invalid-permissions_test-module-v1` | [#2925](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2925) |
| Citibank | `fvp_consents_api_bad-logged_test-module_v3-3-1` | [#2930](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2930) |
| Citibank | `fvp-consents_api_extension-invalid-status_test-module_v3-3-1` | [#2930](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2930) |
| Citibank | `fvp-consents_api_negative_test-module_v3-3-1` | [#2930](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2930) |
| Citibank | `fvp-consents_api_bad-consents_test-module_v3-3-1` | [#2930](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2930) |
| Citibank | `fvp-consents_api_permission-groups_test-module_v3-3-1` | [#2930](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2930) |

</details>

Os três servidores de autorização do Citibank (CITI, Citibank N.A. e
Citibank Distribuidora De TVM) compartilham o mesmo well-known, então cada
linha vale para os três.

Uma waiver é concedida pelo Banco Central do Brasil. Como pedir está em
[Solicitações de dispensas - Waiver](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065306144/Solicita+es+de+dispensas+-+Waiver),
na Área do Desenvolvedor.

## Referências

Área do Desenvolvedor, Guia de Operação da Ferramenta de Validação em Produção:

- [Escopos de testes e base teórica](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305240/Escopos+de+testes+e+base+te+rica)
- [Fluxo de tickets](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305256/Fluxo+de+tickets)
- [Testes e validações](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305295/Testes+e+valida+es)
- [Erros comuns nos testes](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065306207/Erros+comuns+nos+testes)
- [Reexecução e Contestação](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305963/Reexecu+o+e+Contesta+o)
- [Testes de longa duração](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305445/Testes+de+longa+dura+o)
- [Fluxo de ticket - Testes de longa duração](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065306009/Fluxo+de+ticket+-+Testes+de+longa+dura+o)
- [Deleção de clients](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065306054/Dele+o+de+clients)
- [Solicitações de dispensas - Waiver](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065306144/Solicita+es+de+dispensas+-+Waiver)
- [Dúvidas comuns](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065306175/D+vidas+comuns)

Informes publicados:

| Nº | Data | Título |
|---|---|---|
| 580 | 20/05/2024 | [Nova rotina de execução da FVP 1.0](https://mailchi.mp/ae4935ce1810/open-banking-informa-10116291) |
| 597 | 24/06/2024 | [Renomeação das FVPs e inclusão de novos testes na FVP Automática](https://mailchi.mp/5bc949ed20d2/open-banking-informa-10118480) |
| 668 | 03/12/2024 | [Rotina de deleção de clients pendentes na FVP Manual](https://mailchi.mp/d111c28ebee4/open-banking-informa-10140173) |
| 669 | 06/12/2024 | [Service Desk: nova categoria de contestação da FVP Manual](https://mailchi.mp/6beba9866cb2/open-banking-informa-10140239) |
| 673 | 13/12/2024 | [Novo fluxo de contestação da FVP Manual: testes restritos](https://mailchi.mp/1124f04d458a/open-banking-informa-10140381) |
| 692 | 28/01/2025 | [Esclarecimento sobre os fluxos de reexecução e contestação da FVP Manual: testes restritos](https://mailchi.mp/c288a328b3ee/open-banking-informa-10141120) |
| 811 | 06/11/2025 | [Inclusão de novos clients na Ferramenta de Validação em Produção (FVP)](https://us5.campaign-archive.com/?u=49f5ff8910ce85bdb1d9a7864&id=7e8ddf2bb1) |
| 864 | 18/03/2026 | [FVP Manual: testes de longa duração, novo fluxo para deleção acidental de clients](https://us5.campaign-archive.com/?u=49f5ff8910ce85bdb1d9a7864&id=1ea56e4f3e) |

Onde um Informe ou uma página mais antiga diverge desta página quanto ao horário de execução ou à lista de clients, esta página descreve a ferramenta como ela roda hoje.

---

[↑ FVP Automática](FVP/PT/Automatica) · [◀ FVP Automática](FVP/PT/Automatica) · [Testes de DCR ▶](FVP/PT/Automatica/DCR)

<!-- assuretools:published 1d8337247badde -->
