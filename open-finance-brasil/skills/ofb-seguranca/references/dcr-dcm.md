# DCR-BR / DCM-BR 2.1.0

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Fonte, salvo indicação: `conhecimento/docs/seg/dcr-br-v2.1.0-open-financebrasil/pt-open-finance-brasil-dynamic-client-regist.md` (2.1.0, 2026-11-26). Texto normativo em inglês: `conhecimento/docs/seg/dcr-br-v2.1.0-open-financebrasil/en-open-finance-brasil-dynamic-client-regist.md`.
Mudança da 2.0.0 para a 2.1.0: `credit-portability` entrou na role DADOS; na página atual, CONTA também lista `payments`, `recurring-payments` e `nrp-consents` (na página da 2.0.0, só `openid`).

## POST /register: checagens do AS
Os números entre parênteses são os itens do documento.

- Conexão mTLS com certificado ICP-Brasil (produção) ou do Diretório (sandbox) (§7.1.1, §9.3.1.1).
- `software_statement` presente, PS256, assinado pelo Diretório (§7.1.2, §9.3.1.2). JWKS do emissor (§9.2):
  - Produção: `https://keystore.directory.openbankingbrasil.org.br/openbanking.jwks`
  - Sandbox: `https://keystore.sandbox.directory.openbankingbrasil.org.br/openbanking.jwks`
- `iat` do SSA há no máximo **5 minutos** (§7.1.3).
- SSA da mesma organização do certificado (§9.3.1.3) e `UID` do certificado = `software_id` do SSA (§7.1.12).
- `software_statement_roles` com a role ativa (§7.2).
- `jwks` por valor ausente; `jwks_uri` = `software_jwks_uri`, com chave `use: "enc"` (§7.1.4 e 7.1.5).
- `redirect_uris` igual ou subconjunto de `software_redirect_uris` (§7.1.6).
- Escopos compatíveis com as roles (§7.1.9).
- `webhook_uris` **exatamente igual** a `software_api_webhook_uris` (§7.1.16).
- Software Statement ainda sem registro (§9.3.1.4).
- Emitir `registration_access_token` (§9.3.1.5).

Conflito entre payload e SSA: o SSA tem precedência (§7.1.10).

### webhook_uris
- Diferente do SSA: HTTP 400, `error` = `invalid_webhook_uris`, `error_description` = "The content of the webhook_uris field differs from what was registered in the software_statement observed through the JWS field's software_api_webhook_uris."
- Não declarado: webhook desativado para aquele cliente (§7.1.17).

## Escopos por role (§7.2)
| Role | Escopos |
|---|---|
| DADOS | openid, accounts, credit-cards-accounts, consents, customers, invoice-financings, financings, loans, unarranged-accounts-overdraft, resources, credit-fixed-incomes, exchanges, bank-fixed-incomes, variable-incomes, treasure-titles, funds, credit-portability |
| PAGTO | openid, payments, recurring-payments, nrp-consents |
| CONTA | openid, payments, recurring-payments, nrp-consents |
| CCORR | openid |

Escopo omitido no pedido: conceder o conjunto completo das roles do SSA (§7.1.1, item 3).

## DCM (§9.3.2)
`Authorization: Bearer <registration_access_token>` em todos.

| Método | Checagens do POST que se repetem (itens do §9.3.1) |
|---|---|
| GET /register | 1 e 5 |
| PUT /register | 1, 2, 3 e 5 |
| DELETE /register | 1 |

- `registration_access_token` **não rotaciona** (§6.1.7). Na manutenção, o AS deve validar "a presença e a correspondência do header Bearer Authorization" com esse token (§9.3.2, item 1). O perfil não descreve recuperação do token.
- Webhook: cadastrar a URI base no Diretório, no campo "API Webhook", e em `webhook_uris` no DCR/DCM. As notificações devem começar "em até 10 minutos após a execução do DCR/DCM" (`conhecimento/docs/webhook/informacoes-gerais-webhook-v1.3/registro-do-webhook-webhook-v1.3.0.md`, 2026-01-12).
- O informe de 28/03/2024 alerta para riscos do DELETE em clientes OAuth (`conhecimento/docs/geral/comunicados-eventos-tecnicos/repositorio-de-informes.md`; só o título está na base).

## Clientes CIBA
Campos adicionais e recusas em `references/ciba-perfil.md`: `backchannel_token_delivery_mode: ping`, `backchannel_client_notification_endpoint`, `backchannel_authentication_request_signing_alg`.

## Certificados e DN
- Comparar DN com `distinguishedNameMatch` da RFC4517 (§7.1.13) e aceitar todos os AttributeType do padrão de certificados (§7.1.11).
- Certificado de assinatura revogado ou inativo: o Diretório o detecta no *cert rescan*, a cada hora, e move a chave para o Inactive Keystore (§9.4). O SSA traz `software_jwks_inactive_uri` e `software_jwks_transport_inactive_uri`.

## Cuidados com o texto
- O exemplo do §9.1 (2.1.0, 2026-11-26) usa `/reg`, `implicit` e `require_pushed_authorization_requests: false`, e avisa que "inclui vários campos opcionais, alguns dos quais podem não ser aplicáveis a algumas implantações". A FAPI-BR 2.2.1 (2026-07-29, §5.1, item 2) exige PAR. A base não diz qual prevalece.
- O documento ainda referencia "Financial-grade API 1.0"; o Prefácio da FAPI-BR 2.2.1 lista o DCR 2.1.0 como parte do Perfil de Segurança do Open Finance Brasil.
- Alteração sistêmica exige recertificar FAPI e DCR na OIDF (§7.1.15). Ver `ofb-certificacao`.
- Vários registros para o mesmo Software Statement: o guia do usuário da transmissora (2023-12-15, §1.2) diz que o AS "que atenda mais de uma marca deve aceitar mais de um cadastro (criação de client_ids) para um mesmo *software statement*" (`conhecimento/docs/seg/instituicao-transmissora/pt-guia-do-usuario-para-entidades-transmisso.md`). O DCR 2.1.0 (2026-11-26, §9.3.1, item 4) diz que "não devem ser permitidos múltiplos cadastros DCR para o mesmo Software Statement". A base não diz qual prevalece.
