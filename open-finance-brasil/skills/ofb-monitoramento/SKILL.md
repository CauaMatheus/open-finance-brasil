---
name: ofb-monitoramento
description: "Monitoramento, NFR e testes em produção do Open Finance Brasil: tempo de resposta P95, disponibilidade 95%/99,5%, HTTP 429/423/529/504, TPM, TPS, limites operacionais, pagination-key, /outages e indisponibilidade programada, IN BCB 706, itens monitorados 2.1 a 2.6, limiares e notas, IQD, taxa de conversão e efetivação, contestação, Relatório de Desconformidade, Plano de Adequação, ocorrência reiterada, FVP manual (ciclo aberto/restrito) e automática, waiver, Software Statements da FVP, ciclo de UX, piloto, onboarding, flag Homologacao, painéis QuickSight. Use para saber se uma métrica está conforme, responder ticket de gestão de consequência, tratar falha de FVP ou dimensionar APIs. NÃO use para como reportar à PCM ou instalar o MQD (ofb-pcm-mqd), certificação pré-produção (ofb-certificacao) ou regras de cada API."
---

# Monitoramento, NFR, FVP e testes em produção

> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.
> **Busca:** `python3 "<raiz>/scripts/buscar.py" "termos"`. No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` (versões antigas ficam em `conhecimento/docs/hist/`) e `conhecimento/specs/`.
> **Prazo, go live ou obrigatoriedade que a base não traz:** use a skill `ofb-informes`, que consulta os informes oficiais. Não deduza a data.
> **Especificação e motor de conformidade:** a especificação é a verdade absoluta. O motor serve como base para criar testes unitários, para desenvolver e para o que a especificação não diz. Procure nos testes dele com `python3 "<raiz>/scripts/buscar.py" --motor "termos"`. Se os dois divergirem, siga a especificação e sempre aponte a divergência, para que seja criado um ticket ao motor: onde abrir está na skill `ofb-certificacao`, seção 8.

Abreviações das fontes (dentro de `conhecimento/docs/`):

Detalhe por assunto (leia só o necessário):
- `references/requisitos-nao-funcionais.md`: limites por endpoint, TPM, TPS, pagination-key, indisponibilidade programada
- `references/itens-monitorados.md`: cálculo, exclusões, limiar e nota de cada item da IN 706
- `references/conversao-e-efetivacao.md`: taxa de conversão, efetivação, tempos de experiência, painéis PF/PJ
- `references/gestao-de-consequencias.md`: ticket, contestação, Relatório, Plano, reiteradas, avaliação específica
- `references/fvp.md`: automática, manual, módulos, tickets, clients, erros
- `references/testes-em-producao-e-ux.md`: piloto, onboarding, restrição de usuários, ciclos de UX, painel unificado

## 1. Versões

| Tema | Versão na base | Página |
|---|---|---|
| Itens monitorados | IN BCB nº 706, de 29/01/2026 (Manual de Monitoramento 3.0) | `conhecimento/docs/monit/monitoramento-e-gestao-de-conseq/_index.md`, `conhecimento/docs/monit/procedimento-operacional-padrao/_index.md` |
| POP das instituições | 002, 02/10/2026 | `conhecimento/docs/monit/procedimento-operacional-padrao/_index.md` |
| 2.1.I Tempo de resposta | v5, 01/06/2026 | `conhecimento/docs/monit/bsc-resiliencia-de-apis/2.1.i-tempo-de-resposta-de-apis.md` |
| 2.1.II Disponibilidade | v5, 26/05/2026 | `conhecimento/docs/monit/bsc-resiliencia-de-apis/2.1.ii-disponibilidade-das-apis.md` |
| 2.1.III HTTP 529 | v3, 01/06/2026 | `conhecimento/docs/monit/bsc-resiliencia-de-apis/2.1.iii-volume-de-requisicoes-com-status-cod.md` |
| 2.4 Reporte | v4, 01/06/2026 | `conhecimento/docs/monit/bsc-resiliencia-de-apis/2.4-reporte-de-informacoes.md` |
| 2.6.2 Taxa de conversão | v4 vigente, 06/11/2026 | `conhecimento/docs/monit/2.6.2-taxa-de-conversao/2.6.2-taxa-de-conversao-v4-vigente.md` |
| Efetivação de pagamento | v2 vigente, 07/12/2026 | `conhecimento/docs/monit/efetivacao-de-pagamento/efetivacao-de-pagamento-v2-vigente.md` |
| NFR por endpoint | página de 28/10/2026 | `conhecimento/docs/geral/requisitos-nao-funcionais/referencia.md` |
| Indisponibilidade programada | página de 21/05/2026 | `conhecimento/docs/geral/requisitos-nao-funcionais/indisponibilidade-programada.md` |
| FVP Manual restrita | ciclo de Dezembro de 2026 | `conhecimento/docs/ops/fvp-manual-fornecedor/_index.md` |
| Ciclo de UX | 17º, Dez/2026 a Jan/2027 | `conhecimento/docs/geral/ciclo-monitoramento-da-jornada-d/17o-ciclo-de-monitoramento-da-jornada-ux.md` |

Este tema não tem OpenAPI próprio. As fichas das APIs ficam em `conhecimento/specs/`.

## 2. Regras essenciais

### Requisitos não funcionais
| Frequência | P95 máx. | TPM por origem | Chamadas/mês (mínimo) |
|---|---|---|---|
| Alta | 1.500 ms | 2.500 a 12.000+ conforme consentimentos ativos | 240 (420 em saldos e limites de Contas) |
| Média-alta | 1.500 ms | 2.000 | 120 |
| Média | 2.000 ms | 1.500 | 30 |
| Baixa | 4.000 ms | 1.000 (500 em Dados Abertos) | 8 |

Fontes: `conhecimento/docs/geral/requisitos-nao-funcionais/desempenho.md`, `conhecimento/docs/geral/requisitos-nao-funcionais/limites-de-trafego.md`, `conhecimento/docs/geral/requisitos-nao-funcionais/limites-operacionais.md`, `conhecimento/docs/geral/requisitos-nao-funcionais/referencia.md`.
- Timeout do cliente: 15 segundos (`conhecimento/docs/geral/requisitos-nao-funcionais/timeout.md`).
- TPS global mínimo: 300, com acréscimo de 150 a cada vez que o limite é atingido (`conhecimento/docs/geral/requisitos-nao-funcionais/limites-de-trafego.md`).
- TPM não se aplica a Token, DCR/DCM, Consents, Resources e Serviços. Limite operacional também não se aplica a Segurança, Dados Abertos e Serviços.
- Limite operacional é opcional para a transmissora; se existir, nunca abaixo do mínimo. Só conta resposta 2XX, e paginação não conta.

### Itens monitorados: quando está desconforme
| Item | Conforme se |
|---|---|
| 2.1.I | P95 diário dentro do SLA em ao menos 90% dos dias, e nos demais no máximo SLA x 1,2 |
| 2.1.II diária | ≥ 95% em todos os dias |
| 2.1.II longa | média móvel de 90 dias ≥ 99,5% no último dia do mês |
| 2.1.III | 529 abaixo de 0,5% das requisições válidas em ao menos 90% dos dias, e nenhum dia acima de 5% |
| 2.2 | sem marco, versão ou modalidade descumprida (ver referência) |
| 2.3 | ≥ 80% dos tickets no SLA **e** nenhum com atraso acima de 2x o SLA |
| 2.4 PCM | até 3 dias no mês abaixo de 95% até 8h de D+1, e ≥ 99% em 7 dias |
| 2.4 MQD | até 3 dias sem reporte esperado por API no mês |
| 2.5 | IQD ≥ 0,95 |
| 2.6.1 | todos os tickets de Não Conformidade do ciclo tratados no SLA |
| 2.6.2 | taxa ≥ (80% x TOP 3) - 3 p.p. |

Cálculo, exclusões e notas: `references/itens-monitorados.md` e `references/conversao-e-efetivacao.md`.
- Pagamentos na 2.1.II seguem a categoria do participante no Pix, por média mensal, e não os 95%/99,5% (mesma página da 2.1.II).
- A avaliação é por **conglomerado**, com exceções descritas em cada página. Na 2.2.III, "basta uma regra em desconformidade, em qualquer nível, para o conglomerado ficar em desconformidade". Na 2.3, ele fica em desconformidade "se qualquer instituição do grupo estiver não conforme". Na 2.6.1, basta "pelo menos um ticket" fora do SLA, "de qualquer uma de suas marcas participantes". No IQD, "As métricas de todas as organizações do grupo são somadas e as mesmas fórmulas são aplicadas".

### Indisponibilidade programada (`conhecimento/docs/geral/requisitos-nao-funcionais/indisponibilidade-programada.md`)
- Avisar por `/outages` ou Service Desk com pelo menos 12 horas de antecedência.
- Sábado, domingo ou feriado: até as 12h00 do último dia útil anterior, quando isso resultar em antecedência maior.
- Notificação incompleta é tratada como ausente, e a janela vira "não programada".
- Programada ou não, **toda** indisponibilidade conta no SLA.

### FVP e testes
- Clients dos Software Statements `44ffd907-2318-496b-ad91-07bbb0a836da` e `25402dd0-7553-477b-b635-b9ce79da18f2` **nunca** são apagados (`conhecimento/docs/ops/fvp-automatica/escopos-de-testes-e-base-teorica.md`).
- O processo de contestação da FVP "aplica-se exclusivamente aos Testes Restritos" (`conhecimento/docs/ops/tratamento-de-tickets-e-falhas/reexecucao-e-contestacao.md`). Para a Automática, a wiki do motor diz outra coisa: ver `references/fvp.md`.
- Testes em produção são obrigatórios antes de disponibilizar nova marca, produto ou serviço (`conhecimento/docs/ops/politica-de-testes-em-producao/diretrizes-gerais-dos-testes-em-producao.md`).

## 3. Fluxos

**Ticket mensal de gestão de consequência** (`conhecimento/docs/monit/procedimento-operacional-padrao/`)
```
ticket consolidador
  |- contestação (5 dias úteis) -- aceita --> métrica retirada ou ticket cancelado
  |- Relatório de Situações de Desconformidade (5 dias úteis)
  |       `- não entregue --> Plano de Adequação (10 dias úteis)
  |- 1ª ocorrência reiterada --> Plano de Adequação
  `- 2ª ocorrência reiterada --> Plano + comunicação ao BCB
taxa de conversão inferior a 60% --> avaliação específica (10 dias úteis), fluxo à parte
```

**Ticket de não conformidade de UX** (SLA de 10 dias úteis; `conhecimento/docs/geral/ciclo-monitoramento-da-jornada-d/gestao-dos-tickets-de-nao-conformidade.md`)
```
ENCAMINHADO N2 ATENDIMENTO -> EM ANÁLISE N2 -> EM ATENDIMENTO N2
 -> AGUARDANDO IMPLEMENTAÇÃO N2 -> CORREÇÃO IMPLEMENTADA
 -> EM VALIDAÇÃO DE EVIDÊNCIA | AGUARDANDO VALIDAÇÃO DA NÃO CONFORMIDADE
 -> ATENDIMENTO ENCERRADO | volta a ENCAMINHADO N2 ATENDIMENTO
```
O SLA para em EM CONTESTAÇÃO, ENCAMINHADO N3 ANÁLISE TÉCNICA, CORREÇÃO IMPLEMENTADA, EM VALIDAÇÃO DE EVIDÊNCIA e AGUARDANDO VALIDAÇÃO DA NÃO CONFORMIDADE. **Não** para em IMPLEMENTADA CORREÇÃO PARCIAL. Sobre CORREÇÃO IMPLEMENTADA, os anexos do Service Desk (24/11/2026) dizem que não pausa: ver a skill `ofb-operacao`.

**Falha na FVP Manual**
```
Aberto:   ticket -> instituição corrige e executa -> anexa log (zip) e/ou link -> direciona ao requisitante
          -> validação pela Associação -> encerra
Restrito: ticket -> corrige -> ticket de Reexecução (SLA pausado) -> fornecedor executa -> encerra ou retoma SLA
                 -> falha não é sua -> ticket de Contestação -> procedente encerra | improcedente retoma SLA
```

## 4. Erros HTTP ligados a limites

| Código | Quando | Conta como |
|---|---|---|
| 423 | excedeu o limite operacional mensal | excluído da 2.1.I |
| 429 | excedeu o TPM; uso exclusivo | excluído da 2.1.I; fora das requisições válidas da 2.1.II ("2xx, 5xx, 408 ou 422") |
| 529 | excedeu o TPS global | excluído da 2.1.I; medido na 2.1.III; 5XX: erro na 2.1.II |
| 504 | timeout segundo `conhecimento/docs/geral/requisitos-nao-funcionais/timeout.md` (página de 2022) | 5XX: erro na 2.1.II |
| 408 | timeout no reporte do cliente à PCM | erro na 2.1.II |
| 5XX | erro do servidor | erro na 2.1.II |
| 422 | erro de negócio | **sucesso** na 2.1.II |

## 5. Armadilhas

1. **Duas disponibilidades.** `conhecimento/docs/geral/requisitos-nao-funcionais/disponibilidade.md` (03/06/2024) descreve consulta a `GET /discovery/status` a cada 30 segundos. `conhecimento/docs/monit/bsc-resiliencia-de-apis/2.1.ii-disponibilidade-das-apis.md` (v5, 26/05/2026) calcula por minuto com dados da PCM. A base não diz qual prevalece.
2. **O tempo de resposta apurado é o do CLIENT.** O valor do SERVER só vale se a chamada estiver UNPAIRED.
3. **Não reportar à PCM afeta mais de um item.** Reduz a 2.4 e retira a chamada não pareada do denominador da conversão.
4. **`dropReason` mudou em 10/10/2026.** Antes só `NONE` e nulo entravam no denominador; agora só `NO_CREDENTIAL` sai.
5. **Mês da conversão não é o mês civil.** São semanas de sábado a sexta; a semana pertence ao mês da sua sexta-feira.
6. **Gatilho da avaliação específica.** O POP (`conhecimento/docs/monit/procedimento-operacional-padrao/avaliacao-especifica-diagnostico.md`, 13/10/2026) fala em "Taxa de Conversão inferior a 60%"; a página da 2.6.2 v4 (17/12/2026) usa a Taxa de Diagnóstico, 48% x TOP 3 (60% de 80% x TOP 3). A base não concilia os dois textos.
7. **Sucesso na primeira etapa de teste de longa duração não encerra ticket.** Só a última etapa encerra.
8. **Plano espelho.** O `Automatic FVP Mirror - Open FVP` "reúne parte dos testes realizados pela FVP Automática" (`conhecimento/docs/ops/fvp-automatica/testes-e-validacoes.md`). Segundo a wiki do motor, "Passar no Mirror não garante passar na FVP Automática" (`conhecimento/motor/wiki/FVP/PT/Automatica/Orientacoes-Gerais.md`).
9. **Contestação de item monitorado não reinicia o SLA**, e passada a janela não há outra.
10. **Horário da FVP Automática.** `conhecimento/docs/ops/fvp-automatica/escopos-de-testes-e-base-teorica.md` (18/08/2026): "todos os dias às 04:00". `conhecimento/docs/ops/fvp-automatica/_index.md` (04/12/2026): "diariamente em dias úteis". Wiki do motor, `conhecimento/motor/wiki/FVP/PT/Automatica/Orientacoes-Gerais.md` (sem data na página): "de segunda a sexta, às 04:00 UTC (01:00 BRT)". A wiki diz que, onde "um Informe ou uma página mais antiga diverge desta página quanto ao horário de execução ou à lista de clients, esta página descreve a ferramenta como ela roda hoje".
11. **Penalidades**: a base descreve plano, comunicação ao BCB e escalonamento; não traz valores de multa. Responda "a base não define".
12. **Páginas `v2` e `v3` da conversão e `v1` da efetivação** estão em `conhecimento/docs/hist/monit/`, com `historico: true`. Os títulos marcam como vigentes a v4 da conversão e a v2 da efetivação.

## 6. Mapa de documentos

| Pergunta | Arquivo |
|---|---|
| Limite de um endpoint específico | `conhecimento/docs/geral/requisitos-nao-funcionais/referencia.md` |
| Quando ampliar TPS | `conhecimento/docs/geral/requisitos-nao-funcionais/limites-de-trafego.md` |
| Como avisar manutenção | `conhecimento/docs/geral/requisitos-nao-funcionais/indisponibilidade-programada.md` |
| Por que fiquei desconforme em 2.1 | `conhecimento/docs/monit/bsc-resiliencia-de-apis/` |
| Marcos, versões, modalidades, tickets | `conhecimento/docs/monit/governanca/` |
| Cálculo do IQD | `conhecimento/docs/monit/indice-de-qualidade-de-dados-iqd/2.5.-indice-de-qualidade-dos-dados-iqd.md` |
| Item de UX | `conhecimento/docs/monit/experiencia-do-usuario/2.6.i.-experiencia-do-cliente-jornada-do-cli.md` |
| Tempo de autorização e efetivação | `conhecimento/docs/monit/bsc-payment-status/` |
| Recortes PF e PJ | `conhecimento/docs/monit/bsc-monitoramento-pf-pj/` |
| Contestar uma desconformidade | `conhecimento/docs/monit/procedimento-operacional-padrao/analise-da-desconformidade-apontada-e-contes.md` |
| Preencher o Plano | `conhecimento/docs/monit/plano-de-adequacao/guia-de-preenchimento-do-modelo-de-plano-de.md` |
| Painel consolidador | `conhecimento/docs/monit/painel-consolidador-metricas-reg/` |
| Módulos exigidos no ciclo | `conhecimento/docs/ops/monitoramento-fvp-ciclos/fvp-manual-instituicao.md` e `.../fvp-manual-fornecedor/_index.md` |
| Campos e JSON de um plano de teste | `conhecimento/docs/ops/planos-e-suas-configuracoes/` |
| Waiver | `conhecimento/docs/ops/fvp-manual/solicitacoes-de-dispensas-waiver.md` |
| Critérios de onboarding e piloto | `conhecimento/docs/ops/criterios-de-onboarding/`, `conhecimento/docs/ops/criterios-de-piloto/`, `conhecimento/docs/ops/criterios-para-novas-versoes/` |
| Painel unificado e acesso ao QuickSight | `conhecimento/docs/geral/painel-unificado-de-produtos.md` |
| Modelo em branco para especificar painel | `conhecimento/docs/geral/modelo-de-especificacao-do-painel.md` |

## 7. Como buscar

```bash
python3 "<raiz>/scripts/buscar.py" "disponibilidade longa 99,5" -n 5
python3 "<raiz>/scripts/buscar.py" "plano de adequação prazo" --em monitoramento-e-gestao
python3 "<raiz>/scripts/buscar.py" "reexecução longa duração" --em guia-de-operacao-da-ferramenta
python3 "<raiz>/scripts/buscar.py" "pagination-key" --em requisitos-nao-funcionais
```
Várias fórmulas das páginas de métricas são imagens e não aparecem na busca. Se o texto não trouxer a fórmula, abra a página pela `url` do frontmatter.
