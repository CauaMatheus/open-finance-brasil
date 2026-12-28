---
title: Automatic FVP - General Guidelines
---

[← Automatic FVP](FVP/EN/Automatic)

# Automatic FVP - General Guidelines

What the Automatic FVP expects from your institution and what it does to your authorisation server: when it runs, which clients to purge, how the tickets behave and which exceptions are in force. The official rules of the Open Finance structure are in the references at the end of the page.

## When the Automatic FVP runs

The Automatic FVP runs Monday to Friday, at 04:00 UTC (01:00 BRT), against
the authorisation servers registered in the production Directory, except
those left out of the runs (see the exceptions below). In recent
weeks, each run finished between 07:45 and 09:45 BRT. There is no run on
Saturday or Sunday, and the tickets get no note.

Servers are not all tested at the same time: within one run, the first
contact with each server happens at a different time, between 01:00 and
about 09:00 BRT. So your server must be available, with the correct
well-known published in the Directory, for that whole window.

## The clients FVP registers, and the clean-up

On every run, FVP registers one client per Software Statement on your
server (DCR) and deletes it at the end. When the DELETE is refused, or the
run is interrupted, the client is left behind. On the next run, your server
refuses the new registration because a client already exists for that
Software Statement, the DCR modules fail and a ticket is opened.

So check every business day whether a client of these Software Statements
was left behind and delete what you find. Do the clean-up outside the window
from 00:59 to 11:59 BRT, Monday to Friday. Cleaning up during the run can
delete a client a module is still using. There is no run on Saturday or
Sunday.

<details><summary>7 Software Statements to purge</summary>

| Software Statement | Tool | Label |
|---|---|---|
| `bcc3ba64-faf5-456c-a162-8fef7ee67170` | Manual FVP | Manual |
| `d52c9049-a67b-432f-bdde-fe613099f83b` | Manual FVP | Credit Portability |
| `bc97b8f0-cae0-4f2f-9978-d93f0e56a833` | Automatic FVP | Soluti, DCR happy-flow module |
| `70ee2970-038b-44d6-9300-d3af3a890154` | Automatic FVP | Soluti |
| `21ef921f-7d9f-4fa5-afae-d24545d6c880` | Automatic FVP | Serpro |
| `f61e3065-ca7b-4982-8ff5-86dff43ece63` | Automatic FVP and Manual FVP | Certisign |
| `47aafce9-280f-44e3-a2fe-d89a42d60982` | Automatic FVP | Valid |

</details>

<details><summary>Which Software Statement each module presents</summary>

| Software Statement | Automatic FVP modules |
|---|---|
| `70ee2970-038b-44d6-9300-d3af3a890154` | Every DCR module except those named below, and every consents, payments, automatic payments, enrollments, optimised journey and credit portability module |
| `bc97b8f0-cae0-4f2f-9978-d93f0e56a833` | Only the DCR happy-flow (`dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_happy-flow_test-module`) |
| `f61e3065-ca7b-4982-8ff5-86dff43ece63` | `dcr_api_fvp-brcac-ae-support-certisign_test-module` |

The `dcr_api_fvp-sandbox-credentials_test-module` module uses a sandbox
certificate and expects to be refused, so it leaves no client behind. The
directory modules only read the Directory and register no client. Valid
did not appear in the reference run of 03/12/2026, and stays on the list as
a precaution.

</details>

The list includes the two Manual FVP Software Statements because your
institution runs one clean-up routine.

Never delete the clients of these two Software Statements:
`44ffd907-2318-496b-ad91-07bbb0a836da` (payments) and
`25402dd0-7553-477b-b635-b9ce79da18f2` (credit portability). They belong to
the Manual FVP long-duration tests, which reuse the same `client_id` across
runs.

## What your server must accept

- One client per Software Statement. A second DCR with the same Software Statement must be refused, and the module `dcr_api_fvp-multiple-clients_test-module` checks that.
- BRCAC certificates from more than one certificate authority. FVP presents itself with certificates issued by different authorities, today AC SOLUTI and AC Certisign.

## Service Desk tickets

Each authorisation server can have two Automatic FVP tickets, one of each
type, and never more than one open per type:

- Teste Automático Cadastro Diretório (Directory registration), for failures of the Directory registration modules.
- Teste Automático DCR, for DCR failures and also product failures.

The ticket is opened, updated and closed by the Automatic FVP itself, from
each run. Here is how to recognise each message, quoted in Portuguese as
the tickets are written:

| Situation | What you see in the ticket | What to do |
|---|---|---|
| Failure found | "Seguem os resultados dos testes ... nos quais identificamos falha(s) no seu servidor de autorização." (the results show failures on your server) | Open the evidence link and fix the listed modules. |
| The failure continues | The same message, as a new note, on every run Monday to Friday. | Keep fixing. Only an Automatic FVP run closes the ticket. |
| Server unavailable or well-known invalid | "identificamos indisponibilidade do seu Authorization Server ou formatação incorreta do seu well-known" (your server was unavailable or its well-known malformed) | Keep the server available and the Directory well-known correct from 01:00 BRT. |
| Everything passed | "constatamos que seu Authorization Server obteve sucesso em todos os módulos. Por isso, encerramos este ticket." (every module passed, the ticket is closed) | Nothing. |
| Only modules under maintenance are left | "os únicos módulos ainda com falha estão em manutenção e não são atribuíveis ao seu Authorization Server" (the remaining failures are under maintenance, not your server's) | Nothing. Those failures are not your server's. |
| Only modules waived for your server are left | "os únicos módulos ainda com falha estão dispensados de notificação para o seu servidor de autorização" (the remaining failures are waived for your server) | Nothing. See the exceptions below. |
| The server left the Directory | A note in English: "This ticket has been closed because it’s related to an authorization server that no longer exists." | Nothing. |

Each failure note carries the run date, the evidence link and the modules
that failed. The server-unavailable note carries only the date, and the
success note carries the date and the link. When modules are under
maintenance or waived, the note lists them in a separate block, saying to
disregard them in that run. No note is written
on Saturday or Sunday.

An Automatic FVP ticket is only updated or closed by an Automatic FVP run.
Re-running on the Automatic FVP Mirror does not change the ticket.

Questions about a result are not answered in the notification ticket. To
challenge a result, open a new ticket (contestação).

## Re-running on the Automatic FVP Mirror

The [Automatic FVP Mirror](FVP/EN/Manual/Immediate/Automatic-FVP-Mirror)
plan, in the Manual FVP, runs part of the Automatic FVP modules whenever you
want. Use it to reproduce a failure and check the fix before the next
automatic run. Passing on the Mirror does not guarantee passing on the
Automatic FVP.

**Note:** a Mirror run never opens, updates or closes an Automatic FVP
ticket, whatever the result. Only the next Automatic FVP run, Monday to
Friday at 01:00 BRT, changes the ticket.

## How to open the logs

The evidence link comes in every ticket note. To open it, log in with a
production Directory user linked to an organisation. A user linked to no
organisation gets the message "Not associated with organisation".

The session is short. If the page sends you back to the Directory login, log
in again and the log opens normally.

How the tool works in general is in
[How the tool works](FVP/EN/How-it-works).

## Exceptions in force

There are three kinds of exception, with different effects:

- Servers left out of the runs: the server is not tested.
- Modules under maintenance: a failure of the module neither opens nor keeps a ticket for any institution.
- Modules waived for one server: the same, for that server only.

A module under maintenance or waived still runs, and its failure shows in the
note in a separate block. It only stops opening or keeping the ticket.

<details><summary>Servers left out of the runs</summary>

| Institution | Reason | Until | Reference |
|---|---|---|---|
| Porto Bank and Porto Bank PJ | Central Bank waiver | 31/03/2027 | [#2898](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2898) |
| Ifood Pago | Central Bank waiver | 28/02/2027 | [#2917](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2917) |

</details>

<details><summary>Modules under maintenance</summary>

| Module | Since |
|---|---|
| `directory_api_server-scope-family-coverage_test-module` | 14/08/2026 |
| `directory_api_server-pf-pj-flags_test-module` | 30/10/2026 |
| `fvp-consents_api_pf-pj-support_test-module_v3-3-1` | 30/10/2026 |

</details>

<details><summary>Modules waived for one server</summary>

| Institution | Module | Issue |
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

The three Citibank authorisation servers (CITI, Citibank N.A. and Citibank
Distribuidora De TVM) share the same well-known, so each row applies to all
three.

A waiver is granted by the Central Bank of Brazil. How to request one is in
[Solicitações de dispensas - Waiver](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065306144/Solicita+es+de+dispensas+-+Waiver),
on the Developer Area.

## References

Developer Area, Guia de Operação da Ferramenta de Validação em Produção (the FVP operation guide):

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

Published Informes:

| No. | Date | Title |
|---|---|---|
| 580 | 20/05/2024 | [Nova rotina de execução da FVP 1.0](https://mailchi.mp/ae4935ce1810/open-banking-informa-10116291) |
| 597 | 24/06/2024 | [Renomeação das FVPs e inclusão de novos testes na FVP Automática](https://mailchi.mp/5bc949ed20d2/open-banking-informa-10118480) |
| 668 | 03/12/2024 | [Rotina de deleção de clients pendentes na FVP Manual](https://mailchi.mp/d111c28ebee4/open-banking-informa-10140173) |
| 669 | 06/12/2024 | [Service Desk: nova categoria de contestação da FVP Manual](https://mailchi.mp/6beba9866cb2/open-banking-informa-10140239) |
| 673 | 13/12/2024 | [Novo fluxo de contestação da FVP Manual: testes restritos](https://mailchi.mp/1124f04d458a/open-banking-informa-10140381) |
| 692 | 28/01/2025 | [Esclarecimento sobre os fluxos de reexecução e contestação da FVP Manual: testes restritos](https://mailchi.mp/c288a328b3ee/open-banking-informa-10141120) |
| 811 | 06/11/2025 | [Inclusão de novos clients na Ferramenta de Validação em Produção (FVP)](https://us5.campaign-archive.com/?u=49f5ff8910ce85bdb1d9a7864&id=7e8ddf2bb1) |
| 864 | 18/03/2026 | [FVP Manual: testes de longa duração, novo fluxo para deleção acidental de clients](https://us5.campaign-archive.com/?u=49f5ff8910ce85bdb1d9a7864&id=1ea56e4f3e) |

Where an older Informe or page differs from this page on the run schedule or the client list, this page describes the tool as it runs today.

---

[↑ Automatic FVP](FVP/EN/Automatic) · [◀ Automatic FVP](FVP/EN/Automatic) · [DCR tests ▶](FVP/EN/Automatic/DCR)

<!-- assuretools:published 71d6580dacf52 -->
