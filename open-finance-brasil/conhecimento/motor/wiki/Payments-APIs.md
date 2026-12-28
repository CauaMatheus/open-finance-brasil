# Payments against the Mock Bank

The Mock Bank is Raidiam's implementation of the Open Finance Brasil APIs in the sandbox. It is not connected to the Pix network or to the Central Bank's DICT, so no money moves and no real check happens. Instead, you choose the outcome you want to test by sending a reserved amount. This page lists those amounts, what each one does and where to send it.

Customer data is on a separate page: [Customer Data against the Mock Bank](Customer-Data).

[[_TOC_]]

## Before you start

| What | Value |
|---|---|
| Payment Initiation | V5, `https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5` |
| Automatic Payments (recurring and sweeping) | V2, `https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/automatic-payments/v2` |
| Enrollments (no redirect) | V2, `https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/enrollments/v2` |
| Client registration | dynamic, see [Registering against the Mock Bank (DCR)](Registering-against-the-Mock-Bank-%28DCR%29) |
| Certificates | your own, issued in the sandbox Directory |
| Persona | Ralph Bragg, CPF 76109277673, debtor account 94088392. Other personas are on [Customer Data](Customer-Data#personas) |
| Debtor account, other fields | ISPB `12345678`, issuer `1774`, type `CACC`, the same for every persona |

The Mock Bank serves only these versions.

---

## What happens when you do nothing special

- A consent waits in `AWAITING_AUTHORISATION` until the customer logs in and confirms it. If nobody confirms it within 5 minutes, the next `GET` of a single-payment consent returns it `REJECTED` with `TEMPO_EXPIRADO_AUTORIZACAO`.
- A payment is accepted as `RCVD` and settles to `ACSC` on its first `GET`.
- A payment for a future date goes to `SCHD` and settles on that date.
- Nothing settles in the background. Statuses move only when you call the API, which is also when webhooks are sent (see [Webhooks](#webhooks)).

---

## How to force an outcome

Real banks may consult the DICT at three moments, and any of them can fail: when the consent is created, when the payment is initiated, or after the payment was accepted. The Mock Bank can fail at each of those moments, and can also force specific error codes and final statuses.

You choose the outcome with the amount:

- Single payments: put the reserved amount in the consent, `data.payment.amount`, and send the same amount in the payment. The Mock Bank reads the consent's amount.
- Recurring consents: put it in `recurringConfiguration.sweeping.totalAllowedAmount` or `recurringConfiguration.automatic.fixedAmount`.
- Recurring payments: put it in the payment, `data.payment.amount`.

Some amounts act at once, on the request itself. Others act later, on the next `GET` of the consent or the payment.

### Quick reference

| Amount | API | Moment | Result | Details |
|---|---|---|---|---|
| `10422.00`, `10422.01`, `10422.02` | Single and recurring | creating the consent | 422 | [A1](#a1-reject-the-consent-when-it-is-created), [B1](#b1-reject-the-consent-when-it-is-created) |
| `300.01` to `300.08`, `1501.00` | Single | next `GET` of the consent | consent `REJECTED`, with a reason | [A2](#a2-reject-the-consent-after-it-was-created) |
| `20422.00` to `20422.03` | Single | initiating the payment | 422 | [A3](#a3-reject-the-payment-when-it-is-initiated) |
| `20201.00`, `20201.10`, `20201.20`, `20201.30`, `20201.50`, `999999999.99` | Single | next `GET` of the payment | payment `RJCT`, with a reason | [A4](#a4-move-the-payment-to-a-final-status) |
| `1333.00` to `1333.99`, `1334.00`, `1335.00`, `1336.00`, `1400.00`, `12345.00`, `12345.67` | Single | next `GET` of the payment | payment `ACSC`, `ACPD`, `ACCP`, `SCHD` then `CANC`, or `PDNG` | [A4](#a4-move-the-payment-to-a-final-status) |
| `10429.00`, `10504.00` | Single and recurring | initiating the payment | 429 or 504 on every request, for 10 minutes | [A5](#a5-block-the-client-for-10-minutes), [B2](#b2-reject-the-payment-when-it-is-initiated-or-block-the-client) |
| `10422.00`, `10422.01`, `1200.01` | Recurring | initiating the payment | 422 | [B2](#b2-reject-the-payment-when-it-is-initiated-or-block-the-client) |
| `20201.40`, `20201.60`, `20201.70` | Recurring | next `GET` of the payment | payment `RJCT`, `NAO_INFORMADO` | [B3](#b3-move-the-payment-to-rjct) |

Any other amount follows the normal flow above.

---

## A. Single payments (Payment Initiation V5)

### A1. Reject the consent when it is created

`POST /open-banking/payments/v5/consents`, amount in `data.payment.amount`. The request itself fails.

| Amount | HTTP | Error |
|---|---|---|
| `10422.00` | 422 | the message "Forced a 422 for payment consent request", no error code |
| `10422.01` | 422 | `DETALHE_PAGAMENTO_INVALIDO` |
| `10422.02` | 422 | `FORMA_PAGAMENTO_INVALIDA` |

<details>
<summary>Request and response examples (3)</summary>

<details>
<summary><code>10422.00</code></summary>

**Request** `POST /open-banking/payments/v5/consents`

```json
{
  "loggedUser": {
    "document": {
      "identification": "76109277673",
      "rel": "CPF"
    }
  },
  "creditor": {
    "personType": "PESSOA_NATURAL",
    "cpfCnpj": "76109277673",
    "name": "Recebedor Exemplo"
  },
  "payment": {
    "type": "PIX",
    "currency": "BRL",
    "amount": "10422.00",
    "details": {
      "localInstrument": "DICT",
      "proxy": "76109277673",
      "creditorAccount": {
        "number": "1234567890",
        "ispb": "12345678",
        "issuer": "1774",
        "accountType": "CACC"
      }
    },
    "purpose": "IMMEDIATE",
    "date": "2026-08-25"
  }
}
```

**Response** `HTTP 422`

```json
{
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "iat": 1787683323,
  "meta": {
    "requestDateTime": "2026-08-25T18:42:03Z"
  },
  "errors": [
    {
      "code": "Forced a 422 for payment consent request",
      "title": "Forced a 422 for payment consent request",
      "detail": "Forced a 422 for payment consent request"
    }
  ],
  "jti": "a6099816-a813-4864-8e4f-bf3f8eba9a84"
}
```

</details>

<details>
<summary><code>10422.01</code></summary>

**Request** `POST /open-banking/payments/v5/consents`

```json
{
  "loggedUser": {
    "document": {
      "identification": "76109277673",
      "rel": "CPF"
    }
  },
  "creditor": {
    "personType": "PESSOA_NATURAL",
    "cpfCnpj": "76109277673",
    "name": "Recebedor Exemplo"
  },
  "payment": {
    "type": "PIX",
    "currency": "BRL",
    "amount": "10422.01",
    "details": {
      "localInstrument": "DICT",
      "proxy": "76109277673",
      "creditorAccount": {
        "number": "1234567890",
        "ispb": "12345678",
        "issuer": "1774",
        "accountType": "CACC"
      }
    },
    "purpose": "IMMEDIATE",
    "date": "2026-08-25"
  }
}
```

**Response** `HTTP 422`

```json
{
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "iat": 1787683323,
  "meta": {
    "requestDateTime": "2026-08-25T18:42:03Z"
  },
  "errors": [
    {
      "code": "DETALHE_PAGAMENTO_INVALIDO",
      "title": "Detalhe do pagamento inválido.",
      "detail": "DETALHE_PAGAMENTO_INVALIDO"
    }
  ],
  "jti": "bf0bb4c6-2ebd-4504-848e-e3097e616abb"
}
```

</details>

<details>
<summary><code>10422.02</code></summary>

**Request** `POST /open-banking/payments/v5/consents`

```json
{
  "loggedUser": {
    "document": {
      "identification": "76109277673",
      "rel": "CPF"
    }
  },
  "creditor": {
    "personType": "PESSOA_NATURAL",
    "cpfCnpj": "76109277673",
    "name": "Recebedor Exemplo"
  },
  "payment": {
    "type": "PIX",
    "currency": "BRL",
    "amount": "10422.02",
    "details": {
      "localInstrument": "DICT",
      "proxy": "76109277673",
      "creditorAccount": {
        "number": "1234567890",
        "ispb": "12345678",
        "issuer": "1774",
        "accountType": "CACC"
      }
    },
    "purpose": "IMMEDIATE",
    "date": "2026-08-25"
  }
}
```

**Response** `HTTP 422`

```json
{
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "iat": 1787683323,
  "meta": {
    "requestDateTime": "2026-08-25T18:42:03Z"
  },
  "errors": [
    {
      "code": "FORMA_PAGAMENTO_INVALIDA",
      "title": "Forma do pagamento inválido.",
      "detail": "FORMA_PAGAMENTO_INVALIDA"
    }
  ],
  "jti": "1973226d-7182-4494-b6f7-0c47d90f3010"
}
```

</details>

</details>

---

### A2. Reject the consent after it was created

The consent is created as usual. The next `GET /open-banking/payments/v5/consents/{consentId}` returns it `REJECTED`, with `rejectedBy` and `rejectedFrom` set to `DETENTORA`.

| Amount | Rejection reason |
|---|---|
| `300.01` | `VALOR_INVALIDO` |
| `300.02` | `NAO_INFORMADO` |
| `300.03` | `FALHA_INFRAESTRUTURA` |
| `300.04` | `TEMPO_EXPIRADO_CONSUMO` |
| `300.05` | `CONTA_NAO_PERMITE_PAGAMENTO` |
| `300.06` | `NAO_INFORMADO`, detail: the account does not have enough balance |
| `300.07` | `NAO_INFORMADO`, detail: the amount is above the customer's limit |
| `300.08` | `QRCODE_INVALIDO` |
| `1501.00` | `VALOR_ACIMA_LIMITE` |

<details>
<summary>Request and response examples (9)</summary>

<details>
<summary><code>300.01</code></summary>

**Request** `POST /open-banking/payments/v5/consents`

```json
{
  "loggedUser": {
    "document": {
      "identification": "76109277673",
      "rel": "CPF"
    }
  },
  "creditor": {
    "personType": "PESSOA_NATURAL",
    "cpfCnpj": "76109277673",
    "name": "Recebedor Exemplo"
  },
  "payment": {
    "type": "PIX",
    "currency": "BRL",
    "amount": "300.01",
    "details": {
      "localInstrument": "DICT",
      "proxy": "76109277673",
      "creditorAccount": {
        "number": "1234567890",
        "ispb": "12345678",
        "issuer": "1774",
        "accountType": "CACC"
      }
    },
    "purpose": "IMMEDIATE",
    "date": "2026-08-25"
  }
}
```

**Response** `HTTP 200 (returned on the GET of the consent)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "consentId": "urn:raidiambank:payment-consent:5aaf4de1-f7c5-4631-acf8-701ea13fbc85",
    "creationDateTime": "2026-08-25T18:42:03Z",
    "expirationDateTime": "2026-08-25T18:47:03Z",
    "statusUpdateDateTime": "2026-08-25T18:42:04Z",
    "status": "REJECTED",
    "loggedUser": {
      "document": {
        "identification": "76109277673",
        "rel": "CPF"
      }
    },
    "creditor": {
      "personType": "PESSOA_NATURAL",
      "cpfCnpj": "76109277673",
      "name": "Recebedor Exemplo"
    },
    "payment": {
      "type": "PIX",
      "purpose": "IMMEDIATE",
      "date": "2026-08-25",
      "currency": "BRL",
      "amount": "300.01",
      "details": {
        "localInstrument": "DICT",
        "proxy": "76109277673",
        "creditorAccount": {
          "ispb": "12345678",
          "issuer": "1774",
          "number": "1234567890",
          "accountType": "CACC"
        }
      }
    },
    "rejectionReason": {
      "code": "VALOR_INVALIDO",
      "detail": "O valor enviado não é válido para o QR Code informado;"
    }
  },
  "meta": {
    "requestDateTime": "2026-08-25T15:42:04Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/payments/v5/consents/urn:raidiambank:payment-consent:5aaf4de1-f7c5-4631-acf8-701ea13fbc85"
  },
  "iat": 1787683324,
  "jti": "ec2ef56a-41b0-4cd6-8ca0-bcabfad91a0f"
}
```

</details>

<details>
<summary><code>300.02</code></summary>

**Request** `POST /open-banking/payments/v5/consents`

```json
{
  "loggedUser": {
    "document": {
      "identification": "76109277673",
      "rel": "CPF"
    }
  },
  "creditor": {
    "personType": "PESSOA_NATURAL",
    "cpfCnpj": "76109277673",
    "name": "Recebedor Exemplo"
  },
  "payment": {
    "type": "PIX",
    "currency": "BRL",
    "amount": "300.02",
    "details": {
      "localInstrument": "DICT",
      "proxy": "76109277673",
      "creditorAccount": {
        "number": "1234567890",
        "ispb": "12345678",
        "issuer": "1774",
        "accountType": "CACC"
      }
    },
    "purpose": "IMMEDIATE",
    "date": "2026-08-25"
  }
}
```

**Response** `HTTP 200 (returned on the GET of the consent)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "consentId": "urn:raidiambank:payment-consent:bb093bbb-31b3-441f-9775-b899a3486e27",
    "creationDateTime": "2026-08-25T18:42:04Z",
    "expirationDateTime": "2026-08-25T18:47:04Z",
    "statusUpdateDateTime": "2026-08-25T18:42:04Z",
    "status": "REJECTED",
    "loggedUser": {
      "document": {
        "identification": "76109277673",
        "rel": "CPF"
      }
    },
    "creditor": {
      "personType": "PESSOA_NATURAL",
      "cpfCnpj": "76109277673",
      "name": "Recebedor Exemplo"
    },
    "payment": {
      "type": "PIX",
      "purpose": "IMMEDIATE",
      "date": "2026-08-25",
      "currency": "BRL",
      "amount": "300.02",
      "details": {
        "localInstrument": "DICT",
        "proxy": "76109277673",
        "creditorAccount": {
          "ispb": "12345678",
          "issuer": "1774",
          "number": "1234567890",
          "accountType": "CACC"
        }
      }
    },
    "rejectionReason": {
      "code": "NAO_INFORMADO",
      "detail": "Não informada pela detentora de conta;"
    }
  },
  "meta": {
    "requestDateTime": "2026-08-25T15:42:04Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/payments/v5/consents/urn:raidiambank:payment-consent:bb093bbb-31b3-441f-9775-b899a3486e27"
  },
  "iat": 1787683324,
  "jti": "1661a79c-9817-4ce4-ad9a-95915ddb11fb"
}
```

</details>

<details>
<summary><code>300.03</code></summary>

**Request** `POST /open-banking/payments/v5/consents`

```json
{
  "loggedUser": {
    "document": {
      "identification": "76109277673",
      "rel": "CPF"
    }
  },
  "creditor": {
    "personType": "PESSOA_NATURAL",
    "cpfCnpj": "76109277673",
    "name": "Recebedor Exemplo"
  },
  "payment": {
    "type": "PIX",
    "currency": "BRL",
    "amount": "300.03",
    "details": {
      "localInstrument": "DICT",
      "proxy": "76109277673",
      "creditorAccount": {
        "number": "1234567890",
        "ispb": "12345678",
        "issuer": "1774",
        "accountType": "CACC"
      }
    },
    "purpose": "IMMEDIATE",
    "date": "2026-08-25"
  }
}
```

**Response** `HTTP 200 (returned on the GET of the consent)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "consentId": "urn:raidiambank:payment-consent:290acd9a-f825-4404-aa06-e20db3358d63",
    "creationDateTime": "2026-08-25T18:42:04Z",
    "expirationDateTime": "2026-08-25T18:47:04Z",
    "statusUpdateDateTime": "2026-08-25T18:42:04Z",
    "status": "REJECTED",
    "loggedUser": {
      "document": {
        "identification": "76109277673",
        "rel": "CPF"
      }
    },
    "creditor": {
      "personType": "PESSOA_NATURAL",
      "cpfCnpj": "76109277673",
      "name": "Recebedor Exemplo"
    },
    "payment": {
      "type": "PIX",
      "purpose": "IMMEDIATE",
      "date": "2026-08-25",
      "currency": "BRL",
      "amount": "300.03",
      "details": {
        "localInstrument": "DICT",
        "proxy": "76109277673",
        "creditorAccount": {
          "ispb": "12345678",
          "issuer": "1774",
          "number": "1234567890",
          "accountType": "CACC"
        }
      }
    },
    "rejectionReason": {
      "code": "FALHA_INFRAESTRUTURA",
      "detail": "O valor enviado não é válido para o QR Code informado;"
    }
  },
  "meta": {
    "requestDateTime": "2026-08-25T15:42:04Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/payments/v5/consents/urn:raidiambank:payment-consent:290acd9a-f825-4404-aa06-e20db3358d63"
  },
  "iat": 1787683324,
  "jti": "b6671bb2-b36e-4ba1-83de-eecc447fee7e"
}
```

</details>

<details>
<summary><code>300.04</code></summary>

**Request** `POST /open-banking/payments/v5/consents`

```json
{
  "loggedUser": {
    "document": {
      "identification": "76109277673",
      "rel": "CPF"
    }
  },
  "creditor": {
    "personType": "PESSOA_NATURAL",
    "cpfCnpj": "76109277673",
    "name": "Recebedor Exemplo"
  },
  "payment": {
    "type": "PIX",
    "currency": "BRL",
    "amount": "300.04",
    "details": {
      "localInstrument": "DICT",
      "proxy": "76109277673",
      "creditorAccount": {
        "number": "1234567890",
        "ispb": "12345678",
        "issuer": "1774",
        "accountType": "CACC"
      }
    },
    "purpose": "IMMEDIATE",
    "date": "2026-08-25"
  }
}
```

**Response** `HTTP 200 (returned on the GET of the consent)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "consentId": "urn:raidiambank:payment-consent:63a00814-342c-4408-964d-b0b8028a1d8f",
    "creationDateTime": "2026-08-25T18:42:04Z",
    "expirationDateTime": "2026-08-25T18:47:04Z",
    "statusUpdateDateTime": "2026-08-25T18:42:04Z",
    "status": "REJECTED",
    "loggedUser": {
      "document": {
        "identification": "76109277673",
        "rel": "CPF"
      }
    },
    "creditor": {
      "personType": "PESSOA_NATURAL",
      "cpfCnpj": "76109277673",
      "name": "Recebedor Exemplo"
    },
    "payment": {
      "type": "PIX",
      "purpose": "IMMEDIATE",
      "date": "2026-08-25",
      "currency": "BRL",
      "amount": "300.04",
      "details": {
        "localInstrument": "DICT",
        "proxy": "76109277673",
        "creditorAccount": {
          "ispb": "12345678",
          "issuer": "1774",
          "number": "1234567890",
          "accountType": "CACC"
        }
      }
    },
    "rejectionReason": {
      "code": "TEMPO_EXPIRADO_CONSUMO",
      "detail": "Consentimento expirou antes que o usuário pudesse confirmá-lo."
    }
  },
  "meta": {
    "requestDateTime": "2026-08-25T15:42:04Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/payments/v5/consents/urn:raidiambank:payment-consent:63a00814-342c-4408-964d-b0b8028a1d8f"
  },
  "iat": 1787683324,
  "jti": "d93822b4-733c-4ccb-8795-eddd0d3856bd"
}
```

</details>

<details>
<summary><code>300.05</code></summary>

**Request** `POST /open-banking/payments/v5/consents`

```json
{
  "loggedUser": {
    "document": {
      "identification": "76109277673",
      "rel": "CPF"
    }
  },
  "creditor": {
    "personType": "PESSOA_NATURAL",
    "cpfCnpj": "76109277673",
    "name": "Recebedor Exemplo"
  },
  "payment": {
    "type": "PIX",
    "currency": "BRL",
    "amount": "300.05",
    "details": {
      "localInstrument": "DICT",
      "proxy": "76109277673",
      "creditorAccount": {
        "number": "1234567890",
        "ispb": "12345678",
        "issuer": "1774",
        "accountType": "CACC"
      }
    },
    "purpose": "IMMEDIATE",
    "date": "2026-08-25"
  }
}
```

**Response** `HTTP 200 (returned on the GET of the consent)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "consentId": "urn:raidiambank:payment-consent:9cad91bb-feb1-41ad-ba23-06d073a68803",
    "creationDateTime": "2026-08-25T18:42:04Z",
    "expirationDateTime": "2026-08-25T18:47:04Z",
    "statusUpdateDateTime": "2026-08-25T18:42:04Z",
    "status": "REJECTED",
    "loggedUser": {
      "document": {
        "identification": "76109277673",
        "rel": "CPF"
      }
    },
    "creditor": {
      "personType": "PESSOA_NATURAL",
      "cpfCnpj": "76109277673",
      "name": "Recebedor Exemplo"
    },
    "payment": {
      "type": "PIX",
      "purpose": "IMMEDIATE",
      "date": "2026-08-25",
      "currency": "BRL",
      "amount": "300.05",
      "details": {
        "localInstrument": "DICT",
        "proxy": "76109277673",
        "creditorAccount": {
          "ispb": "12345678",
          "issuer": "1774",
          "number": "1234567890",
          "accountType": "CACC"
        }
      }
    },
    "rejectionReason": {
      "code": "CONTA_NAO_PERMITE_PAGAMENTO",
      "detail": "A conta selecionada é do tipo [salario/investimento/liquidação/outros] e não permite realizar esse pagamento."
    }
  },
  "meta": {
    "requestDateTime": "2026-08-25T15:42:04Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/payments/v5/consents/urn:raidiambank:payment-consent:9cad91bb-feb1-41ad-ba23-06d073a68803"
  },
  "iat": 1787683324,
  "jti": "c9577422-2f07-492d-9de9-9df312a8e445"
}
```

</details>

<details>
<summary><code>300.06</code></summary>

**Request** `POST /open-banking/payments/v5/consents`

```json
{
  "loggedUser": {
    "document": {
      "identification": "76109277673",
      "rel": "CPF"
    }
  },
  "creditor": {
    "personType": "PESSOA_NATURAL",
    "cpfCnpj": "76109277673",
    "name": "Recebedor Exemplo"
  },
  "payment": {
    "type": "PIX",
    "currency": "BRL",
    "amount": "300.06",
    "details": {
      "localInstrument": "DICT",
      "proxy": "76109277673",
      "creditorAccount": {
        "number": "1234567890",
        "ispb": "12345678",
        "issuer": "1774",
        "accountType": "CACC"
      }
    },
    "purpose": "IMMEDIATE",
    "date": "2026-08-25"
  }
}
```

**Response** `HTTP 200 (returned on the GET of the consent)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "consentId": "urn:raidiambank:payment-consent:818fd61f-75dc-4baa-8650-835100a76651",
    "creationDateTime": "2026-08-25T18:42:04Z",
    "expirationDateTime": "2026-08-25T18:47:04Z",
    "statusUpdateDateTime": "2026-08-25T18:42:04Z",
    "status": "REJECTED",
    "loggedUser": {
      "document": {
        "identification": "76109277673",
        "rel": "CPF"
      }
    },
    "creditor": {
      "personType": "PESSOA_NATURAL",
      "cpfCnpj": "76109277673",
      "name": "Recebedor Exemplo"
    },
    "payment": {
      "type": "PIX",
      "purpose": "IMMEDIATE",
      "date": "2026-08-25",
      "currency": "BRL",
      "amount": "300.06",
      "details": {
        "localInstrument": "DICT",
        "proxy": "76109277673",
        "creditorAccount": {
          "ispb": "12345678",
          "issuer": "1774",
          "number": "1234567890",
          "accountType": "CACC"
        }
      }
    },
    "rejectionReason": {
      "code": "NAO_INFORMADO",
      "detail": "A conta selecionada não possui saldo suficiente para realizar o pagamento."
    }
  },
  "meta": {
    "requestDateTime": "2026-08-25T15:42:04Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/payments/v5/consents/urn:raidiambank:payment-consent:818fd61f-75dc-4baa-8650-835100a76651"
  },
  "iat": 1787683324,
  "jti": "acb9c3ed-5b43-4858-82f0-2f9de90086b1"
}
```

</details>

<details>
<summary><code>300.07</code></summary>

**Request** `POST /open-banking/payments/v5/consents`

```json
{
  "loggedUser": {
    "document": {
      "identification": "76109277673",
      "rel": "CPF"
    }
  },
  "creditor": {
    "personType": "PESSOA_NATURAL",
    "cpfCnpj": "76109277673",
    "name": "Recebedor Exemplo"
  },
  "payment": {
    "type": "PIX",
    "currency": "BRL",
    "amount": "300.07",
    "details": {
      "localInstrument": "DICT",
      "proxy": "76109277673",
      "creditorAccount": {
        "number": "1234567890",
        "ispb": "12345678",
        "issuer": "1774",
        "accountType": "CACC"
      }
    },
    "purpose": "IMMEDIATE",
    "date": "2026-08-25"
  }
}
```

**Response** `HTTP 200 (returned on the GET of the consent)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "consentId": "urn:raidiambank:payment-consent:1e0709c9-d3d1-42c9-bf36-3140e43525c7",
    "creationDateTime": "2026-08-25T18:42:04Z",
    "expirationDateTime": "2026-08-25T18:47:04Z",
    "statusUpdateDateTime": "2026-08-25T18:42:04Z",
    "status": "REJECTED",
    "loggedUser": {
      "document": {
        "identification": "76109277673",
        "rel": "CPF"
      }
    },
    "creditor": {
      "personType": "PESSOA_NATURAL",
      "cpfCnpj": "76109277673",
      "name": "Recebedor Exemplo"
    },
    "payment": {
      "type": "PIX",
      "purpose": "IMMEDIATE",
      "date": "2026-08-25",
      "currency": "BRL",
      "amount": "300.07",
      "details": {
        "localInstrument": "DICT",
        "proxy": "76109277673",
        "creditorAccount": {
          "ispb": "12345678",
          "issuer": "1774",
          "number": "1234567890",
          "accountType": "CACC"
        }
      }
    },
    "rejectionReason": {
      "code": "NAO_INFORMADO",
      "detail": "O valor ultrapassa o limite estabelecido [na instituição/no arranjo/outro] para permitir a realização de transações pelo cliente."
    }
  },
  "meta": {
    "requestDateTime": "2026-08-25T15:42:04Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/payments/v5/consents/urn:raidiambank:payment-consent:1e0709c9-d3d1-42c9-bf36-3140e43525c7"
  },
  "iat": 1787683324,
  "jti": "73d3cc27-54a6-4396-9df3-08f27b1288c7"
}
```

</details>

<details>
<summary><code>300.08</code></summary>

**Request** `POST /open-banking/payments/v5/consents`

```json
{
  "loggedUser": {
    "document": {
      "identification": "76109277673",
      "rel": "CPF"
    }
  },
  "creditor": {
    "personType": "PESSOA_NATURAL",
    "cpfCnpj": "76109277673",
    "name": "Recebedor Exemplo"
  },
  "payment": {
    "type": "PIX",
    "currency": "BRL",
    "amount": "300.08",
    "details": {
      "localInstrument": "DICT",
      "proxy": "76109277673",
      "creditorAccount": {
        "number": "1234567890",
        "ispb": "12345678",
        "issuer": "1774",
        "accountType": "CACC"
      }
    },
    "purpose": "IMMEDIATE",
    "date": "2026-08-25"
  }
}
```

**Response** `HTTP 200 (returned on the GET of the consent)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "consentId": "urn:raidiambank:payment-consent:3e6254a1-d23c-4813-b9e6-4400acc9fc14",
    "creationDateTime": "2026-08-25T18:42:04Z",
    "expirationDateTime": "2026-08-25T18:47:04Z",
    "statusUpdateDateTime": "2026-08-25T18:42:04Z",
    "status": "REJECTED",
    "loggedUser": {
      "document": {
        "identification": "76109277673",
        "rel": "CPF"
      }
    },
    "creditor": {
      "personType": "PESSOA_NATURAL",
      "cpfCnpj": "76109277673",
      "name": "Recebedor Exemplo"
    },
    "payment": {
      "type": "PIX",
      "purpose": "IMMEDIATE",
      "date": "2026-08-25",
      "currency": "BRL",
      "amount": "300.08",
      "details": {
        "localInstrument": "DICT",
        "proxy": "76109277673",
        "creditorAccount": {
          "ispb": "12345678",
          "issuer": "1774",
          "number": "1234567890",
          "accountType": "CACC"
        }
      }
    },
    "rejectionReason": {
      "code": "QRCODE_INVALIDO",
      "detail": "O QRCode utilizado para a iniciação de pagamento não é válido."
    }
  },
  "meta": {
    "requestDateTime": "2026-08-25T15:42:04Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/payments/v5/consents/urn:raidiambank:payment-consent:3e6254a1-d23c-4813-b9e6-4400acc9fc14"
  },
  "iat": 1787683324,
  "jti": "606dda80-fb6c-4b65-b956-13b84b386482"
}
```

</details>

<details>
<summary><code>1501.00</code></summary>

**Request** `POST /open-banking/payments/v5/consents`

```json
{
  "loggedUser": {
    "document": {
      "identification": "76109277673",
      "rel": "CPF"
    }
  },
  "creditor": {
    "personType": "PESSOA_NATURAL",
    "cpfCnpj": "76109277673",
    "name": "Recebedor Exemplo"
  },
  "payment": {
    "type": "PIX",
    "currency": "BRL",
    "amount": "1501.00",
    "details": {
      "localInstrument": "DICT",
      "proxy": "76109277673",
      "creditorAccount": {
        "number": "1234567890",
        "ispb": "12345678",
        "issuer": "1774",
        "accountType": "CACC"
      }
    },
    "purpose": "IMMEDIATE",
    "date": "2026-08-25"
  }
}
```

**Response** `HTTP 200 (returned on the GET of the consent)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "consentId": "urn:raidiambank:payment-consent:3624f4a3-659c-4fdc-b991-e54d092e58d6",
    "creationDateTime": "2026-08-25T18:42:04Z",
    "expirationDateTime": "2026-08-25T18:47:04Z",
    "statusUpdateDateTime": "2026-08-25T18:42:04Z",
    "status": "REJECTED",
    "loggedUser": {
      "document": {
        "identification": "76109277673",
        "rel": "CPF"
      }
    },
    "creditor": {
      "personType": "PESSOA_NATURAL",
      "cpfCnpj": "76109277673",
      "name": "Recebedor Exemplo"
    },
    "payment": {
      "type": "PIX",
      "purpose": "IMMEDIATE",
      "date": "2026-08-25",
      "currency": "BRL",
      "amount": "1501.00",
      "details": {
        "localInstrument": "DICT",
        "proxy": "76109277673",
        "creditorAccount": {
          "ispb": "12345678",
          "issuer": "1774",
          "number": "1234567890",
          "accountType": "CACC"
        }
      }
    },
    "rejectionReason": {
      "code": "VALOR_ACIMA_LIMITE",
      "detail": "O valor excedeu limite operacional."
    }
  },
  "meta": {
    "requestDateTime": "2026-08-25T15:42:04Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/payments/v5/consents/urn:raidiambank:payment-consent:3624f4a3-659c-4fdc-b991-e54d092e58d6"
  },
  "iat": 1787683324,
  "jti": "b7905765-792b-4ab4-a168-cce357c2e0f6"
}
```

</details>

</details>

---

### A3. Reject the payment when it is initiated

`POST /open-banking/payments/v5/pix/payments`, with the amount in the consent and the same amount in `data[0].payment.amount`. The request fails and the consent becomes `CONSUMED`.

| Amount | HTTP | Error |
|---|---|---|
| `20422.00` | 422 | the message "Forced a 422 for payment request", no error code |
| `20422.01` | 422 | `DETALHE_PAGAMENTO_INVALIDO` |
| `20422.02` | 422 | `VALOR_INVALIDO` |
| `20422.03` | 422 | `PAGAMENTO_DIVERGENTE_CONSENTIMENTO` |

<details>
<summary>Request and response examples (4)</summary>

<details>
<summary><code>20422.00</code></summary>

**Request** `POST /open-banking/payments/v5/pix/payments`

```json
[
  {
    "consentId": "urn:raidiambank:payment-consent:9059292a-74d5-4c56-a964-3366ae8f0730",
    "endToEndId": "E13884775202608251842c4c7827faef",
    "creditorAccount": {
      "number": "1234567890",
      "ispb": "12345678",
      "issuer": "1774",
      "accountType": "CACC"
    },
    "localInstrument": "DICT",
    "proxy": "76109277673",
    "payment": {
      "amount": "20422.00",
      "currency": "BRL"
    },
    "cnpjInitiator": "13884775000119",
    "authorisationFlow": "HYBRID_FLOW"
  }
]
```

**Response** `HTTP 422`

```json
{
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "iat": 1787683324,
  "meta": {
    "requestDateTime": "2026-08-25T18:42:04Z"
  },
  "errors": [
    {
      "code": "Forced a 422 for payment request",
      "title": "Forced a 422 for payment request",
      "detail": "Forced a 422 for payment request"
    }
  ],
  "jti": "0a88f179-3eda-4fca-85b5-fe1fe924fa7a"
}
```

</details>

<details>
<summary><code>20422.01</code></summary>

**Request** `POST /open-banking/payments/v5/pix/payments`

```json
[
  {
    "consentId": "urn:raidiambank:payment-consent:e1f76c7e-a011-437b-8b7b-61b62382aaf6",
    "endToEndId": "E1388477520260825184212975b96c56",
    "creditorAccount": {
      "number": "1234567890",
      "ispb": "12345678",
      "issuer": "1774",
      "accountType": "CACC"
    },
    "localInstrument": "DICT",
    "proxy": "76109277673",
    "payment": {
      "amount": "20422.01",
      "currency": "BRL"
    },
    "cnpjInitiator": "13884775000119",
    "authorisationFlow": "HYBRID_FLOW"
  }
]
```

**Response** `HTTP 422`

```json
{
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "iat": 1787683324,
  "meta": {
    "requestDateTime": "2026-08-25T18:42:04Z"
  },
  "errors": [
    {
      "code": "DETALHE_PAGAMENTO_INVALIDO",
      "title": "Detalhe do pagamento inválido.",
      "detail": "DETALHE_PAGAMENTO_INVALIDO"
    }
  ],
  "jti": "a7aeb108-905a-403b-b60b-f43477231823"
}
```

</details>

<details>
<summary><code>20422.02</code></summary>

**Request** `POST /open-banking/payments/v5/pix/payments`

```json
[
  {
    "consentId": "urn:raidiambank:payment-consent:f1e022c8-e695-4ef4-8dc0-57420936fe25",
    "endToEndId": "E138847752026082518426c341a44e81",
    "creditorAccount": {
      "number": "1234567890",
      "ispb": "12345678",
      "issuer": "1774",
      "accountType": "CACC"
    },
    "localInstrument": "DICT",
    "proxy": "76109277673",
    "payment": {
      "amount": "20422.02",
      "currency": "BRL"
    },
    "cnpjInitiator": "13884775000119",
    "authorisationFlow": "HYBRID_FLOW"
  }
]
```

**Response** `HTTP 422`

```json
{
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "iat": 1787683324,
  "meta": {
    "requestDateTime": "2026-08-25T18:42:04Z"
  },
  "errors": [
    {
      "code": "VALOR_INVALIDO",
      "title": "O valor enviado não é válido para o QR Code informado.",
      "detail": "VALOR_INVALIDO"
    }
  ],
  "jti": "3b433b4a-e5ed-4102-9614-c95a7088a7fb"
}
```

</details>

<details>
<summary><code>20422.03</code></summary>

**Request** `POST /open-banking/payments/v5/pix/payments`

```json
[
  {
    "consentId": "urn:raidiambank:payment-consent:7751df18-655a-4994-bac8-80bf5185d9f3",
    "endToEndId": "E1388477520260825184237a872990f8",
    "creditorAccount": {
      "number": "1234567890",
      "ispb": "12345678",
      "issuer": "1774",
      "accountType": "CACC"
    },
    "localInstrument": "DICT",
    "proxy": "76109277673",
    "payment": {
      "amount": "20422.03",
      "currency": "BRL"
    },
    "cnpjInitiator": "13884775000119",
    "authorisationFlow": "HYBRID_FLOW"
  }
]
```

**Response** `HTTP 422`

```json
{
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "iat": 1787683324,
  "meta": {
    "requestDateTime": "2026-08-25T18:42:04Z"
  },
  "errors": [
    {
      "code": "PAGAMENTO_DIVERGENTE_CONSENTIMENTO",
      "title": "Divergência entre pagamento e consentimento",
      "detail": "PAGAMENTO_DIVERGENTE_CONSENTIMENTO"
    }
  ],
  "jti": "1f32fffb-a8b4-4818-814f-2a9137b7eb9f"
}
```

</details>

</details>

---

### A4. Move the payment to a final status

The payment is accepted as `RCVD`. The next `GET /open-banking/payments/v5/pix/payments/{paymentId}` moves it to the status below.

| Amount | Status after the `GET` |
|---|---|
| `20201.00` | `RJCT`, reason `DETALHE_PAGAMENTO_INVALIDO` |
| `20201.10` | `RJCT`, reason `PAGAMENTO_RECUSADO_DETENTORA` |
| `20201.20` | `RJCT`, reason `VALOR_INVALIDO` |
| `20201.30` | `RJCT`, reason `VALOR_ACIMA_LIMITE` |
| `20201.50` | `RJCT`, reason `COBRANCA_INVALIDA` |
| `999999999.99` | `RJCT`, reason `SALDO_INSUFICIENTE` |
| `1333.00` to `1333.99` | `ACSC` |
| `1334.00` | `ACPD` |
| `1335.00` | `ACCP` |
| `1336.00` | `ACSC` |
| `1400.00` | a scheduled payment stays `SCHD`, then becomes `CANC` with reason `AGENDAMENTO` on a `GET` 3 minutes or more after it was created |
| `12345.00` | `PDNG`, then `ACSC` on a `GET` more than 1 minute later |
| `12345.67` | `PDNG`, and stays there |

`1333.00` to `1333.99`, `1334.00` and `1335.00` also authorise a consent that is still `AWAITING_AUTHORISATION`, so you can skip the login and consent page. `1336.00` does not.

<details>
<summary>Request and response examples (13)</summary>

<details>
<summary><code>20201.00</code></summary>

**Request** `POST /open-banking/payments/v5/pix/payments`

```json
[
  {
    "consentId": "urn:raidiambank:payment-consent:72ec4fc0-6fc1-45a8-a711-03f4fb182e16",
    "endToEndId": "E138847752026082518428eefd184949",
    "creditorAccount": {
      "number": "1234567890",
      "ispb": "12345678",
      "issuer": "1774",
      "accountType": "CACC"
    },
    "localInstrument": "DICT",
    "proxy": "76109277673",
    "payment": {
      "amount": "20201.00",
      "currency": "BRL"
    },
    "cnpjInitiator": "13884775000119",
    "authorisationFlow": "HYBRID_FLOW"
  }
]
```

**Response** `HTTP 200 (returned on the GET of the payment)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "paymentId": "77281e14-be66-4521-81fe-10faf2487ead",
    "endToEndId": "E138847752026082518428eefd184949",
    "consentId": "urn:raidiambank:payment-consent:72ec4fc0-6fc1-45a8-a711-03f4fb182e16",
    "creationDateTime": "2026-08-25T18:42:05Z",
    "statusUpdateDateTime": "2026-08-25T18:42:05Z",
    "proxy": "76109277673",
    "status": "RJCT",
    "rejectionReason": {
      "code": "DETALHE_PAGAMENTO_INVALIDO",
      "detail": "DETALHE_PAGAMENTO_INVALIDO"
    },
    "localInstrument": "DICT",
    "cnpjInitiator": "13884775000119",
    "payment": {
      "amount": "20201.00",
      "currency": "BRL"
    },
    "creditorAccount": {
      "ispb": "12345678",
      "issuer": "1774",
      "number": "1234567890",
      "accountType": "CACC"
    },
    "debtorAccount": {
      "ispb": "12345678",
      "issuer": "6272",
      "number": "94088392",
      "accountType": "CACC"
    },
    "authorisationFlow": "HYBRID_FLOW"
  },
  "meta": {
    "requestDateTime": "2026-08-25T15:42:06Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/payments/v5/pix/payments/77281e14-be66-4521-81fe-10faf2487ead"
  },
  "iat": 1787683326,
  "jti": "951d1734-f005-4e25-85ce-ca1b11925460"
}
```

</details>

<details>
<summary><code>20201.10</code></summary>

**Request** `POST /open-banking/payments/v5/pix/payments`

```json
[
  {
    "consentId": "urn:raidiambank:payment-consent:5320d692-ae3d-41eb-838c-44b573a8a4a9",
    "endToEndId": "E13884775202608251842db4a433f35a",
    "creditorAccount": {
      "number": "1234567890",
      "ispb": "12345678",
      "issuer": "1774",
      "accountType": "CACC"
    },
    "localInstrument": "DICT",
    "proxy": "76109277673",
    "payment": {
      "amount": "20201.10",
      "currency": "BRL"
    },
    "cnpjInitiator": "13884775000119",
    "authorisationFlow": "HYBRID_FLOW"
  }
]
```

**Response** `HTTP 200 (returned on the GET of the payment)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "paymentId": "19e2161a-d96a-497e-9bb6-e4d6141c0839",
    "endToEndId": "E13884775202608251842db4a433f35a",
    "consentId": "urn:raidiambank:payment-consent:5320d692-ae3d-41eb-838c-44b573a8a4a9",
    "creationDateTime": "2026-08-25T18:42:07Z",
    "statusUpdateDateTime": "2026-08-25T18:42:07Z",
    "proxy": "76109277673",
    "status": "RJCT",
    "rejectionReason": {
      "code": "PAGAMENTO_RECUSADO_DETENTORA",
      "detail": "PAGAMENTO_RECUSADO_DETENTORA"
    },
    "localInstrument": "DICT",
    "cnpjInitiator": "13884775000119",
    "payment": {
      "amount": "20201.10",
      "currency": "BRL"
    },
    "creditorAccount": {
      "ispb": "12345678",
      "issuer": "1774",
      "number": "1234567890",
      "accountType": "CACC"
    },
    "debtorAccount": {
      "ispb": "12345678",
      "issuer": "6272",
      "number": "94088392",
      "accountType": "CACC"
    },
    "authorisationFlow": "HYBRID_FLOW"
  },
  "meta": {
    "requestDateTime": "2026-08-25T15:42:08Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/payments/v5/pix/payments/19e2161a-d96a-497e-9bb6-e4d6141c0839"
  },
  "iat": 1787683328,
  "jti": "fde1414c-bea6-47ad-a9ac-4f65499bc26f"
}
```

</details>

<details>
<summary><code>20201.20</code></summary>

**Request** `POST /open-banking/payments/v5/pix/payments`

```json
[
  {
    "consentId": "urn:raidiambank:payment-consent:b3294b28-7eec-4a54-8415-bdc440d6f6d4",
    "endToEndId": "E1388477520260825184212e99dc3d5d",
    "creditorAccount": {
      "number": "1234567890",
      "ispb": "12345678",
      "issuer": "1774",
      "accountType": "CACC"
    },
    "localInstrument": "DICT",
    "proxy": "76109277673",
    "payment": {
      "amount": "20201.20",
      "currency": "BRL"
    },
    "cnpjInitiator": "13884775000119",
    "authorisationFlow": "HYBRID_FLOW"
  }
]
```

**Response** `HTTP 200 (returned on the GET of the payment)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "paymentId": "e6151eca-bddd-44ec-96bd-5245b4b58c39",
    "endToEndId": "E1388477520260825184212e99dc3d5d",
    "consentId": "urn:raidiambank:payment-consent:b3294b28-7eec-4a54-8415-bdc440d6f6d4",
    "creationDateTime": "2026-08-25T18:42:08Z",
    "statusUpdateDateTime": "2026-08-25T18:42:08Z",
    "proxy": "76109277673",
    "status": "RJCT",
    "rejectionReason": {
      "code": "VALOR_INVALIDO",
      "detail": "VALOR_INVALIDO"
    },
    "localInstrument": "DICT",
    "cnpjInitiator": "13884775000119",
    "payment": {
      "amount": "20201.20",
      "currency": "BRL"
    },
    "creditorAccount": {
      "ispb": "12345678",
      "issuer": "1774",
      "number": "1234567890",
      "accountType": "CACC"
    },
    "debtorAccount": {
      "ispb": "12345678",
      "issuer": "6272",
      "number": "94088392",
      "accountType": "CACC"
    },
    "authorisationFlow": "HYBRID_FLOW"
  },
  "meta": {
    "requestDateTime": "2026-08-25T15:42:09Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/payments/v5/pix/payments/e6151eca-bddd-44ec-96bd-5245b4b58c39"
  },
  "iat": 1787683329,
  "jti": "d7bdff80-1dcb-4ede-a6ac-a5d9ba41b093"
}
```

</details>

<details>
<summary><code>20201.30</code></summary>

**Request** `POST /open-banking/payments/v5/pix/payments`

```json
[
  {
    "consentId": "urn:raidiambank:payment-consent:d6ebe393-24ee-44b6-8b7a-11f80d73cf75",
    "endToEndId": "E138847752026082518427a2db16d308",
    "creditorAccount": {
      "number": "1234567890",
      "ispb": "12345678",
      "issuer": "1774",
      "accountType": "CACC"
    },
    "localInstrument": "DICT",
    "proxy": "76109277673",
    "payment": {
      "amount": "20201.30",
      "currency": "BRL"
    },
    "cnpjInitiator": "13884775000119",
    "authorisationFlow": "HYBRID_FLOW"
  }
]
```

**Response** `HTTP 200 (returned on the GET of the payment)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "paymentId": "9dfa79e2-e1d5-42f2-af67-408172f9a32e",
    "endToEndId": "E138847752026082518427a2db16d308",
    "consentId": "urn:raidiambank:payment-consent:d6ebe393-24ee-44b6-8b7a-11f80d73cf75",
    "creationDateTime": "2026-08-25T18:42:09Z",
    "statusUpdateDateTime": "2026-08-25T18:42:09Z",
    "proxy": "76109277673",
    "status": "RJCT",
    "rejectionReason": {
      "code": "VALOR_ACIMA_LIMITE",
      "detail": "VALOR_ACIMA_LIMITE"
    },
    "localInstrument": "DICT",
    "cnpjInitiator": "13884775000119",
    "payment": {
      "amount": "20201.30",
      "currency": "BRL"
    },
    "creditorAccount": {
      "ispb": "12345678",
      "issuer": "1774",
      "number": "1234567890",
      "accountType": "CACC"
    },
    "debtorAccount": {
      "ispb": "12345678",
      "issuer": "6272",
      "number": "94088392",
      "accountType": "CACC"
    },
    "authorisationFlow": "HYBRID_FLOW"
  },
  "meta": {
    "requestDateTime": "2026-08-25T15:42:10Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/payments/v5/pix/payments/9dfa79e2-e1d5-42f2-af67-408172f9a32e"
  },
  "iat": 1787683330,
  "jti": "e942ce77-8cd0-4406-b075-e0d2cbea82c6"
}
```

</details>

<details>
<summary><code>20201.50</code></summary>

**Request** `POST /open-banking/payments/v5/pix/payments`

```json
[
  {
    "consentId": "urn:raidiambank:payment-consent:729952fe-abf8-42af-bc36-19aab649fd28",
    "endToEndId": "E1388477520260825184230d13196620",
    "creditorAccount": {
      "number": "1234567890",
      "ispb": "12345678",
      "issuer": "1774",
      "accountType": "CACC"
    },
    "localInstrument": "DICT",
    "proxy": "76109277673",
    "payment": {
      "amount": "20201.50",
      "currency": "BRL"
    },
    "cnpjInitiator": "13884775000119",
    "authorisationFlow": "HYBRID_FLOW"
  }
]
```

**Response** `HTTP 200 (returned on the GET of the payment)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "paymentId": "d71c4360-bd13-48fd-9787-906ed3b195f7",
    "endToEndId": "E1388477520260825184230d13196620",
    "consentId": "urn:raidiambank:payment-consent:729952fe-abf8-42af-bc36-19aab649fd28",
    "creationDateTime": "2026-08-25T18:42:10Z",
    "statusUpdateDateTime": "2026-08-25T18:42:10Z",
    "proxy": "76109277673",
    "status": "RJCT",
    "rejectionReason": {
      "code": "COBRANCA_INVALIDA",
      "detail": "COBRANCA_INVALIDA"
    },
    "localInstrument": "DICT",
    "cnpjInitiator": "13884775000119",
    "payment": {
      "amount": "20201.50",
      "currency": "BRL"
    },
    "creditorAccount": {
      "ispb": "12345678",
      "issuer": "1774",
      "number": "1234567890",
      "accountType": "CACC"
    },
    "debtorAccount": {
      "ispb": "12345678",
      "issuer": "6272",
      "number": "94088392",
      "accountType": "CACC"
    },
    "authorisationFlow": "HYBRID_FLOW"
  },
  "meta": {
    "requestDateTime": "2026-08-25T15:42:11Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/payments/v5/pix/payments/d71c4360-bd13-48fd-9787-906ed3b195f7"
  },
  "iat": 1787683331,
  "jti": "5f318523-6ab1-431b-9ea7-9adbba68a65d"
}
```

</details>

<details>
<summary><code>999999999.99</code></summary>

**Request** `POST /open-banking/payments/v5/pix/payments`

```json
[
  {
    "consentId": "urn:raidiambank:payment-consent:dcf6f5d5-e451-407f-b1c1-20f5ddb440a1",
    "endToEndId": "E138847752026082518426981a596269",
    "creditorAccount": {
      "number": "1234567890",
      "ispb": "12345678",
      "issuer": "1774",
      "accountType": "CACC"
    },
    "localInstrument": "DICT",
    "proxy": "76109277673",
    "payment": {
      "amount": "999999999.99",
      "currency": "BRL"
    },
    "cnpjInitiator": "13884775000119",
    "authorisationFlow": "HYBRID_FLOW"
  }
]
```

**Response** `HTTP 200 (returned on the GET of the payment)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "paymentId": "3f754934-a38c-47a5-b6df-9075dbbc6842",
    "endToEndId": "E138847752026082518426981a596269",
    "consentId": "urn:raidiambank:payment-consent:dcf6f5d5-e451-407f-b1c1-20f5ddb440a1",
    "creationDateTime": "2026-08-25T18:42:12Z",
    "statusUpdateDateTime": "2026-08-25T18:42:12Z",
    "proxy": "76109277673",
    "status": "RJCT",
    "rejectionReason": {
      "code": "SALDO_INSUFICIENTE",
      "detail": "SALDO_INSUFICIENTE"
    },
    "localInstrument": "DICT",
    "cnpjInitiator": "13884775000119",
    "payment": {
      "amount": "999999999.99",
      "currency": "BRL"
    },
    "creditorAccount": {
      "ispb": "12345678",
      "issuer": "1774",
      "number": "1234567890",
      "accountType": "CACC"
    },
    "debtorAccount": {
      "ispb": "12345678",
      "issuer": "6272",
      "number": "94088392",
      "accountType": "CACC"
    },
    "authorisationFlow": "HYBRID_FLOW"
  },
  "meta": {
    "requestDateTime": "2026-08-25T15:42:13Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/payments/v5/pix/payments/3f754934-a38c-47a5-b6df-9075dbbc6842"
  },
  "iat": 1787683333,
  "jti": "116ad332-7a4c-424a-8f08-304c36d42ece"
}
```

</details>

<details>
<summary><code>1333.00</code></summary>

**Request** `POST /open-banking/payments/v5/pix/payments`

```json
[
  {
    "consentId": "urn:raidiambank:payment-consent:e2627a41-51cb-4322-844e-bf7b7c48151c",
    "endToEndId": "E138847752026082518421e6d095bb23",
    "creditorAccount": {
      "number": "1234567890",
      "ispb": "12345678",
      "issuer": "1774",
      "accountType": "CACC"
    },
    "localInstrument": "DICT",
    "proxy": "76109277673",
    "payment": {
      "amount": "1333.00",
      "currency": "BRL"
    },
    "cnpjInitiator": "13884775000119",
    "authorisationFlow": "HYBRID_FLOW"
  }
]
```

**Response** `HTTP 200 (returned on the GET of the payment)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "paymentId": "8de89f4d-8815-4222-8484-aed19887c055",
    "endToEndId": "E138847752026082518421e6d095bb23",
    "consentId": "urn:raidiambank:payment-consent:e2627a41-51cb-4322-844e-bf7b7c48151c",
    "creationDateTime": "2026-08-25T18:42:13Z",
    "statusUpdateDateTime": "2026-08-25T18:42:13Z",
    "proxy": "76109277673",
    "status": "ACSC",
    "localInstrument": "DICT",
    "cnpjInitiator": "13884775000119",
    "payment": {
      "amount": "1333.00",
      "currency": "BRL"
    },
    "creditorAccount": {
      "ispb": "12345678",
      "issuer": "1774",
      "number": "1234567890",
      "accountType": "CACC"
    },
    "debtorAccount": {
      "ispb": "12345678",
      "issuer": "6272",
      "number": "94088392",
      "accountType": "CACC"
    },
    "authorisationFlow": "HYBRID_FLOW"
  },
  "meta": {
    "requestDateTime": "2026-08-25T15:42:14Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/payments/v5/pix/payments/8de89f4d-8815-4222-8484-aed19887c055"
  },
  "iat": 1787683334,
  "jti": "28b83589-f15a-47f9-bb58-263f4117143b"
}
```

</details>

<details>
<summary><code>1334.00</code></summary>

**Request** `POST /open-banking/payments/v5/pix/payments`

```json
[
  {
    "consentId": "urn:raidiambank:payment-consent:424d1eb3-8958-432b-bf74-37b578278deb",
    "endToEndId": "E13884775202608251842b003500a4b4",
    "creditorAccount": {
      "number": "1234567890",
      "ispb": "12345678",
      "issuer": "1774",
      "accountType": "CACC"
    },
    "localInstrument": "DICT",
    "proxy": "76109277673",
    "payment": {
      "amount": "1334.00",
      "currency": "BRL"
    },
    "cnpjInitiator": "13884775000119",
    "authorisationFlow": "HYBRID_FLOW"
  }
]
```

**Response** `HTTP 200 (returned on the GET of the payment)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "paymentId": "10af118f-64b8-4c7e-bfd5-b174c40fbaab",
    "endToEndId": "E13884775202608251842b003500a4b4",
    "consentId": "urn:raidiambank:payment-consent:424d1eb3-8958-432b-bf74-37b578278deb",
    "creationDateTime": "2026-08-25T18:42:14Z",
    "statusUpdateDateTime": "2026-08-25T18:42:14Z",
    "proxy": "76109277673",
    "status": "ACPD",
    "localInstrument": "DICT",
    "cnpjInitiator": "13884775000119",
    "payment": {
      "amount": "1334.00",
      "currency": "BRL"
    },
    "creditorAccount": {
      "ispb": "12345678",
      "issuer": "1774",
      "number": "1234567890",
      "accountType": "CACC"
    },
    "debtorAccount": {
      "ispb": "12345678",
      "issuer": "6272",
      "number": "94088392",
      "accountType": "CACC"
    },
    "authorisationFlow": "HYBRID_FLOW"
  },
  "meta": {
    "requestDateTime": "2026-08-25T15:42:15Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/payments/v5/pix/payments/10af118f-64b8-4c7e-bfd5-b174c40fbaab"
  },
  "iat": 1787683335,
  "jti": "54a0c0a5-691e-49a4-8e23-eec3897a588c"
}
```

</details>

<details>
<summary><code>1335.00</code></summary>

**Request** `POST /open-banking/payments/v5/pix/payments`

```json
[
  {
    "consentId": "urn:raidiambank:payment-consent:f3ae95ca-6449-47c0-ba76-9f52d3f06632",
    "endToEndId": "E13884775202608251842ea6c9ed5455",
    "creditorAccount": {
      "number": "1234567890",
      "ispb": "12345678",
      "issuer": "1774",
      "accountType": "CACC"
    },
    "localInstrument": "DICT",
    "proxy": "76109277673",
    "payment": {
      "amount": "1335.00",
      "currency": "BRL"
    },
    "cnpjInitiator": "13884775000119",
    "authorisationFlow": "HYBRID_FLOW"
  }
]
```

**Response** `HTTP 200 (returned on the GET of the payment)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "paymentId": "72ea5dc8-4dd6-49f0-a348-4202845a6b0e",
    "endToEndId": "E13884775202608251842ea6c9ed5455",
    "consentId": "urn:raidiambank:payment-consent:f3ae95ca-6449-47c0-ba76-9f52d3f06632",
    "creationDateTime": "2026-08-25T18:42:15Z",
    "statusUpdateDateTime": "2026-08-25T18:42:15Z",
    "proxy": "76109277673",
    "status": "ACCP",
    "localInstrument": "DICT",
    "cnpjInitiator": "13884775000119",
    "payment": {
      "amount": "1335.00",
      "currency": "BRL"
    },
    "creditorAccount": {
      "ispb": "12345678",
      "issuer": "1774",
      "number": "1234567890",
      "accountType": "CACC"
    },
    "debtorAccount": {
      "ispb": "12345678",
      "issuer": "6272",
      "number": "94088392",
      "accountType": "CACC"
    },
    "authorisationFlow": "HYBRID_FLOW"
  },
  "meta": {
    "requestDateTime": "2026-08-25T15:42:16Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/payments/v5/pix/payments/72ea5dc8-4dd6-49f0-a348-4202845a6b0e"
  },
  "iat": 1787683336,
  "jti": "26f68c57-806a-4916-9766-d960250b4de0"
}
```

</details>

<details>
<summary><code>1336.00</code></summary>

**Request** `POST /open-banking/payments/v5/pix/payments`

```json
[
  {
    "consentId": "urn:raidiambank:payment-consent:7b46cf6e-b0c0-4f52-ad79-6074cc5d0ac4",
    "endToEndId": "E138847752026082518428079f5ab8a1",
    "creditorAccount": {
      "number": "1234567890",
      "ispb": "12345678",
      "issuer": "1774",
      "accountType": "CACC"
    },
    "localInstrument": "DICT",
    "proxy": "76109277673",
    "payment": {
      "amount": "1336.00",
      "currency": "BRL"
    },
    "cnpjInitiator": "13884775000119",
    "authorisationFlow": "HYBRID_FLOW"
  }
]
```

**Response** `HTTP 200 (returned on the GET of the payment)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "paymentId": "f14fd1e4-36f5-4b16-bb3f-684db5b51c40",
    "endToEndId": "E138847752026082518428079f5ab8a1",
    "consentId": "urn:raidiambank:payment-consent:7b46cf6e-b0c0-4f52-ad79-6074cc5d0ac4",
    "creationDateTime": "2026-08-25T18:42:16Z",
    "statusUpdateDateTime": "2026-08-25T18:42:16Z",
    "proxy": "76109277673",
    "status": "ACSC",
    "localInstrument": "DICT",
    "cnpjInitiator": "13884775000119",
    "payment": {
      "amount": "1336.00",
      "currency": "BRL"
    },
    "creditorAccount": {
      "ispb": "12345678",
      "issuer": "1774",
      "number": "1234567890",
      "accountType": "CACC"
    },
    "debtorAccount": {
      "ispb": "12345678",
      "issuer": "6272",
      "number": "94088392",
      "accountType": "CACC"
    },
    "authorisationFlow": "HYBRID_FLOW"
  },
  "meta": {
    "requestDateTime": "2026-08-25T15:42:17Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/payments/v5/pix/payments/f14fd1e4-36f5-4b16-bb3f-684db5b51c40"
  },
  "iat": 1787683337,
  "jti": "7b22c2b1-6242-4a4e-a8a9-75d115ab1dad"
}
```

</details>

<details>
<summary><code>1400.00</code></summary>

**Request** `POST /open-banking/payments/v5/pix/payments`

```json
[
  {
    "consentId": "urn:raidiambank:payment-consent:42febc01-1445-430c-9a90-7ada923e8ec4",
    "endToEndId": "E13884775202608271500802533db71c",
    "creditorAccount": {
      "number": "1234567890",
      "ispb": "12345678",
      "issuer": "1774",
      "accountType": "CACC"
    },
    "localInstrument": "DICT",
    "proxy": "76109277673",
    "payment": {
      "amount": "1400.00",
      "currency": "BRL"
    },
    "cnpjInitiator": "13884775000119",
    "authorisationFlow": "HYBRID_FLOW"
  }
]
```

**Response** `HTTP 200 (returned on the GET of the payment)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "paymentId": "095b3706-7446-4f70-8522-601d62d608a9",
    "endToEndId": "E13884775202608271500802533db71c",
    "consentId": "urn:raidiambank:payment-consent:42febc01-1445-430c-9a90-7ada923e8ec4",
    "creationDateTime": "2026-08-25T18:42:18Z",
    "statusUpdateDateTime": "2026-08-25T18:42:18Z",
    "proxy": "76109277673",
    "status": "SCHD",
    "localInstrument": "DICT",
    "cnpjInitiator": "13884775000119",
    "payment": {
      "amount": "1400.00",
      "currency": "BRL"
    },
    "creditorAccount": {
      "ispb": "12345678",
      "issuer": "1774",
      "number": "1234567890",
      "accountType": "CACC"
    },
    "debtorAccount": {
      "ispb": "12345678",
      "issuer": "6272",
      "number": "94088392",
      "accountType": "CACC"
    },
    "authorisationFlow": "HYBRID_FLOW"
  },
  "meta": {
    "requestDateTime": "2026-08-25T15:42:19Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/payments/v5/pix/payments/095b3706-7446-4f70-8522-601d62d608a9"
  },
  "iat": 1787683339,
  "jti": "93359dce-2005-4904-b736-de87342b474a"
}
```

</details>

<details>
<summary><code>12345.00</code></summary>

**Request** `POST /open-banking/payments/v5/pix/payments`

```json
[
  {
    "consentId": "urn:raidiambank:payment-consent:59287dbe-57d2-4705-a981-191b988b7970",
    "endToEndId": "E138847752026082518424caed4cc611",
    "creditorAccount": {
      "number": "1234567890",
      "ispb": "12345678",
      "issuer": "1774",
      "accountType": "CACC"
    },
    "localInstrument": "DICT",
    "proxy": "76109277673",
    "payment": {
      "amount": "12345.00",
      "currency": "BRL"
    },
    "cnpjInitiator": "13884775000119",
    "authorisationFlow": "HYBRID_FLOW"
  }
]
```

**Response** `HTTP 200 (returned on the GET of the payment)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "paymentId": "42805ff5-87c1-4125-a923-32bd150df475",
    "endToEndId": "E138847752026082518424caed4cc611",
    "consentId": "urn:raidiambank:payment-consent:59287dbe-57d2-4705-a981-191b988b7970",
    "creationDateTime": "2026-08-25T18:42:19Z",
    "statusUpdateDateTime": "2026-08-25T18:42:20Z",
    "proxy": "76109277673",
    "status": "PDNG",
    "localInstrument": "DICT",
    "cnpjInitiator": "13884775000119",
    "payment": {
      "amount": "12345.00",
      "currency": "BRL"
    },
    "creditorAccount": {
      "ispb": "12345678",
      "issuer": "1774",
      "number": "1234567890",
      "accountType": "CACC"
    },
    "debtorAccount": {
      "ispb": "12345678",
      "issuer": "6272",
      "number": "94088392",
      "accountType": "CACC"
    },
    "authorisationFlow": "HYBRID_FLOW"
  },
  "meta": {
    "requestDateTime": "2026-08-25T15:42:20Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/payments/v5/pix/payments/42805ff5-87c1-4125-a923-32bd150df475"
  },
  "iat": 1787683340,
  "jti": "b363584f-b6ac-4aa7-90f0-a62be4353d23"
}
```

</details>

<details>
<summary><code>12345.67</code></summary>

**Request** `POST /open-banking/payments/v5/pix/payments`

```json
[
  {
    "consentId": "urn:raidiambank:payment-consent:27b27788-cd1f-46c5-b3ea-d79f035853cd",
    "endToEndId": "E13884775202608251842987ec22a889",
    "creditorAccount": {
      "number": "1234567890",
      "ispb": "12345678",
      "issuer": "1774",
      "accountType": "CACC"
    },
    "localInstrument": "DICT",
    "proxy": "76109277673",
    "payment": {
      "amount": "12345.67",
      "currency": "BRL"
    },
    "cnpjInitiator": "13884775000119",
    "authorisationFlow": "HYBRID_FLOW"
  }
]
```

**Response** `HTTP 200 (returned on the GET of the payment)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "paymentId": "d887c157-fee3-416e-9070-fc253436612e",
    "endToEndId": "E13884775202608251842987ec22a889",
    "consentId": "urn:raidiambank:payment-consent:27b27788-cd1f-46c5-b3ea-d79f035853cd",
    "creationDateTime": "2026-08-25T18:42:20Z",
    "statusUpdateDateTime": "2026-08-25T18:42:20Z",
    "proxy": "76109277673",
    "status": "PDNG",
    "localInstrument": "DICT",
    "cnpjInitiator": "13884775000119",
    "payment": {
      "amount": "12345.67",
      "currency": "BRL"
    },
    "creditorAccount": {
      "ispb": "12345678",
      "issuer": "1774",
      "number": "1234567890",
      "accountType": "CACC"
    },
    "debtorAccount": {
      "ispb": "12345678",
      "issuer": "6272",
      "number": "94088392",
      "accountType": "CACC"
    },
    "authorisationFlow": "HYBRID_FLOW"
  },
  "meta": {
    "requestDateTime": "2026-08-25T15:42:21Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/payments/v5/pix/payments/d887c157-fee3-416e-9070-fc253436612e"
  },
  "iat": 1787683341,
  "jti": "ee2198ba-a0a0-48da-9c21-f95db25a3354"
}
```

</details>

</details>

---

### A5. Block the client for 10 minutes

Send the amount in `data[0].payment.amount` of `POST /open-banking/payments/v5/pix/payments`. For the next 10 minutes, every payments request from the same `client_id` gets the same answer.

| Amount | HTTP |
|---|---|
| `10429.00` | 429 Too many requests |
| `10504.00` | 504 Gateway Timeout |

<details>
<summary>Request and response examples (2)</summary>

<details>
<summary><code>10429.00</code></summary>

**Request** `POST /open-banking/payments/v5/pix/payments`

```json
[
  {
    "consentId": "urn:raidiambank:payment-consent:ab1f62e2-fefe-4910-bec7-b57806517cf1",
    "endToEndId": "E1388477520260825184249817b7506e",
    "creditorAccount": {
      "number": "1234567890",
      "ispb": "12345678",
      "issuer": "1774",
      "accountType": "CACC"
    },
    "localInstrument": "DICT",
    "proxy": "76109277673",
    "payment": {
      "amount": "10429.00",
      "currency": "BRL"
    },
    "cnpjInitiator": "13884775000119",
    "authorisationFlow": "HYBRID_FLOW"
  }
]
```

**Response** `HTTP 429`

```json
{
  "errors": [
    {
      "code": "Too many requests",
      "title": "Too many requests",
      "detail": "Too many requests"
    }
  ],
  "meta": {
    "requestDateTime": "2026-08-25T18:42:25Z"
  }
}
```

</details>

<details>
<summary><code>10504.00</code></summary>

**Request** `POST /open-banking/payments/v5/pix/payments`

```json
[
  {
    "consentId": "urn:raidiambank:payment-consent:fffc3bab-5690-4e4f-b966-d58bfefa7687",
    "endToEndId": "E138847752026082518420879c527b78",
    "creditorAccount": {
      "number": "1234567890",
      "ispb": "12345678",
      "issuer": "1774",
      "accountType": "CACC"
    },
    "localInstrument": "DICT",
    "proxy": "76109277673",
    "payment": {
      "amount": "10504.00",
      "currency": "BRL"
    },
    "cnpjInitiator": "13884775000119",
    "authorisationFlow": "HYBRID_FLOW"
  }
]
```

**Response** `HTTP 504`

```json
{
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "iat": 1787683345,
  "meta": {
    "requestDateTime": "2026-08-25T18:42:25Z"
  },
  "errors": [
    {
      "code": "Gateway Timeout",
      "title": "Gateway Timeout",
      "detail": "Gateway Timeout"
    }
  ],
  "jti": "a0a29fb0-a32c-41f4-ae98-0bfd89f73272"
}
```

</details>

</details>

---

## B. Automatic Payments (recurring and sweeping, V2)

### B1. Reject the consent when it is created

`POST /open-banking/automatic-payments/v2/recurring-consents`, amount in `recurringConfiguration.sweeping.totalAllowedAmount` (sweeping) or `recurringConfiguration.automatic.fixedAmount` (automatic Pix). The request itself fails.

| Amount | HTTP | Error |
|---|---|---|
| `10422.00` | 422 | the message "Forced a 422 for payment consent request", no error code |
| `10422.01` | 422 | `DETALHE_PAGAMENTO_INVALIDO` |
| `10422.02` | 422 | `FORMA_PAGAMENTO_INVALIDA` |

<details>
<summary>Request and response examples (3)</summary>

<details>
<summary><code>10422.00</code></summary>

**Request** `POST /open-banking/automatic-payments/v2/recurring-consents`

```json
{
  "loggedUser": {
    "document": {
      "identification": "76109277673",
      "rel": "CPF"
    }
  },
  "creditors": [
    {
      "personType": "PESSOA_NATURAL",
      "cpfCnpj": "76109277673",
      "name": "Recebedor Exemplo"
    }
  ],
  "recurringConfiguration": {
    "sweeping": {
      "totalAllowedAmount": "10422.00",
      "transactionLimit": "999999.00",
      "startDateTime": "2026-08-25T18:42:21Z",
      "periodicLimits": {
        "day": {
          "quantityLimit": 100,
          "transactionLimit": "999999.00"
        },
        "week": {
          "quantityLimit": 100,
          "transactionLimit": "999999.00"
        },
        "month": {
          "quantityLimit": 100,
          "transactionLimit": "999999.00"
        },
        "year": {
          "quantityLimit": 100,
          "transactionLimit": "999999.00"
        }
      }
    }
  },
  "expirationDateTime": "2026-12-23T18:42:21Z"
}
```

**Response** `HTTP 422`

```json
{
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "iat": 1787683341,
  "meta": {
    "requestDateTime": "2026-08-25T18:42:21Z"
  },
  "errors": [
    {
      "code": "Forced a 422 for payment consent request",
      "title": "Forced a 422 for payment consent request",
      "detail": "Forced a 422 for payment consent request"
    }
  ],
  "jti": "96e90edc-7b12-4b28-b858-166dde10e26f"
}
```

</details>

<details>
<summary><code>10422.01</code></summary>

**Request** `POST /open-banking/automatic-payments/v2/recurring-consents`

```json
{
  "loggedUser": {
    "document": {
      "identification": "76109277673",
      "rel": "CPF"
    }
  },
  "creditors": [
    {
      "personType": "PESSOA_NATURAL",
      "cpfCnpj": "76109277673",
      "name": "Recebedor Exemplo"
    }
  ],
  "recurringConfiguration": {
    "sweeping": {
      "totalAllowedAmount": "10422.01",
      "transactionLimit": "999999.00",
      "startDateTime": "2026-08-25T18:42:21Z",
      "periodicLimits": {
        "day": {
          "quantityLimit": 100,
          "transactionLimit": "999999.00"
        },
        "week": {
          "quantityLimit": 100,
          "transactionLimit": "999999.00"
        },
        "month": {
          "quantityLimit": 100,
          "transactionLimit": "999999.00"
        },
        "year": {
          "quantityLimit": 100,
          "transactionLimit": "999999.00"
        }
      }
    }
  },
  "expirationDateTime": "2026-12-23T18:42:21Z"
}
```

**Response** `HTTP 422`

```json
{
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "iat": 1787683341,
  "meta": {
    "requestDateTime": "2026-08-25T18:42:21Z"
  },
  "errors": [
    {
      "code": "DETALHE_PAGAMENTO_INVALIDO",
      "title": "Detalhe do pagamento inválido.",
      "detail": "DETALHE_PAGAMENTO_INVALIDO"
    }
  ],
  "jti": "30083654-dd78-43b9-b538-1adc1435600b"
}
```

</details>

<details>
<summary><code>10422.02</code></summary>

**Request** `POST /open-banking/automatic-payments/v2/recurring-consents`

```json
{
  "loggedUser": {
    "document": {
      "identification": "76109277673",
      "rel": "CPF"
    }
  },
  "creditors": [
    {
      "personType": "PESSOA_NATURAL",
      "cpfCnpj": "76109277673",
      "name": "Recebedor Exemplo"
    }
  ],
  "recurringConfiguration": {
    "sweeping": {
      "totalAllowedAmount": "10422.02",
      "transactionLimit": "999999.00",
      "startDateTime": "2026-08-25T18:42:21Z",
      "periodicLimits": {
        "day": {
          "quantityLimit": 100,
          "transactionLimit": "999999.00"
        },
        "week": {
          "quantityLimit": 100,
          "transactionLimit": "999999.00"
        },
        "month": {
          "quantityLimit": 100,
          "transactionLimit": "999999.00"
        },
        "year": {
          "quantityLimit": 100,
          "transactionLimit": "999999.00"
        }
      }
    }
  },
  "expirationDateTime": "2026-12-23T18:42:21Z"
}
```

**Response** `HTTP 422`

```json
{
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "iat": 1787683341,
  "meta": {
    "requestDateTime": "2026-08-25T18:42:21Z"
  },
  "errors": [
    {
      "code": "FORMA_PAGAMENTO_INVALIDA",
      "title": "Forma do pagamento inválido.",
      "detail": "FORMA_PAGAMENTO_INVALIDA"
    }
  ],
  "jti": "c0c04376-35f7-4874-8b8b-7b1e797e6b1f"
}
```

</details>

</details>

---

### B2. Reject the payment when it is initiated, or block the client

`POST /open-banking/automatic-payments/v2/pix/recurring-payments`, amount in `data.payment.amount`.

| Amount | HTTP | Result |
|---|---|---|
| `10422.00` | 422 | the message "Forced a 422 for payment consent request", no error code |
| `10422.01` | 422 | `DETALHE_PAGAMENTO_INVALIDO` |
| `1200.01` | 422 | `PAGAMENTO_DIVERGENTE_CONSENTIMENTO`, only when the consent has a `businessEntity` |
| `10429.00` | 429 | every payments request from the same `client_id` gets 429 for 10 minutes |
| `10504.00` | 504 | every payments request from the same `client_id` gets 504 for 10 minutes |

<details>
<summary>Request and response examples (5)</summary>

<details>
<summary><code>10422.00</code></summary>

**Request** `POST /open-banking/automatic-payments/v2/pix/recurring-payments`

```json
{
  "recurringConsentId": "urn:raidiambank:payment-consent:a3b11c96-9477-4b92-bb0f-6ebbbdb555a7",
  "date": "2026-08-25",
  "authorisationFlow": "HYBRID_FLOW",
  "cnpjInitiator": "13884775000119",
  "localInstrument": "DICT",
  "proxy": "76109277673",
  "endToEndId": "E138847752026082518426a21aedfaea",
  "ibgeTownCode": "5300108",
  "remittanceInformation": "Exemplo trigger Automatic Payments",
  "transactionIdentification": "transactionIdentification",
  "creditorAccount": {
    "number": "1234567890",
    "ispb": "12345678",
    "issuer": "1774",
    "accountType": "CACC"
  },
  "payment": {
    "amount": "10422.00",
    "currency": "BRL"
  },
  "document": {
    "rel": "CPF",
    "identification": "76109277673"
  }
}
```

**Response** `HTTP 422`

```json
{
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "iat": 1787683341,
  "meta": {
    "requestDateTime": "2026-08-25T18:42:21Z"
  },
  "errors": [
    {
      "code": "Forced a 422 for payment consent request",
      "title": "Forced a 422 for payment consent request",
      "detail": "Forced a 422 for payment consent request"
    }
  ],
  "jti": "e359d4cc-98c2-4714-9e74-b972ee65d4ec"
}
```

</details>

<details>
<summary><code>10422.01</code></summary>

**Request** `POST /open-banking/automatic-payments/v2/pix/recurring-payments`

```json
{
  "recurringConsentId": "urn:raidiambank:payment-consent:a3b11c96-9477-4b92-bb0f-6ebbbdb555a7",
  "date": "2026-08-25",
  "authorisationFlow": "HYBRID_FLOW",
  "cnpjInitiator": "13884775000119",
  "localInstrument": "DICT",
  "proxy": "76109277673",
  "endToEndId": "E13884775202608251842ac2e2e08ba9",
  "ibgeTownCode": "5300108",
  "remittanceInformation": "Exemplo trigger Automatic Payments",
  "transactionIdentification": "transactionIdentification",
  "creditorAccount": {
    "number": "1234567890",
    "ispb": "12345678",
    "issuer": "1774",
    "accountType": "CACC"
  },
  "payment": {
    "amount": "10422.01",
    "currency": "BRL"
  },
  "document": {
    "rel": "CPF",
    "identification": "76109277673"
  }
}
```

**Response** `HTTP 422`

```json
{
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "iat": 1787683341,
  "meta": {
    "requestDateTime": "2026-08-25T18:42:21Z"
  },
  "errors": [
    {
      "code": "DETALHE_PAGAMENTO_INVALIDO",
      "title": "Detalhe do pagamento inválido.",
      "detail": "DETALHE_PAGAMENTO_INVALIDO"
    }
  ],
  "jti": "b74e3c46-489b-4cc6-8b50-4cf88dd10692"
}
```

</details>

<details>
<summary><code>10429.00</code></summary>

**Request** `POST /open-banking/automatic-payments/v2/pix/recurring-payments`

```json
{
  "recurringConsentId": "urn:raidiambank:payment-consent:59057cb2-9f02-40ac-ad2d-6fb404d51306",
  "date": "2026-08-25",
  "authorisationFlow": "HYBRID_FLOW",
  "cnpjInitiator": "13884775000119",
  "localInstrument": "DICT",
  "proxy": "76109277673",
  "endToEndId": "E13884775202608251842e6e418b08d8",
  "ibgeTownCode": "5300108",
  "remittanceInformation": "Exemplo trigger Automatic Payments",
  "transactionIdentification": "transactionIdentification",
  "creditorAccount": {
    "number": "1234567890",
    "ispb": "12345678",
    "issuer": "1774",
    "accountType": "CACC"
  },
  "payment": {
    "amount": "10429.00",
    "currency": "BRL"
  },
  "document": {
    "rel": "CPF",
    "identification": "76109277673"
  }
}
```

**Response** `HTTP 429`

```json
{
  "errors": [
    {
      "code": "Too many requests",
      "title": "Too many requests",
      "detail": "Too many requests"
    }
  ],
  "meta": {
    "requestDateTime": "2026-08-25T18:42:25Z"
  }
}
```

</details>

<details>
<summary><code>10504.00</code></summary>

**Request** `POST /open-banking/automatic-payments/v2/pix/recurring-payments`

```json
{
  "recurringConsentId": "urn:raidiambank:payment-consent:59057cb2-9f02-40ac-ad2d-6fb404d51306",
  "date": "2026-08-25",
  "authorisationFlow": "HYBRID_FLOW",
  "cnpjInitiator": "13884775000119",
  "localInstrument": "DICT",
  "proxy": "76109277673",
  "endToEndId": "E13884775202608251842569ed083704",
  "ibgeTownCode": "5300108",
  "remittanceInformation": "Exemplo trigger Automatic Payments",
  "transactionIdentification": "transactionIdentification",
  "creditorAccount": {
    "number": "1234567890",
    "ispb": "12345678",
    "issuer": "1774",
    "accountType": "CACC"
  },
  "payment": {
    "amount": "10504.00",
    "currency": "BRL"
  },
  "document": {
    "rel": "CPF",
    "identification": "76109277673"
  }
}
```

**Response** `HTTP 504`

```json
{
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "iat": 1787683345,
  "meta": {
    "requestDateTime": "2026-08-25T18:42:25Z"
  },
  "errors": [
    {
      "code": "Gateway Timeout",
      "title": "Gateway Timeout",
      "detail": "Gateway Timeout"
    }
  ],
  "jti": "b79d5f20-7939-4462-bbf6-0a52c8854eae"
}
```

</details>

<details>
<summary><code>1200.01</code></summary>

**Request** `POST /open-banking/automatic-payments/v2/pix/recurring-payments`

```json
{
  "recurringConsentId": "urn:raidiambank:payment-consent:c7fd68fa-5eac-4103-b555-f10e6ac24691",
  "date": "2026-08-25",
  "authorisationFlow": "HYBRID_FLOW",
  "cnpjInitiator": "13884775000119",
  "localInstrument": "DICT",
  "proxy": "12345678000199",
  "endToEndId": "E1388477520260825184234623d20fe8",
  "ibgeTownCode": "5300108",
  "remittanceInformation": "Exemplo trigger Automatic Payments",
  "transactionIdentification": "transactionIdentification",
  "creditorAccount": {
    "number": "1234567890",
    "ispb": "12345678",
    "issuer": "1774",
    "accountType": "CACC"
  },
  "payment": {
    "amount": "1200.01",
    "currency": "BRL"
  },
  "document": {
    "rel": "CPF",
    "identification": "12345678000199"
  }
}
```

**Response** `HTTP 422`

```json
{
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "iat": 1787683345,
  "meta": {
    "requestDateTime": "2026-08-25T18:42:25Z"
  },
  "errors": [
    {
      "code": "PAGAMENTO_DIVERGENTE_CONSENTIMENTO",
      "title": "Divergência entre pagamento e consentimento",
      "detail": "O CNPJ do loggedUser (Bussiness Entity) não corresponde ao creditor do consentimento"
    }
  ],
  "jti": "ea44b281-73de-4bdb-afcc-c3ebcca762eb"
}
```

</details>

</details>

---

### B3. Move the payment to RJCT

The payment is accepted. The next `GET /open-banking/automatic-payments/v2/pix/recurring-payments/{recurringPaymentId}` moves it to `RJCT` with reason `NAO_INFORMADO`.

| Amount | Also changes |
|---|---|
| `20201.40` | nothing else |
| `20201.60` | the payment date becomes yesterday |
| `20201.70` | the payment date becomes today |

A retry of a payment ignores these amounts.

The single-payment amounts of A2 and A4 do not apply to recurring payments. Apart from the amounts on this page, recurring statuses follow the business rules: periodic and total limits, dates and expiry.

<details>
<summary>Request and response examples (3)</summary>

<details>
<summary><code>20201.40</code></summary>

**Request** `POST /open-banking/automatic-payments/v2/pix/recurring-payments`

```json
{
  "recurringConsentId": "urn:raidiambank:payment-consent:a3b11c96-9477-4b92-bb0f-6ebbbdb555a7",
  "date": "2026-08-25",
  "authorisationFlow": "HYBRID_FLOW",
  "cnpjInitiator": "13884775000119",
  "localInstrument": "DICT",
  "proxy": "76109277673",
  "endToEndId": "E13884775202608251842092f56e6290",
  "ibgeTownCode": "5300108",
  "remittanceInformation": "Exemplo trigger Automatic Payments",
  "transactionIdentification": "transactionIdentification",
  "creditorAccount": {
    "number": "1234567890",
    "ispb": "12345678",
    "issuer": "1774",
    "accountType": "CACC"
  },
  "payment": {
    "amount": "20201.40",
    "currency": "BRL"
  },
  "document": {
    "rel": "CPF",
    "identification": "76109277673"
  }
}
```

**Response** `HTTP 200 (returned on the GET of the payment)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "recurringPaymentId": "89c89ebe-8fb5-41e6-8b24-d0683f2fd664",
    "recurringConsentId": "urn:raidiambank:payment-consent:a3b11c96-9477-4b92-bb0f-6ebbbdb555a7",
    "endToEndId": "E13884775202608251842092f56e6290",
    "date": "2026-08-25",
    "creationDateTime": "2026-08-25T18:42:21Z",
    "statusUpdateDateTime": "2026-08-25T18:42:21Z",
    "status": "RJCT",
    "rejectionReason": {
      "code": "NAO_INFORMADO",
      "detail": "NAO_INFORMADO"
    },
    "cnpjInitiator": "13884775000119",
    "payment": {
      "amount": "20201.40",
      "currency": "BRL"
    },
    "remittanceInformation": "Exemplo trigger Automatic Payments",
    "creditorAccount": {
      "ispb": "12345678",
      "issuer": "1774",
      "number": "1234567890",
      "accountType": "CACC"
    },
    "authorisationFlow": "HYBRID_FLOW",
    "localInstrument": "DICT",
    "transactionIdentification": "transactionIdentification",
    "document": {
      "identification": "76109277673",
      "rel": "CPF"
    }
  },
  "meta": {
    "requestDateTime": "2026-08-25T18:42:22Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/automatic-payments/v2/pix/recurring-payments/89c89ebe-8fb5-41e6-8b24-d0683f2fd664"
  },
  "iat": 1787683342,
  "jti": "f7ea4611-e57a-4525-ab76-64a07197e67b"
}
```

</details>

<details>
<summary><code>20201.60</code></summary>

**Request** `POST /open-banking/automatic-payments/v2/pix/recurring-payments`

```json
{
  "recurringConsentId": "urn:raidiambank:payment-consent:a3b11c96-9477-4b92-bb0f-6ebbbdb555a7",
  "date": "2026-08-25",
  "authorisationFlow": "HYBRID_FLOW",
  "cnpjInitiator": "13884775000119",
  "localInstrument": "DICT",
  "proxy": "76109277673",
  "endToEndId": "E138847752026082518422f6900c63c4",
  "ibgeTownCode": "5300108",
  "remittanceInformation": "Exemplo trigger Automatic Payments",
  "transactionIdentification": "transactionIdentification",
  "creditorAccount": {
    "number": "1234567890",
    "ispb": "12345678",
    "issuer": "1774",
    "accountType": "CACC"
  },
  "payment": {
    "amount": "20201.60",
    "currency": "BRL"
  },
  "document": {
    "rel": "CPF",
    "identification": "76109277673"
  }
}
```

**Response** `HTTP 200 (returned on the GET of the payment)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "recurringPaymentId": "84514a86-00f6-485f-a2ce-ac1663709742",
    "recurringConsentId": "urn:raidiambank:payment-consent:a3b11c96-9477-4b92-bb0f-6ebbbdb555a7",
    "endToEndId": "E138847752026082518422f6900c63c4",
    "date": "2026-08-24",
    "creationDateTime": "2026-08-25T18:42:22Z",
    "statusUpdateDateTime": "2026-08-25T18:42:22Z",
    "status": "RJCT",
    "rejectionReason": {
      "code": "NAO_INFORMADO",
      "detail": "NAO_INFORMADO"
    },
    "cnpjInitiator": "13884775000119",
    "payment": {
      "amount": "20201.60",
      "currency": "BRL"
    },
    "remittanceInformation": "Exemplo trigger Automatic Payments",
    "creditorAccount": {
      "ispb": "12345678",
      "issuer": "1774",
      "number": "1234567890",
      "accountType": "CACC"
    },
    "authorisationFlow": "HYBRID_FLOW",
    "localInstrument": "DICT",
    "transactionIdentification": "transactionIdentification",
    "document": {
      "identification": "76109277673",
      "rel": "CPF"
    }
  },
  "meta": {
    "requestDateTime": "2026-08-25T18:42:23Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/automatic-payments/v2/pix/recurring-payments/84514a86-00f6-485f-a2ce-ac1663709742"
  },
  "iat": 1787683343,
  "jti": "655f8310-a815-43cf-99d2-ac4819adc2eb"
}
```

</details>

<details>
<summary><code>20201.70</code></summary>

**Request** `POST /open-banking/automatic-payments/v2/pix/recurring-payments`

```json
{
  "recurringConsentId": "urn:raidiambank:payment-consent:a3b11c96-9477-4b92-bb0f-6ebbbdb555a7",
  "date": "2026-08-25",
  "authorisationFlow": "HYBRID_FLOW",
  "cnpjInitiator": "13884775000119",
  "localInstrument": "DICT",
  "proxy": "76109277673",
  "endToEndId": "E138847752026082518421795c4faabf",
  "ibgeTownCode": "5300108",
  "remittanceInformation": "Exemplo trigger Automatic Payments",
  "transactionIdentification": "transactionIdentification",
  "creditorAccount": {
    "number": "1234567890",
    "ispb": "12345678",
    "issuer": "1774",
    "accountType": "CACC"
  },
  "payment": {
    "amount": "20201.70",
    "currency": "BRL"
  },
  "document": {
    "rel": "CPF",
    "identification": "76109277673"
  }
}
```

**Response** `HTTP 200 (returned on the GET of the payment)`

```json
{
  "aud": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "data": {
    "recurringPaymentId": "f0a33f96-adb3-4940-85b2-0ca17a7210f7",
    "recurringConsentId": "urn:raidiambank:payment-consent:a3b11c96-9477-4b92-bb0f-6ebbbdb555a7",
    "endToEndId": "E138847752026082518421795c4faabf",
    "date": "2026-08-25",
    "creationDateTime": "2026-08-25T18:42:23Z",
    "statusUpdateDateTime": "2026-08-25T18:42:23Z",
    "status": "RJCT",
    "rejectionReason": {
      "code": "NAO_INFORMADO",
      "detail": "NAO_INFORMADO"
    },
    "cnpjInitiator": "13884775000119",
    "payment": {
      "amount": "20201.70",
      "currency": "BRL"
    },
    "remittanceInformation": "Exemplo trigger Automatic Payments",
    "creditorAccount": {
      "ispb": "12345678",
      "issuer": "1774",
      "number": "1234567890",
      "accountType": "CACC"
    },
    "authorisationFlow": "HYBRID_FLOW",
    "localInstrument": "DICT",
    "transactionIdentification": "transactionIdentification",
    "document": {
      "identification": "76109277673",
      "rel": "CPF"
    }
  },
  "meta": {
    "requestDateTime": "2026-08-25T18:42:24Z"
  },
  "iss": "74e929d9-33b6-4d85-8ba7-c146c867a817",
  "links": {
    "self": "https://api.local/open-banking/automatic-payments/v2/pix/recurring-payments/f0a33f96-adb3-4940-85b2-0ca17a7210f7"
  },
  "iat": 1787683344,
  "jti": "bfbd00bd-258b-470f-8acd-e2890f6139e5"
}
```

</details>

</details>

---

## C. Enrollments (V2)

A payment made through an enrollment goes to the same endpoints as any other payment, so the same amounts apply:

- over a single-payment consent: `POST /open-banking/payments/v5/pix/payments`, see [A](#a-single-payments-payment-initiation-v5);
- over a recurring consent: `POST /open-banking/automatic-payments/v2/pix/recurring-payments`, see [B](#b-automatic-payments-recurring-and-sweeping-v2).

---

## D. Multiple approval (Gabriel Nunes)

Gabriel Nunes (login gabriel.nunes@email.com, CPF 87517400444) simulates an account that needs more than one approval. After he confirms, every single-payment, recurring and enrollment consent of his goes to `PARTIALLY_ACCEPTED` and waits for the other approver. Who that approver is depends on the CNPJ in `businessEntity`, see [Gabriel Nunes](Customer-Data#gabriel-nunes-multiple-approval).

| `businessEntity` | Debtor account | The other approver |
|---|---|---|
| none, or a CNPJ that is not one of his companies | 94088393 | approves |
| 097BRLY8000188 | 94088401 | approves |
| RD091DAT000176 | 94088402 | refuses |

`loggedUser` is always Gabriel's CPF.

```mermaid
flowchart LR
    A["Consent created<br/>and confirmed by Gabriel"] --> B["PARTIALLY_ACCEPTED"]
    B --> C["Less than 2 min<br/>payment: 422 CONSENTIMENTO_PENDENTE_AUTORIZACAO"]
    B --> D["2 min or more<br/>the other approver answers"]
    D --> E["Approves<br/>consent AUTHORISED<br/>payment 201"]
    D --> F["Refuses (RD091DAT000176)<br/>consent REJECTED, REJEITADO_USUARIO<br/>payment 422 CONSENTIMENTO_INVALIDO"]
```

<details>
<summary>Timeline of a consent</summary>

The clock starts when the consent is created.

| Time | `GET` consent | `POST` payment |
|---|---|---|
| Less than 2 minutes | `PARTIALLY_ACCEPTED` | 422 `CONSENTIMENTO_PENDENTE_AUTORIZACAO` |
| 2 to 3 minutes | `PARTIALLY_ACCEPTED`, until a payment is posted | the approver's answer, below |
| 3 minutes or more | the approver's answer, below | the approver's answer, below |

| Answer | `GET` consent | `POST` payment |
|---|---|---|
| approves | `AUTHORISED` | 201 |
| refuses | `REJECTED`, reason `REJEITADO_USUARIO` | 422 `CONSENTIMENTO_INVALIDO` |

A payment posted between 2 and 3 minutes applies the answer at once, so a `GET` after it already shows the new status.

</details>

<details>
<summary>What a refused consent looks like</summary>

Single payment (`/payments/v5/consents/{consentId}`):

- `status`: `REJECTED`
- `rejectionReason.code`: `REJEITADO_USUARIO`

Recurring payment (`/automatic-payments/v2/recurring-consents/{recurringConsentId}`):

- `status`: `REJECTED`
- `rejection.reason.code`: `REJEITADO_USUARIO`
- `rejectedBy`: `USUARIO`
- `rejectedFrom`: `DETENTORA`
- `approvalDueDate` is kept

</details>

<details>
<summary>Other rules that apply to Gabriel</summary>

- A consent still `PARTIALLY_ACCEPTED` on the following day is rejected with `TEMPO_EXPIRADO_AUTORIZACAO`.
- A Pix Saque consent (`localInstrument` `QRES`, purpose `WITHDRAW`) is rejected with `PERMISSAO_INSUFICIENTE`.
- An enrollment can only authorise a consent of the same holder: Gabriel, or the same company. Otherwise `POST /enrollments/v2/consents/{consentId}/authorise` returns 422 `CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO`.

</details>

For the joint account fields of the Conformance Suite, fill `brazilCpfJointAccount` with 87517400444. To exercise a company, also fill `brazilCnpjJointAccount` with 097BRLY8000188.

---

## Alphanumeric CNPJ

The `payments_alphanumeric-cnpj_test-plan` checks that the CNPJ fields (`businessEntity.document.identification`, `creditor.cpfCnpj`, `cnpjInitiator`) accept letters and numbers. Against the Mock Bank, use Alice Silva, who holds alphanumeric CNPJs:

| Configuration field | Value |
|---|---|
| Logged User CPF (`loggedUserIdentification`) | `08116143018` |
| Business Entity CNPJ (`businessEntityIdentification`) | `5W685362006744` |
| Debtor Account Number | `38294750` |
| Debtor Account ISPB, Issuer, Type | `12345678`, `1774`, `CACC` |
| Payment Amount | any amount from this page, for example `1336.00` for `ACSC` |
| Business or Personal Products | `business` |

The test plan registers its own client, from the CNPJ Test profile, so you do not provide one. Alice's balance is high enough that no amount is refused for lack of funds.

---

## Webhooks

The Mock Bank sends webhooks only when an API call moves a status, never in the background, and only if your software has a `webhook_uri` registered.

| Resource | Sent when |
|---|---|
| Single payment | on the `GET` of the payment that moves its status, and on a cancellation (`PATCH`) |
| Consent and recurring payment | on the `POST`, `PATCH` or `GET` that moves the status |
| Enrollment | on the `PATCH` that moves the status, and on the `GET` that applies Gabriel's multiple approval |

---

## Test modules that cannot run against the Mock Bank

The Mock Bank does not support these modules. Leave them out when you run a plan against it.

| Module | Why |
|---|---|
| `payments_api_canc-temporization-conditional_test-module_v5` | it needs a Mock Bank admin endpoint to change the payment status |
| `payments_api_qrdn-good-proxy_test-module_v5` | the Mock Bank does not enforce single use of a QRDN code at authorisation |
| `payments_api_qrdn-code-enforcement_test-module_v5` | same as above |
| `automatic-payments_api_automatic-pix-consent-edition-account-holder_test-module_v2-2-1` | not supported by the Mock Bank |

---

## Reference configurations

Conformance Suite configurations against the Mock Bank, with Ralph Bragg. Paste one into the JSON configuration of the plan and replace the placeholders with your own client keys and certificates. The `browser` block in each of them logs in and confirms the consent for you.

### Single payments

<details>
<summary>Payments v5 (Auto Redirect)</summary>

```
{
    "alias": "obbsb",
    "description": "Phase 3 - Payments v5",
    "server": {
        "discoveryUrl": "https://auth.mockbank.openbankingbrasil.org.br/.well-known/openid-configuration"
    },
    "directory": {
        "keystore": "https://keystore.sandbox.directory.openbankingbrasil.org.br/",
"discoveryUrl": "https://auth.directory.openbankingbrasil.org.br/.well-known/openid-configuration",
        "apibase": "https://matls-api.directory.openbankingbrasil.org.br/",
        "client_id": "984e85a9-9001-40eb-97b3-194f5afbd956"
    },
    "client": {
        "jwks": "<insert your own client JWKS, including the private signing key>",
        "org_jwks": "<insert your own organisation JWKS, including the private key>",
        "client_id": "Jj-hosRwYqvtnQZNph2Ah"
    },
    "mtls": {
        "cert": "<insert your own transport certificate (PEM), issued in the sandbox Directory>",
        "key": "<insert the private key of your own transport certificate (PEM)>",
        "ca": "<insert the sandbox Directory CA chain (PEM)>"
    },
    "resource": {
        "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
        "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/consents",
        "brazilPaymentConsent": {
            "data": {
                "loggedUser": {
                    "document": {
                        "identification": "76109277673",
                        "rel": "CPF"
                    }
                },
                "creditor": {
                    "personType": "PESSOA_NATURAL",
                    "cpfCnpj": "48847377765",
                    "name": "Marco Antonio de Brito"
                },
                "payment": {
                    "type": "PIX",
                    "date": "2021-01-01",
                    "currency": "BRL",
                    "amount": "1333.00",
                    "details": {
                        "localInstrument": "DICT",
                        "proxy": "12345678901",
                        "creditorAccount": {
                            "ispb": "12345678",
                            "issuer": "1774",
                            "number": "1234567890",
                            "accountType": "CACC"
                        }
                    }
                },
                "debtorAccount": {
                    "ispb": "12345678",
                    "issuer": "6272",
                    "number": "94088392",
                    "accountType": "CACC"
                }
            }
        },
        "brazilQrdnPaymentConsent": {
            "data": {
                "loggedUser": {
                    "document": {
                        "identification": "76109277673",
                        "rel": "CPF"
                    }
                },
                "creditor": {
                    "personType": "PESSOA_NATURAL",
                    "cpfCnpj": "48847377765",
                    "name": "Marco Antonio de Brito"
                },
                "payment": {
                    "type": "PIX",
                    "date": "2021-01-01",
                    "currency": "BRL",
                    "amount": "1333.00",
                    "igbeTownCode": "oiweowew",
                    "details": {
                        "localInstrument": "QRDN",
                        "proxy": "cliente-a00001@pix.bcb.gov.br",
                        "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
                        "creditorAccount": {
                            "ispb": "12345678",
                            "issuer": "1774",
                            "number": "1234567890",
                            "accountType": "CACC"
                        }
                    }
                },
                "debtorAccount": {
                    "ispb": "12345678",
                    "issuer": "6272",
                    "number": "94088392",
                    "accountType": "CACC"
                }
            }
        },
        "brazilQrdnCnpj": "43142666000197",
        "loggedUserIdentification": "76109277673",
        "debtorAccountIspb": "12345678",
        "debtorAccountIssuer": "1774",
        "debtorAccountNumber": "94088392",
        "debtorAccountType": "CACC",
        "paymentAmount": "1333.00"
    },
    "conditionalResources": {
        "brazilCpfTemporization": "76109277673"
    },
    "browser": [
        {
            "match": "https://auth.mockbank.openbankingbrasil.org.br/auth*",
            "tasks": [
                {
                    "task": "Login",
                    "optional": true,
                    "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
                    "commands": [
                        [
                            "text",
                            "name",
                            "login",
                            "ralph.bragg@gmail.com",
                            "optional"
                        ],
                        [
                            "text",
                            "name",
                            "password",
                            "P@ssword01",
                            "optional"
                        ],
                        [
                            "click",
                            "xpath",
                            "//button[contains(text(),\"Sign in\")]",
                            "optional"
                        ]
                    ]
                },
                {
                    "task": "Consent",
                    "optional": true,
                    "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
                    "commands": [
                        [
                            "wait",
                            "xpath",
                            "//*",
                            60,
                            ".*Before proceeding, we need to confirm some information:*",
                            "update-image-placeholder-optional"
                        ],
                        [
                            "click",
                            "xpath",
                            "//input[@id='consent-toggle']/following-sibling::div[1]"
                        ],
                        [
                            "click",
                            "id",
                            "continue-button"
                        ]
                    ]
                },
                {
                    "task": "Verify Complete",
                    "match": "*/test/*/callback*",
                    "commands": [
                        [
                            "wait",
                            "id",
                            "submission_complete",
                            10
                        ]
                    ]
                }
            ]
        }
    ],
    "override": {
        "payments_api_consents_rejection-reason_test-module_v5": {
            "resource": {
                "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/consents",
                "brazilPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2021-01-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "details": {
                                "localInstrument": "DICT",
                                "proxy": "12345678901",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
                "brazilQrdnPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2024-02-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "igbeTownCode": "oiweowew",
                            "details": {
                                "localInstrument": "QRDN",
                                "proxy": "cliente-a00001@pix.bcb.gov.br",
                                "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilQrdnCnpj": "43142666000197",
                "loggedUserIdentification": "76109277673",
                "debtorAccountIspb": "12345678",
                "debtorAccountIssuer": "1774",
                "debtorAccountNumber": "94088392",
                "debtorAccountType": "CACC",
                "paymentAmount": "100.00",
                "transactionIdentifier": "E00038166201907261559y6j6"
            },
            "browser": [
                {
                    "match": "https://auth.mockbank.openbankingbrasil.org.br/auth*",
                    "tasks": [
                        {
                            "task": "Login",
                            "optional": true,
                            "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
                            "commands": [
                                [
                                    "text",
                                    "name",
                                    "login",
                                    "ralph.bragg@gmail.com",
                                    "optional"
                                ],
                                [
                                    "text",
                                    "name",
                                    "password",
                                    "P@ssword01",
                                    "optional"
                                ],
                                [
                                    "click",
                                    "xpath",
                                    "//button[contains(text(),\"Sign in\")]",
                                    "optional"
                                ]
                            ]
                        },
                        {
                            "task": "Reject Consent",
                            "optional": true,
                            "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
                            "commands": [
                                [
                                    "wait",
                                    "xpath",
                                    "//*",
                                    10,
                                    ".*Before proceeding, we need to confirm some information:*",
                                    "update-image-placeholder-optional"
                                ],
                                [
                                    "click",
                                    "id",
                                    "cancel-button"
                                ]
                            ]
                        },
                        {
                            "task": "Verify Complete",
                            "match": "*/test/*/callback*",
                            "commands": [
                                [
                                    "wait",
                                    "id",
                                    "submission_complete",
                                    10
                                ]
                            ]
                        }
                    ]
                }
            ]
        },
        "payments_api_invalid-token_test-module_v5": {
            "resource": {
                "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/consents",
                "brazilPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2021-01-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "details": {
                                "localInstrument": "DICT",
                                "proxy": "12345678901",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
                "brazilQrdnPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2024-02-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "igbeTownCode": "oiweowew",
                            "details": {
                                "localInstrument": "QRDN",
                                "proxy": "cliente-a00001@pix.bcb.gov.br",
                                "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilQrdnCnpj": "43142666000197",
                "loggedUserIdentification": "76109277673",
                "debtorAccountIspb": "12345678",
                "debtorAccountIssuer": "1774",
                "debtorAccountNumber": "94088392",
                "debtorAccountType": "CACC",
                "paymentAmount": "100.00",
                "transactionIdentifier": "E00038166201907261559y6j6"
            }
        },
        "payments_api_pixscheduling-patch-detentora_test-module_v5": {
            "resource": {
                "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/consents",
                "brazilPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2021-01-01",
                            "currency": "BRL",
                            "amount": "1400.00",
                            "details": {
                                "localInstrument": "DICT",
                                "proxy": "12345678901",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
                "brazilQrdnPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2024-02-01",
                            "currency": "BRL",
                            "amount": "1400.00",
                            "igbeTownCode": "oiweowew",
                            "details": {
                                "localInstrument": "QRDN",
                                "proxy": "cliente-a00001@pix.bcb.gov.br",
                                "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilQrdnCnpj": "43142666000197",
                "loggedUserIdentification": "76109277673",
                "debtorAccountIspb": "12345678",
                "debtorAccountIssuer": "1774",
                "debtorAccountNumber": "94088392",
                "debtorAccountType": "CACC",
                "paymentAmount": "1400.00",
                "transactionIdentifier": "E00038166201907261559y6j6"
            }
        },
        "payments_api_pixscheduling-patch-iniciadora_test-module_v5": {
            "resource": {
                "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/consents",
                "brazilPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2021-01-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "details": {
                                "localInstrument": "DICT",
                                "proxy": "12345678901",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
                "brazilQrdnPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2024-02-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "igbeTownCode": "oiweowew",
                            "details": {
                                "localInstrument": "QRDN",
                                "proxy": "cliente-a00001@pix.bcb.gov.br",
                                "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilQrdnCnpj": "43142666000197",
                "loggedUserIdentification": "76109277673",
                "debtorAccountIspb": "12345678",
                "debtorAccountIssuer": "1774",
                "debtorAccountNumber": "94088392",
                "debtorAccountType": "CACC",
                "paymentAmount": "100.00",
                "transactionIdentifier": "E00038166201907261559y6j6"
            }
        },
        "payments_api_pixscheduling-patch-unhappy_test-module_v5": {
            "resource": {
                "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/consents",
                "brazilPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2021-01-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "details": {
                                "localInstrument": "DICT",
                                "proxy": "12345678901",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
                "brazilQrdnPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2024-02-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "igbeTownCode": "oiweowew",
                            "details": {
                                "localInstrument": "QRDN",
                                "proxy": "cliente-a00001@pix.bcb.gov.br",
                                "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilQrdnCnpj": "43142666000197",
                "loggedUserIdentification": "76109277673",
                "debtorAccountIspb": "12345678",
                "debtorAccountIssuer": "1774",
                "debtorAccountNumber": "94088392",
                "debtorAccountType": "CACC",
                "paymentAmount": "100.00",
                "transactionIdentifier": "E00038166201907261559y6j6"
            }
        },
        "payments_api_pixscheduling-schd-accepted_test-module_v5": {
            "resource": {
                "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/consents",
                "brazilPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2021-01-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "details": {
                                "localInstrument": "DICT",
                                "proxy": "12345678901",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
                "brazilQrdnPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2024-02-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "igbeTownCode": "oiweowew",
                            "details": {
                                "localInstrument": "QRDN",
                                "proxy": "cliente-a00001@pix.bcb.gov.br",
                                "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilQrdnCnpj": "43142666000197",
                "loggedUserIdentification": "76109277673",
                "debtorAccountIspb": "12345678",
                "debtorAccountIssuer": "1774",
                "debtorAccountNumber": "94088392",
                "debtorAccountType": "CACC",
                "paymentAmount": "100.00",
                "transactionIdentifier": "E00038166201907261559y6j6"
            }
        },
        "payments_api_x-fapi_test-module_v5": {
            "resource": {
                "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/consents",
                "brazilPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2021-01-01",
                            "currency": "BRL",
                            "amount": "1400.00",
                            "details": {
                                "localInstrument": "DICT",
                                "proxy": "12345678901",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
                "brazilQrdnPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2024-02-01",
                            "currency": "BRL",
                            "amount": "1400.00",
                            "igbeTownCode": "oiweowew",
                            "details": {
                                "localInstrument": "QRDN",
                                "proxy": "cliente-a00001@pix.bcb.gov.br",
                                "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilQrdnCnpj": "43142666000197",
                "loggedUserIdentification": "76109277673",
                "debtorAccountIspb": "12345678",
                "debtorAccountIssuer": "1774",
                "debtorAccountNumber": "94088392",
                "debtorAccountType": "CACC",
                "paymentAmount": "1400.00",
                "transactionIdentifier": "E00038166201907261559y6j6"
            }
        },
        "payments_api_real-email-invalid-creditor-proxy_test-module_v5": {
            "resource": {
                "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/consents",
                "brazilPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2021-01-01",
                            "currency": "BRL",
                            "amount": "20201.00",
                            "details": {
                                "localInstrument": "DICT",
                                "proxy": "12345678901",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
                "brazilQrdnPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2024-02-01",
                            "currency": "BRL",
                            "amount": "20201.00",
                            "igbeTownCode": "oiweowew",
                            "details": {
                                "localInstrument": "QRDN",
                                "proxy": "cliente-a00001@pix.bcb.gov.br",
                                "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilQrdnCnpj": "43142666000197",
                "loggedUserIdentification": "76109277673",
                "debtorAccountIspb": "12345678",
                "debtorAccountIssuer": "1774",
                "debtorAccountNumber": "94088392",
                "debtorAccountType": "CACC",
                "paymentAmount": "20201.00",
                "transactionIdentifier": "E00038166201907261559y6j6"
            }
        },
        "payments_api_fake-email-proxy_test-module_v5": {
            "resource": {
                "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/consents",
                "brazilPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2021-01-01",
                            "currency": "BRL",
                            "amount": "20201.00",
                            "details": {
                                "localInstrument": "DICT",
                                "proxy": "12345678901",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
                "brazilQrdnPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2024-02-01",
                            "currency": "BRL",
                            "amount": "20201.00",
                            "igbeTownCode": "oiweowew",
                            "details": {
                                "localInstrument": "QRDN",
                                "proxy": "cliente-a00001@pix.bcb.gov.br",
                                "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilQrdnCnpj": "43142666000197",
                "loggedUserIdentification": "76109277673",
                "debtorAccountIspb": "12345678",
                "debtorAccountIssuer": "1774",
                "debtorAccountNumber": "94088392",
                "debtorAccountType": "CACC",
                "paymentAmount": "20201.00",
                "transactionIdentifier": "E00038166201907261559y6j6"
            }
        },
        "payments_api_consumed-consent_test-module_v5": {
            "resource": {
                "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/consents",
                "brazilPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2021-01-01",
                            "currency": "BRL",
                            "amount": "1336.00",
                            "details": {
                                "localInstrument": "DICT",
                                "proxy": "12345678901",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
                "brazilQrdnPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2024-02-01",
                            "currency": "BRL",
                            "amount": "1336.00",
                            "igbeTownCode": "oiweowew",
                            "details": {
                                "localInstrument": "QRDN",
                                "proxy": "cliente-a00001@pix.bcb.gov.br",
                                "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilQrdnCnpj": "43142666000197",
                "loggedUserIdentification": "76109277673",
                "debtorAccountIspb": "12345678",
                "debtorAccountIssuer": "1774",
                "debtorAccountNumber": "94088392",
                "debtorAccountType": "CACC",
                "paymentAmount": "1336.00",
                "transactionIdentifier": "E00038166201907261559y6j6"
            }
        },
        "payments_api_recurring-payments-custom-core_test-module_v5": {
            "resource": {
                "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/consents",
                "brazilPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2021-01-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "details": {
                                "localInstrument": "DICT",
                                "proxy": "12345678901",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
                "brazilQrdnPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2024-02-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "igbeTownCode": "oiweowew",
                            "details": {
                                "localInstrument": "QRDN",
                                "proxy": "cliente-a00001@pix.bcb.gov.br",
                                "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilQrdnCnpj": "43142666000197",
                "loggedUserIdentification": "76109277673",
                "debtorAccountIspb": "12345678",
                "debtorAccountIssuer": "1774",
                "debtorAccountNumber": "94088392",
                "debtorAccountType": "CACC",
                "paymentAmount": "100.00",
                "transactionIdentifier": "E00038166201907261559y6j6"
            }
        },
        "payments_api_recurring-payments-daily-core_test-module_v5": {
            "resource": {
                "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/consents",
                "brazilPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2021-01-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "details": {
                                "localInstrument": "DICT",
                                "proxy": "12345678901",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
                "brazilQrdnPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2024-02-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "igbeTownCode": "oiweowew",
                            "details": {
                                "localInstrument": "QRDN",
                                "proxy": "cliente-a00001@pix.bcb.gov.br",
                                "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilQrdnCnpj": "43142666000197",
                "loggedUserIdentification": "76109277673",
                "debtorAccountIspb": "12345678",
                "debtorAccountIssuer": "1774",
                "debtorAccountNumber": "94088392",
                "debtorAccountType": "CACC",
                "paymentAmount": "100.00",
                "transactionIdentifier": "E00038166201907261559y6j6"
            }
        },
        "payments_api_recurring-payments-large-batch_test-module_v5": {
            "resource": {
                "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/consents",
                "brazilPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2021-01-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "details": {
                                "localInstrument": "DICT",
                                "proxy": "12345678901",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
                "brazilQrdnPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2024-02-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "igbeTownCode": "oiweowew",
                            "details": {
                                "localInstrument": "QRDN",
                                "proxy": "cliente-a00001@pix.bcb.gov.br",
                                "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilQrdnCnpj": "43142666000197",
                "loggedUserIdentification": "76109277673",
                "debtorAccountIspb": "12345678",
                "debtorAccountIssuer": "1774",
                "debtorAccountNumber": "94088392",
                "debtorAccountType": "CACC",
                "paymentAmount": "100.00",
                "transactionIdentifier": "E00038166201907261559y6j6"
            }
        },
        "payments_api_recurring-payments-monthly-core_test-module_v5": {
            "resource": {
                "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/consents",
                "brazilPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2021-01-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "details": {
                                "localInstrument": "DICT",
                                "proxy": "12345678901",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
                "brazilQrdnPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2024-02-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "igbeTownCode": "oiweowew",
                            "details": {
                                "localInstrument": "QRDN",
                                "proxy": "cliente-a00001@pix.bcb.gov.br",
                                "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilQrdnCnpj": "43142666000197",
                "loggedUserIdentification": "76109277673",
                "debtorAccountIspb": "12345678",
                "debtorAccountIssuer": "1774",
                "debtorAccountNumber": "94088392",
                "debtorAccountType": "CACC",
                "paymentAmount": "100.00",
                "transactionIdentifier": "E00038166201907261559y6j6"
            }
        },
        "payments_api_recurring_payments_weekly_test-module_v5": {
            "resource": {
                "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/consents",
                "brazilPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2021-01-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "details": {
                                "localInstrument": "DICT",
                                "proxy": "12345678901",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
                "brazilQrdnPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2024-02-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "igbeTownCode": "oiweowew",
                            "details": {
                                "localInstrument": "QRDN",
                                "proxy": "cliente-a00001@pix.bcb.gov.br",
                                "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilQrdnCnpj": "43142666000197",
                "loggedUserIdentification": "76109277673",
                "debtorAccountIspb": "12345678",
                "debtorAccountIssuer": "1774",
                "debtorAccountNumber": "94088392",
                "debtorAccountType": "CACC",
                "paymentAmount": "100.00",
                "transactionIdentifier": "E00038166201907261559y6j6"
            }
        },
        "payments_api_recurring-payments-patch_test-module_v5": {
            "resource": {
                "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/consents",
                "brazilPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2021-01-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "details": {
                                "localInstrument": "DICT",
                                "proxy": "12345678901",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
                "brazilQrdnPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2024-02-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "igbeTownCode": "oiweowew",
                            "details": {
                                "localInstrument": "QRDN",
                                "proxy": "cliente-a00001@pix.bcb.gov.br",
                                "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilQrdnCnpj": "43142666000197",
                "loggedUserIdentification": "76109277673",
                "debtorAccountIspb": "12345678",
                "debtorAccountIssuer": "1774",
                "debtorAccountNumber": "94088392",
                "debtorAccountType": "CACC",
                "paymentAmount": "100.00",
                "transactionIdentifier": "E00038166201907261559y6j6"
            }
        },
        "payments_api_jti-reuse_test-module_v5": {
            "resource": {
                "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/consents",
                "brazilPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2021-01-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "details": {
                                "localInstrument": "DICT",
                                "proxy": "12345678901",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
                "brazilQrdnPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2024-02-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "igbeTownCode": "oiweowew",
                            "details": {
                                "localInstrument": "QRDN",
                                "proxy": "cliente-a00001@pix.bcb.gov.br",
                                "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilQrdnCnpj": "43142666000197",
                "loggedUserIdentification": "76109277673",
                "debtorAccountIspb": "12345678",
                "debtorAccountIssuer": "1774",
                "debtorAccountNumber": "94088392",
                "debtorAccountType": "CACC",
                "paymentAmount": "100.00",
                "transactionIdentifier": "E00038166201907261559y6j6"
            }
        },
        "payments_api_idempotency_test-module_v5": {
            "resource": {
                "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/consents",
                "brazilPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2021-01-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "details": {
                                "localInstrument": "DICT",
                                "proxy": "12345678901",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
                "brazilQrdnPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "48847377765",
                            "name": "Marco Antonio de Brito"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2024-02-01",
                            "currency": "BRL",
                            "amount": "100.00",
                            "igbeTownCode": "oiweowew",
                            "details": {
                                "localInstrument": "QRDN",
                                "proxy": "cliente-a00001@pix.bcb.gov.br",
                                "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "1234567890",
                                    "accountType": "CACC"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilQrdnCnpj": "43142666000197",
                "loggedUserIdentification": "76109277673",
                "debtorAccountIspb": "12345678",
                "debtorAccountIssuer": "1774",
                "debtorAccountNumber": "94088392",
                "debtorAccountType": "CACC",
                "paymentAmount": "100.00",
                "transactionIdentifier": "E00038166201907261559y6j6"
            }
        }
    }
}
```

</details>

<details>
<summary>Payments v5 APDN/APES (Auto Redirect)</summary>

```
{
  "alias": "obbsb",
  "description": "Phase 3 Payments v5 - pipeline",
  "server": {
    "discoveryUrl": "https://auth.mockbank.openbankingbrasil.org.br/.well-known/openid-configuration"
  },
  "directory": {
    "discoveryUrl": "https://auth.sandbox.directory.openbankingbrasil.org.br/.well-known/openid-configuration",
    "apibase": "https://matls-api.sandbox.directory.openbankingbrasil.org.br/",
    "keystore": "https://keystore.sandbox.directory.openbankingbrasil.org.br/",
    "client_id": "984e85a9-9001-40eb-97b3-194f5afbd956"
  },
  "resource": {
    "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/consents",
    "brazilPaymentConsent": {
      "data": {
        "loggedUser": {
          "document": {
            "identification": "76109277673",
            "rel": "CPF"
          }
        },
        "creditor": {
          "personType": "PESSOA_NATURAL",
          "cpfCnpj": "48847377765",
          "name": "Marco Antonio de Brito"
        },
        "payment": {
          "type": "PIX",
          "date": "2021-01-01",
          "currency": "BRL",
          "amount": "1333.00",
          "details": {
            "localInstrument": "DICT",
            "proxy": "12345678901",
            "creditorAccount": {
              "ispb": "12345678",
              "issuer": "1774",
              "number": "1234567890",
              "accountType": "CACC"
            }
          }
        },
        "debtorAccount": {
          "ispb": "12345678",
          "issuer": "6272",
          "number": "94088392",
          "accountType": "CACC"
        }
      }
    },
    "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
    "brazilQrdnPaymentConsent": {
      "data": {
        "loggedUser": {
          "document": {
            "identification": "76109277673",
            "rel": "CPF"
          }
        },
        "creditor": {
          "personType": "PESSOA_NATURAL",
          "cpfCnpj": "48847377765",
          "name": "Marco Antonio de Brito"
        },
        "payment": {
          "type": "PIX",
          "date": "2021-01-01",
          "currency": "BRL",
          "amount": "1333.00",
          "igbeTownCode": "3106200",
          "details": {
            "localInstrument": "QRDN",
            "proxy": "cliente-a00001@pix.bcb.gov.br",
            "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
            "creditorAccount": {
              "ispb": "12345678",
              "issuer": "1774",
              "number": "1234567890",
              "accountType": "CACC"
            }
          }
        },
        "debtorAccount": {
          "ispb": "12345678",
          "issuer": "6272",
          "number": "94088392",
          "accountType": "CACC"
        }
      }
    },
    "brazilApdnPaymentConsent": {
      "data": {
        "loggedUser": {
          "document": {
            "identification": "76109277673",
            "rel": "CPF"
          }
        },
        "creditor": {
          "personType": "PESSOA_NATURAL",
          "cpfCnpj": "48847377765",
          "name": "Marco Antonio de Brito"
        },
        "payment": {
          "type": "PIX",
          "purpose": "IMMEDIATE",
          "date": "2026-04-02",
          "currency": "BRL",
          "amount": "100.00",
          "ibgeTownCode": "3106200",
          "details": {
            "localInstrument": "APDN",
            "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
            "proxy": "cliente-a00001@pix.bcb.gov.br",
            "payloadJWS": "header.payload.signature",
            "creditorAccount": {
              "ispb": "12345678",
              "issuer": "1774",
              "number": "1234567890",
              "accountType": "CACC"
            }
          }
        }
      }
    },
    "brazilQrdnCnpj": "43142666000197",
    "brazilApdnCnpj": "43142666000197",
    "loggedUserIdentification": "76109277673",
    "debtorAccountIspb": "12345678",
    "debtorAccountIssuer": "1774",
    "debtorAccountNumber": "94088392",
    "debtorAccountType": "CACC",
    "paymentAmount": "1333.00",
    "transactionIdentifier": "E00038166201907261559y6j6A"
  },
  "conditionalResources": {
    "brazilCpfTemporization": "76109277673"
  },
  "consent": {},
  "browser": [
    {
      "match": "https://auth.mockbank.openbankingbrasil.org.br/auth*",
      "tasks": [
        {
          "task": "Login",
          "optional": true,
          "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
          "commands": [
            [
              "text",
              "name",
              "login",
              "ralph.bragg@gmail.com",
              "optional"
            ],
            [
              "text",
              "name",
              "password",
              "P@ssword01",
              "optional"
            ],
            [
              "click",
              "xpath",
              "//button[contains(text(),\"Sign in\")]",
              "optional"
            ]
          ]
        },
        {
          "task": "Consent",
          "optional": true,
          "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
          "commands": [
            [
              "wait",
              "xpath",
              "//*",
              60,
              ".*Before proceeding, we need to confirm some information:*",
              "update-image-placeholder-optional"
            ],
            [
              "click",
              "xpath",
              "//input[@id='consent-toggle']/following-sibling::div[1]"
            ],
            [
              "click",
              "id",
              "continue-button"
            ]
          ]
        },
        {
          "task": "Verify Complete",
          "match": "*/test/*/callback*",
          "commands": [
            [
              "wait",
              "id",
              "submission_complete",
              10
            ]
          ]
        }
      ]
    }
  ],
  "client": {
    "jwks": "<insert your own client JWKS, including the private signing key>",
    "org_jwks": "<insert your own organisation JWKS, including the private key>",
    "client_id": "Jj-hosRwYqvtnQZNph2Ah"
  },
  "mtls": {
    "cert": "<insert your own transport certificate (PEM), issued in the sandbox Directory>",
    "key": "<insert the private key of your own transport certificate (PEM)>",
    "ca": "<insert the sandbox Directory CA chain (PEM)>"
  }
}
```

</details>

<details>
<summary>Payments v5 Withdraw QRES (Auto Redirect)</summary>

```
{
  "alias": "obbsb",
  "description": "Phase 3 Payments v5",
  "server": {
    "discoveryUrl": "https://auth.mockbank.openbankingbrasil.org.br/.well-known/openid-configuration"
  },
  "directory": {
    "discoveryUrl": "https://auth.sandbox.directory.openbankingbrasil.org.br/.well-known/openid-configuration",
    "apibase": "https://matls-api.sandbox.directory.openbankingbrasil.org.br/",
    "keystore": "https://keystore.sandbox.directory.openbankingbrasil.org.br/",
    "client_id": "984e85a9-9001-40eb-97b3-194f5afbd956"
  },
  "resource": {
    "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/consents",
    "resourceUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/pix/payments",
    "brazilPaymentConsent": {
      "data": {
        "loggedUser": {
          "document": {
            "identification": "76109277673",
            "rel": "CPF"
          }
        },
        "creditor": {
          "personType": "PESSOA_NATURAL",
          "cpfCnpj": "48847377765",
          "name": "Marco Antonio de Brito"
        },
        "payment": {
          "type": "PIX",
          "date": "2021-01-01",
          "currency": "BRL",
          "amount": "1333.00",
          "details": {
            "localInstrument": "DICT",
            "proxy": "12345678901",
            "creditorAccount": {
              "ispb": "12345678",
              "issuer": "1774",
              "number": "1234567890",
              "accountType": "CACC"
            }
          }
        },
        "debtorAccount": {
          "ispb": "12345678",
          "issuer": "6272",
          "number": "94088392",
          "accountType": "CACC"
        }
      }
    },
    "brazilQresPaymentConsent": {
      "data": {
        "loggedUser": {
          "document": {
            "identification": "76109277673",
            "rel": "CPF"
          }
        },
        "creditor": {
          "personType": "PESSOA_NATURAL",
          "cpfCnpj": "99991111140",
          "name": "Joao Silva"
        },
        "payment": {
          "type": "PIX",
          "date": "2021-01-01",
          "currency": "BRL",
          "amount": "1333.00",
          "details": {
            "localInstrument": "QRES",
            "proxy": "cliente-a00001@pix.bcb.gov.br",
            "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5910Joao Silva6014BELO HORIZONTE62070503***63045243",
            "creditorAccount": {
              "ispb": "99999004",
              "issuer": "0001",
              "number": "12345678",
              "accountType": "CACC"
            }
          }
        },
        "debtorAccount": {
          "ispb": "12345678",
          "issuer": "6272",
          "number": "94088392",
          "accountType": "CACC"
        }
      }
    },
    "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
    "brazilQresCnpj": "99991111140",
    "loggedUserIdentification": "76109277673",
    "debtorAccountIspb": "12345678",
    "debtorAccountIssuer": "1774",
    "debtorAccountNumber": "94088392",
    "debtorAccountType": "CACC",
    "paymentAmount": "1333.00",
    "transactionIdentifier": "E00038166201907261559y6j6A"
  },
  "consent": {},
  "browser": [
    {
      "match": "https://auth.mockbank.openbankingbrasil.org.br/auth*",
      "tasks": [
        {
          "task": "Login",
          "optional": true,
          "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
          "commands": [
            [
              "text",
              "name",
              "login",
              "ralph.bragg@gmail.com",
              "optional"
            ],
            [
              "text",
              "name",
              "password",
              "P@ssword01",
              "optional"
            ],
            [
              "click",
              "xpath",
              "//button[contains(text(),\"Sign in\")]",
              "optional"
            ]
          ]
        },
        {
          "task": "Consent",
          "optional": true,
          "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
          "commands": [
            [
              "wait",
              "xpath",
              "//*",
              60,
              ".*Before proceeding, we need to confirm some information:*",
              "update-image-placeholder-optional"
            ],
            [
              "click",
              "xpath",
              "//input[@id='consent-toggle']/following-sibling::div[1]"
            ],
            [
              "click",
              "id",
              "continue-button"
            ]
          ]
        },
        {
          "task": "Verify Complete",
          "match": "*/test/*/callback*",
          "commands": [
            [
              "wait",
              "id",
              "submission_complete",
              10
            ]
          ]
        }
      ]
    }
  ],
  "client": {
    "jwks": "<insert your own client JWKS, including the private signing key>",
    "org_jwks": "<insert your own organisation JWKS, including the private key>",
    "client_id": "Jj-hosRwYqvtnQZNph2Ah"
  },
  "mtls": {
    "cert": "<insert your own transport certificate (PEM), issued in the sandbox Directory>",
    "key": "<insert the private key of your own transport certificate (PEM)>",
    "ca": "<insert the sandbox Directory CA chain (PEM)>"
  }
}
```

</details>

<details>
<summary>Payments v5 Change QRDN (Auto Redirect)</summary>

```
{
  "alias": "obbsb",
  "description": "Phase 3 Payments v5 - pipeline",
  "server": {
    "discoveryUrl": "https://auth.mockbank.openbankingbrasil.org.br/.well-known/openid-configuration"
  },
  "directory": {
    "discoveryUrl": "https://auth.sandbox.directory.openbankingbrasil.org.br/.well-known/openid-configuration",
    "apibase": "https://matls-api.sandbox.directory.openbankingbrasil.org.br/",
    "keystore": "https://keystore.sandbox.directory.openbankingbrasil.org.br/",
    "client_id": "984e85a9-9001-40eb-97b3-194f5afbd956"
  },
  "resource": {
    "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/payments/v5/consents",
    "brazilPaymentConsent": {
      "data": {
        "loggedUser": {
          "document": {
            "identification": "76109277673",
            "rel": "CPF"
          }
        },
        "creditor": {
          "personType": "PESSOA_NATURAL",
          "cpfCnpj": "48847377765",
          "name": "Marco Antonio de Brito"
        },
        "payment": {
          "type": "PIX",
          "date": "2021-01-01",
          "currency": "BRL",
          "amount": "1333.00",
          "details": {
            "localInstrument": "DICT",
            "proxy": "12345678901",
            "creditorAccount": {
              "ispb": "12345678",
              "issuer": "1774",
              "number": "1234567890",
              "accountType": "CACC"
            }
          }
        },
        "debtorAccount": {
          "ispb": "12345678",
          "issuer": "6272",
          "number": "94088392",
          "accountType": "CACC"
        }
      }
    },
    "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
    "brazilQrdnPaymentConsent": {
      "data": {
        "loggedUser": {
          "document": {
            "identification": "76109277673",
            "rel": "CPF"
          }
        },
        "creditor": {
          "personType": "PESSOA_NATURAL",
          "cpfCnpj": "48847377765",
          "name": "Marco Antonio de Brito"
        },
        "payment": {
          "type": "PIX",
          "currency": "BRL",
          "amount": "1333.00",
          "originalValue": "1000.00",
          "changeValue": "333.00",
          "igbeTownCode": "oiweowew",
          "details": {
            "localInstrument": "QRDN",
            "proxy": "cliente-a00001@pix.bcb.gov.br",
            "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
            "payloadJWS": "header.payload.signature",
            "creditorAccount": {
              "ispb": "12345678",
              "issuer": "1774",
              "number": "1234567890",
              "accountType": "CACC"
            }
          }
        },
        "debtorAccount": {
          "ispb": "12345678",
          "issuer": "6272",
          "number": "94088392",
          "accountType": "CACC"
        }
      }
    },
    "brazilQrdnCnpj": "43142666000197",
    "loggedUserIdentification": "76109277673",
    "debtorAccountIspb": "12345678",
    "debtorAccountIssuer": "1774",
    "debtorAccountNumber": "94088392",
    "debtorAccountType": "CACC",
    "paymentAmount": "1333.00",
    "transactionIdentifier": "E00038166201907261iuhiuhuih559y6j6"
  },
  "conditionalResources": {
    "brazilCpfTemporization": "76109277673"
  },
  "consent": {},
  "browser": [
    {
      "match": "https://auth.mockbank.openbankingbrasil.org.br/auth*",
      "tasks": [
        {
          "task": "Login",
          "optional": true,
          "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
          "commands": [
            [
              "text",
              "name",
              "login",
              "ralph.bragg@gmail.com",
              "optional"
            ],
            [
              "text",
              "name",
              "password",
              "P@ssword01",
              "optional"
            ],
            [
              "click",
              "xpath",
              "//button[contains(text(),\"Sign in\")]",
              "optional"
            ]
          ]
        },
        {
          "task": "Consent",
          "optional": true,
          "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
          "commands": [
            [
              "wait",
              "xpath",
              "//*",
              60,
              ".*Before proceeding, we need to confirm some information:*",
              "update-image-placeholder-optional"
            ],
            [
              "click",
              "xpath",
              "//input[@id='consent-toggle']/following-sibling::div[1]"
            ],
            [
              "click",
              "id",
              "continue-button"
            ]
          ]
        },
        {
          "task": "Verify Complete",
          "match": "*/test/*/callback*",
          "commands": [
            [
              "wait",
              "id",
              "submission_complete",
              10
            ]
          ]
        }
      ]
    }
  ],
  "client": {
    "jwks": "<insert your own client JWKS, including the private signing key>",
    "org_jwks": "<insert your own organisation JWKS, including the private key>",
    "client_id": "Jj-hosRwYqvtnQZNph2Ah"
  },
  "mtls": {
    "cert": "<insert your own transport certificate (PEM), issued in the sandbox Directory>",
    "key": "<insert the private key of your own transport certificate (PEM)>",
    "ca": "<insert the sandbox Directory CA chain (PEM)>"
  }
}
```

</details>

---

### Automatic payments

<details>
<summary>Automatic Pix/Sweeping Payments v2 (Auto Redirect)</summary>

```
{
    "alias": "obbsb",
    "server": {
        "discoveryUrl": "https://auth.mockbank.openbankingbrasil.org.br/.well-known/openid-configuration"
    },
    "directory": {
        "keystore": "https://keystore.sandbox.directory.openbankingbrasil.org.br/",
        "discoveryUrl": "https://auth.directory.openbankingbrasil.org.br/.well-known/openid-configuration",
        "apibase": "https://matls-api.directory.openbankingbrasil.org.br/",
        "client_id": "984e85a9-9001-40eb-97b3-194f5afbd956"
    },
    "resource": {
        "brazilPaymentConsent": {
            "data": {
                "loggedUser": {
                    "document": {
                        "identification": "76109277673",
                        "rel": "CPF"
                    }
                },
                "creditor": {
                    "personType": "PESSOA_NATURAL",
                    "cpfCnpj": "76109277673",
                    "name": "Ralph Bragg"
                },
                "payment": {
                    "type": "PIX",
                    "date": "2021-01-01",
                    "currency": "BRL",
                    "amount": "1333.00",
                    "details": {
                        "localInstrument": "DICT",
                        "proxy": "12345678901",
                        "creditorAccount": {
                            "ispb": "12345678",
                            "issuer": "1774",
                            "number": "11188222",
                            "accountType": "SVGS"
                        }
                    }
                },
                "debtorAccount": {
                    "ispb": "12345678",
                    "issuer": "6272",
                    "number": "94088392",
                    "accountType": "CACC"
                }
            }
        },
        "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
        "brazilQrdnCnpj": "43142666000197",
        "loggedUserIdentification": "76109277673",
        "debtorAccountIspb": "12345678",
        "debtorAccountIssuer": "1774",
        "debtorAccountNumber": "94088392",
        "debtorAccountType": "CACC",
        "paymentAmount": "1333.00",
        "creditorName": "Ralph Bragg",
        "creditorAccountIspb": "99999004",
        "creditorAccountIssuer": "0001",
        "creditorAccountNumber": "11188222",
        "creditorAccountAccountType": "SVGS",
        "creditorCpfCnpj": "50685362006773",
        "contractDebtorName": "Example",
        "contractDebtorIdentification": "76109277673"
    },
    "consent": {
        "productType": "personal"
    },
    "conditionalResources": {},
    "client": {
        "jwks": "<insert your own client JWKS, including the private signing key>",
        "org_jwks": "<insert your own organisation JWKS, including the private key>",
        "client_id": "Jj-hosRwYqvtnQZNph2Ah"
    },
    "mtls": {
        "cert": "<insert your own transport certificate (PEM), issued in the sandbox Directory>",
        "key": "<insert the private key of your own transport certificate (PEM)>",
        "ca": "<insert the sandbox Directory CA chain (PEM)>"
    },
    "browser": [
        {
            "match": "https://auth.mockbank.openbankingbrasil.org.br/auth*",
            "tasks": [
                {
                    "task": "Login",
                    "optional": true,
                    "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
                    "commands": [
                        [
                            "text",
                            "name",
                            "login",
                            "ralph.bragg@gmail.com",
                            "optional"
                        ],
                        [
                            "text",
                            "name",
                            "password",
                            "P@ssword01",
                            "optional"
                        ],
                        [
                            "click",
                            "xpath",
                            "//button[contains(text(),\"Sign in\")]",
                            "optional"
                        ]
                    ]
                },
                {
                    "task": "Consent",
                    "optional": true,
                    "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
                    "commands": [
                        [
                            "wait",
                            "xpath",
                            "//*",
                            60,
                            ".*Before proceeding, we need to confirm some information:*",
                            "update-image-placeholder-optional"
                        ],
                        [
                            "click",
                            "xpath",
                            "//input[@id='consent-toggle']/following-sibling::div[1]"
                        ],
                        [
                            "click",
                            "id",
                            "continue-button"
                        ]
                    ]
                },
                {
                    "task": "Verify Complete",
                    "match": "*/test/*/callback*",
                    "commands": [
                        [
                            "wait",
                            "id",
                            "submission_complete",
                            10
                        ]
                    ]
                }
            ]
        }
    ],
    "override": {
        "automatic-payments_api_automatic-pix-unmatching-loggedUser_test-module_v2-2": {
            "resource": {
                "brazilPaymentConsent": {
                    "data": {
                        "loggedUser": {
                            "document": {
                                "identification": "76109277673",
                                "rel": "CPF"
                            }
                        },
                        "creditor": {
                            "personType": "PESSOA_NATURAL",
                            "cpfCnpj": "76109277673",
                            "name": "Ralph Bragg"
                        },
                        "payment": {
                            "type": "PIX",
                            "date": "2021-01-01",
                            "currency": "BRL",
                            "amount": "1333.00",
                            "details": {
                                "localInstrument": "DICT",
                                "proxy": "12345678901",
                                "creditorAccount": {
                                    "ispb": "12345678",
                                    "issuer": "1774",
                                    "number": "11188222",
                                    "accountType": "SVGS"
                                }
                            }
                        },
                        "debtorAccount": {
                            "ispb": "12345678",
                            "issuer": "6272",
                            "number": "94088392",
                            "accountType": "CACC"
                        }
                    }
                },
                "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
                "brazilQrdnCnpj": "43142666000197",
                "loggedUserIdentification": "87517400444",
                "debtorAccountIspb": "12345678",
                "debtorAccountIssuer": "1774",
                "debtorAccountNumber": "94088392",
                "debtorAccountType": "CACC",
                "paymentAmount": "1333.00",
                "creditorName": "Ralph Bragg",
                "creditorAccountIspb": "99999004",
                "creditorAccountIssuer": "0001",
                "creditorAccountNumber": "11188222",
                "creditorAccountAccountType": "SVGS",
                "creditorCpfCnpj": "50685362006773",
                "contractDebtorName": "Example",
                "contractDebtorIdentification": "76109277673"
            }
        }
    },
    "automatic-payments_api_multiple-consents-core_test-module_v2n1": {
        "resource": {
            "consentUrl": "https://auth.mockbank.openbankingbrasil.org.br/open-banking/automatic-payments/v2/recurring-consents",
            "brazilPaymentConsent": {
                "data": {
                    "loggedUser": {
                        "document": {
                            "identification": "87517400444",
                            "rel": "CPF"
                        }
                    },
                    "creditor": {
                        "personType": "PESSOA_NATURAL",
                        "cpfCnpj": "87517400444",
                        "name": "Gabriel Nunes"
                    },
                    "payment": {
                        "type": "PIX",
                        "date": "2021-01-01",
                        "currency": "BRL",
                        "amount": "1333.00",
                        "details": {
                            "localInstrument": "DICT",
                            "proxy": "12345678901",
                            "creditorAccount": {
                                "ispb": "12345678",
                                "issuer": "1774",
                                "number": "94088393",
                                "accountType": "CACC"
                            }
                        }
                    },
                    "debtorAccount": {
                        "ispb": "12345678",
                        "issuer": "6272",
                        "number": "94088393",
                        "accountType": "CACC"
                    }
                }
            },
            "brazilOrganizationId": "74e929d9-33b6-4d85-8ba7-c146c867a817",
            "brazilQrdnCnpj": "43142666000197",
            "loggedUserIdentification": "87517400444",
            "debtorAccountIspb": "12345678",
            "debtorAccountIssuer": "1774",
            "debtorAccountNumber": "94088393",
            "debtorAccountType": "CACC",
            "paymentAmount": "1333.00",
            "creditorName": "Gabriel Nunes",
            "creditorAccountIspb": "99999004",
            "creditorAccountIssuer": "0001",
            "creditorAccountNumber": "94088393",
            "creditorAccountAccountType": "CACC",
            "creditorCpfCnpj": "87517400444",
            "contractDebtorName": "Example",
            "contractDebtorIdentification": "87517400444"
        },
        "browser": [
            {
                "match": "https://auth.mockbank.openbankingbrasil.org.br/auth*",
                "tasks": [
                    {
                        "task": "Login",
                        "optional": true,
                        "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
                        "commands": [
                            [
                                "text",
                                "name",
                                "username",
                                "gabriel.nunes@email.com",
                                "optional"
                            ],
                            [
                                "text",
                                "name",
                                "password",
                                "P@ssword01",
                                "optional"
                            ],
                            [
                                "click",
                                "xpath",
                                "//button[contains(text(),\"Sign in\")]",
                                "optional"
                            ]
                        ]
                    },
                    {
                        "task": "Retry Login",
                        "optional": true,
                        "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
                        "commands": [
                            [
                                "text",
                                "name",
                                "username",
                                "gabriel.nunes@email.com",
                                "optional"
                            ],
                            [
                                "text",
                                "name",
                                "password",
                                "P@ssword01",
                                "optional"
                            ],
                            [
                                "click",
                                "xpath",
                                "//button[contains(text(),\"Sign in\")]",
                                "optional"
                            ]
                        ]
                    },
                    {
                        "task": "Consent",
                        "optional": true,
                        "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
                        "commands": [
                            [
                                "wait",
                                "xpath",
                                "//*",
                                10,
                                ".*Before sharing your data, we need to confirm some information:*",
                                "update-image-placeholder-optional"
                            ],
                            [
                                "click",
                                "xpath",
                                "//label[@for='consent']/div[1]/div[1]"
                            ],
                            [
                                "click",
                                "id",
                                "consent"
                            ],
                            [
                                "click",
                                "id",
                                "continue"
                            ]
                        ]
                    },
                    {
                        "task": "Verify Complete",
                        "match": "*/test/*/callback*",
                        "commands": [
                            [
                                "wait",
                                "id",
                                "submission_complete",
                                10
                            ]
                        ]
                    }
                ]
            }
        ]
    },
    "automatic-payments_api_webhook-multiple-consents_test-module_v2n1": {
        "resource": {
            "consentUrl": "https://auth.mockbank.openbankingbrasil.org.br/open-banking/automatic-payments/v2/recurring-consents",
            "webhookWaitTime": "5",
            "brazilPaymentConsent": {
                "data": {
                    "loggedUser": {
                        "document": {
                            "identification": "87517400444",
                            "rel": "CPF"
                        }
                    },
                    "creditor": {
                        "personType": "PESSOA_NATURAL",
                        "cpfCnpj": "87517400444",
                        "name": "Gabriel Nunes"
                    },
                    "payment": {
                        "type": "PIX",
                        "date": "2021-01-01",
                        "currency": "BRL",
                        "amount": "1333.00",
                        "details": {
                            "localInstrument": "DICT",
                            "proxy": "12345678901",
                            "creditorAccount": {
                                "ispb": "12345678",
                                "issuer": "1774",
                                "number": "94088393",
                                "accountType": "CACC"
                            }
                        }
                    },
                    "debtorAccount": {
                        "ispb": "12345678",
                        "issuer": "6272",
                        "number": "94088393",
                        "accountType": "CACC"
                    }
                }
            },
            "brazilOrganizationId": "74e929d9-33b6-4d85-8ba7-c146c867a817",
            "brazilQrdnCnpj": "43142666000197",
            "loggedUserIdentification": "87517400444",
            "debtorAccountIspb": "12345678",
            "debtorAccountIssuer": "1774",
            "debtorAccountNumber": "94088393",
            "debtorAccountType": "CACC",
            "paymentAmount": "1333.00",
            "creditorName": "Gabriel Nunes",
            "creditorAccountIspb": "99999004",
            "creditorAccountIssuer": "0001",
            "creditorAccountNumber": "94088393",
            "creditorAccountAccountType": "CACC",
            "creditorCpfCnpj": "87517400444",
            "contractDebtorName": "Example",
            "contractDebtorIdentification": "87517400444"
        },
        "browser": [
            {
                "match": "https://auth.mockbank.openbankingbrasil.org.br/auth*",
                "tasks": [
                    {
                        "task": "Login",
                        "optional": true,
                        "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
                        "commands": [
                            [
                                "text",
                                "name",
                                "username",
                                "gabriel.nunes@email.com",
                                "optional"
                            ],
                            [
                                "text",
                                "name",
                                "password",
                                "P@ssword01",
                                "optional"
                            ],
                            [
                                "click",
                                "xpath",
                                "//button[contains(text(),\"Sign in\")]",
                                "optional"
                            ]
                        ]
                    },
                    {
                        "task": "Retry Login",
                        "optional": true,
                        "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
                        "commands": [
                            [
                                "text",
                                "name",
                                "username",
                                "gabriel.nunes@email.com",
                                "optional"
                            ],
                            [
                                "text",
                                "name",
                                "password",
                                "P@ssword01",
                                "optional"
                            ],
                            [
                                "click",
                                "xpath",
                                "//button[contains(text(),\"Sign in\")]",
                                "optional"
                            ]
                        ]
                    },
                    {
                        "task": "Consent",
                        "optional": true,
                        "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
                        "commands": [
                            [
                                "wait",
                                "xpath",
                                "//*",
                                10,
                                ".*Before sharing your data, we need to confirm some information:*",
                                "update-image-placeholder-optional"
                            ],
                            [
                                "click",
                                "xpath",
                                "//label[@for='consent']/div[1]/div[1]"
                            ],
                            [
                                "click",
                                "id",
                                "consent"
                            ],
                            [
                                "click",
                                "id",
                                "continue"
                            ]
                        ]
                    },
                    {
                        "task": "Verify Complete",
                        "match": "*/test/*/callback*",
                        "commands": [
                            [
                                "wait",
                                "id",
                                "submission_complete",
                                10
                            ]
                        ]
                    }
                ]
            }
        ]
    },
    "description": "Phase 3 - Automatic Pix/Sweeping Payments v2"
}
```

</details>

---

### No redirect (enrollments)

<details>
<summary>No Redirect Payments v2 (Auto Redirect)</summary>

```
{
    "consent": {
        "productType": "personal"
    },
    "alias": "obbsb",
    "description": "Phase 3 - No Redirect Payments v2",
    "publish": "everything",
    "server": {
        "discoveryUrl": "https://auth.mockbank.openbankingbrasil.org.br/.well-known/openid-configuration"
    },
    "directory": {
        "keystore": "https://keystore.sandbox.directory.openbankingbrasil.org.br/",
        "discoveryUrl": "https://auth.sandbox.directory.openbankingbrasil.org.br/.well-known/openid-configuration",
        "apibase": "https://matls-api.sandbox.directory.openbankingbrasil.org.br/",
        "client_id": "984e85a9-9001-40eb-97b3-194f5afbd956"
    },
    "resource": {
        "resourceUrl": "https://auth.mockbank.openbankingbrasil.org.br/open-banking/payments/v3/pix/payments",
        "consentUrl": "https://auth.mockbank.openbankingbrasil.org.br/open-banking/payments/v3/consents",
        "enrollmentsUrl": "https://auth.mockbank.openbankingbrasil.org.br/open-banking/enrollments/v2/enrollments",
        "webhookWaitTime": "5",
        "brazilPaymentConsent": {
            "data": {
                "loggedUser": {
                    "document": {
                        "identification": "76109277673",
                        "rel": "CPF"
                    }
                },
                "creditor": {
                    "personType": "PESSOA_NATURAL",
                    "cpfCnpj": "48847377765",
                    "name": "Marco Antonio de Brito"
                },
                "payment": {
                    "type": "PIX",
                    "date": "2021-01-01",
                    "currency": "BRL",
                    "amount": "1333.00",
                    "details": {
                        "localInstrument": "DICT",
                        "proxy": "12345678901",
                        "creditorAccount": {
                            "ispb": "12345678",
                            "issuer": "1774",
                            "number": "1234567890",
                            "accountType": "CACC"
                        }
                    }
                },
                "debtorAccount": {
                    "ispb": "12345678",
                    "issuer": "6272",
                    "number": "94088392",
                    "accountType": "CACC"
                }
            }
        },
        "brazilQrdnPaymentConsent": {
            "data": {
                "loggedUser": {
                    "document": {
                        "identification": "76109277673",
                        "rel": "CPF"
                    }
                },
                "creditor": {
                    "personType": "PESSOA_NATURAL",
                    "cpfCnpj": "48847377765",
                    "name": "Marco Antonio de Brito"
                },
                "payment": {
                    "type": "PIX",
                    "date": "2021-01-01",
                    "currency": "BRL",
                    "amount": "1333.00",
                    "igbeTownCode": "oiweowew",
                    "details": {
                        "localInstrument": "QRDN",
                        "proxy": "cliente-a00001@pix.bcb.gov.br",
                        "qrCode": "00020126510014BR.GOV.BCB.PIX0129cliente-a00001@pix.bcb.gov.br52040000530398654071333.005802BR5922Marco Antonio de Brito6014BELO HORIZONTE62070503***6304B62D",
                        "creditorAccount": {
                            "ispb": "12345678",
                            "issuer": "1774",
                            "number": "1234567890",
                            "accountType": "CACC"
                        }
                    }
                },
                "debtorAccount": {
                    "ispb": "12345678",
                    "issuer": "6272",
                    "number": "94088392",
                    "accountType": "CACC"
                }
            }
        },
        "brazilCpf": "76109277673",
        "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
        "loggedUserIdentification": "76109277673",
        "debtorAccountIspb": "12345678",
        "debtorAccountIssuer": "1774",
        "debtorAccountNumber": "94088392",
        "debtorAccountType": "CACC",
        "paymentAmount": "100.00"
    },
    "conditionalResources": {
        "brazilCpfJointAccount": "87517400444"
    },
    "client": {
        "jwks": "<insert your own client JWKS, including the private signing key>",
        "org_jwks": "<insert your own organisation JWKS, including the private key>",
        "client_id": "Jj-hosRwYqvtnQZNph2Ah"
    },
    "mtls": {
        "cert": "<insert your own transport certificate (PEM), issued in the sandbox Directory>",
        "key": "<insert the private key of your own transport certificate (PEM)>",
        "ca": "<insert the sandbox Directory CA chain (PEM)>"
    },
    "browser": [
        {
            "match": "https://auth.mockbank.openbankingbrasil.org.br/auth*",
            "tasks": [
                {
                    "task": "Login",
                    "optional": true,
                    "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
                    "commands": [
                        [
                            "text",
                            "name",
                            "login",
                            "ralph.bragg@gmail.com",
                            "optional"
                        ],
                        [
                            "text",
                            "name",
                            "password",
                            "P@ssword01",
                            "optional"
                        ],
                        [
                            "click",
                            "xpath",
                            "//button[contains(text(),\"Sign in\")]",
                            "optional"
                        ]
                    ]
                },
                {
                    "task": "Consent",
                    "optional": true,
                    "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
                    "commands": [
                        [
                            "wait",
                            "xpath",
                            "//*",
                            60,
                            ".*Before proceeding, we need to confirm some information:*",
                            "update-image-placeholder-optional"
                        ],
                        [
                            "click",
                            "xpath",
                            "//input[@id='consent-toggle']/following-sibling::div[1]"
                        ],
                        [
                            "click",
                            "id",
                            "continue-button"
                        ]
                    ]
                },
                {
                    "task": "Verify Complete",
                    "match": "*/test/*/callback*",
                    "commands": [
                        [
                            "wait",
                            "id",
                            "submission_complete",
                            10
                        ]
                    ]
                }
            ]
        }
    ]
}
```

</details>

<details>
<summary>Enrollments Automatic Payments v2 (Auto Redirect)</summary>

```
   {
    "alias": "obbsb",
    "description": "Phase 3 - No Redirect Automatic Payments v2",
    "server": {
        "discoveryUrl": "https://auth.mockbank.poc.raidiam.io/.well-known/openid-configuration"
    },
    "client": {
    "jwks": "<insert your own client JWKS, including the private signing key>",
    "org_jwks": "<insert your own organisation JWKS, including the private key>",
    "client_id": "hcGG31HvR3SqOlHva6XKk"
  },
  "mtls": {
    "cert": "<insert your own transport certificate (PEM), issued in the sandbox Directory>",
    "key": "<insert the private key of your own transport certificate (PEM)>",
    "ca": "<insert the sandbox Directory CA chain (PEM)>"
    },
    "resource": {
        "enrollmentsUrl": "https://matls-api.mockbank.poc.raidiam.io/open-banking/enrollments/v2/enrollments",
        "loggedUserIdentification": "76109277673",
        "debtorAccountIspb": "12345678",
        "debtorAccountIssuer": "1774",
        "debtorAccountNumber": "94088392",
        "debtorAccountType": "CACC",
        "contractDebtorName": "Example",
        "contractDebtorIdentification": "76109277673",
        "creditorAccountIspb": "99999004",
        "creditorAccountIssuer": "0001",
        "creditorAccountNumber": "11188222",
        "creditorAccountAccountType": "SVGS",
        "creditorCpfCnpj": "50685362006773",
        "paymentAmount": "1333.00",
        "creditorName": "Ralph Bragg",
        "consentUrl": "https://matls-api.mockbank.poc.raidiam.io/open-banking/automatic-payments/v2/recurring-consents",
        "brazilOrganizationId": "74e929d9-33b6-4d85-8ba7-c146c867a817"
    },
    "consent": {
        "productType": "personal"
    },
    "directory": {
        "keystore": "https://keystore.sandbox.directory.openbankingbrasil.org.br/",
        "client_id": "c5526b0a-8a3e-473c-8bf6-c85c8d318687",
        "discoveryUrl": "https://auth.sandbox.directory.openbankingbrasil.org.br/.well-known/openid-configuration",
        "apibase": "https://matls-api.sandbox.directory.openbankingbrasil.org.br/"
    },
    "browser": [
        {
            "match": "https://auth.mockbank.poc.raidiam.io/auth*",
            "tasks": [
                {
                    "task": "Login",
                    "optional": true,
                    "match": "https://auth.mockbank.poc.raidiam.io/interaction*",
                    "commands": [
                        [
                            "text",
                            "name",
                            "username",
                            "ralph.bragg@gmail.com",
                            "optional"
                        ],
                        [
                            "text",
                            "name",
                            "password",
                            "P@ssword01",
                            "optional"
                        ],
                        [
                            "click",
                            "xpath",
                            "//button[contains(text(),\"Sign in\")]",
                            "optional"
                        ]
                    ]
                },
                {
                    "task": "Retry Login",
                    "optional": true,
                    "match": "https://auth.mockbank.poc.raidiam.io/interaction*",
                    "commands": [
                        [
                            "text",
                            "name",
                            "username",
                            "ralph.bragg@gmail.com",
                            "optional"
                        ],
                        [
                            "text",
                            "name",
                            "password",
                            "P@ssword01",
                            "optional"
                        ],
                        [
                            "click",
                            "xpath",
                            "//button[contains(text(),\"Sign in\")]",
                            "optional"
                        ]
                    ]
                },
                {
                    "task": "Consent",
                    "optional": true,
                    "match": "https://auth.mockbank.poc.raidiam.io/interaction*",
                    "commands": [
                        [
                            "wait",
                            "xpath",
                            "//*",
                            10,
                            ".*Before sharing your data, we need to confirm some information:*",
                            "update-image-placeholder-optional"
                        ],
                        [
                            "click",
                            "xpath",
                            "//label[@for='consent']/div[1]/div[1]"
                        ],
                        [
                            "click",
                            "id",
                            "consent"
                        ],
                        [
                            "click",
                            "id",
                            "continue"
                        ]
                    ]
                },
                {
                    "task": "Verify Complete",
                    "match": "*/test/*/callback*",
                    "commands": [
                        [
                            "wait",
                            "id",
                            "submission_complete",
                            10
                        ]
                    ]
                }
            ]
        }
    ]
}
```

</details>

---

### Optimised journey

<details>
<summary>Optimized Journey Sweeping Payments (Auto Redirect)</summary>

```
{
  "alias": "obbsb",
  "description": "phase3_v1_optimised_journey_automatic_payments",
  "server": {
    "discoveryUrl": "https://auth.mockbank.openbankingbrasil.org.br/.well-known/openid-configuration"
  },
  "directory": {
    "keystore": "https://keystore.sandbox.directory.openbankingbrasil.org.br/",
    "client_id": "984e85a9-9001-40eb-97b3-194f5afbd956"
  },
  "resource": {
    "loggedUserIdentification": "76109277673",
    "creditorName": "Ralph Bragg",
    "creditorAccountIspb": "99999004",
    "creditorAccountIssuer": "0001",
    "creditorAccountNumber": "11188222",
    "creditorAccountAccountType": "SVGS",
    "brazilCpf": "76109277673",
    "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d"
  },
  "consent": {},
  "browser": [
    {
      "match": "https://auth.mockbank.openbankingbrasil.org.br/auth*",
      "tasks": [
        {
          "task": "Login",
          "optional": true,
          "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
          "commands": [
            [
              "text",
              "name",
              "login",
              "ralph.bragg@gmail.com",
              "optional"
            ],
            [
              "text",
              "name",
              "password",
              "P@ssword01",
              "optional"
            ],
            [
              "click",
              "xpath",
              "//button[contains(text(),\"Sign in\")]",
              "optional"
            ]
          ]
        },
        {
          "task": "Consent",
          "optional": true,
          "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
          "commands": [
            [
              "wait",
              "xpath",
              "//*",
              60,
              ".*Before proceeding, we need to confirm some information:*",
              "update-image-placeholder-optional"
            ],
            [
              "click",
              "xpath",
              "//input[@id\u003d\u0027consent-toggle\u0027]/following-sibling::div[1]"
            ],
            [
              "click",
              "id",
              "continue-button"
            ]
          ]
        },
        {
          "task": "Verify Complete",
          "match": "*/test/*/callback*",
          "commands": [
            [
              "wait",
              "id",
              "submission_complete",
              10
            ]
          ]
        }
      ]
    }
  ],
  "client": {
    "jwks": "<insert your own client JWKS, including the private signing key>",
    "org_jwks": "<insert your own organisation JWKS, including the private key>",
    "client_id": "Jj-hosRwYqvtnQZNph2Ah"
  },
  "mtls": {
    "cert": "<insert your own transport certificate (PEM), issued in the sandbox Directory>",
    "key": "<insert the private key of your own transport certificate (PEM)>",
    "ca": "<insert the sandbox Directory CA chain (PEM)>"
  }
}
```

</details>

<details>
<summary>Optimised Journey (Auto Redirect)</summary>

```
{
  "alias": "obbsb",
  "description": "phase3_v1_optimised_journey",
  "server": {
    "discoveryUrl": "https://auth.mockbank.openbankingbrasil.org.br/.well-known/openid-configuration"
  },
  "directory": {
    "keystore": "https://keystore.sandbox.directory.openbankingbrasil.org.br/",
    "client_id": "984e85a9-9001-40eb-97b3-194f5afbd956"
  },
  "resource": {
    "loggedUserIdentification": "76109277673",
    "creditorName": "Ralph Bragg",
    "creditorAccountIspb": "99999004",
    "creditorAccountIssuer": "0001",
    "creditorAccountNumber": "11188222",
    "creditorAccountAccountType": "SVGS",
    "brazilCpf": "76109277673",
    "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d",
    "contractDebtorName": "Example",
    "contractDebtorIdentification": "76109277673",
    "businessEntityIdentification": "50685362006773"
  },
  "consent": {},
  "browser": [
    {
      "match": "https://auth.mockbank.openbankingbrasil.org.br/auth*",
      "tasks": [
        {
          "task": "Login",
          "optional": true,
          "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
          "commands": [
            [
              "text",
              "name",
              "login",
              "ralph.bragg@gmail.com",
              "optional"
            ],
            [
              "text",
              "name",
              "password",
              "P@ssword01",
              "optional"
            ],
            [
              "click",
              "xpath",
              "//button[contains(text(),\"Sign in\")]",
              "optional"
            ]
          ]
        },
        {
          "task": "Consent",
          "optional": true,
          "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
          "commands": [
            [
              "wait",
              "xpath",
              "//*",
              60,
              ".*Before proceeding, we need to confirm some information:*",
              "update-image-placeholder-optional"
            ],
            [
              "click",
              "xpath",
              "//input[@id\u003d\u0027consent-toggle\u0027]/following-sibling::div[1]"
            ],
            [
              "click",
              "id",
              "continue-button"
            ]
          ]
        },
        {
          "task": "Verify Complete",
          "match": "*/test/*/callback*",
          "commands": [
            [
              "wait",
              "id",
              "submission_complete",
              10
            ]
          ]
        }
      ]
    }
  ],
  "client": {
    "jwks": "<insert your own client JWKS, including the private signing key>",
    "org_jwks": "<insert your own organisation JWKS, including the private key>",
    "client_id": "Jj-hosRwYqvtnQZNph2Ah"
  },
  "mtls": {
    "cert": "<insert your own transport certificate (PEM), issued in the sandbox Directory>",
    "key": "<insert the private key of your own transport certificate (PEM)>",
    "ca": "<insert the sandbox Directory CA chain (PEM)>"
  }
}
```

</details>

---

## Questions and problems

If the Mock Bank answers something this page does not describe, open an issue on the [certification project](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues) with the consent or payment id and the time of the request.
