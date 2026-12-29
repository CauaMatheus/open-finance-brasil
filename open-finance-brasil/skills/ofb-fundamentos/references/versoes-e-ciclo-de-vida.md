# Versões de todas as APIs e ciclo de vida

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo).

## Versão mais recente publicada, por API

Extraído de `conhecimento/specs/versoes.json` e das páginas da wiki. "Estável" = última estável publicada na base, **não** "obrigatória em produção". O YAML está em `conhecimento/openapi/<api>/<versão>.yaml`.

### Consentimento e recursos

| API | Estável | Pré | Ficha (`conhecimento/specs/`) | Página (`conhecimento/docs/`) | Página atualizada em |
|---|---|---|---|---|---|
| consents | 3.4.0 | - | `conhecimento/specs/consents-3.4.0.md` | `conhecimento/docs/dc/documentacao-tecnica-api-consent/swagger-api-consentimento-v3.4.0.md` | 2026-11-26 |
| resources | 3.1.0 | - | `conhecimento/specs/resources-3.1.0.md` | `conhecimento/docs/dc/v3.1.0-dc-recursos/_index.md` | 2025-11-14 |

### Dados cadastrais e transacionais

| API | Estável | Pré | Ficha (`conhecimento/specs/`) | Página (`conhecimento/docs/`) | Página atualizada em |
|---|---|---|---|---|---|
| customers | 2.3.0 | - | `conhecimento/specs/customers-2.3.0.md` | `conhecimento/docs/dc/v2.3.0-dc-dados-cadastrais/_index.md` | 2026-02-09 |
| accounts | 2.5.1 | - | `conhecimento/specs/accounts-2.5.1.md` | `conhecimento/docs/dc/documentacao-tecnica-api-contas/swagger-api-contas-v2.5.1.md` | 2026-07-10 |
| credit-cards | 2.4.0 | - | `conhecimento/specs/credit-cards-2.4.0.md` | `conhecimento/docs/dc/documentacao-tecnica-api-cartao/swagger-api-cartao-de-credito-v2.4.0.md` | 2026-05-06 |
| loans | 2.7.0 | - | `conhecimento/specs/loans-2.7.0.md` | `conhecimento/docs/dc/v2.7.0-dc-emprestimos/_index.md` | 2026-10-01 |
| financings | 2.4.0 | - | `conhecimento/specs/financings-2.4.0.md` | `conhecimento/docs/dc/v2.4.0-dc-financiamento/_index.md` | 2025-11-14 |
| invoice-financings | 2.4.0 | - | `conhecimento/specs/invoice-financings-2.4.0.md` | `conhecimento/docs/dc/v2.4.0-dc-direitos-creditorios-d/_index.md` | 2025-11-14 |
| unarranged-accounts-overdraft | 2.5.0 | - | `conhecimento/specs/unarranged-accounts-overdraft-2.5.0.md` | `conhecimento/docs/dc/v2.5.0-dc-adiantamento-a-deposit/_index.md` | 2025-11-14 |
| exchanges | 1.1.0 | - | `conhecimento/specs/exchanges-1.1.0.md` | `conhecimento/docs/dc/1.1.0-dc-cambio/_index.md` | 2026-02-09 |
| bank-fixed-incomes | 1.1.0 | - | `conhecimento/specs/bank-fixed-incomes-1.1.0.md` | `conhecimento/docs/dc/v1.1.0-dc-renda-fixa-bancaria/_index.md` | 2025-12-19 |
| credit-fixed-incomes | 1.1.0 | - | `conhecimento/specs/credit-fixed-incomes-1.1.0.md` | `conhecimento/docs/dc/v1.1.0-dc-renda-fixa-credito/_index.md` | 2025-12-19 |
| funds | 1.1.0 | - | `conhecimento/specs/funds-1.1.0.md` | `conhecimento/docs/dc/v1.1.0-dc-fundos-de-investimento/_index.md` | 2025-12-19 |
| treasure-titles | 1.1.0 | - | `conhecimento/specs/treasure-titles-1.1.0.md` | `conhecimento/docs/dc/v1.1.0-dc-titulos-do-tesouro-dir/_index.md` | 2025-12-19 |
| variable-incomes | 1.3.0 | - | `conhecimento/specs/variable-incomes-1.3.0.md` | `conhecimento/docs/dc/v1.3.0-dc-renda-variavel/_index.md` | 2025-12-19 |

### Serviços

| API | Estável | Pré | Ficha (`conhecimento/specs/`) | Página (`conhecimento/docs/`) | Página atualizada em |
|---|---|---|---|---|---|
| payments | 5.0.0 | - | `conhecimento/specs/payments-5.0.0.md` | `conhecimento/docs/sv/v5.0.0-sv-pagamentos/_index.md` | 2026-05-05 |
| automatic-payments | 2.2.1 | 3.0.0-beta.1 | `conhecimento/specs/automatic-payments-2.2.1.md` | `conhecimento/docs/sv/v2.2.1-sv-pagamentos-automaticos/_index.md` | 2026-09-08 |
| enrollments | 2.3.0 | - | `conhecimento/specs/enrollments-2.3.0.md` | `conhecimento/docs/sv/v2.3.0-sv-vinculo-de-dispositivo/_index.md` | 2026-09-24 |
| webhook | 1.3.0 | - | `conhecimento/specs/webhook-1.3.0.md` | `conhecimento/docs/webhook/v1.3.0-webhook/_index.md` | 2026-01-12 |
| credit-portability | 1.1.0 | - | `conhecimento/specs/credit-portability-1.1.0.md` | `conhecimento/docs/pc/documentacao-tecnica-api-portabi/swagger-api-portabilidade-de-credito-v1.1.0.md` | 2026-10-01 |
| payroll-credit-portability | - | 1.0.0-RC.1 | `conhecimento/specs/payroll-credit-portability-1.0.0-RC.1.md` | `conhecimento/docs/pc/documentacao-tecnica-cf/swagger-v1.0.0-rc.1-pc-portabilidade-de-cred.md` | 2026-04-30 |

### Dados Abertos

| API | Estável | Pré | Ficha (`conhecimento/specs/`) | Página (`conhecimento/docs/`) | Página atualizada em |
|---|---|---|---|---|---|
| channels | 2.1.0 | - | `conhecimento/specs/channels-2.1.0.md` | `conhecimento/docs/da/v2.1.0-da-canais-de-atendimento/_index.md` | 2026-04-17 |
| opendata-accounts | 1.1.0 | - | `conhecimento/specs/opendata-accounts-1.1.0.md` | `conhecimento/docs/da/v1.1.0-da-contas/_index.md` | 2026-04-17 |
| opendata-creditcards | 1.1.0 | - | `conhecimento/specs/opendata-creditcards-1.1.0.md` | `conhecimento/docs/da/v1.1.0-da-cartao-de-credito/_index.md` | 2026-04-17 |
| opendata-loans | 1.1.0 | - | `conhecimento/specs/opendata-loans-1.1.0.md` | `conhecimento/docs/da/v1.1.0-da-emprestimos/_index.md` | 2026-04-17 |
| opendata-financings | 1.1.0 | - | `conhecimento/specs/opendata-financings-1.1.0.md` | `conhecimento/docs/da/v1.1.0-da-financiamentos/_index.md` | 2026-04-17 |
| opendata-invoicefinancings | 1.1.0 | - | `conhecimento/specs/opendata-invoicefinancings-1.1.0.md` | `conhecimento/docs/da/v1.1.0-da-direitos-creditorios-d/_index.md` | 2026-04-17 |
| opendata-unarranged | 1.1.0 | - | `conhecimento/specs/opendata-unarranged-1.1.0.md` | `conhecimento/docs/da/v1.1.0-da-adiantamento-a-deposit/_index.md` | 2026-04-17 |
| investments | 1.1.0 | - | `conhecimento/specs/investments-1.1.0.md` | `conhecimento/docs/da/v1.1.0-da-investimentos/_index.md` | 2026-04-17 |
| exchange | 1.1.0 | - | `conhecimento/specs/exchange-1.1.0.md` | `conhecimento/docs/da/v1.1.0-da-cambio/_index.md` | 2026-04-17 |
| acquiring-services | 1.1.0 | - | `conhecimento/specs/acquiring-services-1.1.0.md` | `conhecimento/docs/da/v1.1.0-da-credenciamento/_index.md` | 2026-04-17 |
| pension | 2.1.0 | - | `conhecimento/specs/pension-2.1.0.md` | `conhecimento/docs/da/v2.1.0-da-previdencia/_index.md` | 2026-04-17 |
| insurances | 2.1.0 | - | `conhecimento/specs/insurances-2.1.0.md` | `conhecimento/docs/da/v2.1.0-da-seguros/_index.md` | 2026-04-17 |
| capitalization-bonds | 2.1.0 | - | `conhecimento/specs/capitalization-bonds-2.1.0.md` | `conhecimento/docs/da/v2.1.0-da-titulos-de-capitalizac/_index.md` | 2026-04-17 |
| products-services | 3.0.0 | - | `conhecimento/specs/products-services-3.0.0.md` | `conhecimento/docs/hist/geral/v1.0.2-da-produtos-e-servicos/_index.md` | 2023-12-06 |

### Comuns, métricas e Diretório

| API | Estável | Pré | Ficha (`conhecimento/specs/`) | Página (`conhecimento/docs/`) | Página atualizada em |
|---|---|---|---|---|---|
| common | 2.0.1 | - | `conhecimento/specs/common-2.0.1.md` | `conhecimento/docs/apis/v2.0.1-api-comum-discovery/_index.md` | 2024-06-03 |
| admin | 2.0.1 | - | `conhecimento/specs/admin-2.0.1.md` | `conhecimento/docs/apis/v2.0.1-api-admin/_index.md` | 2024-06-03 |
| participants | 1.0.0 | - | `conhecimento/specs/participants-1.0.0.md` | `conhecimento/docs/integ/apis-do-diretorio/lista-de-participantes.md` | 2022-10-27 |
| pcm | 3.9.3 | - | `conhecimento/specs/pcm-3.9.3.md` | `conhecimento/docs/pcm/plataforma-de-coleta-de-metricas/_index.md` | 2026-06-11 |

Notas:
- **Contas, cartão, consentimento e portabilidade** não têm pasta por versão na wiki: a vigente fica em "documentação técnica" e as antigas em `historico-de-especificacoes-*`.
- **channels**: existe `conhecimento/openapi/channels/3.0.0.yaml`, mas ele se descreve como das "APIs da fase OpenData do Open Finance Brasil" e aponta para `/open-banking/channels/v1`. A publicada na wiki é 2.1.0.
- **products-services 3.0.0**: última no repositório de YAML, com servidor `/products-services/v2`. A wiki só tem histórico até v1.0.2. Segundo `conhecimento/docs/geral/da-api-produtos-e-servicos/_index.md` (2024-03-14), a API "será descontinuada em 27/05/2024, após período de convivência, e substituída pela versão corrente (1.0.0) das APIs de Contas, Cartão de Créditos, Financiamentos, Empréstimos, Direitos Creditórios Descontados e Adiantamento a Depositantes".
- **automatic-payments 3.0.0-beta.1**: há YAML e ficha, sem prazo na base.
- **emprestimos v2.6.0** segue marcada como não histórica na wiki, mas a v2.7.0 (2026-10-01) é a mais nova. A v2.6.0-beta.1 está no histórico.

## Etapas do ciclo de vida (`conhecimento/docs/apis/politica-de-versionamento/ciclo-de-vida.md`, 2024-10-22)

| Etapa | Começa com | Significado |
|---|---|---|
| Design | início das discussões no GT | rascunho no ambiente Draft da Área do Desenvolvedor |
| Implementing | publicação da nova versão | unstable; detentoras e transmissoras começam a implementar |
| Certifying | liberação dos motores | implementação e certificação |
| Current | entrada em produção | versão oficial |
| Deprecated | entrada em produção da próxima | convivência |
| Retired | fim da convivência | fora de produção; retirada monitorada pela IN 441 |

### Período de convivência
- No máximo duas versões da mesma API.
- Detentoras e transmissoras: as duas em produção desde o primeiro dia.
- Iniciadoras e receptoras: lançamento completo da nova até o último dia.
- Desligamento entre 00:00 e 23:59 de d+1 (d = último dia). Em d+1 não deve haver chamada à versão deprecated.

### Checklist de aposentadoria
- Detentora/transmissora: (1) descadastrar do Diretório; (2) remover do API gateway.
- Iniciadora/receptora: (3) invalidar caches e chamar só o novo endpoint.

## Tipos de versão (`conhecimento/docs/apis/politica-de-versionamento/tipos-de-versionamento.md`, 2024-10-22)

| Tipo | Quebra contrato? | Certificação | Convivência | Fornecedores | Consumidores |
|---|---|---|---|---|---|
| Major | pode | sim, completa | 90 dias do início em produção; havendo piloto, a duração do piloto | no início da convivência | no fim da convivência |
| Minor planejada | não | simplificada | não há; aposentadoria imediata | têm data limite | sem data limite |
| Minor crítica não sincronizada | possível | simplificada | não há | têm data limite | têm data limite |
| Minor crítica sincronizada | possível | simplificada | não há | mesma data e hora para todos | mesma data e hora para todos |
| Patch | não | não | não há | 7 dias úteis após o Informa | sem data limite |

- A numeração é igual à do semver, mas a definição diverge: minor pode quebrar contrato para corrigir bug crítico ou atender regulação, e pode alterar valores de enum.
- Mudança de estágio (beta -> rc -> estável) é comunicada por Informa. Mudança dentro do estágio (beta.1 -> beta.2) **não é**: acompanhe a Área do Desenvolvedor.
- Toda atualização deve vir com changelog.

## Maturidade e percentuais (`conhecimento/docs/apis/politica-de-versionamento/certificacao.md`, 2023-04-14)

P1 25%, P2 50%, P3 75%, P4 100%, P5 certificação e submissão. Referência: duas semanas para cada um de P1 a P4, e cinco semanas para P5. O percentual é sobre a quantidade de testes no início do período. Detalhes na skill `ofb-certificacao`.

Observação: informes de 2026 citam marcos diferentes desses (40%, 70%, "Marco A", "Marco A2"). A página diz que as durações de referência podem ser flexibilizadas "para mais ou para menos" e que as regras "podem ser ajustadas para atender as particularidades de cada uma das especificações, fases ou produtos".

## Legenda do calendário oficial (`conhecimento/docs/geral/comunicados-eventos-tecnicos/calendario-de-eventos.md`)

E especificação publicada; D desenvolvimento; DD pelas detentoras; DT pelas transmissoras; TD testes pelas detentoras; M25, M50, M75, M100 marcos; SC submissão de certificação; PC processamento; G go live. As datas não estão na base.

## Novos entrantes (`conhecimento/docs/apis/politica-de-versionamento/novos-entrantes.md`, 2023-12-07)

| Situação | Iniciadora/receptora | Detentora/transmissora | Dados Abertos e métricas |
|---|---|---|---|
| Fora da convivência | só a Current | só a Current | só a Current |
| Durante a convivência | pode só a nova | as duas, ou esperar o fim | as duas, ou esperar o fim |

## Que ticket abrir em cada momento (`conhecimento/docs/apis/politica-de-versionamento/registro-de-tickets-no-service-desk.md`, 2023-04-14)

- Dúvida: "Solicitação de informações > API's". Problema ou sugestão na especificação: "Solicitação de melhorias > API's". Problema com outra instituição: "Incidentes > API's / Interoperabilidade". Esses nomes são de 2023; a árvore atual está na skill `ofb-operacao`.
- Versão nova: tickets à Convenção a partir da publicação da beta.1; bilaterais a partir do início em produção.
- Versão antiga, depois que a nova entrou em produção: à Convenção, melhoria ou problema só sobre segurança, e pedido de esclarecimento até a data de aposentadoria da versão antiga; bilaterais, só indisponibilidade, segurança ou mudança relevante de comportamento.
