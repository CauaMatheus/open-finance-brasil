# FAPI-BR 2.2.1: Authorization Server, cliente, tokens e assinatura

Caminhos relativos à raiz do plugin. Fonte principal, salvo indicação: `conhecimento/docs/seguranca/perfil-de-seguranca-do-open-finance-brasil/fapi-financial-grade-api-security-profile/fapi-br-v2.2.1-open-finance-brasil-financial/pt-open-finance-brasil-financial-grade-api-security-profile-v2.2.1.md` (2.2.1, atualizado em 2026-07-29).

## Configuração do well-known
| Metadado | Valor esperado | Base |
|---|---|---|
| `token_endpoint_auth_methods_supported` | `private_key_jwt` | §5.1.1 |
| `require_pushed_authorization_requests` | `true` | §5.1.2; valor literal em `conhecimento/docs/seguranca/perfil-de-seguranca-do-open-finance-brasil/fapi-financial-grade-api-security-profile/historico-de-especificacoes-fapi/fapi-br-v2.0.0-open-finance-brasil-financial/periodo-de-convivencia-fapi-br-2.0-fapi-unico.md` §4.2 |
| `pushed_authorization_request_endpoint` | obrigatório | idem |
| `response_types_supported` | `code id_token` | §5.1.12 |
| `response_modes_supported` | `fragment` | §5.1.21 |
| `subject_types_supported` | `public` | §5.1.20 |
| PKCE | exigido | §5.1.19 |
| `acr_values_supported` | `urn:brasil:openbanking:loa2` (deve), `urn:brasil:openbanking:loa3` (deveria) | §5.1.5 e 5.1.6 |
| `userinfo_endpoint` | obrigatório | §5.1.7 |
| `mtls_endpoint_aliases` | opcional para token, registration, userinfo e PAR; se houver CIBA, anunciar nele o `backchannel_authentication_endpoint` | `conhecimento/docs/seguranca/perfil-de-seguranca-do-open-finance-brasil/dcr-dynamic-client-registration/dcr-br-v2.1.0-open-financebrasil-dynamic-clie/pt-open-finance-brasil-dynamic-client-registration-v2.1.0.md` §6.1 |

Os nomes de metadados da coluna 1 são os do Discovery; o texto da FAPI-BR descreve a regra, nem sempre o nome do campo.
Anuncie só os modos em que a instituição se certificou e recuse requisições fora deles (§5.1.15 e 5.1.16). Se o AS atende outros serviços, não exponha métodos não certificados no ambiente Open Finance (§5.1.14).

### Escopos que a role DADOS sempre declara (§5.1.3)
`invoice-financings`, `financings`, `loans`, `unarranged-accounts-overdraft`, `bank-fixed-incomes`, `credit-fixed-incomes`, `variable-incomes`, `treasure-titles`, `funds`, `exchanges`. Os demais (ex.: `accounts`, `payments`) só se houver o produto.

## acr e nível de autenticação (§5.1.1.1)
- LoA2: um único fator. LoA3: múltiplos fatores.
- Compartilhamento de dados: o AS **deveria** adotar no mínimo LoA2.
- Iniciação de pagamento ou contratação de serviço/produto: **deveria** adotar LoA3 ou superior.
- Subir o nível é decisão da transmissora/detentora. O cliente não fixa valor de `acr` (§5.2.5), então não pode exigir LoA3.
- O mesmo fator duas vezes não é MFA.

## ID token
- Criptografado sempre: callback e /token (§5.1.1).
- `sub`: identificador nunca transferido nem alterado para o usuário dentro da emissora (§5.1.2). Análise de 2023 em `conhecimento/docs/seguranca/perfil-de-seguranca-do-open-finance-brasil/v1.0-analise-requisitos-de-criptografia-id-token.md`, que também recomenda desabilitar `id_token_hint`.
- Claims CPF e CNPJ: removidas no FAPI-BR 2.0 (`conhecimento/docs/seguranca/perfil-de-seguranca-do-open-finance-brasil/fapi-financial-grade-api-security-profile/historico-de-especificacoes-fapi/fapi-br-v2.0.0-open-finance-brasil-financial/periodo-de-convivencia-fapi-br-2.0-fapi-unico.md` §4, item 4). A 2.2.1 não as reintroduz.

## Tokens
| Item | Regra |
|---|---|
| Access token | 300 a 900 segundos |
| Refresh token | JWT ou opaco, sem prazo de validade, sem rotação; validade não inferior à do consentimento |
| Emissão de refresh | Só com consentimento ativo e válido; nunca em `CONSUMED` |
| Revogação | Ao apagar o consentimento; na jornada otimizada, só quando ambos forem revogados |
| Cliente | Deve, sempre que possível, revogar e parar de usar tokens de consentimento excluído, e excluir consentimentos expirados (§8.2) |

Qual token usar em cada operação da API Consents: ver a skill `ofb-consentimento`.

## Assinatura de mensagens JWS (§6.1)
Aplica-se às APIs cuja documentação exige assinatura.

| Elemento | Requisição | Resposta |
|---|---|---|
| `aud` | endpoint acionado | organisationId do cliente |
| `iss` | organisationId do emissor | organisationId do emissor |
| `jti` | UUID v4 | UUID v4 |
| `iat` | NumericDate, +/- 60 segundos | idem |

Cabeçalho JOSE: `alg` PS256, `kid`, `typ` JWT. Serialização compacta. `Content-Type: application/jwt`.

Validação no recebedor:
1. Obter as chaves **no JWKS da instituição no Diretório**. Não confiar em chave vinda na mensagem.
2. Achar o `kid`, validar PS256.
3. Conferir `iss`, `aud`, `iat` e unicidade do `jti` por clientId em 86.400 segundos.
4. Assinatura inválida: 400 com `code` `BAD_SIGNATURE`. `jti` repetido: 403.
5. Se quem falha é a resposta recebida pelo cliente: registrar e notificar o provedor do recurso.

Passos de validação por lado (transmissor e receptor) e *cert rescan* do Diretório: `conhecimento/docs/seguranca/perfil-de-seguranca-do-open-finance-brasil/dcr-dynamic-client-registration/dcr-br-v2.1.0-open-financebrasil-dynamic-clie/pt-open-finance-brasil-dynamic-client-registration-v2.1.0.md` §9.4.

A página `conhecimento/docs/seguranca/assinaturas/v1.0-assinaturas.md` é de 2023 e remete a certificados e FAPI antigos: prefira o §6.1.

## Checagens de identidade na autorização (§8.1)
Todas terminam em `access_denied` (RFC6749, 4.1.2.1):
- CPF autenticado diferente do `loggedUser`.
- `businessEntity` ausente e credencial ou conta PJ.
- CNPJ da conta diferente do `businessEntity`.

**Atenção ao CIBA PJ:** o PRD do CIBA permite aprovador diferente do solicitante em PJ (`conhecimento/docs/especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/dc-regras-de-negocios-para-ciba-no-compartilh/documentacao-negocial/requisito-do-produto-prd-ciba.md` §6.1). A FAPI-BR 2.2.1 não abre exceção ao item 8 (CPF igual ao `loggedUser`) e a base não explica como conciliar. O PRD é mais novo (2026-11-26) e específico; confirme no CIBA 2.1.0 estável.

## App-to-app e Android
- Deep links: Universal Links (iOS) e App Links (Android), na ida e na volta; sem app instalado, cai na página web mobile (`conhecimento/docs/seguranca/redirecionamento-app-to-app/v1.0-redirecionamento-app-to-app.md`).
- Em Android com Chrome, a pré-validação do link consome o `request_uri`. Contorno do cliente em `conhecimento/docs/diretrizes-tecnicas-e-operacionais/solucao-de-contorno-de-hybrid-flow-em-navegadores-no-android.md` (2025-03-13); a página remete a um vídeo de demonstração que não está na base.
- Correção definitiva no AS: uso único no ponto de autorização (item 23, incluído na 2.2.0).

## Evolução
| Versão | Mudança |
|---|---|
| 2.2.1 | Nota: renovação com subconjunto de escopos não reduz a base do refresh_token |
| 2.2.0 | Item 23: uso único do `request_uri` no ponto de autorização |
| 2.1.0 | Reestruturação e regras da jornada otimizada |
| 2.0.0 | Perfil único: `private_key_jwt` + PAR, PKCE, id_token criptografado, sem claims CPF/CNPJ |

Convivência 1.0/2.0 terminou em 2024. As datas divergem entre páginas: 14/04/2024 em `conhecimento/docs/seguranca/perfil-de-seguranca-do-open-finance-brasil/fapi-financial-grade-api-security-profile/historico-de-especificacoes-fapi/fapi-br-v2.0.0-open-finance-brasil-financial/periodo-de-convivencia-fapi-br-2.0-fapi-unico.md` e 21/05/2024 em `conhecimento/docs/seguranca/visao-geral/v2.0-visao-geral.md`. Só tem valor histórico.
