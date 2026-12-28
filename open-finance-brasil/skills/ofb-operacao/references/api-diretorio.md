# APIs do Diretório

Caminhos relativos à raiz do plugin. `API` = `conhecimento/docs/diretrizes-tecnicas-e-operacionais/guia-de-operacao-do-diretorio-central/etapas-operacionais/api-s-do-diretorio`.

## Públicas (sem autenticação) (`API/23.-apis-do-diretorio-boas-praticas.md`)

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

Sandbox: inserir `.sandbox` antes de `.directory`. Os JWKS de software em sandbox aparecem no guia com `/application.jwks/` no meio do caminho (`{organisationId}/application.jwks/{softwarestatementId}/transport.jwks`); teste antes de fixar no código. Confirme também o host exato do keystore no `jwks_uri`.

## Autenticadas (mTLS)

1. Descobrir em `https://auth.directory.openbankingbrasil.org.br/.well-known/openid-configuration` (sandbox: `https://auth.sandbox.directory.openbankingbrasil.org.br/.well-known/openid-configuration`).
2. `POST` no endpoint de token, `application/x-www-form-urlencoded`, com BRCAC do software statement: `client_id`, `grant_type=client_credentials`, `scope=directory:software` (`API/17.-obtendo-um-token-de-acesso-para-as-apis-do-diretorio-2.md`).
3. Chamar com `Authorization: Bearer`.

| Recurso | Retorna |
|---|---|
| `/organisations` | organizações |
| `/organisations/{organisationId}` | uma organização |
| `/organisations/{organisationId}/authorisationservers` | AS da organização |
| `/organisations/{organisationId}/softwarestatements` | software statements |
| `/organisations/{organisationId}/softwarestatements/{softwarestatementId}/assertion` | SSA (JWT) |

**Host**: `matls-auth[.sandbox].directory...` nos guias 18 a 21; `matls-api[.sandbox].directory...` no guia 23. Divergência não resolvida pela base. Exemplos com `openfinance.ae` são de outro ecossistema.

## Boas práticas (guia 23)

- Comece por `/participants`; só use as autenticadas para o que falta nele.
- Respeite `Cache-Control: public, max-age=900`. Buscar em todo request é erro de desenho.
- Trate rate limit com backoff exponencial; reutilize conexões mTLS (pool).
- Mantenha cópia local para sobreviver à queda do Diretório.
- JWKS de participantes: atualizar em falha de validação (*Update on error*) ou por evento (*Update on Webhook*) (`conhecimento/docs/diretrizes-tecnicas-e-operacionais/guia-de-boas-praticas.md`).

## Eventos do Diretório (`API/16.-configurando-eventos-de-notificacao-no-diretorio-2.md`)

Preencher `Notification Webhook Endpoint` no AS -> o Diretório envia um evento com `SubscribeURL` -> confirmar acessando essa URL -> passar a receber mudanças. O guia usa webhook.site como exemplo: não use serviço de terceiros com dados reais.

## Lista de participantes: campos

Ficha: `conhecimento/specs/participants-1.0.0.md`. Página: `conhecimento/docs/especificacoes-de-integracao/apis-do-diretorio/lista-de-participantes.md` (2022-10-27).
- Status da organização: `Active`, `Pending`, `Withdrawn`.
- A página grafa `APIFamilyTipe`; a especificação usa `ApiFamilyType`. Vale a especificação.
- Chave de cruzamento: `AuthorisationServerId`, nunca o nome da marca.
