---
title: How the tool works
---

[← FVP](FVP/EN)

# FVP - How the tool works

This page describes how FVP itself behaves: the session duration, the visibility of runs between users of the same organisation, what is recorded and for how long. It applies to both the manual and the automatic arms. What varies from one plan to another is on the plan page.

## Access to FVP

To use FVP, your user needs an active PFVPC role in the Production
Directory, in at least one organisation. To see an organisation's tests,
the role must be active in that organisation.

### How to register the PFVPC role

The registration is done by someone at your organisation with access to
the Production Directory:

1. In the Directory, open the organisation page and go to Roles. Any of
   the organisation's roles can be used.
2. In the Roles table, in the Actions column, click "..." and then View.
3. Open the Domain Users tab and click New Domain User.
4. Fill in the fields:
   - System: Production Validation Tool (FVP)
   - Contact Role: PFVPC
   - E-mail: the e-mail of the user who will access FVP
5. Click Save.

After the registration, the user must sign out of FVP and sign in again.
The role is only read at sign-in.

## Session and access

An FVP session expires after 10 minutes of inactivity, and the next action
is refused. Refreshing the page usually sorts it out: the sign-in that
comes before FVP is a separate layer, so you will not normally be asked
for your credentials again.

A run already under way is not lost. It happens on the server rather than
in your browser, and the plan carries on from where it was.

FVP does not accept access authenticated with an API token. All access
goes through the Directory sign-in in a browser, and a call carrying only
an Authorization header is redirected to that sign-in page. This applies
to every plan, including those that make no redirect, such as
[Automatic FVP Mirror](FVP/EN/Manual/Immediate/Automatic-FVP-Mirror).
There is no profile or permission that enables this kind of access. Tests
must be run through the tool's interface.

The API token generation page and the API documentation that appear in
the tool are inherited from the Conformance Suite, where access with an
API token is supported. On FVP they do not apply.

## Seeing your organisation's tests

With an active PFVPC role in the organisation, you can see the logs of any
test run against one of its discovery documents, not only those of your
own runs. In organisations where you do not have the role, you see only
what you ran yourself.

If FVP says that the plan does not exist or that you do not have access to
it, check in this order:

1. The link is complete.
2. Your PFVPC role is active in the organisation that owns the tested
   server.
3. You signed out and in again after the registration.

> [!important] Did you receive the link in a Service Desk ticket?
> If the link was sent by the AOF monitoring team and still does not
> open after all the steps above, reply on the ticket and ask them to
> confirm that it belongs to the Authorisation Server of the ticket. The
> link may have been sent by mistake and belong to another organisation.
> In that case, your registration is correct and you only need the right
> link.

On a colleague's run in the same organisation you can open and read the
log, and download the log and the plan export.

Running, re-running, continuing a plan, uploading images and deleting the
plan stay with whoever created the run, or with an administrator. The
controls for those actions are not shown to anyone else.

## When a run is refused

A 403 when starting a plan usually has one of these causes. Check them in
this order:

1. Sign in through the red button, "Login with Open Finance Brasil - FVP".
   The blue one, "Admin Login - Raidiam", is for administrators and is not
   the way to run plans.
2. Use in the configuration the same CPF as the user signed in to FVP.
3. Choose an Authorisation Server from one of your organisations, where
   you have the [PFVPC role](#how-to-register-the-pfvpc-role). This is the
   most frequent cause.
4. Check that the plan is available to participants. [Scheduled
   plans](FVP/EN/Manual/Scheduled) are run only by the Open Finance
   structure.

The certification manager role does not solve this case. It belongs to the
Open Finance governance structure and lets the test team run against
organisations it is not part of, so asking for that role will not release
your own run.

If all of these hold and the run is still refused, open a ticket with a
screenshot, a video and the JSON file of the configuration you used.

## Completing the redirect on a phone

The test is created and followed in FVP on a computer. Only the redirect
can be completed on a phone, when you read the QR code or open the link
shown by FVP on the device, instead of clicking "Proceed with test".

If you choose this path:

1. Before reading the QR code or opening the link, sign in to FVP in the
   phone's default browser. That is the browser that receives the return
   to FVP after consent.
2. Complete the consent on the phone.
3. Do not click "Proceed with test" on the computer afterwards. The module
   returns an error.

Being signed in on the computer is not enough. Without an FVP login on the
phone, the return is refused with a 403 and the authorisation response may
be lost. The test stays WAITING, but the authorisation window is short
and, in practice, you usually have to start again.

The most common errors on this path are in the [FAQ](FVP/EN/FAQ).

## What is recorded

Logs go through personal-data treatment before they are stored. Values are
not deleted or truncated: each one is replaced by a token derived from the
value itself and from the test identifier, in the form ###a1b2c3d4###.

The same value always gets the same token within a test, so you can tell
that two fields carry the same document without knowing which one it is.
In another test, the token is different.

What gets treated is not up to whoever runs the test or reads the log. It
is a registry maintained by Open Finance Brasil, through a panel of its
own.

If treatment fails, the entry is suppressed rather than published
untreated. The untreated log exists, and only an administrator can read it.

## For how long

- Treated log: 5 years.
- Untreated copy: 15 days, and only administrators can reach it. It is
  there to resolve edge cases and for production quality checks, when
  strictly necessary.

---

[↑ FVP](FVP/EN) · [◀ FVP](FVP/EN) · [Automatic FVP ▶](FVP/EN/Automatic)

<!-- assuretools:published 87635ae4948e1 -->
