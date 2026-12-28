# Versões de todas as APIs e ciclo de vida

Caminhos relativos à raiz do plugin. `VER` = `conhecimento/docs/especificacoes-de-apis/politica-de-versionamento`.

## Versão mais recente publicada, por API

Extraído de `conhecimento/specs/versoes.json` e das páginas da wiki. "Estável" = última estável publicada na base, **não** "obrigatória em produção". O YAML está em `conhecimento/openapi/<api>/<versão>.yaml`.

### Consentimento e recursos

| API | Estável | Pré | Ficha (`conhecimento/specs/`) | Página (`conhecimento/docs/`) | Página atualizada em |
|---|---|---|---|---|---|
| consents | 3.4.0 | - | `consents-3.4.0.md` | `especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/dc-api-consentimento/documentacao-tecnica-api-consentimento/swagger-api-consentimento-v3.4.0.md` | 2026-11-26 |
| resources | 3.1.0 | - | `resources-3.1.0.md` | `especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/dc-api-recursos/v3.1.0-dc-recursos/_index.md` | 2025-11-14 |

### Dados cadastrais e transacionais

| API | Estável | Pré | Ficha (`conhecimento/specs/`) | Página (`conhecimento/docs/`) | Página atualizada em |
|---|---|---|---|---|---|
| customers | 2.3.0 | - | `customers-2.3.0.md` | `especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/dc-api-dados-cadastrais/v2.3.0-dc-dados-cadastrais/_index.md` | 2026-02-09 |
| accounts | 2.5.1 | - | `accounts-2.5.1.md` | `especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/dc-api-contas/documentacao-tecnica-api-contas/swagger-api-contas-v2.5.1.md` | 2026-07-10 |
| credit-cards | 2.4.0 | - | `credit-cards-2.4.0.md` | `especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/dc-api-cartao-de-credito/documentacao-tecnica-api-cartao/swagger-api-cartao-de-credito-v2.4.0.md` | 2026-05-06 |
| loans | 2.7.0 | - | `loans-2.7.0.md` | `especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/dc-apis-operacoes-de-credito/dc-api-operacoes-de-credito-emprestimos/v2.7.0-dc-emprestimos/_index.md` | 2026-10-01 |
| financings | 2.4.0 | - | `financings-2.4.0.md` | `especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/dc-apis-operacoes-de-credito/dc-api-operacoes-de-credito-financiamento/v2.4.0-dc-financiamento/_index.md` | 2025-11-14 |
| invoice-financings | 2.4.0 | - | `invoice-financings-2.4.0.md` | `especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/dc-apis-operacoes-de-credito/dc-api-operacoes-de-credito-direitos-creditor/v2.4.0-dc-direitos-creditorios-descontados/_index.md` | 2025-11-14 |
| unarranged-accounts-overdraft | 2.5.0 | - | `unarranged-accounts-overdraft-2.5.0.md` | `especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/dc-apis-operacoes-de-credito/dc-api-operacoes-de-credito-adiantamento-a-de/v2.5.0-dc-adiantamento-a-depositantes/_index.md` | 2025-11-14 |
| exchanges | 1.1.0 | - | `exchanges-1.1.0.md` | `especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/dc-api-cambio/1.1.0-dc-cambio/_index.md` | 2026-02-09 |
| bank-fixed-incomes | 1.1.0 | - | `bank-fixed-incomes-1.1.0.md` | `especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/dc-apis-investimentos/dc-api-investimentos-renda-fixa-bancaria/v1.1.0-dc-renda-fixa-bancaria/_index.md` | 2025-12-19 |
| credit-fixed-incomes | 1.1.0 | - | `credit-fixed-incomes-1.1.0.md` | `especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/dc-apis-investimentos/dc-api-investimentos-renda-fixa-credito/v1.1.0-dc-renda-fixa-credito/_index.md` | 2025-12-19 |
| funds | 1.1.0 | - | `funds-1.1.0.md` | `especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/dc-apis-investimentos/dc-api-investimentos-fundos-de-investimento/v1.1.0-dc-fundos-de-investimento/_index.md` | 2025-12-19 |
| treasure-titles | 1.1.0 | - | `treasure-titles-1.1.0.md` | `especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/dc-apis-investimentos/dc-api-investimentos-titulos-do-tesouro-diret/v1.1.0-dc-titulos-do-tesouro-direto/_index.md` | 2025-12-19 |
| variable-incomes | 1.3.0 | - | `variable-incomes-1.3.0.md` | `especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/dc-apis-investimentos/dc-api-investimentos-renda-variavel/v1.3.0-dc-renda-variavel/_index.md` | 2025-12-19 |

### Serviços

| API | Estável | Pré | Ficha (`conhecimento/specs/`) | Página (`conhecimento/docs/`) | Página atualizada em |
|---|---|---|---|---|---|
| payments | 5.0.0 | - | `payments-5.0.0.md` | `especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos/sv-api-pagamentos/v5.0.0-sv-pagamentos/_index.md` | 2026-05-05 |
| automatic-payments | 2.2.1 | 3.0.0-beta.1 | `automatic-payments-2.2.1.md` | `especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos/sv-api-pagamentos-automaticos/v2.2.1-sv-pagamentos-automaticos/_index.md` | 2026-09-08 |
| enrollments | 2.3.0 | - | `enrollments-2.3.0.md` | `especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos/sv-api-pagamentos-sem-redirecionamento/v2.3.0-sv-vinculo-de-dispositivo/_index.md` | 2026-09-24 |
| webhook | 1.3.0 | - | `webhook-1.3.0.md` | `especificacoes-de-apis/webhook/v1.3.0-webhook/_index.md` | 2026-01-12 |
| credit-portability | 1.1.0 | - | `credit-portability-1.1.0.md` | `especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-pessoal-sem-consignacao/documentacao-tecnica-api-portabilidade-de-cre/swagger-api-portabilidade-de-credito-v1.1.0.md` | 2026-10-01 |
| payroll-credit-portability | - | 1.0.0-RC.1 | `payroll-credit-portability-1.0.0-RC.1.md` | `especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-consignado-federal-cf/documentacao-tecnica-cf/swagger-v1.0.0-rc.1-pc-portabilidade-de-credito-cf.md` | 2026-04-30 |

### Dados Abertos

| API | Estável | Pré | Ficha (`conhecimento/specs/`) | Página (`conhecimento/docs/`) | Página atualizada em |
|---|---|---|---|---|---|
| channels | 2.1.0 | - | `channels-2.1.0.md` | `especificacoes-de-apis/dados-abertos-da/da-api-canais-de-atendimento/v2.1.0-da-canais-de-atendimento/_index.md` | 2026-04-17 |
| opendata-accounts | 1.1.0 | - | `opendata-accounts-1.1.0.md` | `especificacoes-de-apis/dados-abertos-da/da-api-contas/v1.1.0-da-contas/_index.md` | 2026-04-17 |
| opendata-creditcards | 1.1.0 | - | `opendata-creditcards-1.1.0.md` | `especificacoes-de-apis/dados-abertos-da/da-api-cartao-de-credito/v1.1.0-da-cartao-de-credito/_index.md` | 2026-04-17 |
| opendata-loans | 1.1.0 | - | `opendata-loans-1.1.0.md` | `especificacoes-de-apis/dados-abertos-da/da-api-emprestimos/v1.1.0-da-emprestimos/_index.md` | 2026-04-17 |
| opendata-financings | 1.1.0 | - | `opendata-financings-1.1.0.md` | `especificacoes-de-apis/dados-abertos-da/da-api-financiamentos/v1.1.0-da-financiamentos/_index.md` | 2026-04-17 |
| opendata-invoicefinancings | 1.1.0 | - | `opendata-invoicefinancings-1.1.0.md` | `especificacoes-de-apis/dados-abertos-da/da-api-direitos-creditorios-descontados/v1.1.0-da-direitos-creditorios-descontados/_index.md` | 2026-04-17 |
| opendata-unarranged | 1.1.0 | - | `opendata-unarranged-1.1.0.md` | `especificacoes-de-apis/dados-abertos-da/da-api-adiantamento-a-depositantes/v1.1.0-da-adiantamento-a-depositantes/_index.md` | 2026-04-17 |
| investments | 1.1.0 | - | `investments-1.1.0.md` | `especificacoes-de-apis/dados-abertos-da/da-api-investimentos/v1.1.0-da-investimentos/_index.md` | 2026-04-17 |
| exchange | 1.1.0 | - | `exchange-1.1.0.md` | `especificacoes-de-apis/dados-abertos-da/da-api-cambio/v1.1.0-da-cambio/_index.md` | 2026-04-17 |
| acquiring-services | 1.1.0 | - | `acquiring-services-1.1.0.md` | `especificacoes-de-apis/dados-abertos-da/da-api-credenciamento/v1.1.0-da-credenciamento/_index.md` | 2026-04-17 |
| pension | 2.1.0 | - | `pension-2.1.0.md` | `especificacoes-de-apis/dados-abertos-da/da-api-previdencia/v2.1.0-da-previdencia/_index.md` | 2026-04-17 |
| insurances | 2.1.0 | - | `insurances-2.1.0.md` | `especificacoes-de-apis/dados-abertos-da/da-api-seguros/v2.1.0-da-seguros/_index.md` | 2026-04-17 |
| capitalization-bonds | 2.1.0 | - | `capitalization-bonds-2.1.0.md` | `especificacoes-de-apis/dados-abertos-da/da-api-titulos-de-capitalizacao/v2.1.0-da-titulos-de-capitalizacao/_index.md` | 2026-04-17 |
| products-services | 3.0.0 | - | `products-services-3.0.0.md` | `historico-de-alteracoes/da-api-produtos-e-servicos/historico-de-especificacoes-da-produtos-e-ser/v1.0.2-da-produtos-e-servicos/_index.md` | 2023-12-06 |

### Comuns, métricas e Diretório

| API | Estável | Pré | Ficha (`conhecimento/specs/`) | Página (`conhecimento/docs/`) | Página atualizada em |
|---|---|---|---|---|---|
| common | 2.0.1 | - | `common-2.0.1.md` | `especificacoes-de-apis/relatorios-e-metricas/api-comum-discovery/v2.0.1-api-comum-discovery/_index.md` | 2024-06-03 |
| admin | 2.0.1 | - | `admin-2.0.1.md` | `especificacoes-de-apis/relatorios-e-metricas/api-admin/v2.0.1-api-admin/_index.md` | 2024-06-03 |
| participants | 1.0.0 | - | `participants-1.0.0.md` | `especificacoes-de-integracao/apis-do-diretorio/lista-de-participantes.md` | 2022-10-27 |
| pcm | 3.9.0 | - | `pcm-3.9.0.md` | `especificacoes-de-integracao/plataforma-de-coleta-de-metricas/_index.md` | 2026-06-11 |

Notas:
- **Contas, cartão, consentimento e portabilidade** não têm pasta por versão na wiki: a vigente fica em "documentação técnica" e as antigas em `historico-de-especificacoes-*`.
- **channels**: existe `conhecimento/openapi/channels/3.0.0.yaml`, mas ele descreve a antiga "fase OpenData" e aponta para `/open-banking/channels/v1`. A publicada na wiki é 2.1.0.
- **products-services 3.0.0**: última no repositório de YAML, com servidor `/products-services/v2`. A wiki só tem histórico até v1.0.2. Substituída, por tema, pelas APIs `opendata-*` (inferência pela organização da wiki; a base não traz um comunicado de desligamento).
- **automatic-payments 3.0.0-beta.1**: há YAML e ficha, sem prazo na base.
- **emprestimos v2.6.0 e v2.6.0-beta.1** seguem marcadas como não históricas na wiki, mas a v2.7.0 (2026-10-01) é a mais nova.

## Etapas do ciclo de vida (`VER/ciclo-de-vida.md`, 2024-10-22)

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

## Tipos de versão (`VER/tipos-de-versionamento.md`, 2024-10-22)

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

## Maturidade e percentuais (`VER/certificacao.md`, 2023-04-14)

P1 25%, P2 50%, P3 75%, P4 100%, P5 certificação e submissão. Referência: duas semanas para cada um de P1 a P4, e cinco semanas para P5. O percentual é sobre a quantidade de testes no início do período. Detalhes na skill `ofb-certificacao`.

Observação: informes de 2026 citam marcos diferentes desses (40%, 70%, "Marco A", "Marco A2"), então o cronograma de cada API prevalece sobre a referência geral.

## Legenda do calendário oficial (`conhecimento/docs/comunicados-eventos-tecnicos/calendario-de-eventos.md`)

E especificação publicada; D desenvolvimento; DD pelas detentoras; DT pelas transmissoras; TD testes pelas detentoras; M25, M50, M75, M100 marcos; SC submissão de certificação; PC processamento; G go live. As datas não estão na base.

## Novos entrantes (`VER/novos-entrantes.md`, 2023-12-07)

| Situação | Iniciadora/receptora | Detentora/transmissora | Dados Abertos e métricas |
|---|---|---|---|
| Fora da convivência | só a Current | só a Current | só a Current |
| Durante a convivência | pode só a nova | as duas, ou esperar o fim | as duas, ou esperar o fim |

## Que ticket abrir em cada momento (`VER/registro-de-tickets-no-service-desk.md`, 2023-04-14)

- Dúvida: "Solicitação de informações > API's". Problema ou sugestão na especificação: "Solicitação de melhorias > API's". Problema com outra instituição: "Incidentes > API's / Interoperabilidade". Esses nomes são de 2023; a árvore atual está na skill `ofb-operacao`.
- Versão nova: tickets à Convenção a partir da publicação da beta.1; bilaterais a partir do início em produção.
- Versão antiga, depois que a nova entrou em produção: à Convenção, só segurança; bilaterais, só indisponibilidade, segurança ou mudança relevante de comportamento.
