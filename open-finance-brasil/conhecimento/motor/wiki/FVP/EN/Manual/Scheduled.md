---
title: Restricted FVP
---

[← Manual FVP](FVP/EN/Manual)

# Restricted FVP

The Restricted FVP gathers the scheduled plans, whose flows span more than one day. Configuring the plan and starting the first module are manual actions, but the flow then continues automatically on the following days and can be followed in Test Manager (Scheduler). These tests are currently conducted only by the Open Finance structure. Select an API/Product/Journey below to view the available plans and more detail on how to configure each one.

- [Automatic Payments](FVP/EN/Manual/Scheduled/Automatic-Payments)
- [Client Management](FVP/EN/Manual/Scheduled/Client-Management)
- [Credit Portability](FVP/EN/Manual/Scheduled/Credit-Portability)
- [Enrollments](FVP/EN/Manual/Scheduled/Enrollments)
- [Onboarding](FVP/EN/Manual/Scheduled/Onboarding)
- [Payments](FVP/EN/Manual/Scheduled/Payments)

## Test Manager (Scheduler)
Test Manager is the tool the Open Finance structure uses to conduct the scheduled flows in production, and FVP opens, updates and closes the Service Desk tickets of those flows. How that works is described below.

- [Test Manager and Service Desk tickets](FVP/EN/Test-Manager)
- [Open the Scheduler](https://scheduler.fvp.directory.openbankingbrasil.org.br)

## Execution policies

- Scheduled tests can only be run by authorised people.
- Once the initial flow has run, the scheduled ones run on their own at the set times.
- Identifiers and credentials are kept across executions.
- Some tests have to run inside strict windows, to reflect real production behaviour.
- Logs and results are available in the FVP interface itself.

---

[↑ Manual FVP](FVP/EN/Manual) · [◀ Payments](FVP/EN/Manual/Immediate/Payments) · [Onboarding ▶](FVP/EN/Manual/Scheduled/Onboarding)

<!-- assuretools:published 15fac54d3f4196 -->
