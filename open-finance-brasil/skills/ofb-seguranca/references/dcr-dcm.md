# DCR-BR / DCM-BR 2.1.0

Caminhos relativos à raiz do plugin. Fonte, salvo indicação: `conhecimento/docs/seguranca/perfil-de-seguranca-do-open-finance-brasil/dcr-dynamic-client-registration/dcr-br-v2.1.0-open-financebrasil-dynamic-clie/pt-open-finance-brasil-dynamic-client-registration-v2.1.0.md` (2.1.0, 2026-11-26). Texto normativo em inglês: `conhecimento/docs/seguranca/perfil-de-seguranca-do-open-finance-brasil/dcr-dynamic-client-registration/dcr-br-v2.1.0-open-financebrasil-dynamic-clie/en-open-finance-brasil-dynamic-client-registration-v2.1.0.md`.
Mudança da 2.0.0 para a 2.1.0: `credit-portability` entrou na role DADOS; na página atual, CONTA também lista `payments`, `recurring-payments` e `nrp-consents` (na página da 2.0.0, só `openid`).

## POST /register: checagens do AS
Ordem sugerida; os números são os itens do documento.

1. Conexão mTLS com certificado ICP-Brasil (produção) ou do Diretório (sandbox) (§7.1.1, §9.3.1.1).
2. `software_statement` presente, PS256, assinado pelo Diretório (§7.1.2, §9.3.1.2). JWKS do emissor (§9.2):
   - Produção: `https://keystore.directory.openbankingbrasil.org.br/openbanking.jwks`
   - Sandbox: `https://keystore.sandbox.directory.openbankingbrasil.org.br/openbanking.jwks`
3. `iat` do SSA há no máximo **5 minutos** (§7.1.3).
4. SSA da mesma organização do certificado (§9.3.1.3) e `UID` do certificado = `software_id` do SSA (§7.1.12).
5. `software_statement_roles` com a role ativa (§7.2).
6. `jwks` por valor ausente; `jwks_uri` = `software_jwks_uri`, com chave `use: "enc"` (§7.1.4 e 7.1.5).
7. `redirect_uris` igual ou subconjunto de `software_redirect_uris` (§7.1.6).
8. Escopos compatíveis com as roles (§7.1.9).
9. `webhook_uris` **exatamente igual** a `software_api_webhook_uris` (§7.1.16).
10. Software Statement ainda sem registro (§9.3.1.4).
11. Emitir `registration_access_token` (§9.3.1.5).

Conflito entre payload e SSA: o SSA tem precedência (§7.1.10).

### webhook_uris
- Diferente do SSA: HTTP 400, `error` = `invalid_webhook_uris`, `error_description` = "The content of the webhook_uris field differs from what was registered in the software_statement observed through the JWS field's software_api_webhook_uris."
- Não declarado: webhook desativado para aquele cliente (§7.1.17). Causa comum de "não recebo webhook".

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

| Método | Checagens do POST que se repetem |
|---|---|
| GET /register | 1 e 5 |
| PUT /register | 1, 2, 3 e 5 |
| DELETE /register | 1 |

- `registration_access_token` **não rotaciona** (§6.1.7). Perder o token impede a manutenção; a base não descreve recuperação no perfil.
- Nova role, novo escopo ou webhook: atualizar o Software Statement no Diretório, gerar SSA novo e fazer PUT.
- O informe de 28/03/2024 alerta para riscos do DELETE em clientes OAuth (`conhecimento/docs/comunicados-eventos-tecnicos/repositorio-de-informes.md`; só o título está na base).

## Clientes CIBA
Campos adicionais e recusas em `references/ciba-perfil.md`: `backchannel_token_delivery_mode: ping`, `backchannel_client_notification_endpoint`, `backchannel_authentication_request_signing_alg`.

## Certificados e DN
- Comparar DN com `distinguishedNameMatch` da RFC4517 (§7.1.13) e aceitar todos os AttributeType do padrão de certificados (§7.1.11).
- Certificado de assinatura revogado ou inativo: o Diretório o detecta no *cert rescan*, a cada hora, e move a chave para o Inactive Keystore (§9.4). O SSA traz `software_jwks_inactive_uri` e `software_jwks_transport_inactive_uri`.

## Cuidados com o texto
- O exemplo do §9.1 usa `/reg`, `implicit` e `require_pushed_authorization_requests: false`: não copie. A FAPI-BR 2.2.1 exige PAR.
- O documento ainda referencia "Financial-grade API 1.0"; para o perfil atual, use a FAPI-BR 2.2.1.
- Alteração sistêmica exige recertificar FAPI e DCR na OIDF (§7.1.15). Ver `ofb-certificacao`.
- AS que atende várias marcas deve aceitar mais de um client_id por software statement (`conhecimento/docs/seguranca/guia-do-usuario/v1.0-guia-do-usuario/instituicao-transmissora/pt-guia-do-usuario-para-entidades-transmissoras-de-dados-aspsp.md` §1.2, 2023). Isso conflita com o §9.3.1.4 da 2.1.0 (2026), que prevalece por ser mais novo; se a instituição tem várias marcas num AS, confirme com o GT Segurança.
