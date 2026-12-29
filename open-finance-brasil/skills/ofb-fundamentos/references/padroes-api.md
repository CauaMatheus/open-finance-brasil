# Padrões transversais das APIs

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo).

## URI (`conhecimento/docs/apis/padroes/estrutura-da-uri.md`, 2022-10-27)

`<host>/open-banking/<api>/<versão>/<recurso>`, ex.: `<host>/open-banking/channels/v1/electronic-channels`.
- `<versão>` é `v` + major. Minor e patch não aparecem na URI.
- O segmento é `open-banking`, com hífen, "uma string constante". O guia de certificação (`conhecimento/docs/cert/certificacao-de-conformidade/guia-de-certificacao-de-conformidade.md`, 2024-08-14) traz exemplos com `/openbanking/`.

## Cabeçalhos de requisição (`conhecimento/docs/apis/padroes/cabecalhos-http.md`, 2025-09-25)

| Cabeçalho | Obrigatório na página geral | Regra |
|---|---|---|
| `Authorization` | Sim | credenciais conforme o recurso |
| `Content-Type` | Não | obrigatório em POST e PUT; não é preciso rejeitar GET com esse header |
| `Accept` | Não | padrão `application/json`; valor não suportado -> 406 |
| `Accept-Encoding` | Não | gzip; orientação aplicada a Dados Abertos |
| `If-Modified-Since` | Não | RFC 7232 |
| `x-fapi-auth-date` | Condicional | último login do usuário na receptora |
| `x-fapi-customer-ip-address` | Condicional | IP do usuário, se logado na receptora |
| `x-fapi-interaction-id` | Não (ver nota) | UUID RFC4122, devolvido igual na resposta |
| `x-idempotency-key` | Condicional | suporte à idempotência |
| `x-customer-user-agent` | Condicional | user agent do usuário |
| `x-webhook-interaction-id` | Sim | um por tentativa de notificação (contexto de webhook) |

**Nota sobre `x-fapi-interaction-id`**: os documentos divergem. A página geral (2025-09-25) diz "Não" obrigatório. Os parâmetros em `conhecimento/openapi/accounts/2.5.1.yaml` (página de 2026-07-10), `conhecimento/openapi/payments/5.0.0.yaml` (2026-05-05) e `conhecimento/openapi/consents/3.4.0.yaml` (2026-11-26) têm `required: true`. A base não diz qual prevalece. O texto de accounts 2.5.1: "Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400."

## Cabeçalhos de resposta

| Cabeçalho | Obrigatório | Regra |
|---|---|---|
| `Content-Type` | Sim | `application/json` por padrão |
| `x-v` | Sim | versão completa implementada, ex. `1.0.2` |
| `Retry-After` | Não | segundos; deve estar presente no 429 |
| `x-fapi-interaction-id` | Não (ver nota acima) | mesmo valor recebido |
| `x-rate-limit`, `x-rate-limit-remaining`, `x-rate-limit-time` | Condicional | limite, restante e tempo até reset |
| `Content-Encoding`, `Last-Modified` | Não | |
| `x-webhook-interaction-id` | Sim | contexto de webhook |

## Códigos HTTP por método (`conhecimento/docs/apis/padroes/codigos-de-resposta-http.md`, 2024-03-05)

| Código | POST | GET | DELETE | PATCH | Observação |
|---|---|---|---|---|---|
| 200 | Sim | Sim | Não | Sim | em POST, só se não alterar recurso |
| 201 | Sim | Não | Não | Não | criou recurso |
| 202 | Sim | Sim | Não | Não | webhook e consulta da API Recursos |
| 204 | Não | Não | Sim | Não | exclusão concluída |
| 304 | Não | Sim | Não | Não | |
| 400, 401, 403, 404, 405, 406, 429, 500, 503, 504 | Sim | Sim | Sim | Sim | |
| 410 | Sim | Sim | Sim | Não | |
| 415 | Sim | Não | Não | Não | |
| 422 | Sim | Sim | Não | Sim | regra de negócio, com payload de erro |

Lista sem registros: 200 com lista vazia, se `data` é array e o mínimo definido no Swagger for zero.

## Payload (`conhecimento/docs/apis/padroes/convencoes-de-payload.md`, 2023-11-28)

- Requisição: `data`, e `meta` opcional.
- Sucesso: `data` e `links` obrigatórios, `meta` opcional; `links.self` sempre.
- Erro: `errors[]` com `code`, `title`, `detail`; `meta` opcional.
- Nomes em lowerCamelCase, em inglês; arrays no plural. Hífen só em extensões.

## Paginação (`conhecimento/docs/apis/padroes/paginacao.md`, 2025-09-25)

| Regra | Valor |
|---|---|
| Padrões | `page` 1, `page-size` 25 (também quando nulo ou não preenchido) |
| Máximo | 1000, salvo a API especificar outro |
| Teto próprio da transmissora | permitido; responde com o próprio limite, sem erro |
| Mínimo em Dados Cadastrais e Transacionais | 25, exceto página única e última página |
| `meta.totalRecords`, `meta.totalPages` | obrigatórios; `totalPages` 0 sem registros |
| `page` maior que o total | 422 `PAGE_NOT_FOUND`, exceto na primeira página |

- **Ajuste de offset**: pedida a 2ª página de 1000 a uma instituição com teto 800, ela devolve os itens 801 a 1600.
- **Mínimo**: pedidos 5 por página com 47 registros, devolve 25 na primeira e 22 na segunda.
- `first`: obrigatório se não for a primeira. `last`: obrigatório se não for a última **e** se o endpoint especificar o campo. `prev`/`next`: só quando existem.
- Filtros e paginação são independentes.
- `PAGE_NOT_FOUND` não aparece em nenhum YAML da base; vem só desta página geral.

## Tipos (`conhecimento/docs/apis/padroes/tipos-de-dados-comuns.md`, 2025-09-25)

| Tipo | Regra |
|---|---|
| AmountString | string; 1 a 16 dígitos antes do ponto, mínimo 2 depois; pode ser negativa; sem separador de milhar |
| RateString | 100% = 1; até 16 dígitos antes e 16 depois do ponto |
| CurrencyString | ISO-4217 |
| DateString | `AAAA-MM-DD`, **horário de Brasília UTC-3** |
| DateTimeString | `AAAA-MM-DDTHH:MM:SSZ`, **UTC** |
| DateTimeMillesecond | `AAAA-MM-DDTHH:MM:SS.sssZ`, UTC |
| TimeStampMillesecond | int64, milissegundos desde 1970-01-01 UTC |
| TimeString | hora com UTC, ex. `00:39:57Z` |
| DurationString | ISO-8601 |
| Enum | maiúsculas, `_` no lugar de espaço, sem acento, artigo ou preposição |
| CountryCode / IbgeCode | alpha3 / 7 dígitos |

## Obrigatoriedade (`conhecimento/docs/apis/padroes/obrigatoriedade-de-campos.md`, 2023-11-28)

Duas dimensões: regulatória (IN nº 371, de 10/04/2023) e técnica (IN nº 306, de 19/09/2022).

| Índice | Regulatório | Swagger | Cenário | Enviar? |
|---|---|---|---|---|
| 1 | Obrigatório | Obrigatório | | Sim |
| 2 | Obrigatório | Condicional | condição atendida | Sim |
| 3 | Obrigatório | Condicional | condição não atendida | Não |
| 4 | Obrigatório | Opcional | faz sentido no contexto | Sim |
| 5 | Obrigatório | Opcional | não faz sentido | Não |
| 6 | Opcional | Obrigatório | | Sim |
| 7 | Opcional | Condicional | condição atendida | A critério da instituição |
| 8 | Opcional | Condicional | condição não atendida | Não |
| 9 | Opcional | Opcional | faz sentido no contexto | A critério da instituição |
| 10 | Opcional | Opcional | não faz sentido | Não |

- Vetado enviar null, string vazia, "NA" ou valor fora do domínio. Nas Fases 1 e 4A, durante a transição: omitido equivale a `null`, mas string vazia não; campo obrigatório que a instituição não possui recebe "NA", exceto ENUM, sempre preenchido com valor válido.
- Sem o dado obrigatório e sem poder omiti-lo pelas regras de obrigatoriedade técnica (índices 1 e 4): a instituição deverá abrir chamado no Service Desk, para que o grupo técnico analise e recomende a ação a ser adotada.
- Qualquer divergência das regras das especificações deve ser comunicada ao ecossistema e ao regulador, e a instituição estabelece um plano de ação para regularizar.
- O atributo aparece grafado `x-regulatory-required` e `x-regulatoryrequired` na mesma página; nos YAML da base a grafia é sempre `x-regulatory-required`. Nas versões mais recentes, ele aparece em consents, resources, channels 2.1.0, capitalization-bonds, insurances, pension e `opendata-*`; acquiring-services, exchange e investments não o têm.

## IDs de recurso (`conhecimento/docs/apis/padroes/formacao-e-estabilidade-do-id.md`, 2023-08-14)

- Opaco: não pode ser combinação de outros campos nem permitir extrair conteúdo sensível.
- String de até 100 caracteres, RFC 2141 seção 2.1; sem dado pessoal.
- Único no contexto da API; estável e imutável "independente da data de consulta e do consentimento". Pode haver exceções, documentadas no Swagger das APIs.
- Muda se mudar a identificação natural do recurso (banco, agência, conta).
- Nome específico (`accountId`), nunca `id`.

## Extensibilidade (`conhecimento/docs/apis/padroes/extensibilidade.md`, 2022-10-27)

`<PID>` é o prefixo de 4 letras do participante; Caixa = `CAIX`.

| O que estender | Forma |
|---|---|
| Nova API | `<host>/open-banking/<PID>/<api>/<versão>/<recurso>` |
| Novo endpoint em API existente | `<PID>-recurso`, só no recurso mais à direita |
| Campo ou query param | prefixo `<PID>-`; em requisição, sempre opcional |
| Versão da extensão | header `x-<PID>-v` |

Campos existentes não devem ser modificados, o que inclui adicionar opções em Enum. Um campo obrigatório não deve se tornar opcional como resultado de uma extensão.
