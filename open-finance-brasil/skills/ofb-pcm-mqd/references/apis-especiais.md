# APIs da PCM fora do reporte privado padrão

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Rotas conforme `conhecimento/specs/pcm-3.9.3.md`.

| Domínio | Rota | Quem reporta | Pareia? |
|---|---|---|---|
| Dados Abertos | `POST /report-api/v1/opendata/report` | SERVER | não (`SINGLE`) |
| Hybrid Flow | `POST /report-api/v2/hybrid-flow/...` | CLIENT e SERVER, etapas distintas | não usa fapiInteractionId |
| CIBA | `POST /report-api/v2/ciba/...` (6 rotas) | CLIENT e SERVER, etapas distintas | não usa fapiInteractionId |
| Estados de Pagamento | `POST /report-api/v1/payments/status` | detentora | não; cruza com Pagamentos |
| Estoque de Consentimentos | `POST /report-api/v1/consents/stock` | receptora e transmissora | não |
| Portabilidade de Crédito | `POST /report-api/v1/credit-portabilities/client` e `/server` | proponente e credora | sim |
| Segurança | `POST /report-api/v1/private/report/` com `/token`, `/register` | CLIENT | não |

Instituição-mãe que reporta por uma filha informa o `organisationId` da **filha** (Hybrid Flow e CIBA).

## Hybrid Flow v2
Fonte: `conhecimento/docs/pcm/especificacoes-por-dominio-hybri/campos-obrigatorios-e-opcionais-hf.md` (v1.0.2)

| Ordem | Rota | Campos específicos |
|---|---|---|
| 1 | `client/redirect-to-server` | `clientOrgId`, `uriAuthorizationEndpoint` |
| 2 | `server/redirect-target` | `serverOrgId`, `type`: AWAITING_HANDOFF, AWAITING_USER_AUTH, AWAITING_REDIRECT_TO_APP; sem `platform` |
| 3 | `server/authenticated` | `serverOrgId` |
| 4 | `server/redirect-to-client` | `serverOrgId`, `type`: AUTHORISED, REJECTED; `uri_callback` |
| 5a | `client/redirect-target-without-errors` | `clientOrgId` |
| 5b | `client/redirect-target-with-errors` | `clientOrgId`, `error` |

- Em todas: `consentId`, `os` (ANDROID, IOS, LINUX, MACOS, OTHER, UNIX, WINDOWS), `osVersion`, `timestamp`. `platform` (APP, BROWSER) em todas menos `redirect-target`.
- `uri_callback` e `uriAuthorizationEndpoint`: de 11 a 200 caracteres. Trunque em 200.
- `uriAuthorizationEndpoint` consta como não obrigatório na tabela de campos, mas a regra de descarte tem "campo uriAuthorizationEndpoint ausente" e a validação passou a cobri-lo em 03/11/2026. Envie sempre.
- `timestamp` no futuro é descartado (`Timestamp is in the future`).

## CIBA
Fontes: `conhecimento/docs/pcm/documentacoes-auxiliares/reportes-ciba-na-pcm-guia-de-implementacao.md` (2026-12-24), `conhecimento/docs/pcm/especificacoes-por-dominio-ciba/campos-obrigatorios-e-opcionais-ciba.md` (v1.0.2), `conhecimento/specs/pcm-3.9.3.md`

Todas são `POST /report-api/v2/ciba/<rota>`, com corpo em **array** (até 5.000 itens; a 3.9.3 não declara o limite em `client/bc-authorize`). Respostas: 200, 207, 400, 401, 403, 406, 413, 415, 429, 500. A base não confirma de forma expressa a ingestão em produção: ver SKILL.md, seção 1.

| Rota | Quem | Evento |
|---|---|---|
| `client/bc-authorize` | receptora | iniciou a autenticação; leva `loginHint` (= `consentId`) |
| `server/bc-authorize` | transmissora | recebeu a solicitação |
| `server/notification` | transmissora | notificou o cliente ou aprovador; **um reporte por notificação** |
| `server/approval` | transmissora | decisão; `consentWasApproved` TRUE ou FALSE |
| `server/cb` | transmissora | enviou o PING |
| `client/cb` | receptora | recebeu o PING |

- `authReqId` é obrigatório se não houver `error`; em `notification` e `approval`, sempre.
- `httpMethod` e `statusCode` só em `bc-authorize` e `cb`.
- Sem notificação disparada: não reporte `notification`; em `approval`, `notificationTimeStamp` recebe o mesmo valor de `timestamp`.
- O PING não traz o desfecho; ele só é conhecido na troca do `auth_req_id` em `/token`.
- `os`, `osVersion` e `platform`: não obrigatórios para CLIENT nem SERVER, no guia (desde 24/12/2026; antes dizia "Sim" para o CLIENT) e na tabela v1.0.2. A página de regras de descarte ainda lista "campo ausente" para os três. Por segurança, envie quando tiver o dado (recomendação, não regra) e respeite o enum.
- No reporte de consentimento da mesma jornada, `authorisationFlowIntent` = `CIBA`.
- `clientOrgId` só nas rotas `client/*`; `serverOrgId` só nas `server/*`.
- `correlationId` é opcional (até 100 caracteres) e volta na resposta. A 3.9.3 não o declara em `server/cb`.
- Não confunda com o protocolo: `/bc-authorize` real fica no autorizador da transmissora.

Onde a OpenAPI 3.9.3 (página de 2026-11-18) diverge da wiki CIBA (2026-12-22, prevalece):

| Campo | OpenAPI 3.9.3 | Wiki |
|---|---|---|
| `authReqId` | obrigatório só em `notification` e `approval`; ausente do schema de `server/bc-authorize` | obrigatório também nas demais rotas, `server/bc-authorize` inclusive, se não houver `error` |
| `error` | sempre opcional | obrigatório se não houver `authReqId` |
| `loginHint` | obrigatório em `client/bc-authorize` **e** `server/bc-authorize` | só CLIENT, em `client/bc-authorize` |
| `os`, `osVersion`, `platform` | opcionais, declarados nas 6 rotas | não se aplicam a `notification` e `approval` |

Em `server/bc-authorize` as fontes não se conciliam (`loginHint` exigido por uma, `authReqId` pela outra). A base não diz se propriedade extra é descartada nessa rota: teste no sandbox.

## Estados de Pagamento
Fontes: `conhecimento/docs/pcm/especificacoes-por-dominio-estad/` (`conhecimento/docs/pcm/especificacoes-por-dominio-estad/campos-obrigatorios-e-opcionais-ep.md`, `conhecimento/docs/pcm/especificacoes-por-dominio-estad/regras-de-descarte-ep.md`, `regras-de-validacao-ep/`)

Campos: `eventDateTime` (UTC-0), `consentId`, `clientOrgId` (a iniciadora), `paymentId`, `paymentStatus`, `paymentType`, `statusReasonCode`.

- `paymentStatus`: ACSC, RJCT, CANC, SCHD. Só estados finais e o agendamento.
- `paymentType`: IMMEDIATE, RECURRENT, SWEEPING, AUTOMATIC, SCHEDULED, WITHDRAW, CHANGE. A OpenAPI 3.9.3 ainda não lista os dois últimos, embora as release notes da 2026D os deem como incluídos no Swagger.
- `statusReasonCode` é obrigatório com RJCT ou CANC.
- Até 60 `paymentId` por `consentId`.
- Descartes: mais de 7 dias, mais de 5 minutos no futuro, propriedade fora do contrato.

Cruzamento com Pagamentos (`conhecimento/docs/pcm/regras-de-validacao-ep/comportamento-e-qualidade-pagamentos-x-estad.md`, v1.0.2): chave `serverOrgId + paymentId + clientOrgId` (Pagamentos) com `orgId + paymentId + clientOrgId` (Estados). Geram ticket:

| Crítica | Causa |
|---|---|
| paymentId ou recurringPaymentId não encontrado | a detentora não reportou o estado |
| `paymentType` diferente | tipos divergentes entre os dois reportes |
| último estado inconsistente | ACSC, RJCT ou CANC diferente do último status em Pagamentos |
| motivo não informado | RJCT ou CANC sem motivo |
| ausência de SCHD | SCHEDULED ou RECURRENT, não rejeitado nem cancelado, sem estado SCHD |

O `paymentId` do lado Pagamentos sai do `paymentList` ou do `recurringPaymentId`.

## Estoque de Consentimentos
Fontes: `conhecimento/docs/pcm/especificacoes-por-dominio-conse/` (`conhecimento/docs/pcm/especificacoes-por-dominio-conse/estoque-de-consentimentos-ativos.md`, `conhecimento/docs/pcm/especificacoes-por-dominio-conse/campos-obrigatorios-e-opcionais-co.md`, `conhecimento/docs/pcm/especificacoes-por-dominio-conse/regras-de-validacao-co.md`)

- Corpo: `date` (YYYY-MM-DD), `orgId`, `role` (CLIENT, SERVER), `scope` (`DADOS`), `consentsStockList` com itens `clientOrgId`, `serverOrgId`, `totalActiveConsents`; opcionais `totalCustomerPF`, `totalCustomerPJ`.
- Envio **diário**, até 08h00 do dia seguinte. Quem atua nos dois papéis envia os dois.
- Reenvio em 24 horas com as mesmas quantidades é duplicata: vale o primeiro. Com números diferentes, atualiza.
- Validação: PF + PJ não pode passar do total de ativos; as organizações precisam existir; em conglomerado, `clientOrgId` (role CLIENT) ou `serverOrgId` (role SERVER) deve ser a organização reportadora.
- A PCM também abre ticket para quem **nunca** reportou o estoque.
- Sem consentimentos: a página orienta lista vazia; a OpenAPI 3.9.3 mantém `minItems=1` em `consentsStockList`. Confirme no sandbox.

## Portabilidade de Crédito
Fontes: `conhecimento/docs/pcm/especificacoes-por-dominio-porta/` (`conhecimento/docs/pcm/especificacoes-por-dominio-porta/campos-obrigatorios-e-opcionais-pc.md` v1.0.9, `conhecimento/docs/pcm/especificacoes-por-dominio-porta/funcionalidade-e-campos-pc.md`, `conhecimento/docs/pcm/especificacoes-por-dominio-porta/regras-de-descarte-pc.md`)

- Não usa `additionalInfo`: os campos de negócio ficam na raiz do item.
- `creditPortabilityStatus`: RECEIVED, PENDING, ACCEPTED_SETTLEMENT_IN_PROGRESS, ACCEPTED_SETTLEMENT_COMPLETED, PAYMENT_ISSUE, PORTABILITY_COMPLETED, REJECTED, CANCELLED. No GET por id, dos dois lados, sem erro.
- `rejectedBy`: CREDORA, PROPONENTE, USUARIO. `rejectedBy` e `rejectionReason` só com REJECTED ou CANCELLED (desde a 2026C). A OpenAPI 3.9.3 já segue isso em `rejectedBy`, mas em `rejectionReason` ainda cita PAYMENT_ISSUE, como `conhecimento/docs/pcm/especificacoes-por-dominio-porta/funcionalidade-e-campos-pc.md`.
- `errorCode` (singular): só CLIENT, em 4xx e 5xx. Não é a regra do 422 de Pagamentos.
- `consentId`: nos POST de `/portabilities` e em `portability-eligibility`, sem erro.
- `creationDateTime` só CLIENT.
- `timestamp`: descarte acima de 7 dias ou de 5 minutos no futuro.

## Dados Abertos
Fonte: `conhecimento/docs/pcm/especificacoes-por-dominio-dados/campos-obrigatorios-e-opcionais-da.md`
- Só o SERVER reporta. Campos: `additionalInfo`, `endpoint`, `httpMethod` (GET), `processTimespan`, `statusCode`, `timestamp`.
- Descartado se levar `role`, `correlationId`, `fapiInteractionId`, `clientOrgId`, `serverOrgId`, `clientSSId` ou `endpointUriPrefix` (`conhecimento/docs/pcm/especificacoes-por-dominio-dados/regras-de-descarte-da.md`).
- `additionalInfo.clientIp` obrigatório.

## Segurança
Fonte: `conhecimento/docs/pcm/especificacoes-por-dominio-segur/campos-obrigatorios-e-opcionais-sg.md`
- Só o CLIENT reporta `/token` e `/register`.
- `fapiInteractionId` é opcional nesse domínio, mas a regra de descarte o exige com status 408 e 500.
