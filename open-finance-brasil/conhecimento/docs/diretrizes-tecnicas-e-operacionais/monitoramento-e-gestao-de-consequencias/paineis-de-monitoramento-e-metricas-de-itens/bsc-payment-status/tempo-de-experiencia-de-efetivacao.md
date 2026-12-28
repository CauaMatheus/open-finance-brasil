---
id: "2140962897"
titulo: "Tempo de Experiência de Efetivação"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2140962897/Tempo+de+Experi+ncia+de+Efetiva+o"
atualizado: "2026-10-08"
versao_pagina: 2
caminho: "Diretrizes Técnicas e Operacionais > Monitoramento e Gestão de Consequências > Painéis de Monitoramento e métricas de itens monitorados > [BSC] Payment Status"
historico: false
---

# Tempo de Experiência de Efetivação

# 1. Controle de Versão

| **Versão** | **Data** | **Resumo das Alterações** |
|---|---|---|
| 1 | 25/09/2026 | Versão inicial – compilação das 5 métricas (Cobertura, Percentual de Liquidados, Acurácia, Tempo de Experiência de Efetivação e Tempo de Experiência de Autorização), fontes informacionais (Base de Status de Pagamentos e Base de Pagamentos) e análise dos resultados. |

# 2. Introdução e Objetivos

A métrica de Tempo de Experiência de Efetivação tem por objetivo monitorar se o tempo decorrido entre a solicitação de um pagamento e o reporte do seu status final está dentro dos limites de tempo esperados. Dessa forma, considera-se como total de pagamentos as solicitações reportadas pela Instituição Iniciadora (Client) na Base de Pagamentos (BP). Para essa métrica, não se avalia a presença nem a concordância de status de um pagamento entre a BP e a Base de Status de Pagamentos (BSP), mede-se um intervalo de tempo dentro da jornada do mesmo pagamento.

Nenhuma métrica apresentada neste painel utiliza os dados de instituições marcadas como ambiente de teste (FVP). As instituições desconsideradas correspondem aos seguintes `orgid`'s:

- d7384bd0-842f-43c5-be02-9d2b2d5efc2c

- 1dbfe32a-5f1e-4841-a30c-9f1b5f24ad36
- b2a8233c-eda6-4c46-8263-813d71508f1b

# 3. Sobre a Métrica

Essa métrica abrange os produtos Pagamentos, Pix Automático e Transferências Inteligentes.

## 3.1. Fontes informacionais

A apuração da Acurácia é feita integralmente via Plataforma de Coleta de Métricas (PCM), a partir de duas bases:

- **Base de Status de Pagamentos (BSP):** informação reportada através da Instituição Detentora (Server);
- **Base de Pagamentos (BP):** informação reportada através da Instituição Iniciadora (Client).

## 3.2. Critérios de tempo de experiência de efetivação

Para esta métrica, é mensurada a diferença temporal de um intervalo de tempo entre dois eventos de um pagamento:

- **ts1:** Momento em que o pagamento foi solicitado na BP.
- **ts2:** Momento em que o seu status final foi reportado na BSP (ts2).

A métrica mede justamente ts2 − ts1, de acordo com a imagem abaixo:

![image-20260922-201412.png](../../../../../assets/2140962954/image-20260922-201412.png)

Nem todas as solicitações de pagamentos entram no cálculo. Uma solicitação é considerada inválida, ficando fora do cálculo do percentil, em três situações:

- **(a) ts2 não foi encontrado a partir de ts1:** a BSP nunca reportou um status final para aquele pagamento dentro da janela de apuração.
- **(b) ts2 possui registro anterior a ts1:** o status final foi reportado antes da própria solicitação, uma diferença negativa (indício de problema de relógio ou de dado, não de SLA).
- **(c) solicitação passou pelo status PNDG em algum momento:** Esse status demanda uma análise mais detalhada sobre o pagamento, aumentando assim o tempo para um status final.

Tanto ts1 quanto ts2 são reportados originalmente em GMT (UTC) pelas instituições, na origem, e convertidos para horário de Brasília (BRT, UTC-3) antes de entrarem no cálculo. Essa conversão não altera a duração observada (ts2 − ts1) — o mesmo deslocamento é aplicado aos dois timestamps —, mas é imprescindível para a correta atribuição do pagamento ao dia e ao mês de referência ([Seção 4.1](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/edit-v2/2140962897#4.1.-Per%C3%ADodo-de-apura%C3%A7%C3%A3o)), sobretudo para eventos próximos à virada da meia-noite.

## 3.3. Regra de deduplicação

Quando há mais de um evento de status para o mesmo pagamento na BSP, considera-se apenas um para fins de apuração do ts2. Para os status finais (ACSC, RJCT ou CANC), considera-se o primeiro período em que o status ocorreu, para os demais status, considera-se o último.

**▸ Regra de deduplicação**

```
-- Dedup dos eventos de status na BSP
-- Contabilizado pela chave de cruzamento do produto — ver seção 3.4 a 3.6
case
  when status in ('ACSC', 'RJCT', 'CANC')
    then min(periodo_evento) -- status final: primeiro período
  else
    max(periodo_evento) -- status intermediário: último período
end
```

Na BP só contabilizamos o envio da solicitação de pagamento (POST) na BP, logo, não há necessidade de aplicar a regra de deduplicação desse lado da apuração. Ela existe apenas para a seleção do evento de status (ts2) na BSP.

O critério (c) da [Seção 3.2](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/edit-v2/2140962897#3.2.-Crit%C3%A9rios-de-tempo-de-experi%C3%AAncia-de-efetiva%C3%A7%C3%A3o) — a solicitação ter passado por PNDG em algum momento — é feita sobre todos os eventos de status brutos daquele pagamento, sem aplicar a regra de deduplicação acima. Sendo assim, se uma solicitação passou por status PNDG, mesmo que obtenha um status final, continuará como chamada não válida para a análise.

## 3.4. Pagamento

***Referência de Pagamento***

Pagamento se subdivide em Pagamento Imediato e Pagamento Recorrente, conforme o tipo de pagamento reportado. Quando o pagamento está situado na visão geral, porém BSP e BP divergem, prevalece a informação de BSP:

**▸ Referência de Pagamento**

```
-- Pagamentos: Referência de Pagamento
case coalesce(bsp.paymenttype, bp.additionalinfo_paymenttype) -- a referência informada pelo Server (BSP) terá preferência
    when 'IMMEDIATE'  then 'Pagamento Imediato'
    when 'RECURRENT'  then 'Pagamento Recorrente'
    when 'SCHEDULED'  then 'Pagamento Recorrente'
end
```

***Pagamento Imediato***

Para essa referência de produto, cada ID de consentimento corresponde a um único ID de pagamento, dessa forma, o ID de consentimento é a chave de cruzamento entre BSP e BP.

***Pagamento Recorrente***

Uma solicitação gera um ID de consentimento que pode estar atrelado a múltiplos IDs de pagamentos. Para mantermos o padrão de solicitação de pagamento, utilizamos o ID de consentimento como chave de cruzamento entre as bases, que não se repetira por conta da regra de deduplicação ([Seção 3.3](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/edit-v2/2140962897#3.3.-Regra-de-deduplica%C3%A7%C3%A3o)).

***Filtros para reporte BSP***

**▸ Filtros para reporte BSP**

```
-- BSP — Pagamentos
where 1=1
  and dt_referencia between init_date and date_add('day', 7, end_date)
    -- aumento de 7 dias na busca pelo status do pagamento (seção 4.1)
  and is_fvp = 0 -- retirada de instituições em ambiente de testes
  and paymenttype in ('IMMEDIATE', 'RECURRENT', 'SCHEDULED') -- identifica o produto
  and status <> 'DISCARDED' -- desconsidera-se chamadas descartadas
```

***Filtros para reporte BP***

**▸ Filtros para reporte BP**

```
-- BP — Pagamentos (envio)
-- Essa solicitação de pagamento serve como a âncora para o mês de referência
where 1=1
  and dt_referencia between init_date and end_date -- seção 4.1
  and is_fvp = 0 -- retirada de instituições em ambiente de testes
  and "role" = 'CLIENT' -- considera somente reportes do Iniciador (Client)
  and httpmethod = 'POST' -- método de envio da solicitação do pagamento
  and endpoint like '%pix/payments%' -- rota que identifica o produto
  and additionalinfo_paymenttype in ('IMMEDIATE', 'RECURRENT', 'SCHEDULED') -- identifica o produto
  and additionalinfo_authorisationflow in ('FIDO_FLOW', 'HYBRID_FLOW') -- contabiliza jornadas válidas
  and statuscode like '2%'
```

## 3.5. Pix Automático

***Referência de Pix Automático***

Como não existe nenhum campo na BSP que diferencie Pagamento Imediato de Pagamento Recorrente para este produto, a classificação depende inteiramente do que a BP reporta. Não há necessidade de fazer um indicador de Pix Automático que passou pelo status SCHD, isso porque não contabiliza-se reportes presentes somente em BSP.

**▸ Referência de Pix Automático**

```
-- Pix Automático
case additionalinfo_paymentreference
  when 'zero' then 'Pagamento Imediato'
  else 'Pagamento Recorrente'
end
```

***Pix Automático Imediato e Recorrente***

Para esta referência, uma nova solicitação gera um novo ID de pagamento a partir de um mesmo ID de consentimento, por esse motivo, a chave de cruzamento entre as bases é o ID de pagamento.

***Filtros para reporte BSP***

**▸ Filtros para reporte BSP**

```
-- BSP — Pix Automático
where 1=1
  and dt_referencia between init_date and date_add('day', 7, end_date) -- aumento de 7 dias na busca pelo status do pagamento (seção 4.1)
  and is_fvp = 0 -- retirada de instituições em ambiente de testes
  and paymenttype = 'AUTOMATIC' -- identifica o produto
  and status <> 'DISCARDED' -- desconsidera-se chamadas descartadas
```

***Filtros para reporte BP***

**▸ Filtros para reporte BP**

```
-- BP — Pix Automático
-- Essa solicitação de pagamento serve como a âncora para o mês de referência
where 1=1
  and dt_referencia between init_date and end_date -- seção 4.1
  and is_fvp = 0 -- orgid (ou conglomerado) em ambiente de testes
  and "role" = 'CLIENT' -- considera somente reportes do Iniciador (Client)
  and httpmethod = 'POST' -- método de envio da solicitação do pagamento
  and endpoint like '%pix/recurring-payments%' -- rota que identifica o produto
  and additionalinfo_paymenttype = 'AUTOMATIC' -- identifica o produto
  and additionalinfo_authorisationflow in ('FIDO_FLOW', 'HYBRID_FLOW') -- contabiliza jornadas válidas
  and statuscode like '2%'
```

## 3.6. Transferência Inteligente

***Referência de Transferência Inteligente***

Esse produto não possui subdivisão de Referência, por não haver conceito de recorrência aplicável ao produto.

***Transferência Inteligente Imediato***

Uma nova solicitação gera um novo ID de pagamento a partir de um mesmo ID de consentimento, por esse motivo, a chave de cruzamento entre as bases é o ID de pagamento.

***Filtros para reporte BSP***

**▸ Filtros para reporte BSP**

```
-- BSP — Transferência Inteligente
where 1=1
  and dt_referencia between init_date and date_add('day', 7, end_date) -- aumento de 7 dias na busca pelo status do pagamento (seção 4.1)
  and is_fvp = 0 -- retirada de instituições em ambiente de testes
  and paymenttype = 'SWEEPING' -- identifica o produto
  and status <> 'DISCARDED' -- desconsidera-se chamadas descartadas
```

***Filtros para reporte BP***

**▸ Filtros para reporte BP**

```
-- BP — Transferência Inteligente
-- Essa solicitação de pagamento serve como a âncora para o mês de referência
where 1=1
  and dt_referencia between init_date and end_date -- seção 4.1
  and is_fvp = 0 -- retirada de instituições em ambiente de testes
  and "role" = 'CLIENT' -- considera somente reportes do Iniciador (Client)
  and httpmethod = 'POST' -- método de envio da solicitação do pagamento
  and endpoint like '%pix/recurring-payments%' -- rota que identifica o produto
  and additionalinfo_paymenttype = 'SWEEPING' -- identifica o produto
  and additionalinfo_authorisationflow in ('FIDO_FLOW', 'HYBRID_FLOW') -- contabiliza jornadas válidas
  and statuscode like '2%'
```

# 4. Cálculo do Tempo de Experiência de Efetivação

## 4.1. Período de apuração

O Tempo de Experiência de Efetivação é apurado mensalmente, com base em ciclos semanais que se iniciam aos sábados e encerram-se às sextas-feiras. Uma semana pertence ao mês de referência quando a sua respectiva sexta-feira estiver contida dentro daquele mês.

Um pagamento pertence ao mês de referência pelo seu primeiro evento (primeiro post na BP) dentro desse período. Já a busca por eventos de status subsequentes desse mesmo pagamento se estende por mais 7 dias além do fim do mês.

**▸ Exemplo ilustrativo**

EXEMPLO ILUSTRATIVO

![ChatGPT Image 3 de ago. de 2026, 17_44_32-20260803-204608.png](../../../../../assets/2294480897/ChatGPT%20Image%203%20de%20ago.%20de%202026%2C%2017_44_32-20260803-204608.png)

Definição das semanas de um mês de referência:

- **Maio**: semana 1 (25/04 a 01/05), semana 2 (02/05 a 08/05), semana 3 (09/05 a 15/05), semana 4 (16/05 a 22/05) e semana 5 (23/05 a 29/05).
- **Junho**: semana 1 (30/05 a 05/06), semana 2 (06/06 a 12/06), semana 3 (13/06 a 19/06) e semana 4 (20/06 a 26/06).
- Demais dias de Junho (27-30) entram para a referência de **Julho**

Nesse mesmo exemplo, a busca por status, na referência de Junho, se estende até 03/07/2026, respeitando a janela de 7 dias de extensão.

## 4.2. Regra de fuso horário (BRT)

As instituições enviam os timestamps de ts1 (POST na BP) e ts2 (evento de status na BSP) em UTC. Antes de qualquer cálculo, ambos são convertidos para o horário de Brasília (UTC-3).

Essa conversão não altera a duração medida (ts2 − ts1), já que os dois timestamps recebem o mesmo ajuste. O que ela altera é a data atribuída a cada evento, e por isso é indispensável: garante que a apuração por dia (Seção 6.6) e por mês de referência ([Seção 4.1](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/edit-v2/2140962897#4.1.-Per%C3%ADodo-de-apura%C3%A7%C3%A3o)) siga o horário local em que o pagamento ocorreu.

![image-20260922-214507.png](../../../../../assets/2140962954/image-20260922-214507.png)

## 4.3. Chave de cruzamento entre produtos

O cruzamento entre a BSP e a BP usa uma chave diferente por produto:

| **Produto** | **chave_server (BSP)** | **chave_client (BP)** |
|---|---|---|
| Pagamentos | consentid | additionalinfo_consentid |
| Pix Automático | paymentid | additionalinfo_recurringpaymentid |
| Transferência Inteligente | paymentid | additionalinfo_recurringpaymentid |

## 4.4. Limites de SLA

Cada produto tem seu próprio limite de referência, expresso em milissegundos, e a escolha do percentil depende da natureza da Referência de Pagamento (seções 3.4 a 3.6).

***Produtos Imediatos***

Um pagamento imediato deve ser liquidado em poucos segundos. Por isso, esses produtos usam P50 e P99 — percentis típicos de latência —, comparando o tempo real com um limite fixo de referência para o caso mediano (P50) e para o caso extremo (P99).

***Produtos Recorrentes***

Um pagamento recorrente não é liquidado no ato — ele é agendado (status SCHD) para débito futuro, com um prazo fixo para essa agenda ser confirmada. Aqui P50/P99 não fazem sentido de conformidade: o que importa é se o pior caso do mês (P100 — o valor máximo observado) ultrapassou ou não esse prazo. Por isso, esses produtos usam apenas P100, contra um único limite.

### 4.4.1. Tabela de valores

A tabela abaixo apresenta as referências de pagamento e os respectivos percentis e limites aplicáveis:

| **Referência de Pagamento** | **P50** | **P99** | **P100** |
|---|---|---|---|
| Imediato | 6.000 ms (6 s) | 10.000 ms (10 s) | – |
| Recorrente | – | – | 3.600.000 ms (1 hr) |

## 4.5. Fórmulas

### 4.5.1. Solicitações válidas

Antes de aplicar as fórmulas de SLA, é preciso definir o que é uma solicitação válida: o resultado do merge entre BP e BSP pela chave de cruzamento do produto ([Seção 4.3](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/edit-v2/2140962897#4.3.-Chave-de-cruzamento-entre-produtos)), descartando as três situações de invalidação da [Seção 3.2](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/edit-v2/2140962897#3.2.-Crit%C3%A9rios-de-tempo-de-experi%C3%AAncia-de-efetiva%C3%A7%C3%A3o):

**% SOLICITAÇÕES VÁLIDAS = SOLICITAÇÕES VÁLIDAS / TOTAL DE SOLICITAÇÕES DE PAGAMENTOS**

**▸ Solicitações válidas**

```
-- Base pareada: merge entre BP e BSP pela chave de cruzamento (seção 4.3)
with base_pareada as (
  select
    bp.<chave_client> as -- chave_pagamento
  , date_diff('millisecond', bp.ts1, bsp.ts2) as vl_tempo_efetivacao – valores já deduplicados
  , max(case when bsp_bruto.status in ('PNDG', 'PDNG') then 1 else 0 end) as fl_pndg -- checagem de PNDG sobre os eventos brutos, sem dedup (seção 3.3)
  from report_bp c -- BP contabiliza todas as solicitações de pagamentos
  left join report_bsp s -- BSP levanta os status da solicitação de pagamento
    on c.<chave_client> = s.<chave_server> -- seção 4.3
  group by bp.<chave_client>
)
select *
  from base_pareada
  where 1=1
    and ts2 is not null          -- exclui (a): status final não encontrado
    and vl_tempo_efetivacao >= 0 -- exclui (b): diferença negativa (ts2 < ts1)
    and fl_pndg = 0              -- exclui (c): passou por PNDG em algum momento
```

A partir desse cálculo, também temos informações como o percentual de pagamentos PNDG reportados.

### 4.5.2. Atendimentos ao SLA

Para cada percentil apurado sobre a base de Solicitações Válidas ([Subseção 4.5.1](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/edit-v2/2140962897#4.5.1.-Solicita%C3%A7%C3%B5es-v%C3%A1lidas)), calcula-se o quanto o valor observado representa em relação ao limite de SLA daquele produto. O numerador é o valor observado do percentil (P50, P99 ou P100, conforme a Referência de Pagamento) e o denominador é o limite de SLA correspondente, definido na tabela da [Subseção 4.4.1](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/edit-v2/2140962897#4.4.1.-Tabela-de-valores).

**ATENDIMENTO SLA (Px) = VALOR OBSERVADO (Px) / LIMITE DE SLA (Px)**

**▸ Atendimento ao SLA**

```
with base_pareada as (
  select
   approx_percentile(vl_tempo_efetivacao, 0.5)  as p50 -- somente para Produtos imediatos
 , approx_percentile(vl_tempo_efetivacao, 0.99) as p99 -- somente para Produtos imediatos
 , max(vl_tempo_efetivacao) as p100 -- somente para Produtos recorrentes
  from solicitacoes_validas
)
select
, ((1.0 * p50) / sla_p50) as atendimento_sla_p50 -- Verificar tabela 4.4.3
, ((1.0 * p99) / sla_p99) as atendimento_sla_p99 -- Verificar tabela 4.4.3
, ((1.0 * p100 / sla p100) as atendimento_sla_p100 -- Verificar tabela 4.4.3
from base_pareada
```

Um resultado de 100% significa que o valor observado bateu exatamente no limite; acima de 100%, o limite foi ultrapassado.

### 4.5.3. Métrica SLA

***Produtos Imediatos***

Quanto a referência do produto é do tipo imediato, a Métrica SLA é o pior caso entre os dois atendimentos:

**MÉTRICA SLA = MAIOR( ATENDIMENTO SLA P50, ATENDIMENTO SLA P99)**

**▸ Métrica SLA - Produtos Imediatos**

```
select
  max(atendimento_sla_p50, atendimento_sla_p99) as metrica_sla_imediatos -- considera o pior caso entre os dois atendimentos ao sla como a métrica mensal
from tabela_atendimento_sla
```

***Produtos Recorrentes***

Para Pagamento Recorrente, a Métrica SLA é o próprio atendimento de P100:

**MÉTRICA SLA = ATENDIMENTO SLA P100**

**▸ Métrica SLA - Produtos Recorrentes**

```
select
  atendimento_sla_100 as metrica_sla_recorrentes
from tabela_atendimento_sla
```

### 4.5.4. Ponderação da métrica

Quando o produto tem as duas Referências de Pagamento (caso de Pagamentos e de Pix Automático), a Métrica SLA consolidada do produto é a média entre Imediato e Recorrente, ponderada pelo volume de Solicitações Válidas de cada um:

**MÉTRICA SLA PONDERADA = ((MÉTRICA SLA IMEDIATO * SOLICITAÇÕES VÁLIDAS IMEDIATO) +**

**(MÉTRICA SLA RECORRENTE * SOLICITAÇÃO VÁLIDAS RECORRENTES)) /**

**SOLICITAÇÕES VÁLIDAS**

### 4.5.5. Ordenação das instituições: Coeficiente de impacto

Tanto a visualização por Server (seção 6.4) quanto o acompanhamento por contraparte (seção 6.5) ordenam as instituições de forma decrescente por este fator, em volume absoluto. Para Tempo de Experiência de Efetivação, o coeficiente de impacto é o volume de Solicitações Válidas ([Subseção 4.5.1](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/edit-v2/2140962897#4.5.1.-Solicita%C3%A7%C3%B5es-v%C3%A1lidas)) — ou seja, instituições com mais solicitações dentro do escopo do cálculo aparecem primeiro, por concentrarem maior potencial de impacto na Métrica SLA apurada:

**COEFICIENTE DE IMPACTO = SOLICITAÇÕES VÁLIDAS**

## 4.6. Exemplo prático

Exemplo realizado sobre o produto de Pagamento

| **Referência de Pagamento** | **Solicitações válidas** | **P50 Observado** | **P99 Observado** | **P100 Observado** |
|---|---|---|---|---|
| Imediato | 5.983.204 | 4.937 ms | 1.107.442 ms | — |
| Recorrente | 271.398 | — | — | 2.844.000 ms |

***Produtos Imediatos***

Aplicando a fórmula de Atendimento SLA ([Subseção 4.5.2](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/edit-v2/2140962897#4.5.2.-Atendimentos-ao-SLA)) aos valores observados de Imediato, contra os limites da tabela da [Subseção 4.4.1](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/edit-v2/2140962897#4.4.1.-Tabela-de-valores):

Atendimento SLA P50 = 4.937 / 6.000 = 0,8228 = 82%

Atendimento SLA P99 = 1.107.442 / 10.000 = 110,7442 = 11.074%

Métrica SLA Imediato = MAIOR(82%, 11.074%) = 11.074%

Um resultado de 11.074% indica que o P99 observado é aproximadamente 110 vezes o limite de SLA — o pior caso do mês está muito acima do aceitável, mesmo com o P50 (caso mediano) dentro do esperado.

***Produtos Recorrentes***

Para Recorrente, o único percentil apurado é o P100, tabela da [Subseção 4.4.1](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/edit-v2/2140962897#4.4.1.-Tabela-de-valores):

Atendimento SLA P100 = 2.844.000 / 3.600.000 = 0,79 = 79%

Métrica SLA Recorrente = ATENDIMENTO SLA P100 = 79%

Diferente de Imediato, 79% indica que Recorrente está dentro do limite de SLA — o pagamento mais lento do mês ainda ficou abaixo do prazo de 1 hora para confirmação da agenda.

***Métrica SLA Ponderada***

Como Pagamentos possui as duas Referências, a Métrica SLA final do produto pondera Imediato e Recorrente pelo volume de Solicitações Válidas de cada um ([Subseção 4.5.4](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/edit-v2/2140962897#4.5.4.-Pondera%C3%A7%C3%A3o-da-m%C3%A9trica)):

Métrica SLA Ponderada = ((11.074% × 5.983.204) + (79% × 271.398)) / (5.983.204 + 271.398)

Métrica SLA Ponderada = (66.258.001.096 + 21.440.442) / 6.254.602

Métrica SLA Ponderada = 66.279.441.538 / 6.254.602

Métrica SLA Ponderada ≈ 10.597%

Mesmo com Recorrente dentro do limite, a Métrica SLA Ponderada do produto Pagamento permanece muito acima de 100%: o volume de Solicitações Válidas de Imediato (5.983.204) é cerca de 22 vezes maior que o de Recorrente (271.398), então o resultado do produto acompanha de perto o desempenho de Imediato. Segundo as faixas da [Seção 5](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/edit-v2/2140962897#5.-Interpreta%C3%A7%C3%A3o-dos-Resultados), esse resultado classifica o produto como não enquadrado.

# 5. Interpretação dos Resultados

| **Estado** | **Condição** |
|---|---|
| **Enquadrado** | Tempo de Experiência de Efetivação da Instituição ≤ 100% |
| **Não enquadrado, mas próximo** | 100% < Tempo de Experiência de Efetivação da Instituição ≤ 167% |
| **Não enquadrado** | Tempo de Experiência de Efetivação da Instituição > 167% |

# 6. Interpretação dos Dados do Painel

## 6.1. Controle

O painel é **interativo.** Seleções realizadas sobre linhas de tabelas interferem nos filtros aplicados nas visões posteriores. Para retornar a visão sem filtros basta selecionar “Redefinir para original”.

Desta forma, têm-se em “**Controles**”:

![image-20260923-221309.png](../../../../../assets/2140962897/image-20260923-221309.png)![image-20260924-192116.png](../../../../../assets/2140962897/image-20260924-192116.png)

| **Campos** | **Descrição** |
|---|---|
| **Data de Referência** | Mês de referência da apuração, truncado no primeiro dia do mês (AAAA-MM-01), considerando a janela de datas resultante da regra do período de apuração ([Seção 4.1](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/edit-v2/2139160595#4.1.-Per%C3%ADodo-de-apura%C3%A7%C3%A3o)). |
| **Visão** | Perspectiva sob a qual a instituição acompanha seus reportes: Server (Detentora, de onde sai o pagamento) ou Client (Iniciadora, que solicita o pagamento). |
| **Server** | Instituição selecionada com o papel definido no controle "Visão". |
| **Contraparte** | Instituição que atua como contraparte da instituição selecionada — ex.: se a Visão selecionada é Server, a contraparte apresentada será uma instituição Client. |
| **Produto** | Pagamento, Pix Automático ou Transferência Inteligente. |
| **Referência de Pagamento** | Pagamento Imediato ou Pagamento Recorrente — aplicável aos produtos Pagamento e Pix Automático. |
| **Jornada** | Fluxo de autorização do pagamento (Todos, Fido, Hybrid) — controle relevante apenas para a Referência de Produtos Imediatos. |
| **Status Final** | Desfecho do pagamento (ACSC ou Outros) — controle relevante apenas para a Referência de Produtos Imediatos. |

## 6.2. Visão geral

visão apresentada considera o que estiver definido no controle “Visão”, tendo **server** como *default*, apresentando o diagnóstico das Instituições Detentoras. Da mesma forma, se o papel selecionado for **client**, todos os cards apresentarão o diagnóstico das Instituições Iniciadoras.

Apresenta a Métrica SLA consolidada do produto ponderado entre Imediato e Recorrente, para produtos com ambas as referências, pelo volume de Solicitações Válidas, além do Total de Solicitações, % de Solicitações Válidas, % de solicitações com diferença negativa e % de solicitações que passaram pelo status PNDG ([Seção 3.2](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/edit-v2/2140962897#3.2.-Crit%C3%A9rios-de-tempo-de-experi%C3%AAncia-de-efetiva%C3%A7%C3%A3o)).

![image-20260924-193022.png](../../../../../assets/2140962897/image-20260924-193022.png)

## 6.3. Acompanhamento geral por métrica

Abre a Visão Geral pelas duas referências de produto (Imediato e Recorrente), cada uma com sua própria Métrica SLA, Total de Solicitações, % Válidas, % de solicitações com diferença negativa, % de solicitações que passaram pelo status PNDG, e o Atendimento mensal de cada percentil (P50/P99 para Imediato, P100 para Recorrente). Ao lado, a Tabela de SLAs ([Subseção 4.4.1](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/edit-v2/2140962897#4.4.1.-Tabela-de-valores)) e um diagrama explicando a apuração de ts1/ts2 e os três critérios de solicitações não válidas ([Seção 3.2](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/edit-v2/2140962897#3.2.-Crit%C3%A9rios-de-tempo-de-experi%C3%AAncia-de-efetiva%C3%A7%C3%A3o)).

![image-20260924-193230.png](../../../../../assets/2140962897/image-20260924-193230.png)

## 6.4. Visualização por Server

Tabela consolidada por produto e Server (a depender da visão escolhida — [Subseção 6.1](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/edit-v2/2140962897#6.1.-Controle)), exibindo Total de Solicitações, Solicitações Válidas, Não Encontradas (a), Diferenças Negativas (b), Status PNDG (c), P50/P99 mensal, Atendimento SLA P50/P99/P100 e a Métrica SLA final — esta última sinalizada por cor de acordo com o [Capítulo 5](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/edit-v2/2140962897#5.-Interpreta%C3%A7%C3%A3o-dos-Resultados). Os servers são ordenados de forma decrescente pelo Coeficiente de Impacto ([Subseção 4.4.5](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/edit-v2/2140962897#4.5.5.-Ordena%C3%A7%C3%A3o-das-institui%C3%A7%C3%B5es%3A-Coeficiente-de-impacto)).

![image-20260925-141117.png](../../../../../assets/2140962897/image-20260925-141117.png)

## 6.5. Acompanhamento por Contraparte

Esta visão abre o detalhamento por contraparte, com os mesmos dados da Visualização por Server, permitindo identificar quais contrapartes têm maior impacto na Métrica SLA apurada para a Instituição selecionada. As contrapartes também são ordenadas de forma decrescente pelo Coeficiente de Impacto (seção 4.8).

![image-20260925-141536.png](../../../../../assets/2140962897/image-20260925-141536.png)

## 6.6. Acompanhamento diário

Os gráficos diários auxiliam no diagnóstico de instabilidade em dias específicos, através do percentual de chamadas válidas que ultrapassaram o limite de SLA naquele dia. Cada gráfico traz uma linha de referência pontilhada: 50% para P50, 1% para P99 e um valor próximo de 0%:

Esse acompanhamento não contabiliza o atendimento à métrica, já que a consolidação é mensal ([Seção 4.1](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/edit-v2/2140962897#4.1.-Per%C3%ADodo-de-apura%C3%A7%C3%A3o)):

![image-20260925-141940.png](../../../../../assets/2140962897/image-20260925-141940.png)![image-20260925-141953.png](../../../../../assets/2140962897/image-20260925-141953.png)![image-20260925-142007.png](../../../../../assets/2140962897/image-20260925-142007.png)

## 6.7. Evidências

A aba conta com uma tabela de evidências: amostras individuais de pagamentos com problema na diferença entre o momento de reporte na BP e na BSP, classificadas por tipo de problema: Diferença Negativa (ts2 anterior a ts1); ou Ultrapassou o SLA (tempo de efetivação acima do limite do produto).

![image-20260925-142656.png](../../../../../assets/2140962897/image-20260925-142656.png)
