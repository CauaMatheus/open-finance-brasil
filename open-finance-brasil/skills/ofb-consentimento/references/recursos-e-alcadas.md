# API Resources 3.1.0 e múltiplas alçadas

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Fontes: `conhecimento/specs/resources-3.1.0.md` (3.1.0), `conhecimento/docs/dc/dc-api-recursos/orientacoes-dc-recursos.md` (2024-01-31, escrita para a v3) e `conhecimento/docs/dc/documentacao-negocial-api-de-rec/documento-de-requisito-do-produto-prd-api-de.md` (2026-09-11).

## GET /resources
- Permission `RESOURCES_READ`; scopes `openid`, `consent:<consentId>` e `resources`; só com consentimento `AUTHORISED`.
- `page-size` de 25 a 1000, padrão 25; valor menor é tratado como 25. Só a última página pode ter menos de 25.
- `resourceId` é o mesmo id da API de produto (`accountId`, `creditCardAccountId`, `contractId`, `investmentId`, `operationId`), persistente para o par transmissora/receptora e titular (RN-02).

`type`: `ACCOUNT`, `CREDIT_CARD_ACCOUNT`, `LOAN`, `FINANCING`, `UNARRANGED_ACCOUNT_OVERDRAFT`, `INVOICE_FINANCING`, `BANK_FIXED_INCOME`, `CREDIT_FIXED_INCOME`, `VARIABLE_INCOME`, `TREASURE_TITLE`, `FUND`, `EXCHANGE`.

Dados cadastrais não têm `type`: não espere recurso para `customers`.

## Status
| Status | Uso |
|---|---|
| `AVAILABLE` | Em plena utilização |
| `TEMPORARILY_UNAVAILABLE` | Bloqueio temporário, ex.: suspeita de fraude |
| `UNAVAILABLE` | Encerrado, migrado, bloqueio definitivo ou negado pelo aprovador |
| `PENDING_AUTHORISATION` | Falta alçada; só estado inicial |

- `UNAVAILABLE` há mais de 3 meses pode ser expurgado da lista.
- Só Fundos e Renda Variável voltam de `UNAVAILABLE`.
- O status combina consentimento e disponibilidade (ADR-003): recurso bloqueado pode coexistir com consentimento `AUTHORISED`.

## 202, polling e lista vazia
| Resposta | Significado |
|---|---|
| 202, corpo vazio | Lista em montagem, até **5 minutos** após a criação do consentimento |
| 504 `RETRY_EXCEDIDO` | Passou do limite; `title` "Retry exponencial excedido." |
| 200 com `data: []` | Nenhum recurso. É sucesso, não erro |

É recomendado que a receptora implemente um retry **exponencial**. Em 5xx persistente, recomenda-se consultar a API Comum (Discovery) antes de nova tentativa. Em 403 numa API de produto, recomenda-se avaliar o JSON do corpo; em erro nas APIs de produto, consultar `/resources`.

Recomenda-se consultar `/resources` logo após identificar que o consentimento está autorizado e periodicamente. Ela também pode ser utilizada quando recursos que existiam não aparecem mais na listagem do produto.

## Múltiplas alçadas em PJ
São **duas camadas** distintas:

| Camada | Objeto | Quem | Prazo |
|---|---|---|---|
| 1 | Consentimento | Aprovador; via CIBA, o primeiro basta para `AUTHORISED` | 24 horas (PRD; ver divergência de 60 minutos no SKILL.md) |
| 2 | Cada recurso | Operador(es) de dados | até **15 dias** (RN-04) |

- Recurso nasce `PENDING_AUTHORISATION` e só vira `AVAILABLE` após a **última** assinatura.
- Prazo vencido: o recurso passa a "um estado de indisponibilidade" (RN-04). O texto não nomeia o status.
- Recurso negado: `UNAVAILABLE`, com o consentimento ainda `AUTHORISED`.
- Cada recurso é independente: parte pode estar `AVAILABLE` e parte pendente.
- Transmissora notifica os operadores de dados em até 5 minutos após a aprovação do consentimento (`conhecimento/docs/dc/documentacao-negocial-api-de-con-2122743821/documento-de-requisito-do-produto-prd-api-de.md` §3.1.2).
- Não se aplica a PF, PJ de sócio único nem MEI.
- Número de aprovadores e níveis: definição da transmissora com a cliente PJ. A identificação dos aprovadores deve ficar visível aos operadores na área de gestão da transmissora.
- Renovação com alçada: 422 `DEPENDE_MULTIPLA_ALCADA` em `/extends`.
