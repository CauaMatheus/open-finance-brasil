# Renovação, histórico, revogação e motivos de rejeição

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Fontes: `conhecimento/specs/consents-3.4.0.md` (3.4.0), `conhecimento/docs/dc/documentacao-negocial-api-de-con-2122743821/documento-de-requisito-do-produto-prd-api-de.md`, `conhecimento/docs/dc/documentacao-tecnica-api-consent/orientacoes-dc-consentimento.md` e `conhecimento/docs/dc/documentacao-tecnica-api-consent/maquina-de-estados-api-consentimento.md` (2026-11-26).

## POST /consents/{consentId}/extends
- Token **`authorization_code`** com `openid consent:<consentId>`; não `client_credentials`.
- Corpo: `loggedUser`, `businessEntity` (se PJ) e `expirationDateTime` (omitir se indeterminado).
- `x-fapi-customer-ip-address` e `x-customer-user-agent` são obrigatórios aqui.
- Sucesso: **201**. Não muda permissions, escopos nem o consentId.
- A autorização original é reaproveitada e o refresh token continua válido.
- `businessEntity` deve ser o mesmo CNPJ do original (RF-REN-007).

| Verificação | Falha |
|---|---|
| Token ou documento inválido | 401 ou 403, antes de qualquer 422 |
| Status diferente de `AUTHORISED` | 422 `ESTADO_CONSENTIMENTO_INVALIDO` |
| Exige múltiplas aprovações | 422 `DEPENDE_MULTIPLA_ALCADA` |
| Nova data no passado, menor ou igual à expiração atual, ou acima do limite máximo (ex.: superior a 1 ano quando não for prazo indeterminado) | 422 `DATA_EXPIRACAO_INVALIDA` |

A base não dá código próprio para CNPJ divergente ou operador sem permissão: o PRD diz "retorna erro e bloqueia" e, para documento inválido, 401/403.

### Quem pode renovar
| Caso | Swagger 3.4.0 | PRD 3.4.0 |
|---|---|---|
| PF | Só quem criou | Mesmo operador do aprovador original |
| PJ, mesmo operador, sem alçada | Sem redirecionar | Sem novo fluxo |
| PJ, outro operador | Permitido se tiver permissão | **Novo fluxo** por hybrid ou CIBA (RF-REN-004 e 006) |
| PJ com múltiplas alçadas | 422; criar novo consentimento | Novo fluxo por hybrid ou CIBA |

Swagger e PRD têm a mesma data (2026-11-26). O Guia de UX v26 para PJ (2026-11-13, `conhecimento/docs/ux/v.26.00.00-compartilhamento-de-d-2219247848/v.26.00.00-gestao-de-compartilhamento-de-dad.md`) diz "Não oferecer renovação simplificada quando o operador solicitante for diferente do operador aprovador original do consentimento" (REQ.DC-33000). A base não diz qual prevalece.

O mesmo guia descreve também a "renovação padrão", com nova confirmação na transmissora: "Caso o consentimento prévio esteja ativo, renová-lo implica revogar o consentimento existente para criar um novo em seu lugar".

### Prazo indeterminado
- Desde a 3.0.0: não enviar `expirationDateTime`.
- Na 2.2.0: `2300-01-01T00:00:00Z`. Trate esse valor em consentimentos antigos e exiba como indeterminado.

## GET /consents/{consentId}/extensions
Histórico das renovações, com token `client_credentials`, em ordem decrescente de `requestDateTime`. Cada item traz `previousExpirationDateTime`, a nova `expirationDateTime`, `loggedUser`, `xFapiCustomerIpAddress` e `xCustomerUserAgent`.

## DELETE /consents/{consentId}
- Token `client_credentials`. Sucesso: **204**, consentimento em `REJECTED`.
- Já rejeitado: 422 `CONSENTIMENTO_EM_STATUS_REJEITADO`.
- Transmissora: revogar refresh tokens e, quando aplicável, access tokens; chamadas seguintes recebem 401. Exceção na jornada otimizada: só se ambos os consentimentos forem revogados (`ofb-seguranca`).
- Titular pode revogar em qualquer canal digital das duas instituições.
- Manter trilha de auditoria: quem, quando e canal (RF-REV-006).

## Motivos de rejeição
| `reason.code` | Uso |
|---|---|
| `CONSENT_EXPIRED` | Não autorizado dentro do prazo |
| `CUSTOMER_MANUALLY_REJECTED` | Cliente recusou antes de autorizar |
| `CUSTOMER_MANUALLY_REVOKED` | Cliente revogou depois de autorizar |
| `CONSENT_MAX_DATE_REACHED` | Chegou à data de validade |
| `CONSENT_TECHNICAL_ISSUE` | Problema técnico impede o uso pela receptora, ex.: falha na troca do AuthCode pelo AccessToken no hybrid flow |
| `INTERNAL_SECURITY_REASON` | Segurança/política interna; inclui menor sem permissão do responsável, com `rejectedBy` `ASPSP` |
| `CONSENT_MISSING_INFORMATION` | CIBA PJ sem o nome do solicitante; novo na 3.4.0 |

`rejectedBy`: `USER`, `ASPSP` (transmissora) ou `TPP` (receptora). `additionalInformation` é opcional, com até 140 caracteres.
