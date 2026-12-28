# API Comum (Discovery) 2.0.1 e API Admin 2.0.1

Caminhos relativos à raiz do plugin. Abreviação: `REL/` = `conhecimento/docs/especificacoes-de-apis/relatorios-e-metricas/`.
Páginas: `REL/api-comum-discovery/v2.0.1-api-comum-discovery/informacoes-gerais-api-comum-discovery-v2.0.1.md` (2024-06-03) e `REL/api-admin/v2.0.1-api-admin/informacoes-gerais-api-admin-v2.0.1.md` (2025-11-11).
Specs: `conhecimento/specs/common-2.0.1.md`, `conhecimento/specs/admin-2.0.1.md`.

Obrigatórias para **todas** as instituições participantes, em qualquer fase. Devem cobrir todas as APIs que a instituição oferece e ser atualizadas a cada API lançada ou atualizada.

## Discovery

### `GET /discovery/v2/status`

| `code` | Significado |
|---|---|
| `OK` | tudo implementado e funcional |
| `UNAVAILABLE` | uma ou mais **APIs** indisponíveis |
| `PARTIAL_FAILURE` | um ou mais **endpoints** indisponíveis |
| `SCHEDULED_OUTAGE` | interrupção programada, já anunciada em `/outages`, em curso |

Em situações concomitantes, a spec manda seguir a hierarquia na ordem OK, UNAVAILABLE, PARTIAL_FAILURE, SCHEDULED_OUTAGE. Ela não diz se o primeiro ou o último da ordem é o mais forte: a base não define.

| Campo | Regra |
|---|---|
| `explanation` | required no schema; conteúdo exigido quando `code` não for `OK` |
| `detectionTime` | obrigatório em `PARTIAL_FAILURE` e `UNAVAILABLE` |
| `expectedResolutionTime` | obrigatório quando `code` não for `OK` (a mesma descrição diz "se conhecido") |
| `updateTime` | última atualização do status |
| `unavailableEndpoints` | até 1000 URLs |

Datas com segundos e `Z`, sem milissegundos, como `2020-07-21T08:30:00Z`. Mandar `.000Z` falha no pattern.

### `GET /discovery/v2/outages`

Indisponibilidades **programadas**, publicadas com antecedência. `outageTime`, `duration` (exemplo `PT2H30M`), `isPartial` (true = só alguns endpoints; false = todos) e `explanation`, todos required. Regras de antecedência e cálculo de disponibilidade: `conhecimento/docs/requisitos-nao-funcionais/disponibilidade.md`.

## Admin

`GET /admin/v2/metrics`, com `period` `CURRENT` ou `ALL`. Consumida **apenas** pela Estrutura de Governança. SLA de 4000 ms.

Um item por endpoint (`endpoint`, `requestTime`):

| Bloco | Conteúdo |
|---|---|
| `availability.uptime` | `generalUptimeRate` (todos os serviços ativos ao mesmo tempo), `uptimeRate` (do endpoint); `^\d{1}\.\d{6}$` |
| `availability.downtime` | em **segundos**: `generalDowntime` (qualquer API fora), `scheduledOutage`, `partialDowntime` (do endpoint) |
| `invocations` | quantidade de chamadas |
| `averageResponse` | tempo médio em **milissegundos**, inteiro |
| `averageTps`, `peakTps` | chamadas por segundo |
| `errors`, `rejections` | chamadas com erro e rejeitadas |

Dos blocos de `invocations` em diante, cada um tem `currentDay` e `previousDays` (até 7 itens; o primeiro é o dia imediatamente anterior).

### Restrição de acesso por IP

Restringir é opcional. Quem restringe deve liberar (lista de 2025-11-11; conferir a página antes de aplicar em firewall):

- Diretório: 54.184.72.46, 44.236.37.249, 44.225.153.192
- Conformance Suite: 52.42.104.2
- Monitoramento Sintético: 18.229.115.248, 18.229.193.105, 18.229.12.101, 18.229.190.79, 52.67.100.177, 52.67.104.190, 52.67.173.76, 54.233.174.43

## Mudança da 2.0.1 (x 2.0.0)

Nas duas APIs, o pattern de `links.*` foi removido e ficou o formato de URL. Fontes: `REL/api-comum-discovery/v2.0.1-api-comum-discovery/changelog-comum-discovery-v2.0.1-v2.0.0.md` e `REL/api-admin/v2.0.1-api-admin/changelog-admin-v2.0.1-v2.0.0.md`.
O item antigo sobre unidade de `averageResponse` em `conhecimento/docs/especificacoes-de-apis/problemas-conhecidos-das-especificacoes/problemas-conhecidos-fase-1.md` (2022-12-01) já está na 2.0.1.
