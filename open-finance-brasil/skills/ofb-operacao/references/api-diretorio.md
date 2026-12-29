# APIs do Diretório

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo).

## Públicas (sem autenticação) (`conhecimento/docs/ops/api-s-do-diretorio/23.-apis-do-diretorio-boas-praticas.md`)

| Conteúdo | Produção |
|---|---|
| Participantes, AS ativos, APIs e endpoints | `https://data.directory.openbankingbrasil.org.br/participants` |
| Papéis | `https://data.directory.openbankingbrasil.org.br/roles` |
| Notas de versão | `https://data.directory.openbankingbrasil.org.br/release-notes` |
| Family types | `https://web.directory.openbankingbrasil.org.br/config/apiresources` |
| Chaves do próprio Diretório | `https://keystore.directory.openbankingbrasil.org.br` |
| JWKS da organização | `https://web.directory.openbankingbrasil.org.br/{organisationId}/application.jwks` |
| JWKS de transporte do software | `https://web.directory.openbankingbrasil.org.br/{organisationId}/{softwarestatementId}/transport.jwks` |
| JWKS de aplicação do software | `https://web.directory.openbankingbrasil.org.br/{organisationId}/{softwarestatementId}/application.jwks` |
| Status do serviço | `https://status.directory.openbankingbrasil.org.br/` |

Sandbox: inserir `.sandbox` antes de `.directory`. Os JWKS de software em sandbox aparecem no guia com `/application.jwks/` no meio do caminho (`{organisationId}/application.jwks/{softwarestatementId}/transport.jwks`).

## Autenticadas (mTLS)

1. Descobrir em `https://auth.directory.openbankingbrasil.org.br/.well-known/openid-configuration` (sandbox: `https://auth.sandbox.directory.openbankingbrasil.org.br/.well-known/openid-configuration`).
2. `POST` no endpoint de token, `application/x-www-form-urlencoded`, com BRCAC do software statement: `client_id`, `grant_type=client_credentials`, `scope=directory:software` (`conhecimento/docs/ops/api-s-do-diretorio/17.-obtendo-um-token-de-acesso-para-as-apis.md`).
3. Chamar com `Authorization: Bearer`.

| Recurso | Retorna |
|---|---|
| `/organisations` | organizações |
| `/organisations/{organisationId}` | uma organização |
| `/organisations/{organisationId}/authorisationservers` | AS da organização |
| `/organisations/{organisationId}/softwarestatements` | software statements |
| `/organisations/{organisationId}/softwarestatements/{softwarestatementId}/assertion` | SSA (JWT) |

**Host**: `matls-auth[.sandbox].directory...` nos guias 18 a 21 (2025-05-03); `matls-api[.sandbox].directory...` no guia 23 (2025-05-03), no guia de certificação (2024-08-14, exemplo de sandbox) e no guia do usuário para receptoras e iniciadoras (2023-12-15, exemplo de produção). A base não diz qual prevalece.

**`openfinance.ae`** aparece no guia 23 nos endpoints de token (`https://matls-auth.directory.openfinance.ae/token`) e nas URLs do host da API (`https://matls-api.directory.openfinance.ae`). A mesma página dá `https://matls-api.directory.openbankingbrasil.org.br/{endpoint}` como URL base das APIs protegidas.

## Boas práticas (guia 23)

- Comece por `/participants`; só use as autenticadas para o que falta nele.
- `Cache-Control: public, max-age=900`: os participantes "**DEVEM** respeitar as diretivas de cache-control e implementar cache local com base no valor de max-age". Solicitações muito acima do esperado podem ser bloqueadas (rate-limit).
- Para cumprir a limitação de taxa, "espera-se que os participantes utilizem mecanismos de cache local ou proxies organizacionais".
- Backoff exponencial para tentar de novo solicitações que falharam; conexões mTLS persistentes ou pooling.
- JWKS de participantes: atualizar em falha de validação (*Update on error*) ou por evento (*Update on Webhook*) (`conhecimento/docs/ops/diretrizes-tecnicas-e-operaciona/guia-de-boas-praticas.md`).

## Eventos do Diretório (`conhecimento/docs/ops/api-s-do-diretorio/16.-configurando-eventos-de-notificacao-no-d.md`)

Preencher `Notification Webhook Endpoint` no AS -> o Diretório envia um evento com `SubscribeURL` -> confirmar acessando essa URL -> passar a receber mudanças. O guia usa o webhook.site no passo a passo; a URL gerada "poderá ser utilizada para testar e depurar Webhooks e solicitações HTTP".

## Lista de participantes: campos

Ficha: `conhecimento/specs/participants-1.0.0.md`. Página: `conhecimento/docs/integ/apis-do-diretorio/lista-de-participantes.md` (2022-10-27).
- Status da organização: `Active`, `Pending`, `Withdrawn`.
- A página (2022-10-27) grafa `APIFamilyTipe`; a especificação (1.0.0) usa `ApiFamilyType`. A página remete à especificação do arquivo de participantes.
- Chave forte: o guia 09 recomenda o `AuthorisationServerId`; nome e descrição "não devem ser utilizados para esse fim".
