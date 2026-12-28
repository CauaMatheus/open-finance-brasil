# Requisitos não funcionais

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo).

## Classificação por endpoint
Fonte: `conhecimento/docs/geral/requisitos-nao-funcionais/referencia.md` (28/10/2026). Todos têm timeout de 15 s e TPS de 300, salvo Admin e Discovery.

| API | Endpoints por frequência (limite operacional mensal) |
|---|---|
| Consentimento | POST, GET, DELETE alta; `extends` e `extensions` baixa. Sem TPM nem limite operacional |
| Recursos | alta. Sem TPM nem limite operacional |
| Dados Cadastrais | todos baixa (8) |
| Contas | lista e identificação baixa (8); `balances`, `reserved-balances`, `overdraft-limits` alta (420); `transactions` baixa (8); `transactions-current` alta (240) |
| Cartão de Crédito | lista baixa (8); `{creditCardAccountId}` média-alta (120); `bills` e transações da fatura média (30); `limits` alta (240); `transactions` baixa (8); `transactions-current` alta (240) |
| Empréstimos | `contracts`, `{contractId}`, `scheduled-instalments` média (30); `warranties` baixa (8); `payments` média-alta (120) |
| Financiamentos, Adiantamento, Direitos Creditórios | `contracts`, `scheduled-instalments`, `payments` média (30); `{contractId}`, `warranties` baixa (8) |
| Renda Fixa Bancária e de Crédito, Tesouro, Fundos | `investments` média (30); `{investmentId}`, `transactions` baixa (8); `balances`, `transactions-current` média-alta (120) |
| Renda Variável | `investments`, `balances`, `transactions-current`, `broker-notes` média (30); `{investmentId}`, `transactions` baixa (8) |
| Câmbio | `operations`, `events` média (30); `{operationId}` baixa (8) |
| Pagamentos, Pagamentos Automáticos, Vínculo, Portabilidade, Webhook | alta, 1500 ms, sem TPM nem limite operacional |
| Dados Abertos | baixa, TPM 500; exceção: `GET /online-rates` alta (1500 ms) |
| Admin e Discovery | baixa, sem TPM nem TPS |

Para um endpoint exato, confira a linha na página: a tabela acima é um resumo.

## TPM (por minuto e por origem)
Fonte: `conhecimento/docs/geral/requisitos-nao-funcionais/limites-de-trafego.md` (13/06/2025)

- Origem: IP nos endpoints sem autenticação; `organizationId` nos autenticados. O limite é por endpoint.
- Alta frequência, por quantidade de consentimentos ativos (QCA) entre a receptora e a transmissora:

| QCA | TPM |
|---|---|
| até 1 000 000 | 2.500 |
| até 2 000 000 | 5.000 |
| até 3 000 000 | 8.000 |
| até 6 000 000 | 10.000 |
| acima | +2.000 por faixa de 2 milhões (6-8 MM: 12.000) |

- Janela de minuto cheio, de 00s000ms a 59s999ms. Não é janela deslizante: o contador zera na virada.
- 429 é exclusivo do TPM. Requisições acima do limite saem do cálculo do tempo de resposta.

## TPS (global)
Mesma fonte.
- Mínimo de 300 por segundo, desconsiderando chamadas internas. Ao atingir, ampliar em 150; repete a cada vez.
- Resposta acima do limite: 529.
- Gatilho: segundos acima de 90% do TPS vigente (270 no inicial). Se passarem de 10% da quinzena, a quinzena conta; 3 quinzenas consecutivas obrigam a ampliar.
- Infraestrutura elástica pode reduzir até o piso de 300.
- Endpoints de extensibilidade não contam para o limite global.
- Adequação em no máximo 2 meses após o gatilho. Evidências à disposição do BCB por doze meses.

## Limites operacionais
Fonte: `conhecimento/docs/geral/requisitos-nao-funcionais/limites-operacionais.md` (13/06/2025)
- Contagem por mês, endpoint, objeto mais granular da chamada, cliente (CPF ou CNPJ) e instituição consumidora.
- Excedeu: 423. Só conta 2XX.
- `x-fapi-interaction-id` obrigatório na requisição e copiado na resposta.

`pagination-key`:
- Query parameter criado pela **transmissora** e devolvido nos links (HATEOAS). A receptora só repete.
- Uso máximo de 60 minutos.
- Inválido ou expirado: a transmissora gera outro e responde com sucesso, mas a chamada **conta** no limite. Não devolva erro.

## Desempenho e timeout
- P95 por endpoint, medido do recebimento à resposta completa (`conhecimento/docs/geral/requisitos-nao-funcionais/desempenho.md`, 2024).
- Cliente espera até 15 segundos (`conhecimento/docs/geral/requisitos-nao-funcionais/timeout.md`, 2022). A página define 504 como resposta do timeout. Já no reporte à PCM o cliente usa 408: ver skill `ofb-pcm-mqd`.

## Disponibilidade
Fonte: `conhecimento/docs/geral/requisitos-nao-funcionais/disponibilidade.md` (03/06/2024)
- 95% a cada 24 horas e 99,5% a cada 3 meses, por endpoint. Serviços: a mesma do arranjo associado.
- Checagem de `GET /discovery/status` a cada 30 segundos, com timeout de 1s. Uptime só com `OK`. `PARTIAL_FAILURE`, `SCHEDULED_OUTAGE` e `UNAVAILABLE` contam como downtime. Base de 86.400 segundos.
- A apuração regulatória vigente usa outro método: item 2.1.II em `itens-monitorados.md`.

## Indisponibilidade programada
Fonte: `conhecimento/docs/geral/requisitos-nao-funcionais/indisponibilidade-programada.md` (21/05/2026)

Conteúdo mínimo: data e hora de início, duração prevista, classificação de impacto (sem impacto, parcial, total), escopo (obrigatório no parcial) e motivo. Em `/outages`: `outageTime`, `duration`, `isPartial`, `explanation`.

| Situação | Classificação |
|---|---|
| 12 horas ou mais, conteúdo completo | programada |
| Fim de semana ou feriado, avisada até as 12h00 do último dia útil anterior | programada |
| Fora do prazo ou incompleta | não programada, mesmo com `SCHEDULED_OUTAGE` |
| Incidente ativo de segurança ou estabilidade, avisado assim que viável | não programada com comunicação tempestiva |

- Antecipar a janela exige nova contagem da antecedência. Ampliar o escopo exige novo aviso só para os itens acrescentados. Cancelar: pelo mesmo canal.
- Reclassificar não muda o SLA: toda indisponibilidade já conta.

Exemplo: janela no domingo às 02h00. As 12 horas dariam sábado às 14h00, mas o limite é sexta-feira às 12h00, se sexta for dia útil.
