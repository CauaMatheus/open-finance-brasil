# OpenAPI da PCM: da 3.9.0 para a 3.9.3

Fontes: `conhecimento/openapi/pcm/3.9.0.yaml`, `conhecimento/openapi/pcm/3.9.3.yaml` e as fichas `conhecimento/specs/pcm-3.9.0.md`, `conhecimento/specs/pcm-3.9.3.md`. Comparação feita entre os dois YAML. `conhecimento/docs/pcm/especificacoes-por-dominio/` e `conhecimento/docs/pcm/plataforma-de-coleta-de-metricas/` como no SKILL.md.

Origem da 3.9.3: link da página `conhecimento/docs/pcm/documentacao-da-api-pcm/informacoes-tecnicas-pcm-telemetria-v3.9.3.md` (branch `feature/correct-paths`).

## Rotas e respostas
- **Novas (6)**: `POST /report-api/v2/ciba/` + `client/bc-authorize`, `server/bc-authorize`, `server/notification`, `server/approval`, `server/cb`, `client/cb`. Campos em `apis-especiais.md`.
- **Caminho trocado**: `GET /report-api/v1/private/report/{fapiInteractonId}` virou `/report-api/v1/private/report/8b74b673-272c-48ce-8967-fd34ca85a45a`, e o parâmetro de path sumiu.
- **Códigos de resposta** das rotas que já existiam: iguais. 207 e 400 têm a mesma descrição.

## Obrigatoriedade e tipos

| Campo | 3.9.0 | 3.9.3 |
|---|---|---|
| `fapiInteractionId` (SERVER) | em `required` | fora de `required`; a descrição ainda o exige quando recebido ou gerado |
| `fapiInteractionId` (CLIENT) | fora de `required` | igual; a descrição agora o exige também em 408 e 5xx recebidos |
| `processTimespan` | `integer` | `number`, exemplo `120.000001`; a descrição não mudou |
| `statusCode` | sem regra | explica o 408 com 15 segundos ou mais |
| `companyProfileInfo` | `naturezaJurídica` | `naturezaJuridica` (`^\d{4}$`); `porteEmpresa` ganhou `^\d{2}$` |
| `consentId`, `enrollmentId`, `recurringConsentId`, `journeyLinkId` | sem padrão | padrão de URN |
| `recurringPaymentId`, `originalRecurringPaymentId`, `paymentId` de `payments/status` | sem padrão | `^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` |
| `timestamp` de Hybrid Flow e Dados Abertos | sem padrão | padrão de data e hora com `Z` ou deslocamento |

Também mudaram: `clientOrgId` de `payments/status` perdeu o padrão de UUID (mantém `format: uuid`), e a descrição de `serverOrgId` em `credit-portabilities/server` foi trocada pela de `fapiInteractionId`. Em `credit-portabilities/client`, a descrição de `fapiInteractionId` dispensava o envio quando ele não estivesse disponível, "por exemplo, em respostas com status 5xx, ou em chamadas que terminaram por timeout"; na 3.9.3 é "OBRIGATÓRIO em todos os cenários onde o x-fapi-interaction-id foi gerado", incluindo 4xx, 408 e 5xx recebidas. As demais descrições de `additionalInfo` ganharam regras de preenchimento, já cobertas em `additionalinfo-por-api.md`.

## Enums de additionalInfo

| Campo | Mudança na 3.9.3 |
|---|---|
| `localInstrument` | entram APDN e APES |
| `dropReason` | entra CREDENTIAL_UNAVAILABLE |
| `authorisationFlowIntent` | entra CIBA; `'CIBA_FLOW '` perde o espaço final |
| `authorisationFlow` | ganha enum: CIBA_FLOW, FIDO_FLOW, HYBRID_FLOW |
| `rejectedBy` | `NICIADORA` corrigido para INICIADORA; entram USER, TPP, ASPSP |
| `personType` | ganha enum: PF, PJ, PESSOA_NATURAL, PESSOA_JURÍDICA |
| `platform` | ganha enum: ANDROID, BROWSER, CROSS_PLATFORM, IOS |
| `interval` | ganha enum: SEMANAL, MENSAL, TRIMESTRAL, SEMESTRAL, ANUAL |
| `journeyIsLinked` | ganha enum `true`, `false` |
| `isRetryAccepted` | ganha enum `TRUE`, `FALSE` |

## Onde a 3.9.3 ainda diverge da wiki
Página da OpenAPI 3.9.3: 2026-11-18. Wiki: release notes (2026-11-19) e páginas de domínio, com a data de cada uma na tabela. A base não diz qual prevalece. Para `additionalInfo`, o próprio YAML diz: "As regras de preenchimento estão na documentação funcional".

| Ponto | OpenAPI 3.9.3 | Wiki |
|---|---|---|
| `isRetryAccepted`, `nfcPayment` | `TRUE`, `FALSE` | `true`, `false` (2026-12-09; 2026-12-08) |
| `journeyIsLinked` | enum em minúsculas, texto `FALSE` | `true`, `false` (2026-12-09; 2026-12-08) |
| `payments/status`, `paymentType` | sem WITHDRAW e CHANGE | com WITHDRAW e CHANGE (2026-11-17) |
| `errorCodes` | 4XX ou 5XX | tabelas de obrigatoriedade de Pagamentos: só 422, primeiro item (2026-12-09); release notes: ver SKILL.md, Armadilhas |
| `dropReason` no SERVER | falha técnica = NO_CREDENTIAL | falha técnica = CREDENTIAL_UNAVAILABLE (2026-11-17) |
| `processTimespan` no CLIENT | até o "primeiro byte" | regra de preenchimento: até o último byte; definição do campo: "primeiro byte" (2026-11-18) |

## Enums com defeito no YAML 3.9.3
As release notes da 2026C dizem que foram corrigidos, mas este arquivo ainda os traz:
- `' NONE'` em `dropReason` (CLIENT) e `'NO_CREDENTIAL, NONE'` como um só valor em `dropReason` (SERVER)
- `' FIDO_FLOW'` em `authorisationFlow`
- `'PAIRED '` na resposta 207 de `client/redirect-to-server` e `server/authenticated` (Hybrid Flow)
- `PESSOA_JURÍDICA` com acento em `personType`; o valor correto é PESSOA_JURIDICA
