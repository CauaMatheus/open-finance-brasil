# Taxa de conversão, efetivação e tempos de experiência

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo).

## Regras comuns
- Mês = semanas de sábado a sexta cuja sexta-feira cai no mês. Junho/2026 vai de 30/05/2026 a 26/06/2026.
- Fonte da conversão: só a PCM, com o reporte do **client** (`orgid = clientorgid`). Fonte da efetivação: a PCM e a Base de Status de Pagamento, esta com o `PAYMENTSTATUS` reportado pela detentora (server).
- Tráfego da FVP e chamadas para si mesmo ficam fora.
- Tolerância = (80% x TOP 3) - 3 p.p. Diagnóstico = 48% x TOP 3.

| Estado | Condição |
|---|---|
| Conforme | taxa ≥ Tolerância |
| Desconforme | Diagnóstico ≤ taxa < Tolerância: justificar |
| Diagnóstico | taxa < Diagnóstico: avaliação por empresa especializada |

- Nota: 0 abaixo do Diagnóstico; 0 a 7 linear até a Tolerância; 7 a 10 linear até 100%. Uma casa decimal, para baixo.

## Conversão (item 2.6.2)
Fonte: `conhecimento/docs/monit/2.6.2-taxa-de-conversao/2.6.2-taxa-de-conversao-v4-vigente.md` (v4, 06/11/2026)

Taxa = consentimentos autorizados / solicitações válidas.

| Produto | POST de entrada |
|---|---|
| Dados | `/open-banking/consents/v3/consents` |
| Pagamento com redirecionamento | `/open-banking/payments/v5/consents` |
| Pix Automático | `/open-banking/automatic-payments/v2/recurring-consents` com `paymentType` `AUTOMATIC` |
| Transferências Inteligentes | o mesmo, com `SWEEPING` **ou nulo** |
| Vínculo | `/open-banking/enrollments/v2/enrollments` |

Sai do denominador:
1. status diferente de 2xx;
2. chamada não pareada;
3. `dropReason` igual a `NO_CREDENTIAL`. Até 09/10/2026 saía qualquer valor diferente de `NONE` ou nulo;
4. `consentId` nulo (`enrollmentId` no vínculo);
5. cliente nunca redirecionado à detentora: sem `consentId` na base de Hybrid Flow. Vale desde o fechamento de outubro/2026. "Não entram nesse filtro os consentimentos que foram autorizados (visão negócio ou /token), mas não possuem reporte de direcionamento."

Numerador: `/token` com `AUTHORIZATION_CODE` e 2xx, ou uso em API de negócio. Vínculo só usa negócio: `POST /open-banking/enrollments/v2/enrollments/{enrollmentId}/fido-registration`.

- Pagamentos = média ponderada, pelo volume válido, entre redirecionamento, Pix Automático e Transferências Inteligentes. JSR (FIDO) fica fora.
- TOP 3: "taxa de conversão ponderada das três instituições selecionadas", as de maiores taxas em janela de três meses, entre os conglomerados que somam 99% da base do produto.
- Desde o fechamento de setembro/2026 só vale a PCM; a planilha acabou.
- Histórico: `conhecimento/docs/hist/monit/2.6.2-taxa-de-conversao/2.6.2-taxa-de-conversao-v3.md` e `-v2.md` estão superadas.

Coeficiente de Impacto = solicitações válidas menos consentimentos autorizados. No painel, os *clients* aparecem em ordem decrescente desse coeficiente.

## Efetivação de pagamento
Fonte: `conhecimento/docs/monit/efetivacao-de-pagamento/efetivacao-de-pagamento-v2-vigente.md` (v2, 07/12/2026)

Taxa = pagamentos liquidados / solicitações válidas. Liquidado = status consolidado `ACSC`.

Sai do denominador: não 2xx; identificador nulo; POST sem GET ou PATCH posterior; rejeição por `SALDO_INSUFICIENTE` ou `VALOR_ACIMA_LIMITE`; status `CANC`; no Pix Automático, `paymentReference` nulo ou fora do padrão (`zero` ou `YYYY-MM-DDP{N}{T}`).

Status consolidado, desde o fechamento de novembro/2026:

| Estados de Pagamento (detentora) | Pagamentos (iniciadora) | Vale |
|---|---|---|
| final | qualquer | Estados de Pagamento |
| intermediário | final | Pagamentos |
| intermediário | intermediário ou nenhum | Estados de Pagamento |
| nenhum | qualquer | Pagamentos |

- Em cada base vale o **primeiro** status final; sem final, o último intermediário.
- Pix Automático recorrente é avaliado por ciclo (consentimento + referência): basta uma tentativa `ACSC`.
- TOP 3 aqui usa os 19 maiores conglomerados, não a regra dos 99%.
- Pagamento pendente continua no denominador e conta como não liquidado.

## Tempos de experiência (Payment Status)
Fontes: `conhecimento/docs/monit/bsc-payment-status/tempo-de-experiencia-de-autorizacao.md` e `conhecimento/docs/monit/bsc-payment-status/tempo-de-experiencia-de-efetivacao.md` (v1, 25/09/2026)

| Medida | P50 | P99 | P100 |
|---|---|---|---|
| Fido, envio para a biometria | 1.250 ms | 4.500 ms | - |
| Fido, retorno da autorização | 1.250 ms | 4.500 ms | - |
| Hybrid, retorno da autorização | 10.000 ms | 50.000 ms | - |
| Efetivação, pagamento imediato | 6.000 ms | 10.000 ms | - |
| Efetivação, pagamento recorrente | - | - | 3.600.000 ms |

- Atendimento = observado / limite. A métrica é o pior percentil. Até 100% enquadrado; até 167% próximo; acima, não enquadrado.
- As páginas citam também Cobertura, Percentual de Liquidados e Acurácia, sem página própria na base.
- As páginas não dizem que essas medidas sejam item da IN 706.

## Painel PF e PJ
Pasta `conhecimento/docs/monit/bsc-monitoramento-pf-pj/` (dezembro/2026): visão geral, funil de conversão, funil de efetivação, uso de consentimento, completude.
- Classifica como PJ se `personType` for PJ, **ou** o porte estiver preenchido (diferente de vazio e 00), **ou** a natureza jurídica estiver preenchida (diferente de vazio e 0000).
- Completude (`conhecimento/docs/monit/bsc-monitoramento-pf-pj/completude-campos-pj.md`): cada ponto percentual abaixo de 100% tira 3 pontos da nota. 94,1% de preenchimento já dá nota 0.
