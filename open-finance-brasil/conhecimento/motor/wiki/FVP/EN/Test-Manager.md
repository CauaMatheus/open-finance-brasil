---
title: Test Manager and Service Desk tickets
---

[← FVP](FVP/EN)

# FVP - Test Manager and Service Desk tickets

How FVP keeps the Service Desk tickets up to date with test results: in the scheduled flows the Test Manager conducts, and in open tests.

## What happens to the tickets

When a Manual FVP test finishes, FVP queries the Service Desk and keeps
that test's tickets up to date with the result. There are two cases, and
they behave differently:

- Scheduled tests, from the long-running plans the Test Manager conducts. FVP opens, updates and closes tickets.
- Open tests, run outside a schedule. FVP updates and closes tickets that already exist, but never opens one.

Which tickets to update is decided by a fresh Service Desk query at the
end of each test, not by an internal record. The same test can have more
than one open ticket, and in that case all of them are updated and closed
together.

## Which tickets FVP considers

A ticket counts while it is neither closed nor cancelled and meets every
criterion below. The names are the ones on the ticket form in the Service
Desk, and the category names appear in Portuguese, as they do there.

| Criterion | Scheduled tests | Open tests |
|---|---|---|
| Category | Conformidade > Ferramenta de Validação em Produção > FVP Manual - Testes Restritos | Conformidade > Ferramenta de Validação em Produção > FVP Manual - Testes Abertos |
| Authorization Server ID | The tested server's | The tested server's |
| Módulo do teste executado | The scheduled plan's standardised name, the same one FVP writes on the tickets it opens, for example `automatic-payments_api_automatic-pix-scheduling` | The test module's name, leaving out the `fvp` prefix and the version at the end |
| Segmento executado | PJ when the test configuration sets a CNPJ, PF when it does not | The same rule |

In practice:

- The module decides the column, not who started the test. A module of a long-running plan follows the scheduled-tests column even when it is started by hand. Every other module, restricted plans included, follows the open-tests column.
- A ticket in another category is not found, even when the other fields match. Re-execution, contestation and information requests have their own categories, and FVP does not touch them.
- For an open test, a ticket opened for an earlier version of the module still counts when the version changes. The rest of the name has to be the same: a name that only starts the same way does not count. For a scheduled test, the standardised name is compared whole.
- If a ticket's Authorization Server ID, module or segment is changed, FVP stops finding it.
- For a scheduled test with no ticket meeting the criteria, the next failure of a tracked module opens a new ticket, except in the cases described below. For an open test, nothing happens.

## Scheduled tests (Test Manager)

The Test Manager conducts the long-running plans of the Restricted Manual
FVP: the first module is started by hand and the following ones are
scheduled by the tool itself. It is at
https://scheduler.fvp.directory.openbankingbrasil.org.br/.

Tracking is per combination, with the criteria in
[Which tickets FVP considers](#which-tickets-fvp-considers). The plan's
first module does not touch tickets, and automatic tracking starts at the
second.

- Failed and no open ticket for the combination: FVP opens a new ticket, with the standard title and description, and adds the progress note.
- Failed and open tickets already exist: no new ticket is opened. Every open ticket gets the progress note.
- Passed, but not the plan's last module: the open tickets get the progress note and stay open.
- Passed the plan's last module: the open tickets get the note and are closed. Tracking of the combination ends, and the plan's next round starts from scratch.

The progress note lists each module of the plan with its result and date,
or the date of its next run, and ends with the link to the test.

## Open tests

Since late October 2026, a test run outside a schedule updates tickets
too. Tracking is also per combination, with the criteria in
[Which tickets FVP considers](#which-tickets-fvp-considers).

- Failed: the combination's open tickets get a note with the module, the segment, the result with date and time, and the link to the test log.
- Passed: the open tickets get the same note and are closed, with the solution "A instituição completou o teste sem falha." (the organization completed the test without failure).
- No open ticket: nothing happens. FVP does not open a ticket for an open test.

## Exceptions

A scheduled plan or an open-test module can be put on an exception list.
A failure in it neither opens nor updates a ticket. A success still
updates and closes the open tickets. An open-test module stays on the
list when its version changes.

## When the Service Desk does not answer

The query and the notes are tried up to three times when the failure is
a connection error or a gateway timeout. Opening and closing a ticket are
not retried, so nothing is opened or closed twice.

If it still fails, nothing is reprocessed later. The next result of that
test tries again, with a fresh query.

## What the test log shows

After each interaction with the Service Desk, the test's log in FVP gets
a `ServiceDesk integration` block, below the summary. It shows the query
made, how many tickets were found, and what happened:

- Success, as INFO: `Servicedesk: Opened new SR: <id>`, `Servicedesk: Updated SRs: <id>, <id>` or `Servicedesk: Closed SRs: <id>, <id>`.
- Failure, as WARNING, with the action and the reason: for example `Servicedesk: Failed to open SR: HTTP 500 - <body>`. A connection failure reads `failed connection with ServiceDesk`.
- Last, a `ServiceDesk summary` line with the AS (brand), the test, the segment and the action taken.

So the log itself tells you which ticket was opened, updated or closed,
or which action failed and why.

## Questions and suggestions

To send suggestions or questions, or to report an inconsistency in this
document, use the GitLab Issues:
https://gitlab.com/groups/raidiam-conformance/open-finance/-/issues.

---

[↑ FVP](FVP/EN) · [◀ Client Management](FVP/EN/Manual/Scheduled/Client-Management) · [Release Notes ▶](FVP/EN/Release-Notes)

<!-- assuretools:published 8365440a215e7 -->
