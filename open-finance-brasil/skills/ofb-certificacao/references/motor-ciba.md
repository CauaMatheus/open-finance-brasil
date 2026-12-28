# Motor de conformidade CIBA

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Fonte: `conhecimento/docs/cert/certificacao-de-conformidade/guia-de-uso-do-motor-de-conformidade-ciba.md` (2026-08-13).

**Situação**: o guia descreve uma etapa **preparatória** ("A certificação será conduzida posteriormente na versão estável do motor"). Depois dele vieram informes de que a base só tem o título: errata de padronização dos testes FAPI-CIBA (27/10/2026), pagamento (04/11/2026), novos planos para o marco de 100% (19/11/2026) e motor estável com orientações de certificação (18/12/2026). Peça o conteúdo desses informes antes de executar a certificação oficial.

## Ambientes

| Uso | URL |
|---|---|
| Desenvolvimento (referência no guia) | `https://review-app-dev-branch-26.certification.openid.net` |
| Oficial de certificação | `https://www.certification.openid.net` |

Na data do guia, OP só podia ser testado com **cliente estático**; cliente dinâmico viria depois.

## Criar o plano

Create a new test -> Open Finance Brazil -> perfil (OP ou Relying Party) -> CIBA -> Configure this plan -> ecossistema "BR - Open Finance Brazil" (modo Guided) -> papel. Para RP, o plano é `FAPI-CIBA`. Configuração por aba Form ou JSON; dá para partir da configuração do FAPI1 Advanced.

## `alias` e `description`

- `alias` é **único**: dois planos com o mesmo alias não rodam ao mesmo tempo.
- Em OP, o alias entra na URL de notificação: `https://review-app-dev-branch-26.certification.openid.net/test/a/CIBA-Conformance-Test/<alias>`. O DCR/DCM precisa ter sido feito prevendo essa URL.
- `description` fora do padrão impede comprovar o cumprimento dos marcos.

| Perfil | Padrão no texto | Exemplo do próprio guia |
|---|---|---|
| OP | `OFB-<organizationId>-<Descrição>` | `OFB-14c057d6-17bb-11ec-9621-0242ac130002 Testes CIBA` (espaço, não hífen) |
| RP | `OFB-<organizationId>-CIBA-RP-<Descrição>` | `OFB-14c057d6-17bb-11ec-9621-0242ac130002 Testes CIBA RP` |

As tabelas-resumo dizem só `OFB-<organizationId>`. Texto e exemplo divergem; houve errata sobre padronização em 27/10/2026. Confirme nela; na falta, siga o texto normativo com hífens.

## OP: campos

| Campo | Obrig. | Conteúdo |
|---|---|---|
| `alias`, `description`, `publish` | sim | identificação e visibilidade |
| `server.discoveryUrl` | sim | well-known com os atributos de CIBA |
| `client1.client_id`, `client2.client_id` | sim | dois software statements, dois registros DCR |
| `client1.scope`, `client2.scope` | sim | no mínimo `openid consents resources` |
| `client1.jwks`, `client2.jwks` | sim | chaves privadas BRSEAL e de criptografia do client, com `kid` |
| `client1.organization_jwks`, `client2.organization_jwks` | sim | idem, da organização |
| `client1.mtls_cert`, `client1.mtls_key` (e `client2`) | sim | BRCAC e chave privada |
| `client1.mtls_ca`, `client2.mtls_ca` | não | cadeia do BRCAC |
| `client2.acr_value` | sim | `urn:brasil:openbanking:loa2` ou `urn:brasil:openbanking:loa3` |
| `resourceUrl` | sim | ex. `https://seu-op.exemplo.com/open-banking/resources/v3/resources` |
| `consentUrl` | sim | ex. `https://seu-op.exemplo.com/open-banking/consents/v3/consents` |
| `brazilCpf` | sim | 11 dígitos; cliente PF ou operador PJ |
| `brazilCnpj` | sim | 14 dígitos; preenchido em teste PJ |
| `directory.keystore_base` | sim | `https://keystore.sandbox.directory.openbankingbrasil.org.br` |

## RP: campos

| Campo | Obrig. | Conteúdo |
|---|---|---|
| `alias`, `description`, `publish` | sim | |
| `client.client_id` | sim | já registrado no OP |
| `client.backchannel_client_notification_endpoint` | sim | URL que recebe a notificação CIBA; o guia o chama de "o campo mais importante" |
| `client.jwks` | sim | chaves **públicas** do client |
| `client.mtls_cert` | sim | BRCAC do client, parte pública |
| `server.jwks` | sim | chaves da organização (ver abaixo) |
| `directory.keystore_base` | sim | igual ao de OP |

**Contradição em `server.jwks`**: a tabela diz chaves **privadas**; o detalhamento diz chaves **públicas**. A base não resolve. Pergunte pelo Service Desk antes de colar chave privada.

## Cuidados

- Use só chaves geradas pelo PKI do Diretório de **sandbox**; nunca de produção.
- Consents e Resources nos exemplos estão em v3; os informes combinam o motor com Consents v3.3.1 (28/08/2026), v3.4.0-rc.1 (18/09/2026) e v3.4.0 (18/12/2026).

## Ao relatar problema

Instituição e `organizationId`, perfil (OP ou RP), nome do plano e do teste, data e hora, URL pública do log, resultado esperado e observado.
