---
name: ofb-pcm-mqd
description: "PCM (Plataforma de Coleta de Métricas) e MQD (Motor de Qualidade de Dados) do Open Finance Brasil: o que reportar como CLIENT ou SERVER, /report-api/v1/private/report, opendata, hybrid-flow, ciba, payments/status, consents/stock, credit-portabilities, /token da PCM, additionalInfo por API (dropReason, tokenId, paymentList, errorCodes, authorisationFlowIntent), pareamento por fapiInteractionId (PAIRED, UNPAIRED, SINGLE, PAIRED_INCONSISTENT, DISCARDED), HTTP 207, SLA 95% D+1 e 99% D+7, tickets de qualidade, MQD /ValidateResponse, serverOrgId, endpointName, IQD na origem, planilhas do Dashboard do Cidadão. Use ao implementar, depurar ou auditar reportes à PCM ou a instalação do mqd-client. NÃO use para limiares regulatórios, notas, FVP, NFR ou penalidades (ofb-monitoramento), nem para as regras das APIs reportadas (skill da própria API)."
---

# PCM, MQD e Dashboard do Cidadão

> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.
> **Busca:** `python3 "<raiz>/scripts/buscar.py" "termos"`. No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` (versões antigas ficam em `conhecimento/docs/hist/`) e `conhecimento/specs/`.
> **Prazo, go live ou obrigatoriedade que a base não traz:** use a skill `ofb-informes`, que consulta os informes oficiais. Não deduza a data.

Detalhe por assunto (leia só o necessário):
- `references/additionalinfo-por-api.md`: campos por API, método, código HTTP e domínio
- `references/apis-especiais.md`: Hybrid Flow, CIBA, Estados de Pagamento, Estoque de Consentimentos, Portabilidade, Dados Abertos, Segurança
- `references/operacao-tickets-e-erros.md`: SLAs, tickets, evidências, mensagens de descarte
- `references/openapi-3.9.3.md`: diferenças da OpenAPI 3.9.0 para a 3.9.3 e onde a 3.9.3 diverge da wiki
- `references/mqd-e-dashboard-cidadao.md`: MQD (instalação, API, endpoints validados) e planilhas do Dashboard do Cidadão

## 1. Versões

| API / documento | Versão na base | Ficha / OpenAPI | Página |
|---|---|---|---|
| PCM (OpenAPI) | **3.9.3** (também 3.9.0 e 3.1.0) | `conhecimento/specs/pcm-3.9.3.md`, `conhecimento/openapi/pcm/3.9.3.yaml` | `conhecimento/docs/pcm/documentacao-da-api-pcm/informacoes-tecnicas-pcm-telemetria-v3.9.3.md` |
| Documentação funcional | release 2026D (17/11/2026), com ajustes até 08/12/2026 | - | `conhecimento/docs/pcm/controle-de-versoes/release-notes.md`, `conhecimento/docs/pcm/controle-de-versoes/changelog-completo.md` |
| Lista de endpoints aceitos | 1.0.6 (só Pagamentos v5; v4 removida) | - | `conhecimento/docs/pcm/primeiros-passos/endpoints-aceitos-pela-pcm.md` |
| MQD Client (API) | 2.4.0 (OpenAPI embutido na página) | - | `conhecimento/docs/integ/motor-de-qualidade-de-dados/mqd-documentacao-da-api.md` |

A 3.9.3 vem do link "Download da Especificação" da página oficial (2026-11-18), que aponta para o branch `feature/correct-paths` do repositório `pcm-specs`, não para o principal. O `info.version` do YAML diz `1.0.0`. Ela acrescenta 6 rotas CIBA (24 operações no total), mas **não acompanhou toda a release 2026D**: ver `references/openapi-3.9.3.md`. Também diverge das tabelas por domínio em `conhecimento/docs/pcm/especificacoes-por-dominio/` (atualizadas até 22/12/2026). A base não diz qual prevalece. Para `additionalInfo`, o próprio YAML diz: "As regras de preenchimento estão na documentação funcional".

**Ingestão dos reportes CIBA**: as release notes (`conhecimento/docs/pcm/controle-de-versoes/release-notes.md`, 2026-11-19), que relacionam "a lista de iniciativas implementadas em cada uma das Releases da PCM", trazem a "Ingestão dos reportes CIBA" na release 2026D, de 17/11/2026. Já `conhecimento/docs/pcm/controle-de-versoes/release-candidate.md` (2026-11-16) traz a "Ingestão de reportes CIBA" com status "Em desenvolvimento", e `conhecimento/docs/pcm/especificacoes-por-dominio-ciba/regras-de-descarte-ciba.md` (2026-12-22) se declara "Rascunho": as mensagens de descarte "devem ser confirmadas contra a implementação da CIBA API antes da publicação".

## 2. Regras essenciais

### Quem reporta o quê
1. **Os dois lados** de cada chamada a API privada (fases 2, 3 e 4b) reportam: `role: CLIENT` quem chamou (receptora/iniciadora), `role: SERVER` quem respondeu (transmissora/detentora). Inclui 4xx, 408 e 5xx. Fonte: `conhecimento/docs/pcm/especificacoes-de-reporte/reporte.md`, `conhecimento/docs/pcm/especificacoes-por-dominio-dados-1279426561/campos-obrigatorios-e-opcionais-dc.md`.
2. Só um lado reporta: **Dados Abertos** (só o SERVER, sem pareamento), **Estados de Pagamento** (só a detentora), **Segurança** `/token` e `/register` (só o CLIENT, status `SINGLE`), **Hybrid Flow e CIBA** (cada parte reporta as próprias etapas, com o próprio orgId). Ver `references/apis-especiais.md`.
3. **Estoque de consentimentos**: receptora e transmissora enviam a sua visão, todo dia.

### Autenticação (`conhecimento/docs/pcm/primeiros-passos/manual-de-integracao.md`)
4. `POST /token/` com a **barra final**, mTLS com certificado de transporte, `grant_type=client_credentials` e `client_id`; sem `client_secret`. Token de 21600 s (6 h): reutilize. `/token-fresh/` ignora o cache na leitura.
5. O envio do reporte não exige mTLS, só `Bearer`. A organização é conferida contra o certificado usado no token.
6. Hosts: produção `api.pcm.openfinancebrasil.org.br` e `auth.pcm.openfinancebrasil.org.br`; sandbox `api.pcm.sandbox.openfinancebrasil.org.br` e `auth.pcm.sandbox.openfinancebrasil.org.br`.

### Montagem do reporte (`POST /report-api/v1/private/report/`)
7. O corpo é **sempre um array**, máximo de 5.000 itens; pode misturar CLIENT e SERVER.
8. Campos: `fapiInteractionId`, `endpoint`, `statusCode` (200 a 599), `httpMethod`, `timestamp`, `processTimespan`, `clientOrgId`, `serverOrgId`, `role`, `additionalInfo`; **só no CLIENT**: `clientSSId` e `endpointUriPrefix`. `additionalInfo` vazio: a tabela de campos (v1.0.2, 2026-11-18) e a OpenAPI 3.9.3 (página de 2026-11-18) mandam "enviar como um objeto vazio: {}"; a página de descarte (v1.0.1, 2026-11-17) diz "deve ser informada uma matriz vazia" e, para tipo inválido, "esperado objeto". A base não diz qual prevalece.
9. `endpoint` é o **template da lista aceita**, nunca o path real: `/open-banking/accounts/v2/accounts/{accountId}`. Fonte: `conhecimento/docs/pcm/primeiros-passos/endpoints-aceitos-pela-pcm.md`.
10. `fapiInteractionId` é único por par requisição/resposta. Não reutilize na paginação nem na jornada; UUID zerado é descartado. A tabela de campos (v1.0.3, 2026-11-18) o exige dos dois lados; a OpenAPI 3.9.3 não o lista em `required` em nenhum dos papéis (na 3.9.0, era obrigatório no SERVER), mas a descrição o exige sempre que o `x-fapi-interaction-id` foi gerado ou recebido, inclusive em 4xx, 408 e 5xx.
11. `processTimespan` em ms, **maior que zero**. CLIENT: de imediatamente antes da requisição até o **último byte recebido**. SERVER: da chegada no gateway até o **último byte enviado** (regra de preenchimento da release 2026D, na tabela de campos). Tipo `number`, com decimais (na 3.9.0 era `integer`). A definição do campo na mesma tabela (2026-11-18), a descrição do CLIENT na OpenAPI 3.9.3 (página de 2026-11-18) e `conhecimento/docs/pcm/especificacoes-de-reporte/reporte.md` (2026-08-26) dizem "até a chegada do primeiro byte da resposta do server". A base não diz qual prevalece.
12. Timeout: o CLIENT pode encerrar com 15 s ou mais e reporta **408**. O SERVER que encerra por requisição incompleta também reporta 408.
13. `additionalInfo` é quase todo do CLIENT; do SERVER só `dropReason`, no POST que cria consentimento ou vínculo, em **todos** os códigos HTTP, mesmo sem drop (`NONE`).

### Prazos
14. **95% até 08:00 (Brasília) de D+1**, por endpoint e método. **99% em até 7 dias**; depois disso o reporte é descartado (`Report is too old`). Fonte: `conhecimento/docs/pcm/notificacoes-via-ticket/`.
15. Estados de Pagamento: sem percentual; **qualquer** reporte depois das 08:00 de D+1 gera ticket. Estoque: até 08h00 do dia seguinte.
16. Limite de taxa: "atualmente, 300 req/s"; acima disso, 429. Fonte: respostas 429 em `conhecimento/specs/pcm-3.9.3.md`.

### MQD
17. Instalação obrigatória no modo **TRANSMITTER**; o modo RECEIVER é opcional e exige uma segunda instalação (`conhecimento/docs/integ/motor-de-qualidade-de-dados/mqd-manual-de-instalacao.md`). A FAQ diz que todas as participantes devem instalar e manter operacional.
18. A cada resposta GET bem-sucedida (2xx), chame `POST /ValidateResponse` com headers `x-fapi-interaction-id`, `serverOrgId`, `endpointName` e o corpo original da resposta. `serverOrgId` é a **contraparte**: no modo TRANSMITTER, é a receptora.
19. O MQD valida só estrutura (JSON Schema), não regra de negócio nem consistência entre campos.

## 3. Fluxos e estados

### Ciclo de vida do reporte
Fonte: `conhecimento/docs/pcm/especificacoes-de-reporte/processamento.md`

| De | Para | Quando |
|---|---|---|
| (envio) | `DISCARDED` | erro de sintaxe, campo, prazo ou organização. Terminal: corrija e reenvie com novo POST |
| (envio) | `ACCEPTED` | passou na validação de entrada |
| `ACCEPTED` | `DISCARDED` | erro semântico no processamento |
| `ACCEPTED` | `PAIRED` | contraparte encontrada e campos iguais. Terminal |
| `ACCEPTED` | `PAIRED_INCONSISTENT` | contraparte encontrada, campos divergentes |
| `ACCEPTED` | `UNPAIRED` | contraparte ainda não reportou |
| `UNPAIRED` | `PAIRED` / `PAIRED_INCONSISTENT` | contraparte chegou |
| `UNPAIRED` | `SINGLE` | reporte que não terá par. Terminal |
| `PAIRED_INCONSISTENT` | `PAIRED` | previsto, mas o processo de correção não está definido |

**Regra de pareamento**: casa por `fapiInteractionId`; depois compara `clientOrgId`, `serverOrgId`, `statusCode`, `httpMethod` e `endpoint`. Qualquer diferença resulta em `PAIRED_INCONSISTENT`.

### Envio, resposta e consulta
- Os reportes devem ser enviados em lotes, "ainda que sejam poucos reportes por lote", com no máximo 5.000 por requisição (`conhecimento/docs/pcm/especificacoes-de-reporte/reporte.md`).
- 200 significa todos aceitos; 207 significa que há ao menos um descartado.
- Reporte `DISCARDED` não pode ser modificado: o reportador deve corrigir o registro e reenviar via POST. A janela para reporte é de até 7 dias.
- Consulta de um reporte: `GET /report-api/v1/private/report/<fapiInteractionId>` (a 3.9.3 traz um UUID fixo nesse caminho; ver Armadilhas). A leitura tem consistência eventual.

### Ciclo do MQD
Resposta GET 2xx -> `POST /ValidateResponse` -> 200 `{}` (só enfileirou) -> validação assíncrona -> relatório enviado por janela de tempo ou por quantidade, o que vier primeiro -> processamento no servidor central. Configuração sincronizada na inicialização e a cada 6 horas.

A FAQ do MQD (`conhecimento/docs/integ/motor-de-qualidade-de-dados/faq-mqd.md`, 2026-08-06) diz que o servidor central processa os resultados "semanalmente (tickets de qualidade) e mensalmente (cálculo do IQD no dia 15)". A página do item 2.5 (`conhecimento/docs/monit/indice-de-qualidade-de-dados-iqd/2.5.-indice-de-qualidade-dos-dados-iqd.md`, 2026-11-30) registra, na versão de 27/11/2026, a "Exclusão do Índice de Resolução (IR) e dos tickets de qualida" (texto cortado na fonte) e a "Disponibilização do resultado a partir do dia 10 do mês seguinte". A base não diz qual prevalece.

## 4. Erros

### HTTP da PCM (`conhecimento/specs/pcm-3.9.3.md`)

| HTTP | Quando |
|---|---|
| 200 | todos os itens aceitos |
| 207 | ao menos um item descartado (até se forem todos); itens na mesma ordem do envio |
| 400 | corpo que não é um array |
| 401 / 403 | token ausente ou inválido / sem permissão |
| 406 | em `POST /report-api/v1/private/report/`: "cliente já previamente identificado (autenticado) não é autorizado a acessar um determinado recurso"; nos POST de Hybrid Flow, Dados Abertos, Estoque e Portabilidade: "cliente espera uma resposta diferente de application/json usando o header Accept" |
| 413 | declarado sem descrição; o exemplo do YAML é "Record limit exceeded" |
| 415 | nos POST de Hybrid Flow, Dados Abertos, Estoque e Portabilidade: "requisição envia um Content Type diferente de application/json"; em `POST /report-api/v1/private/report/` e CIBA, sem descrição, com o exemplo "Unsupported Media Type" |
| 429 | limite de requisições |
| 500 | erro interno |

O manual (`conhecimento/docs/pcm/primeiros-passos/manual-de-integracao.md`, 2026-12-09) mostra 400 com `DISCARDED` para reporte com campo ausente ou inválido. A OpenAPI 3.9.3 mantém o que dizia a 3.9.0: item inválido é **207**, mesmo se todos falharem, e 400 é só corpo que não é array. A base não diz qual reflete a implementação.

### Mensagens de descarte

| Mensagem | Causa e correção |
|---|---|
| `Missing property` | campo obrigatório ausente |
| `Unlisted endpoint` | `endpoint` fora da lista, com path real ou versão não aceita (ex.: payments v4) |
| `Requester id mismatch with` | orgId do papel reportado diferente da organização do certificado |
| `Additional property not allowed` | propriedade que não está na especificação da API. "Um erro comum é a escrita errada de um campo existente" |
| `Report is too old` | `timestamp` com mais de 7 dias |
| `OrganisationId doesn't exist on Directory` | orgId inexistente no Diretório |
| `processTimespan must be greater than zero` | valor zero ou negativo |

Lista por campo: `references/operacao-tickets-e-erros.md`.

### HTTP do MQD
200 `{}`: recebido e enfileirado, **não** significa válido. 400: `serverOrgId: Not found or bad format.`, `endpointName: Not found or bad format.`, `endpointName: Unsupported endpoint.`

## 5. Armadilhas
- **`dropReason` de falha técnica**: até a 2026C era `NO_CREDENTIAL`; desde a 2026D é `CREDENTIAL_UNAVAILABLE`. `NO_CREDENTIAL` só com ausência **comprovada** de credencial. Isso afeta quem conta como cliente na IN 706. Fonte: `conhecimento/docs/pcm/documentacoes-auxiliares/campo-dropreason-documentacao-funcional-para.md`.
- **Enums de fluxo diferentes**: em consents v3, `authorisationFlowIntent` aceita `HYBRID_FLOW` e `CIBA`; em payments e automatic-payments, `CIBA_FLOW`, `FIDO_FLOW`, `HYBRID_FLOW`.
- **Caixa dos booleanos**, nas tabelas de obrigatoriedade: `journeyIsLinked`, `isRetryAccepted` e `nfcPayment` usam `true`/`false`; `hasMinimumAmount`, `isFirstPayment` e `webhookEnable` usam `TRUE`/`FALSE`. As páginas de Jornada Otimizada ainda dizem TRUE/FALSE.
- **UUID fixo no caminho**: a OpenAPI 3.9.3 publica `GET /report-api/v1/private/report/8b74b673-272c-48ce-8967-fd34ca85a45a`, sem parâmetro. Na 3.9.0 o caminho era `GET /report-api/v1/private/report/{fapiInteractonId}`. O mesmo ocorre em `GET /report-api/v1/credit-portabilities/d78fc4e5-37ca-4da3-adf2-9b082bf92285`, já na 3.9.0.
- **Enums do YAML 3.9.3**: há enums que as release notes da 2026C dão como corrigidos (`' NONE'`, `' FIDO_FLOW'`, `'NO_CREDENTIAL, NONE'`, `'PAIRED '`, `PESSOA_JURÍDICA`) e valores diferentes dos da wiki (`isRetryAccepted` e `nfcPayment` em maiúsculas; `payments/status` sem WITHDRAW e CHANGE). Lista em `references/openapi-3.9.3.md`.
- **Tudo é string** dentro de `additionalInfo`, com exceção de objetos e listas documentados.
- **`errorCodes`**: desde 08/12/2026, só para **422** e só o primeiro código. As release notes de 17/11 ainda dizem 4XX ou 5XX.
- **`paymentDate` e `paymentSchedule`** são mutuamente excludentes.
- **SLA de 99%**: `PAIRED_INCONSISTENT` só conta como enviado no caso CLIENT 408 com 15.000 ms ou mais; os demais contam como faltantes.
- **`expirationDateTime`**: a obrigatoriedade diz para não enviar com prazo indeterminado, mas a validação critica nulo ou vazio. A base não resolve.
- **MQD reiniciado perde o que não enviou**: não persiste estado local. O manual recomenda "realizar a atualização em janelas de menor tráfego".
- **`endpointName` do MQD não tem `/open-banking`** (`/accounts/v2/accounts`); o `endpoint` da PCM tem.
- **MQD e Dados Abertos**: o OpenAPI 2.4.0 cita três grupos, mas a FAQ e a tabela de endpoints só listam Dados do Cliente e Portabilidade de Crédito.

## 6. Mapa de documentos

| Pergunta | Arquivo |
|---|---|
| Como integrar e autenticar? | `conhecimento/docs/pcm/primeiros-passos/manual-de-integracao.md` |
| Este endpoint é aceito? | `conhecimento/docs/pcm/primeiros-passos/endpoints-aceitos-pela-pcm.md` |
| Que campos envio (cadastrais e transacionais / pagamentos)? | `conhecimento/docs/pcm/especificacoes-por-dominio-dados-1279426561/campos-obrigatorios-e-opcionais-dc.md`, `conhecimento/docs/pcm/especificacoes-por-dominio-pagam/campos-obrigatorios-e-opcionais-sv.md` |
| additionalInfo de dados | `conhecimento/docs/pcm/regras-de-obrigatoriedade-additi/` |
| additionalInfo de pagamentos, JSR, Pix Automático | `conhecimento/docs/pcm/regras-de-obrigatoriedade-additi-1212121089/` |
| Por que levei ticket de qualidade? | `regras-de-validacao-*` do domínio, nas pastas `regras-de-validacao-*` e `especificacoes-por-dominio-*` de `conhecimento/docs/pcm/` |
| Por que foi descartado? | `regras-de-descarte-*` do domínio, nas pastas `especificacoes-por-dominio-*` de `conhecimento/docs/pcm/`; `conhecimento/docs/pcm/gestao-operacional/troubleshooting-pcm.md` |
| Como é o pareamento? | `conhecimento/docs/pcm/especificacoes-de-reporte/processamento.md` |
| SLA de 95% / 99% / Estados de Pagamento | `conhecimento/docs/pcm/notificacoes-via-ticket/sla-de-envio-de-reportes-95-ate-08-00h-de-d.md`, `.../sla-de-envio-de-reportes-99-ate-7-dias-da-tr.md`, `.../sla-de-envio-estados-de-pagamento-sv.md` |
| O que mudou e quando? | `conhecimento/docs/pcm/controle-de-versoes/changelog-completo.md`, `conhecimento/docs/pcm/controle-de-versoes/release-notes.md`, `conhecimento/docs/pcm/controle-de-versoes/release-candidate.md` (mesma pasta) |
| dropReason | `conhecimento/docs/pcm/documentacoes-auxiliares/campo-dropreason-documentacao-funcional-para.md` |
| CIBA | `conhecimento/docs/pcm/documentacoes-auxiliares/reportes-ciba-na-pcm-guia-de-implementacao.md`, `conhecimento/docs/pcm/especificacoes-por-dominio-ciba/` |
| Instalar / depurar o MQD | `conhecimento/docs/integ/motor-de-qualidade-de-dados/mqd-manual-de-instalacao.md`, `conhecimento/docs/integ/motor-de-qualidade-de-dados/mqd-troubleshooting-mqd.md` |
| Endpoints do MQD | `conhecimento/docs/integ/motor-de-qualidade-de-dados/tabela-de-endpoints-validados-pelo-motor-de.md` |
| Fórmula do IQD | skill `ofb-monitoramento` |
| Planilhas semanais | `conhecimento/docs/ops/diretrizes-tecnicas-e-operaciona/processo-de-coleta-de-dados-de-indicadores-p.md` |

Não use como regra vigente nada em `conhecimento/docs/hist/pcm/arquivo-historico/` nem em `conhecimento/docs/hist/integ/mqd-arquivo-historico/`, mesmo com `historico: false` no frontmatter.

## 7. Como buscar

```bash
python3 "<raiz>/scripts/buscar.py" "dropReason CREDENTIAL_UNAVAILABLE" -n 8
python3 "<raiz>/scripts/buscar.py" "paymentList" --em plataforma-de-coleta-de-metricas
python3 "<raiz>/scripts/buscar.py" "ValidateResponse" --em motor-de-qualidade-de-dados
python3 "<raiz>/scripts/buscar.py" "consentsStockList" --spec
```
Para um campo específico, `grep -rn "| nomeDoCampo |"` na pasta do domínio traz a linha de obrigatoriedade e a de validação.
