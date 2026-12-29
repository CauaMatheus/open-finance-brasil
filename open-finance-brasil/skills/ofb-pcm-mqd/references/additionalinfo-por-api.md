# additionalInfo por API

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo).

Regras gerais:
- Papel **CLIENT** em todos os campos, menos `dropReason` (**SERVER**).
- Endpoints escritos sem o prefixo `/open-banking`. No reporte, o prefixo e a versão são obrigatórios.
- "sem erro" = todos os códigos HTTP exceto 4xx e 5xx. "todos" = inclui 4xx e 5xx.
- Se a origem vier em lista, envie só o primeiro item, salvo indicação.
- Obrigatoriedade está em `regras-de-obrigatoriedade-*`; o que gera ticket está em `regras-de-validacao-*`.

## Campos comuns

| Campo | Onde | HTTP | Preenchimento |
|---|---|---|---|
| `tokenId` | todas as APIs privadas e `/token` | sem erro (`/token`: 200) | 72 primeiros bits (9 bytes) de SHA-256(token + pepper), em Base64URL: 12 caracteres. Pepper: valor aleatório e criptograficamente forte, gerenciado internamente pela instituição; "Recomenda-se um tamanho de 128 a 256 bits" |
| `consentId` | GETs de dados | todos (dados cadastrais: sem erro) | `.data.consentId` do `POST /consents` |
| `companyProfileInfo` | POST que cria consentimento ou vínculo, só PJ | todos | objeto com `naturezaJuridica` (4 dígitos, sem acento) e `porteEmpresa` (2 dígitos), de fonte oficial de CNPJ |
| `personType` | criação de consentimento ou vínculo | ver API | `PJ` se `.data.businessEntity` existir, senão `PF`. Domínio: PF, PJ, PESSOA_NATURAL, PESSOA_JURIDICA |
| `dropReason` | POST que cria consentimento ou vínculo, SERVER | todos | ver abaixo |

### dropReason
Fonte: `conhecimento/docs/pcm/documentacoes-auxiliares/campo-dropreason-documentacao-funcional-para.md` (v2.0.0, 2026-11-17). Endpoints: `/consents/v3/consents`, `/payments/v5/consents`, `/automatic-payments/v2/recurring-consents`, `/enrollments/v2/enrollments`.

| Valor | Quando |
|---|---|
| `NONE` | credencial apta e alçada suficiente confirmadas; inclui abandono do usuário depois disso |
| `NO_CREDENTIAL` | ausência **comprovada** de credencial: sem relacionamento ou nunca habilitou |
| `CREDENTIAL_UNAVAILABLE` | há credencial, mas está indisponível (bloqueio por tentativas, expiração, inativação, 2FA indisponível, bloqueio cautelar, KYC pendente), **ou** falha técnica impediu verificar |
| `NO_AUTHORITY` | autentica, mas não tem poderes ou alçada |
| `NO_AUTHORITY_PERSON_MISMATCH` | quem autenticou não é a pessoa do consentimento; aplica-se ao Hybrid Flow |

Em `CREDENTIAL_UNAVAILABLE` o usuário continua reconhecido como cliente para a IN 706, §2.6.2; em `NO_CREDENTIAL`, não.

## Consentimentos v3
Fonte: `conhecimento/docs/pcm/regras-de-obrigatoriedade-additi/consentimento-regras-de-obrigatoriedade-addi.md` (v1.0.9)

| Campo | Método | HTTP | Valores / regra |
|---|---|---|---|
| `authorisationFlowIntent` | POST | todos | HYBRID_FLOW, CIBA. Não existe na API; a receptora preenche por conhecimento próprio |
| `consentId` | POST, GET, DELETE | POST: sem erro; demais: todos | também em `/extends` e `/extensions` |
| `companyProfileInfo`, `personType` | POST | todos | |
| `expirationDateTime` | POST, GET | sem erro | só com validade determinada |
| `journeyIsLinked` | POST, GET | todos | true, false; `false` se não houver a informação |
| `status` | GET | sem erro | AUTHORISED, AWAITING_AUTHORISATION, REJECTED |
| `rejectedBy` | GET | sem erro, status REJECTED | USER, ASPSP, TPP |
| `rejectionReasonCode` | GET | sem erro, status REJECTED | CONSENT_EXPIRED, CUSTOMER_MANUALLY_REJECTED, CUSTOMER_MANUALLY_REVOKED, CONSENT_MAX_DATE_REACHED, CONSENT_TECHNICAL_ISSUE, INTERNAL_SECURITY_REASON, CONSENT_MISSING_INFORMATION |
| `dropReason` (SERVER) | POST | todos | |

O guia CIBA pede ainda `auth_req_id`, `login_hint`, `os` e `platform` (APP, BROWSER) no reporte de consentimento. Os três primeiros não estão na tabela v1.0.9 nem na OpenAPI 3.9.3, e o enum de `platform` na 3.9.3 é ANDROID, BROWSER, CROSS_PLATFORM, IOS (sem APP).

## Recursos v3
Fonte: mesma pasta, `conhecimento/docs/pcm/regras-de-obrigatoriedade-additi/recursos-regras-de-obrigatoriedade-additiona.md` (v1.0.6)
- `consentId`: GET, todos.
- `statusSummary`: GET, só 200. Objeto com `available`, `unavailable`, `temporarilyUnavailable`, `pendingAuthorisation` (contagens como string). A regra de validação cita os nomes em snake_case (`temporary_unavailable`, `pending_authorisation`).

## Contas, cartões, crédito, investimentos, câmbio, cadastrais
Só `consentId` e `tokenId`. Em dados cadastrais o `consentId` é "sem erro" desde 08/12/2026. Fonte: arquivos da mesma pasta.

## Iniciação de Pagamentos v5
Fonte: `conhecimento/docs/pcm/regras-de-obrigatoriedade-additi-1212121089/iniciacao-de-pagamentos-regras-de-obrigatori.md` (v1.1.3)

| Campo | Endpoint | Método / HTTP | Valores / regra |
|---|---|---|---|
| `authorisationFlowIntent` | `/consents` | todos | CIBA_FLOW, FIDO_FLOW, HYBRID_FLOW |
| `authorisationFlow` | `/pix/payments`, `/{paymentId}` | todos | idem; nulo na API vira HYBRID_FLOW |
| `paymentType` | consents, pix/payments | POST, PATCH, todos | de `/data/payment/purpose`: IMMEDIATE; SINGLE_SCHEDULED vira SCHEDULED; RECURRENT_SCHEDULED vira RECURRENT; WITHDRAW; CHANGE |
| `localInstrument` | consents (POST todos), pix/payments/{paymentId} (PATCH sem erro) | | DICT, INIC, MANU, QRDN, QRES, APDN, APES |
| `paymentSchedule` | `/consents` | POST 201 | SCHEDULED e RECURRENT: conteúdo integral de `data.payment.schedule`, como string |
| `paymentDate` | `/consents` | POST 201 | conteúdo de `data.payment.date`; exclui `paymentSchedule` |
| `paymentList` | `/pix/payments` | POST 201 | IMMEDIATE, SCHEDULED, RECURRENT, mesmo com 1 item; até 60 `paymentId` por `consentId`. Itens: `paymentId`, `consentId`, `statusUpdateDateTime`, `status`, `rejectionReasonCode`, `rejectionReasonDetail` |
| `status` | consents e payments | 2xx | consentimento: AUTHORISED, AWAITING_AUTHORISATION, CONSUMED, PARTIALLY_ACCEPTED, REJECTED; pagamento: ACCP, ACPD, ACSC, CANC, PDNG, RCVD, RJCT, SCHD |
| `rejectionReasonCode`, `rejectionReasonDetail` | GET por id | sem erro | só com RJCT ou REJECTED |
| `cancellationReason` | `/pix/payments/{paymentId}` | GET, PATCH 200 | com CANC: CANCELADO_PENDENCIA, CANCELADO_AGENDAMENTO, CANCELADO_MULTIPLAS_ALCADAS |
| `cancelledFrom` | idem | GET, PATCH 200 | com CANC: INICIADORA, DETENTORA |
| `errorCodes` | todos | **422** | primeiro `.errors[].code` |
| `webhookInteractionId` | `/consents/{consentId}` | GET sem erro | `x-webhook-interaction-id`, se o GET foi disparado por webhook |
| `consentId` | todos | POST /consents: sem erro; pagamentos: todos | |
| `companyProfileInfo`, `personType`, `dropReason` | `/consents` | POST, todos | |

A tabela atribui `paymentDate` a SWEEPING e AUTOMATIC, tipos que não saem de `purpose` na v5. A base não explica a sobreposição.

## Jornada Sem Redirecionamento (enrollments v2)
Fonte: mesma pasta, `conhecimento/docs/pcm/regras-de-obrigatoriedade-additi-1212121089/iniciacao-de-pagamentos-sem-redirecionamento.md` (v1.1.2)

| Campo | Endpoint | HTTP | Valores / regra |
|---|---|---|---|
| `enrollmentId` | POST `/enrollments`, `/recurring-consents/{recurringConsentId}/authorise` | 2xx | |
| `enrollmentId` | POST `/fido-registration`, `/fido-sign-options`, `/risk-signals`, `/consents/{consentId}/authorise` | todos | |
| `authenticatorAttachment` | `/fido-registration` | todos | platform, cross-platform; sem valor, enviar string vazia |
| `platform`, `rp` | `/fido-registration-options`, `/fido-sign-options` | todos | platform: ANDROID, BROWSER, CROSS_PLATFORM, IOS |
| `consentId` **ou** `recurringConsentId` | `/fido-sign-options`, `/authorise` | sem erro | mutuamente excludentes em `/fido-sign-options` |
| `nfcPayment` | `/consents/{consentId}/authorise` | todos | true, false; do header `x-bcb-nfc` |
| `journeyIsLinked`, `journeyLinkId` | `/enrollments`, `/{enrollmentId}` | POST, GET, todos | `journeyLinkId` só se vinculada |
| `status` | idem | 2xx | AWAITING_RISK_SIGNALS, AWAITING_ACCOUNT_HOLDER_VALIDATION, AWAITING_ENROLLMENT, AUTHORISED, REVOKED, REJECTED |
| `rejectionReasonCode` | `/{enrollmentId}` GET, PATCH | sem erro | REJEITADO_* |
| `revocationReasonCode` | `/{enrollmentId}` | GET 200, PATCH todos | REVOGADO_FALHA_INFRAESTRUTURA, REVOGADO_MANUALMENTE, REVOGADO_OUTRO, REVOGADO_SEGURANCA_INTERNA, REVOGADO_VALIDADE_EXPIRADA |
| `cancelledFrom` | `/{enrollmentId}` GET | 2xx | com REVOKED: INICIADORA, DETENTORA |
| `errorCodes` | todos | 422 | |
| `personType` | `/enrollments`, `/{enrollmentId}` (POST, GET) | 2xx | PF, PJ, PESSOA_NATURAL, PESSOA_JURIDICA |
| `companyProfileInfo`, `dropReason` | POST `/enrollments` | todos | |

## Pagamentos Automáticos v2
Fonte: mesma pasta, `conhecimento/docs/pcm/regras-de-obrigatoriedade-additi-1212121089/pagamentos-automaticos-regras-de-obrigatorie.md` (v1.1.3)

Só quando `paymentType` = AUTOMATIC (Pix Automático), em `/recurring-consents`, POST (todos) e GET/PATCH (sem erro):

| Campo | Regra |
|---|---|
| `amountType` | `FIXO` se enviado `fixedAmount`; senão `VARIAVEL` |
| `hasMinimumAmount` | TRUE se houver `minimumVariableAmount`, senão FALSE |
| `isFirstPayment` | TRUE se houver `firstPayment`, senão FALSE |
| `isRetryAccepted` | true, false; de `automatic.isRetryAccepted` |
| `interval` | SEMANAL, MENSAL, TRIMESTRAL, SEMESTRAL, ANUAL |
| `referenceStartDate` | 2xx |

Demais campos (`tokenId`, `companyProfileInfo` e `dropReason` estão em Campos comuns):

| Campo | Onde | HTTP | Valores / regra |
|---|---|---|---|
| `paymentType` | consentimentos e pagamentos | POST todos; GET/PATCH sem erro | AUTOMATIC, SWEEPING e demais do domínio |
| `recurringConsentId` | `/recurring-consents` (POST), `/pix/recurring-payments/{recurringPaymentId}`: sem erro; `/recurring-consents/{recurringConsentId}`, `/pix/recurring-payments`, `/retry`: todos | | substitui o `consentId` |
| `recurringPaymentId` | pagamentos e `/retry` | sem erro | |
| `originalRecurringPaymentId` | obrigatório em `/retry`; também em `/pix/recurring-payments` e `/{recurringPaymentId}` | POST `/retry` e GET: sem erro; POST `/pix/recurring-payments` e PATCH: todos | nos GET e PATCH, "só deve ser enviada se retornado no response da API"; fora do `/retry`, preenchido quando `paymentType` for AUTOMATIC |
| `recurringPaymentDate` | POST `/pix/recurring-payments` | 201 | `.data.date` |
| `paymentReference` | pagamentos | POST/PATCH todos; GET sem erro | obrigatório no Pix Automático |
| `localInstrument` | pagamentos | POST todos; PATCH sem erro | DICT, INIC, MANU, AUTO. Pix Automático: só AUTO com `paymentReference` diferente de "zero", só MANU com "zero" (pagamento inicial avulso). Transferências Inteligentes: só MANU, DICT e INIC |
| `paymentList` | GET `/pix/recurring-payments` | 200 | itens com `paymentId`, `recurringConsentId`, `statusUpdateDateTime`, `status`, `rejectionReasonCode`, `rejectionReasonDetail` |
| `authorisationFlowIntent` / `authorisationFlow` | consentimentos / pagamentos | todos | CIBA_FLOW, FIDO_FLOW, HYBRID_FLOW |
| `status` | todos | 2xx | consentimento inclui REVOKED |
| `rejectedBy` | `/{recurringConsentId}` (GET, PATCH) | sem erro | com RJCT ou REJECTED: DETENTORA, INICIADORA, USUARIO |
| `rejectedFrom` | idem | sem erro | com RJCT ou REJECTED: DETENTORA, INICIADORA |
| `rejectionReasonCode` | consentimentos e pagamentos | sem erro | com RJCT ou REJECTED |
| `revocationReasonCode` | | POST/GET todos; PATCH sem erro | com REVOKED: NAO_INFORMADO, REVOGADO_RECEBEDOR, REVOGADO_USUARIO |
| `cancellationReason` | pagamentos | 2xx | com CANC ou PATCH: CANCELADO_AGENDAMENTO, CANCELADO_PENDENCIA |
| `errorCodes` | | 422 | |
| `personType` | `/recurring-consents`, `/{recurringConsentId}` (POST, GET, PATCH) | 2xx | PF, PJ, PESSOA_NATURAL, PESSOA_JURIDICA |
| `cancelledFrom` | `/pix/recurring-payments`, `/{recurringPaymentId}` (POST, GET, PATCH) | 2xx | com CANC: DETENTORA, INICIADORA |
| `rejectionReasonDetail` | `/recurring-consents`, `/{recurringConsentId}` (POST, GET, PATCH) | sem erro | com RJCT ou REJECTED |
| `revocationReasonDetail` | consentimentos e pagamentos | POST/GET todos; PATCH sem erro | com REVOKED |
| `journeyIsLinked`, `journeyLinkId` | `/recurring-consents` | POST, GET, todos | |

## Segurança
Fonte: `conhecimento/docs/pcm/especificacoes-por-dominio-segur/regras-de-obrigatoriedade-additionalinfo-sg.md` (v1.0.3)

| Campo | Endpoint | HTTP | Regra |
|---|---|---|---|
| `grantType` | `/token` | todos | AUTHORIZATION_CODE, REFRESH_TOKEN, CLIENT_CREDENTIALS |
| `consentId` ou `enrollmentId` | `/token` | sem erro | só com AUTHORIZATION_CODE ou REFRESH_TOKEN |
| `tokenId` | `/token` | 200 | |
| `webhookEnable` | `/register` (POST, PUT), `/register/{clientId}` (PUT) | todos | string TRUE se houver item em `webhook_uris`, senão FALSE |

## Dados Abertos
Só `clientIp` (reportado pelo SERVER). Fonte: `conhecimento/docs/pcm/especificacoes-por-dominio-dados/regras-de-obrigatoriedade-additionalinfo-da.md`.
