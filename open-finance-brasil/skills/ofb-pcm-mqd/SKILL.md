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

A 3.9.3 vem do link "Download da Especificação" da página oficial (2026-11-18), que aponta para o branch `feature/correct-paths` do repositório `pcm-specs`, não para o principal. O `info.version` do YAML diz `1.0.0`: identifique a versão pelo nome do arquivo. Ela acrescenta 6 rotas CIBA (24 operações no total), mas **não acompanhou toda a release 2026D**: ver `references/openapi-3.9.3.md`. Onde divergir das tabelas por domínio em `conhecimento/docs/pcm/especificacoes-por-dominio/` (atualizadas até 22/12/2026), prevalece a wiki.

**CIBA em produção**: as release notes (`conhecimento/docs/pcm/controle-de-versoes/release-notes.md`, 2026-11-19) listam a "Ingestão dos reportes CIBA" na release 2026D, de 17/11/2026. Já `conhecimento/docs/pcm/controle-de-versoes/release-candidate.md` (2026-11-16, mais antiga) traz "Em desenvolvimento", e `conhecimento/docs/pcm/especificacoes-por-dominio-ciba/regras-de-descarte-ciba.md` (2026-12-22) ainda se declara "Rascunho", a confirmar contra a implementação. A base não confirma de forma expressa a ingestão ativa em produção: teste no sandbox e confirme com a PCM.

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
8. Campos: `fapiInteractionId`, `endpoint`, `statusCode` (200 a 599), `httpMethod`, `timestamp`, `processTimespan`, `clientOrgId`, `serverOrgId`, `role`, `additionalInfo`; **só no CLIENT**: `clientSSId` e `endpointUriPrefix`. `additionalInfo` vazio vai como `{}`.
9. `endpoint` é o **template da lista aceita**, nunca o path real: `/open-banking/accounts/v2/accounts/{accountId}`. Fonte: `conhecimento/docs/pcm/primeiros-passos/endpoints-aceitos-pela-pcm.md`.
10. `fapiInteractionId` é único por par requisição/resposta. Não reutilize na paginação nem na jornada; UUID zerado é descartado. A tabela de campos (v1.0.3, 2026-11-18) o exige dos dois lados; a OpenAPI 3.9.3 não o lista em `required` em nenhum dos papéis (na 3.9.0, era obrigatório no SERVER), mas a descrição o exige sempre que o `x-fapi-interaction-id` foi gerado ou recebido, inclusive em 4xx, 408 e 5xx. Passar no schema não basta: envie sempre.
11. `processTimespan` em ms, **maior que zero**. CLIENT: de imediatamente antes da requisição até o **último byte recebido**. SERVER: da chegada no gateway até o **último byte enviado** (release 2026D). Tipo `number`, com decimais (na 3.9.0 era `integer`). A descrição do CLIENT na OpenAPI 3.9.3 e em `conhecimento/docs/pcm/especificacoes-de-reporte/reporte.md` (2026-08-26) ainda diz "primeiro byte": prevalece a regra da 2026D.
12. Timeout: o CLIENT pode encerrar com 15 s ou mais e reporta **408**. O SERVER que encerra por requisição incompleta também reporta 408.
13. `additionalInfo` é quase todo do CLIENT; do SERVER só `dropReason`, no POST que cria consentimento ou vínculo, em **todos** os códigos HTTP, mesmo sem drop (`NONE`).

### Prazos
14. **95% até 08:00 (Brasília) de D+1**, por endpoint e método. **99% em até 7 dias**; depois disso o reporte é descartado (`Report is too old`). Fonte: `conhecimento/docs/pcm/notificacoes-via-ticket/`.
15. Estados de Pagamento: sem percentual; **qualquer** reporte depois das 08:00 de D+1 gera ticket. Estoque: até 08h00 do dia seguinte.
16. Limite de taxa: "atualmente, 300 req/s"; acima disso, 429. Fonte: respostas 429 em `conhecimento/specs/pcm-3.9.3.md`.

### MQD
17. Instalação obrigatória no modo **TRANSMITTER**; o modo RECEIVER é opcional e exige uma segunda instalação (`conhecimento/docs/integ/motor-de-qualidade-de-dados/mqd-manual-de-instalacao.md`). A FAQ diz que todas as participantes devem instalar e manter operacional.
18. A cada resposta GET, chame `POST /ValidateResponse` com headers `x-fapi-interaction-id`, `serverOrgId`, `endpointName` e o corpo original da resposta. `serverOrgId` é a **contraparte**: no modo TRANSMITTER, é a receptora.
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

**Regra de pareamento**: casa por `fapiInteractionId`; depois compara `clientOrgId`, `serverOrgId`, `statusCode`, `httpMethod` e `endpoint`. Qualquer diferença resulta em `PAIRED_INCONSISTENT`. Causa típica: CLIENT reporta 408 e o SERVER reporta 200.

### Envio diário recomendado
1. Obter o token e guardar até perto da expiração.
2. Enviar lotes de até 5.000, de forma contínua, sem deixar para a madrugada.
3. Ler **cada item** da resposta: 200 significa todos aceitos; 207 significa que há descartado.
4. Corrigir os `DISCARDED` e reenviar dentro de 7 dias.
5. Conferir os `UNPAIRED` com `GET /report-api/v1/private/report/<fapiInteractionId>` (a 3.9.3 traz um UUID fixo nesse caminho; ver Armadilhas). A leitura tem consistência eventual.

### Ciclo do MQD
Resposta GET -> `POST /ValidateResponse` -> 200 `{}` (só enfileirou) -> validação assíncrona -> relatório enviado por janela de tempo ou por quantidade, o que vier primeiro -> tickets semanais e IQD mensal. Configuração sincronizada na inicialização e a cada 6 horas.

## 4. Erros

### HTTP da PCM (`conhecimento/specs/pcm-3.9.3.md`)

| HTTP | Quando |
|---|---|
| 200 | todos os itens aceitos |
| 207 | ao menos um item descartado (até se forem todos); itens na mesma ordem do envio |
| 400 | corpo que não é um array |
| 401 / 403 | token ausente ou inválido / sem permissão |
| 406 | `Accept` não atendido |
| 413 / 415 | declarados na ficha sem descrição; pela semântica HTTP, corpo grande demais e tipo de mídia não suportado |
| 429 | limite de requisições |
| 500 | erro interno |

O manual (`conhecimento/docs/pcm/primeiros-passos/manual-de-integracao.md`, 2026-12-09) mostra 400 com `DISCARDED` para reporte com campo ausente ou inválido. A OpenAPI 3.9.3 mantém o que dizia a 3.9.0: item inválido é **207**, mesmo se todos falharem, e 400 é só corpo que não é array. A base não diz qual reflete a implementação. Trate os dois: em 400, leia o corpo antes de reenviar o lote.

### Mensagens de descarte mais comuns

| Mensagem | Causa e correção |
|---|---|
| `Missing property` | campo obrigatório ausente |
| `Unlisted endpoint` | `endpoint` fora da lista, com path real ou versão não aceita (ex.: payments v4) |
| `Requester id mismatch with` | orgId do papel reportado diferente da organização do certificado |
| `Additional property not allowed` | ex.: `clientSSId` em reporte SERVER, `role` em Dados Abertos |
| `Report is too old` | `timestamp` com mais de 7 dias |
| `OrganisationId doesn't exist on Directory` | orgId inexistente no Diretório |
| `processTimespan must be greater than zero` | valor zero ou negativo |

Lista por campo: `references/operacao-tickets-e-erros.md`.

### HTTP do MQD
200 `{}`: recebido e enfileirado, **não** significa válido. 400: `serverOrgId: Not found or bad format.`, `endpointName: Not found or bad format.`, `endpointName: Unsupported endpoint.`

## 5. Armadilhas
- **Tratar 207 como sucesso.** É a principal causa de SLA perdido sem alarme.
- **`dropReason` de falha técnica**: até a 2026C era `NO_CREDENTIAL`; desde a 2026D é `CREDENTIAL_UNAVAILABLE`. `NO_CREDENTIAL` só com ausência **comprovada** de credencial. Isso afeta quem conta como cliente na IN 706. Fonte: `conhecimento/docs/pcm/documentacoes-auxiliares/campo-dropreason-documentacao-funcional-para.md`.
- **Enums de fluxo diferentes**: em consents v3, `authorisationFlowIntent` aceita `HYBRID_FLOW` e `CIBA`; em payments e automatic-payments, `CIBA_FLOW`, `FIDO_FLOW`, `HYBRID_FLOW`.
- **Caixa dos booleanos**: `journeyIsLinked`, `isRetryAccepted` e `nfcPayment` usam `true`/`false`; `hasMinimumAmount`, `isFirstPayment` e `webhookEnable` usam `TRUE`/`FALSE`. As páginas de Jornada Otimizada ainda dizem TRUE/FALSE.
- **UUID fixo no caminho**: a OpenAPI 3.9.3 publica `GET /report-api/v1/private/report/8b74b673-272c-48ce-8967-fd34ca85a45a`, sem parâmetro. Tudo indica um exemplo gravado no lugar de `{fapiInteractonId}`, como estava na 3.9.0. Cliente gerado do YAML consultaria sempre o mesmo reporte: troque pelo parâmetro. O mesmo ocorre em `GET /report-api/v1/credit-portabilities/d78fc4e5-37ca-4da3-adf2-9b082bf92285`, já na 3.9.0.
- **Gerar código ou validar pelo YAML 3.9.3**: há enums com defeito (`' NONE'`, `' FIDO_FLOW'`, `'NO_CREDENTIAL, NONE'`, `'PAIRED '`, `PESSOA_JURÍDICA`) e valores antigos (`isRetryAccepted` e `nfcPayment` em maiúsculas; `payments/status` sem WITHDRAW e CHANGE). Lista em `references/openapi-3.9.3.md`.
- **Tudo é string** dentro de `additionalInfo`, com exceção de objetos e listas documentados.
- **`errorCodes`**: desde 08/12/2026, só para **422** e só o primeiro código. As release notes de 17/11 ainda dizem 4XX ou 5XX.
- **`paymentDate` e `paymentSchedule`** são mutuamente excludentes.
- **SLA de 99%**: `PAIRED_INCONSISTENT` só conta como enviado no caso CLIENT 408 com 15.000 ms ou mais; os demais contam como faltantes.
- **`expirationDateTime`**: a obrigatoriedade diz para não enviar com prazo indeterminado, mas a validação critica nulo ou vazio. A base não resolve.
- **MQD reiniciado perde o que não enviou**: não persiste estado local. Atualize em horário de baixo tráfego.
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
| Por que levei ticket de qualidade? | `regras-de-validacao-*` do domínio, em `conhecimento/docs/pcm/especificacoes-por-dominio/` |
| Por que foi descartado? | `regras-de-descarte-*` do domínio, em `conhecimento/docs/pcm/especificacoes-por-dominio/`; `conhecimento/docs/pcm/gestao-operacional/troubleshooting-pcm.md` |
| Como é o pareamento? | `conhecimento/docs/pcm/especificacoes-de-reporte/processamento.md` |
| SLA de 95% / 99% / Estados de Pagamento | `conhecimento/docs/pcm/notificacoes-via-ticket/sla-de-envio-de-reportes-95-ate-08-00h-de-d.md`, `.../sla-de-envio-de-reportes-99-ate-7-dias-da-transacao.md`, `.../sla-de-envio-estados-de-pagamento-sv.md` |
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
