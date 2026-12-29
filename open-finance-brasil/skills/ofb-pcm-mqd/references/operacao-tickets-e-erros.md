# Operação da PCM: SLAs, tickets e descartes

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo).

## SLA de 95% (D+1, 08:00 de Brasília = 11:00 UTC)
Fonte: `conhecimento/docs/pcm/notificacoes-via-ticket/sla-de-envio-de-reportes-95-ate-08-00h-de-d.md` (v1.0.5)

- Escopo: dados cadastrais e transacionais, Pagamentos, Estoque de Consentimentos.
- Por **endpoint e método**, em cada dia: `SLA = [1 - (faltantes / esperados)] * 100`
  - faltantes: reportes que outras instituições enviaram contra você e que ficaram sem par
  - esperados: recebidos até D+1 08:00 + faltantes
- Um único endpoint abaixo de 95% já abre ticket, seja qual for o total do dia.
- Exemplo da página: 18 recebidos, 2 faltantes: `[1 - (2/20)] * 100 = 90%`, abre ticket.
- Tolerância: a FAQ (`conhecimento/docs/pcm/gestao-operacional/faq-pcm.md`, 2026-12-09) diz que a meta diária pode ser infringida até 4 vezes em 30 dias corridos e até 10 vezes em 90 dias. O item 2.4 (`conhecimento/docs/monit/bsc-resiliencia-de-apis/2.4-reporte-de-informacoes.md`, 2026-06-09) dá como desconformidade o não atendimento da meta diária "superior a 3 dias do mês de apuração". A página do ticket não menciona tolerância. A base não diz qual prevalece.

## SLA de 99% (7 dias)
Fonte: `conhecimento/docs/pcm/notificacoes-via-ticket/sla-de-envio-de-reportes-99-ate-7-dias-da-tr.md` (v1.0.2)

- Escopo: dados cadastrais e transacionais e Pagamentos. Mesma granularidade: endpoint e método.
- Contam como **enviados**: `PAIRED`; e `PAIRED_INCONSISTENT` com role CLIENT, `statusCode` 408 e `processTimeSpan` de 15.000 ms ou mais (vale para os dois lados da interação).
- Contam como **não pareados**: `UNPAIRED` e os demais `PAIRED_INCONSISTENT`.
- `SLA = [1 - (não pareados / esperados)] * 100`.
- Até 08/12/2026 a página dizia "inferior a 15.000 ms"; foi corrigida.

## Estados de Pagamento
Fonte: `conhecimento/docs/pcm/notificacoes-via-ticket/sla-de-envio-estados-de-pagamento-sv.md` (v1.0.2)
- Sem percentual mínimo. Cada reporte recebido após D+1 08:00 abre ticket. Apuração em D+2.
- Data de referência: `eventDateTime`.

## Não pareados
Fonte: `conhecimento/docs/pcm/notificacoes-via-ticket/reportes-nao-pareados.md` (v1.0.1)
- Escopo inclui Portabilidade de Crédito. Mínimo de 95% de pareamento desde 01/07/2025, citando a Normativa 575.
- Exemplo da página: 5 reportes enviados contra A (2, 3, 4, 5 e 8) e não pareamento de 2/5 = 40%. O texto diz que 3 e 5 "foram enviados pela organização A"; o diagrama da mesma página os traz como "Não Pareado com A" e calcula (3+5)/(2+3+4+5+8).

## Tipos de ticket e evidências

| Ticket | Página | Chaves da evidência |
|---|---|---|
| SLA 95% | `conhecimento/docs/pcm/notificacoes-via-ticket/sla-de-envio-de-reportes-95-ate-08-00h-de-d.md` | `org_faltante`, `endpoint`, `httpmethod`, `perc_sla`, `evidencias_de_xfapi` |
| SLA 99% | `conhecimento/docs/pcm/notificacoes-via-ticket/sla-de-envio-de-reportes-99-ate-7-dias-da-tr.md` | consolidado: `percentual_sla_endpoint_metodo`, `total_unpaired`, `total_paired_inconsistent`; detalhamento lado a lado: `statuscode_reportada` x `statuscode_reportadora`, `processtimespan_*` |
| Estados de Pagamento | `conhecimento/docs/pcm/notificacoes-via-ticket/sla-de-envio-estados-de-pagamento-sv.md` | `qtd_reportes_fora_sla`, `evidencias_reports` |
| Qualidade | `conhecimento/docs/pcm/notificacoes-via-ticket/qualidade-de-dados.md` | `message`, `fapi_ids` (Hybrid Flow: `reportId`) |
| Descartados | `conhecimento/docs/pcm/notificacoes-via-ticket/reportes-descartados.md` | `error1` a `error6`, `evidencias_de_fapi_discarded`, `evidencias_de_reportid_discarded` |
| Não pareados | `conhecimento/docs/pcm/notificacoes-via-ticket/reportes-nao-pareados.md` | `contagem_unpaired_referencia`, `perc_unpaired_referencia`, `evidencias_de_xfapi` |

Cada caso traz até 5 identificadores por dia, "para facilitar a investigação das causas pelas organizações".

### Onde consultar as regras
- **PAIRED_INCONSISTENT**: os campos comparados são `clientOrgId`, `serverOrgId`, `statusCode`, `httpMethod` e `endpoint`.
- **Qualidade**: as regras de validação de cada campo estão em `regras-de-validacao-*` do domínio.
- **Descartado**: as mensagens de descarte de cada campo estão em `regras-de-descarte-*` do domínio.
- **Fora da janela de 7 dias**: ajustes e correções são "situações excepcionais, não sendo prevista a realização de análises ou reprocessamentos retroativos fora da janela estabelecida".

## Mensagens de descarte (API privada)
Fontes: `conhecimento/docs/pcm/especificacoes-por-dominio-dados-1279426561/regras-de-descarte-dc.md`, `conhecimento/docs/pcm/especificacoes-por-dominio-pagam/regras-de-descarte-sv.md`, `conhecimento/docs/pcm/gestao-operacional/troubleshooting-pcm.md`

Formato: `<tipo do erro>: <detalhe do erro>`, vários separados por `;`.

| Campo | Mensagem | Causa |
|---|---|---|
| corpo | `Invalid payload format` | não é array |
| `additionalInfo` | `Invalid type: additionalInfo: Required` | não enviado |
| `additionalInfo` | `additionalInfo should not be empty` | vazio. A página de descarte (v1.0.1, 2026-11-17) diz "deve ser informada uma matriz vazia" e, para tipo inválido, "esperado objeto"; a tabela de campos (v1.0.2, 2026-11-18) e a OpenAPI 3.9.3 (página de 2026-11-18), "enviar como um objeto vazio: {}". A base não diz qual prevalece. |
| `clientOrgId`, `serverOrgId` | `Requester id mismatch with clientOrgId` / `serverOrgId` | papel reportado não é o da organização do certificado do token |
| `clientOrgId` | `clientOrgId 'xxxx' is invalid to role 'CLIENT'` | `clientOrgId` informado é inválido para o role CLIENT |
| `clientSSId`, `endpointUriPrefix` | `Unrecognized key(s) in object` | conteúdo do campo inválido |
| `fapiInteractionId` | `fapiInteractionId is required` | ausente |
| `fapiInteractionId` | `fapiInteractionId mismatch. Ensure the ID is not "00000000-...` | UUID zerado |
| `httpMethod` | `Invalid enum value` | ex.: HEAD, OPTIONS |
| `processTimespan` | `processTimespan must be greater than zero` | zero ou negativo |
| `statusCode` | `statusCode must be between 200 and 599` | fora da faixa |
| `timestamp` | `Report is too old` | mais de 7 dias |
| `endpoint` | `Unlisted endpoint` | fora da lista aceita |

Para `Report is too old`, a página de troubleshooting (2025-11-18) diz: "altere a propriedade timestamp para que o campo tenha data inferior a 7 dias". A tabela de campos (2026-11-18) define `timestamp` como a data e hora "do momento em que a chamada foi disparada". A FAQ (2026-12-09) diz que a PCM "não aceitará reportes enviados após decorrido este prazo" (D+7).

## Mudanças recentes
Fonte: `conhecimento/docs/pcm/controle-de-versoes/changelog-completo.md`

| Release | Mudança |
|---|---|
| 2026C (Informa 940, 26/08/2026) | endpoints de Pagamentos v4 removidos da lista; `tokenId` dispensado em 4xx/5xx; `statusSummary` só em 200; `cancellationReason` e `cancelledFrom` obrigatórios em Pagamentos; `paymentType` lido de `/data/payment/purpose` |
| 2026D (17/11/2026) | nova regra de `dropReason`; `journeyIsLinked`, `isRetryAccepted`, `nfcPayment` em minúsculas; `processTimespan` até o último byte; regras CIBA; descartes de Estados de Pagamento |
| ajustes de 08/12/2026 | `errorCodes` só em 422; `localInstrument` sem AUTO em Pagamentos e sem QRDN, QRES, APDN e APES em Pagamentos Automáticos; `consentId` de cadastrais dispensado em 4xx/5xx; critério de 15.000 ms do SLA de 99% |

O calendário de releases (`.../controle-de-versoes/calendario-de-releases.md`) só tem imagens na base.
