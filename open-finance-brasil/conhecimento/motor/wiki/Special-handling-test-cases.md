# Special handling test cases

Some conformance suite (motor) tests need a manual step the others do not, mostly when you run them against the Mock Bank. The Mock Bank has no screen for actions a real institution would do through its own channel, so you do them by calling the API.

Entries are grouped by phase and API. Each one lists the steps and ships a Postman collection.

---

## Phase 2 and 4B - Customer Data

### Consents API

- **Test plan:** `consents_test-plan_v3-4-0`
- **Test module:** `consents_api_revoked-aspsp_test-module_v3-4-0`

The module authorises a consent, then polls it for up to 10 minutes and waits for it to be revoked from outside the flow. The test sits in `WAITING`. There is no screen for the revocation, so you send it yourself.

**Steps**

1. Wait until the test reaches `WAITING` (the consent is `AUTHORISED`). Do not revoke before this.
2. Get the `consentId` from the test log (the `POST /consents` response). It looks like `urn:raidiambank:consent:<uuid>`.
3. Send the `DELETE` below. Expect `204 No Content`.
4. Within 60 seconds the next poll sees the consent as `REJECTED` (`rejectedBy=USER`, `reason.code=CUSTOMER_MANUALLY_REVOKED`) and the test finishes `PASSED`.

**Call**

```
DELETE {consentUrl}/{consentId}
Authorization: Bearer {access_token}
Accept: application/json
x-fapi-interaction-id: {a valid UUID}
```

- Send it over your mTLS client certificate.
- `{access_token}`: a `client_credentials` token with `scope=consents`, from the same client that created the consent.
- `x-fapi-interaction-id`: send a valid UUID. The Mock Bank returns `400` if it is missing or not a UUID.
- `{consentUrl}` example: `https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/consents/v3/consents`.

<details>
<summary>Postman collection (import and run)</summary>

Import it with **Postman > Import > Raw text**, then:

1. Fill the collection variables `clientId`, `kid`, `privateKeyPem`, and `consentId`.
2. Add your mTLS client certificate in **Settings > Certificates** for the token host and the resource host.
3. Run **1. Get token**, then **2. Revoke consent**.

The token request signs a `private_key_jwt` assertion with PS256, which Postman cannot do on its own. The pre-request script uses the `jsrsasign` library: paste the contents of `jsrsasign-all-min.js` into the `jsrsasign` variable once. If you already have a token with `scope=consents`, skip request 1 and paste it into `access_token`.

```json
{
  "info": {
    "name": "Mock Bank - Revoke data consent (revoked-aspsp)",
    "schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
  },
  "variable": [
    {
      "key": "tokenUrl",
      "value": "https://matls-auth.mockbank.openbankingbrasil.org.br/token"
    },
    {
      "key": "issuer",
      "value": "https://auth.mockbank.openbankingbrasil.org.br"
    },
    {
      "key": "consentUrl",
      "value": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/consents/v3/consents"
    },
    {
      "key": "scope",
      "value": "consents"
    },
    {
      "key": "clientId",
      "value": "<your client_id>"
    },
    {
      "key": "kid",
      "value": "<kid of your signing key (use=sig)>"
    },
    {
      "key": "privateKeyPem",
      "value": "-----BEGIN PRIVATE KEY-----\n<paste your signing private key>\n-----END PRIVATE KEY-----"
    },
    {
      "key": "consentId",
      "value": "urn:raidiambank:consent:<uuid from the test log>"
    },
    {
      "key": "access_token",
      "value": ""
    },
    {
      "key": "client_assertion",
      "value": ""
    },
    {
      "key": "jsrsasign",
      "value": "<paste the contents of jsrsasign-all-min.js here, once>"
    }
  ],
  "item": [
    {
      "name": "1. Get token (client_credentials, scope consents)",
      "event": [
        {
          "listen": "prerequest",
          "script": {
            "type": "text/javascript",
            "exec": [
              "eval(pm.collectionVariables.get('jsrsasign'));",
              "const now = Math.floor(Date.now() / 1000);",
              "const clientId = pm.collectionVariables.get('clientId');",
              "const kid = pm.collectionVariables.get('kid');",
              "const aud = pm.collectionVariables.get('issuer');",
              "const pem = pm.collectionVariables.get('privateKeyPem');",
              "const header = { alg: 'PS256', typ: 'JWT', kid: kid };",
              "const payload = { iss: clientId, sub: clientId, aud: aud, jti: 'jti-' + now + '-' + Math.random().toString(36).slice(2), iat: now, exp: now + 300 };",
              "const assertion = KJUR.jws.JWS.sign('PS256', JSON.stringify(header), JSON.stringify(payload), pem);",
              "pm.collectionVariables.set('client_assertion', assertion);"
            ]
          }
        },
        {
          "listen": "test",
          "script": {
            "type": "text/javascript",
            "exec": [
              "const j = pm.response.json();",
              "pm.collectionVariables.set('access_token', j.access_token);",
              "pm.test('got an access token', function () { pm.expect(j.access_token).to.be.a('string'); });"
            ]
          }
        }
      ],
      "request": {
        "method": "POST",
        "header": [
          {
            "key": "Content-Type",
            "value": "application/x-www-form-urlencoded"
          }
        ],
        "body": {
          "mode": "urlencoded",
          "urlencoded": [
            {
              "key": "grant_type",
              "value": "client_credentials"
            },
            {
              "key": "scope",
              "value": "{{scope}}"
            },
            {
              "key": "client_id",
              "value": "{{clientId}}"
            },
            {
              "key": "client_assertion_type",
              "value": "urn:ietf:params:oauth:client-assertion-type:jwt-bearer"
            },
            {
              "key": "client_assertion",
              "value": "{{client_assertion}}"
            }
          ]
        },
        "url": {
          "raw": "{{tokenUrl}}",
          "host": [
            "{{tokenUrl}}"
          ]
        }
      }
    },
    {
      "name": "2. Revoke consent (DELETE)",
      "request": {
        "method": "DELETE",
        "header": [
          {
            "key": "Authorization",
            "value": "Bearer {{access_token}}"
          },
          {
            "key": "Accept",
            "value": "application/json"
          },
          {
            "key": "x-fapi-interaction-id",
            "value": "{{$guid}}"
          }
        ],
        "url": {
          "raw": "{{consentUrl}}/{{consentId}}",
          "host": [
            "{{consentUrl}}"
          ],
          "path": [
            "{{consentId}}"
          ]
        }
      }
    }
  ]
}
```

</details>

## Phase 3 - Payments

### Enrollments API (Automatic Payments)

- **Test plan:** `fvp-no-redirect-automatic-pix-payments_restricted_test-plan-v2-3`
- **Test modules (scheduled pair):**
  - `enrollments_api_automatic-payments_enrollment-limits-after-edition_1-2_test-module_v2-3`
  - `enrollments_api_automatic-payments_enrollment-limits-after-edition_2-2_test-module_v2-3`

This is a scheduled pair that runs across two days. Run 1 (`1-2`) must start before 7PM BRT. During the enrollment journey the tester authorises the enrollment with a `transactionLimit` of exactly BRL 2.00, and the run checks that a first payment above that limit is refused. Run 1 does not revoke the enrollment and schedules run 2 (`2-2`) for D+1 at 7PM BRT, handing over the same enrollment.

Between the two runs the tester has to raise the enrollment `transactionLimit` to exactly BRL 3.00, the action an account holder would do in their own bank channel. Run 2 reads the limit from a fresh `GET /enrollments/{enrollmentId}` and fails with `transactionLimit is not exactly 3.00 BRL` if it is still 2.00. The Mock Bank has no screen for this, so you raise the limit by calling the admin endpoint below.

Note: the standard enrollment edit (`PUT /open-banking/enrollments/v2/enrollments/{enrollmentId}`) does not work here. It only applies during the authorisation journey and rejects a live `AUTHORISED` enrollment. Use the admin endpoint.

**Steps**

1. Start run 1 (`1-2`) before 7PM BRT and, during the enrollment authorisation, set the `transactionLimit` to exactly BRL 2.00. Let the run finish. It schedules run 2 for D+1 at 7PM BRT and keeps the enrollment `AUTHORISED`.
2. Get the `enrollmentId` from the run 1 test log (the enrollment response). It looks like `urn:raidiambank:enrollment:<uuid>`.
3. Any time before run 2 fires, send the `PATCH` below. Expect `200 OK`; the enrollment `transactionLimit` is now 3.00.
4. When run 2 runs, its fresh `GET` reads 3.00, the limit check passes, and the BRL 3.00 first payment settles (`ACSC`).

**Call**

```
PATCH {enrollmentsAdminUrl}/{enrollmentId}
Authorization: Bearer {access_token}
Content-Type: application/json

{"data":{"transactionLimit":"3.00"}}
```

- Send it over your mTLS client certificate.
- `{access_token}`: a `client_credentials` token with `scope=op:admin`. The client has to be registered (DCR) with `op:admin` in its scope, otherwise the Mock Bank does not grant the admin role and the call returns `403`.
- `{enrollmentsAdminUrl}` example: `https://matls-api.mockbank.openbankingbrasil.org.br/admin/enrollments`.
- The admin endpoint is plain JSON and takes no `x-fapi` headers.

<details>
<summary>Postman collection (import and run)</summary>

Import it with **Postman > Import > Raw text**, then:

1. Fill the collection variables `clientId`, `kid`, `privateKeyPem`, and `enrollmentId`.
2. Add your mTLS client certificate in **Settings > Certificates** for the token host and the resource host.
3. Run **1. Get token**, then **2. Raise transaction limit**.

The token request signs a `private_key_jwt` assertion with PS256, which Postman cannot do on its own. The pre-request script uses the `jsrsasign` library: paste the contents of `jsrsasign-all-min.js` into the `jsrsasign` variable once. The client must be registered with `op:admin` in its scope. If you already have a token with `scope=op:admin`, skip request 1 and paste it into `access_token`.

```json
{
  "info": {
    "name": "Mock Bank - Raise enrollment transaction limit (enrollment-limits-after-edition)",
    "schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
  },
  "variable": [
    {
      "key": "tokenUrl",
      "value": "https://matls-auth.mockbank.openbankingbrasil.org.br/token"
    },
    {
      "key": "issuer",
      "value": "https://auth.mockbank.openbankingbrasil.org.br"
    },
    {
      "key": "enrollmentsAdminUrl",
      "value": "https://matls-api.mockbank.openbankingbrasil.org.br/admin/enrollments"
    },
    {
      "key": "scope",
      "value": "op:admin"
    },
    {
      "key": "clientId",
      "value": "<your client_id>"
    },
    {
      "key": "kid",
      "value": "<kid of your signing key (use=sig)>"
    },
    {
      "key": "privateKeyPem",
      "value": "-----BEGIN PRIVATE KEY-----\n<paste your signing private key>\n-----END PRIVATE KEY-----"
    },
    {
      "key": "enrollmentId",
      "value": "urn:raidiambank:enrollment:<uuid from the test log>"
    },
    {
      "key": "access_token",
      "value": ""
    },
    {
      "key": "client_assertion",
      "value": ""
    },
    {
      "key": "jsrsasign",
      "value": "<paste the contents of jsrsasign-all-min.js here, once>"
    }
  ],
  "item": [
    {
      "name": "1. Get token (client_credentials, scope op:admin)",
      "event": [
        {
          "listen": "prerequest",
          "script": {
            "type": "text/javascript",
            "exec": [
              "eval(pm.collectionVariables.get('jsrsasign'));",
              "const now = Math.floor(Date.now() / 1000);",
              "const clientId = pm.collectionVariables.get('clientId');",
              "const kid = pm.collectionVariables.get('kid');",
              "const aud = pm.collectionVariables.get('issuer');",
              "const pem = pm.collectionVariables.get('privateKeyPem');",
              "const header = { alg: 'PS256', typ: 'JWT', kid: kid };",
              "const payload = { iss: clientId, sub: clientId, aud: aud, jti: 'jti-' + now + '-' + Math.random().toString(36).slice(2), iat: now, exp: now + 300 };",
              "const assertion = KJUR.jws.JWS.sign('PS256', JSON.stringify(header), JSON.stringify(payload), pem);",
              "pm.collectionVariables.set('client_assertion', assertion);"
            ]
          }
        },
        {
          "listen": "test",
          "script": {
            "type": "text/javascript",
            "exec": [
              "const j = pm.response.json();",
              "pm.collectionVariables.set('access_token', j.access_token);",
              "pm.test('got an access token', function () { pm.expect(j.access_token).to.be.a('string'); });"
            ]
          }
        }
      ],
      "request": {
        "method": "POST",
        "header": [
          {
            "key": "Content-Type",
            "value": "application/x-www-form-urlencoded"
          }
        ],
        "body": {
          "mode": "urlencoded",
          "urlencoded": [
            {
              "key": "grant_type",
              "value": "client_credentials"
            },
            {
              "key": "scope",
              "value": "{{scope}}"
            },
            {
              "key": "client_id",
              "value": "{{clientId}}"
            },
            {
              "key": "client_assertion_type",
              "value": "urn:ietf:params:oauth:client-assertion-type:jwt-bearer"
            },
            {
              "key": "client_assertion",
              "value": "{{client_assertion}}"
            }
          ]
        },
        "url": {
          "raw": "{{tokenUrl}}",
          "host": [
            "{{tokenUrl}}"
          ]
        }
      }
    },
    {
      "name": "2. Raise transaction limit (PATCH)",
      "request": {
        "method": "PATCH",
        "header": [
          {
            "key": "Authorization",
            "value": "Bearer {{access_token}}"
          },
          {
            "key": "Content-Type",
            "value": "application/json"
          }
        ],
        "body": {
          "mode": "raw",
          "raw": "{\"data\":{\"transactionLimit\":\"3.00\"}}",
          "options": {
            "raw": {
              "language": "json"
            }
          }
        },
        "url": {
          "raw": "{{enrollmentsAdminUrl}}/{{enrollmentId}}",
          "host": [
            "{{enrollmentsAdminUrl}}"
          ],
          "path": [
            "{{enrollmentId}}"
          ]
        }
      }
    }
  ]
}
```

</details>
