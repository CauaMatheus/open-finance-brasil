The Conformance Suite, the FVP and the Mock Bank call participants' servers from fixed public IPs. If your firewall or WAF restricts access by IP, allow the addresses below.

## IPs to allow

| Tool | Your environment | IPs | When it calls you |
|---|---|---|---|
| **Conformance Suite** | Sandbox / certification | 52.42.104.2 | When you run a certification test plan |
| **FVP** | Production | 35.167.100.197<br>44.233.171.225<br>35.84.47.116 | In [Manual](FVP/EN/Manual) tests, and in the [Automatic](FVP/EN/Automatic/General-Guidelines) runs from Monday to Friday. Allow all three, any test can use any of them |
| **Mock Bank** | Sandbox | 54.203.236.68 | Only if you test your own client application against the [Mock Bank](Discovery-of-the-Mock-Bank) and registered a CIBA notification endpoint or a webhook |

> [!warning] Do not restrict the authorisation endpoint
> In the redirect flow, it is opened by the browser of the person running the test, not by our servers.

To check the IP in use, log in to the Conformance Suite or the FVP and look for "External IP" in the page footer. The FVP shows only the one in use at that moment.

## If a test is blocked

The test usually fails on its first call, when it reads your discovery document, with a 403 or a timeout.

1. Find the refused request in your firewall or WAF logs, at the time shown in the test log.
2. If the IP was not allowed, add it from the table above.
3. If it was already allowed, check your other rules, such as rate limiting and bot protection.
4. If it is still blocked, open an issue following the [GitLab Issues Guide](GitLab-Issues-Guide).

## Changes and references

- Changes to these IPs are announced through the [Open Finance Brasil Informa](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17367115).
- The IPs that call the Admin API, including the Directory's, are on the [Admin API page](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/429588501).

_Last checked: 24 December 2026._
