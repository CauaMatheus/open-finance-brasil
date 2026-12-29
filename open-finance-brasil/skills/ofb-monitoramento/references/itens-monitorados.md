# Itens monitorados da IN BCB 706: cálculo e limiar

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo).

## 2.1.I Tempo de resposta
Fonte: `conhecimento/docs/monit/bsc-resiliencia-de-apis/2.1.i-tempo-de-resposta-de-apis.md` (v5)
- P95 diário por servidor, endpoint e versão major. Valor do CLIENT; do SERVER se a chamada estiver UNPAIRED.
- Fora do cálculo: `PAIRED_INCONSISTENT`, `DISCARDED`, status 423, 429 e 529, `processTimespan` não positivo. Não se aplica a Webhook.
- Conforme: SLA respeitado em ao menos 90% dos dias (arredondado) e demais dias até SLA x 1,2.
- Evidências do painel: no máximo 6 por endpoint, reprocessadas semanalmente: "um xfapi exibido em uma semana pode não aparecer na próxima, mesmo com os mesmos filtros".

## 2.1.II Disponibilidade
Fonte: `conhecimento/docs/monit/bsc-resiliencia-de-apis/2.1.ii-disponibilidade-das-apis.md` (v5)
- Agrupa por minuto, horário de Brasília. O minuto está disponível com 95% ou mais de sucesso.
- Válidas: 2xx, 5xx, 408 e 422. Sucesso: 2xx e 422. Erro: 5xx e 408. Fora: `PAIRED_INCONSISTENT`.
- Diária ≥ 95% todos os dias; longa (média móvel de 90 dias) ≥ 99,5% no último dia do mês.
- Sem requisição válida: disponibilidade indefinida, não 0%.
- Inclui `/register` e `/token`. Manutenção programada não isenta.
- Pagamentos, por categoria do Pix, média mensal: A 99,5%; B 99,0%; C 98,5%; D 95,0%.

## 2.1.III Status 529
Fonte: `conhecimento/docs/monit/bsc-resiliencia-de-apis/2.1.iii-volume-de-requisicoes-com-status-cod.md` (v3)
- Percentual diário de 529 sobre as válidas. Abaixo de 0,5% em ao menos 90% dos dias e nenhum dia acima de 5%. Por conglomerado.

## 2.2 Especificações, versões e modalidades
Pasta `conhecimento/docs/monit/governanca/`. A numeração dos títulos das páginas não coincide com os incisos da tabela do POP; cite sempre a página.

| Página | O que mede |
|---|---|
| `2.2.i.-acompanhamento-de-implementacao-de-ve.md` (28/04/2026) | marcos de maturidade, certificação, publicação e operação. Falha no go-live sempre sujeita a medida; os demais marcos, se corrigidos no SLA do ticket, não |
| `2.2.ii.-acompanhamento-de-versoes-implementa.md` (27/11/2026) | aderência medida por tickets da FVP. Corrigido no SLA: registrado, não considerado para medida |
| `2.2.iii.-cumprimento-regulatorio-das-modalid.md` (01/12/2026) | papéis, flags e APIs publicadas no Diretório, apurados no dia 1. Uma regra violada torna o conglomerado desconforme |
| `2.2.iv.-retirada-das-versoes-antigas-das-api.md` (28/04/2026) | versão aposentada ainda no Diretório ou respondendo em produção |

Regras de modalidade (2.2.III):
- Papel DADOS: cada servidor publica `consents`, `resources` e `customer`, exceto servidor só de pagamento.
- Papel CONTA: `payments-consents`, `payments-pix`, `payments-recurring-consents`, `payments-pix-recurring-payments`; `enrollments`, a partir de 2026, para os obrigatórios no Pix; Pix Automático: `payments-recurring-consents-automatic` e `payments-pix-recurring-payments-automatic`, com opt-out por servidor exclusivamente PJ. Todos os servidores devem cumprir. A cabeça do conglomerado precisa da flag `Homologada no Pix Tester`.
- Receptora (regra de reciprocidade): "ter pelo menos um servidor de autorização com o conjunto de APIs obrigatórias de dados". Apuração por instituição.
- Waiver concedido pelo BCB: a instituição "apresenta a cópia da comunicação correspondente".
- Opt-out de `enrollments`, para instituição não obrigatória no arranjo Pix: "se sustenta pela autodeclaração da instituição, desde que coerente com a regra". Vale por instituição.
- Opt-out de Pix Automático: a instituição pode solicitar para os servidores exclusivamente PJ. Vale por servidor.

## 2.3 Tickets
Fonte: `conhecimento/docs/monit/governanca/2.3.-metas-de-prazo-maximo-para-atendimento.md` (26/11/2026)
- Fotografia às 00:00 do dia 1. Conforme com 80% ou mais no SLA **e** nenhum ticket atrasado mais de 2x o SLA. As duas condições são cumulativas.
- SLA por categoria: IN BCB 588.
- Desde a apuração de outubro/2026 saem os tickets de Jornada UX em ENCAMINHADO PARA N3 ANÁLISE TÉCNICA.

## 2.4 Reporte de informações
Fonte: `conhecimento/docs/monit/bsc-resiliencia-de-apis/2.4-reporte-de-informacoes.md` (v4)

| Janela | Meta por API | Desconforme se |
|---|---|---|
| até 8h do dia seguinte | 95% | meta não atingida em mais de 3 dias do mês, mesmo com os 99% cumpridos |
| até 7 dias | 99% | UNPAIRED + PAIRED_INCONSISTENT acima de 1% |
| MQD | reporte diário | mais de 3 dias sem reporte esperado em uma ou mais APIs |

- Cálculo dos 99% em 7 dias: documentos divergem. `conhecimento/docs/monit/bsc-resiliencia-de-apis/2.4-reporte-de-informacoes.md` (09/06/2026) aponta desconformidade com "status UNPAIRED e PAIRED_INCONSISTENT>1%" e não cita exceção. `conhecimento/docs/pcm/notificacoes-via-ticket/sla-de-envio-de-reportes-99-ate-7-dias-da-tr.md` (v1.0.2, 08/12/2026) traz exceção: se o `PAIRED_INCONSISTENT` estiver no role CLIENT, com statusCode 408 e `processTimeSpan` igual ou superior a 15.000 ms, "tanto o reporte do role CLIENT quanto o do role SERVER da mesma interação são considerados enviados". A base não diz qual prevalece.
- 70% e 75%, ainda no texto, são as metas antigas. As atuais valem desde 01/07/2025 (IN 575, mantidas pela IN 706).
- Status de reporte no painel: `LATE` prejudica só a 8h; `PAIRED_INCONSISTENT` só a 7d; `MISSING` prejudica as duas. `Reportado por`: `SELF` ou `COUNTERPARTY`.
- Instabilidade comprovada da PCM dispensa a meta das 8h, não a de 7 dias.
- Nota: conforme de 7 (99%) a 10 (100%). Não conforme: o texto diz nota linear, "sendo 85% ou menos de reporte em 7 dias atribui-se nota 0 e 100% de reporte atribuída nota 10"; uma tabela da mesma página traz "<6" e a outra traz "5<= nota <7" e ">5". A página não diz qual prevalece.

## 2.5 IQD
Fonte: `conhecimento/docs/monit/indice-de-qualidade-de-dados-iqd/2.5.-indice-de-qualidade-dos-dados-iqd.md` (27/11/2026)
- Por família: IQF = IC x FC. Ponderado: IQA = IQF x IA. IQD = soma dos IQA. Conforme com 0,95 ou mais.
- Mês civil; resultado a partir do dia 10. Família sem reporte obrigatório: FC = 1,0. Sem requisições: IQA = 0.
- Dia: `conhecimento/docs/integ/motor-de-qualidade-de-dados/faq-mqd.md` (06/08/2026) diz "cálculo do IQD no dia 15"; a página da métrica (30/11/2026) diz resultado disponibilizado "a partir do dia 10". A base não diz qual prevalece.

## 2.6.1 Jornada do cliente
Fonte: `conhecimento/docs/monit/experiencia-do-usuario/2.6.i.-experiencia-do-cliente-jornada-do-cli.md` (v1, 14/05/2026)
- Conforme se, no SLA, **todos** os tickets de Não Conformidade do ciclo estiverem em CORREÇÃO IMPLEMENTADA, AGUARDANDO VALIDAÇÃO DA NÃO CONFORMIDADE, EM VALIDAÇÃO DE EVIDÊNCIA ou ATENDIMENTO ENCERRADO.
- Uma marca falha derruba o conglomerado. Pilotos ficam de fora.

## Painel de produtos
Fontes: `conhecimento/docs/monit/bsc-produtos/panorama-do-ecossistema.md`, `conhecimento/docs/monit/bsc-produtos/2.1-e-2.4-resiliencia-de-apis.md`
- Média Geral = média simples de sete notas: Conversão, Efetivação, Tempo de Resposta, Disponibilidade, Reporte, UX e FVP.
- Todos os participantes veem os resultados de todos os conglomerados.
- Tráfego da FVP é excluído pelos `orgid` `d7384bd0-842f-43c5-be02-9d2b2d5efc2c`, `1dbfe32a-5f1e-4841-a30c-9f1b5f24ad36` e `b2a8233c-eda6-4c46-8263-813d71508f1b`.
