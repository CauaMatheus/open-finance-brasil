---
name: ofb-dados-cliente
description: "APIs [DC] de produto do Open Finance Brasil, com consentimento do cliente: customers 2.3.0 (cadastro, paychecksBankLink), accounts 2.5.1 (balances, reserved-balances, transactions, overdraft-limits, transactionId, contraparte), credit-cards-accounts 2.4.0 (bills, limits, billForecastDate), loans 2.7.0, financings, invoice-financings, unarranged-accounts-overdraft (contracts, payments, CET, IPOC), investimentos (bank-fixed-incomes, credit-fixed-incomes, funds, treasure-titles, variable-incomes, brokerNoteId) e exchanges 1.1.0. Use para preencher, validar ou consumir campos, enums, filtros, 403 STATUS_RESOURCE_*, 422, 423, limites operacionais e mudanças de versão. NÃO use para criar consentimento, permissions e Resources (ofb-consentimento), tokens e FAPI (ofb-seguranca) nem APIs sem consentimento como opendata-*, channels e exchange no singular (ofb-dados-abertos)."
---

# APIs de dados do cliente [DC]

> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.
> **Busca:** `python3 "<raiz>/scripts/buscar.py" "termos"`. No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` (versões antigas ficam em `conhecimento/docs/hist/`) e `conhecimento/specs/`.
> **Prazo, go live ou obrigatoriedade que a base não traz:** use a skill `ofb-informes`, que consulta os informes oficiais. Não deduza a data.
> **Especificação e motor de conformidade:** a especificação é a verdade absoluta. O motor serve como base para criar testes unitários, para desenvolver e para o que a especificação não diz. Procure nos testes dele com `python3 "<raiz>/scripts/buscar.py" --motor "termos"`. Se os dois divergirem, siga a especificação e sempre aponte a divergência, para que seja criado um ticket ao motor: onde abrir está na skill `ofb-certificacao`, seção 8.

## 1. Versões

"Atual" = versão estável mais recente publicada na wiki. As datas de obrigatoriedade ficam no calendário oficial externo; onde a base não traz data, **a base não define** se já é obrigatória. Datas vêm de títulos em `conhecimento/docs/geral/comunicados-eventos-tecnicos/repositorio-de-informes.md`.

| API | Versão | Base do path | Marcos na base | Ficha | Detalhe |
|---|---|---|---|---|---|
| Dados Cadastrais | 2.3.0 | `customers/v2` | publicada 09/02/2026; marco 100% 23/04/2026 | `conhecimento/specs/customers-2.3.0.md` | `references/cadastro.md` |
| Contas | 2.5.1 | `accounts/v2` | 2.5.0: marco 100% 26/05/2026; 2.5.1 publicada 10/07/2026 | `conhecimento/specs/accounts-2.5.1.md` | `references/contas.md` |
| Cartão de Crédito | 2.4.0 | `credit-cards-accounts/v2` | publicada 24/04/2026; marco 100% 26/05/2026 | `conhecimento/specs/credit-cards-2.4.0.md` | `references/cartoes.md` |
| Empréstimos | 2.7.0 | `loans/v2` | estável 01/10/2026; lembrete de go live 30/10/2026 | `conhecimento/specs/loans-2.7.0.md` | `references/credito.md` |
| Financiamentos | 2.4.0 | `financings/v2` | marco 100% 19/01/2026 | `conhecimento/specs/financings-2.4.0.md` | `references/credito.md` |
| Direitos Creditórios | 2.4.0 | `invoice-financings/v2` | marco 100% 19/01/2026 | `conhecimento/specs/invoice-financings-2.4.0.md` | `references/credito.md` |
| Adiantamento a Depositantes | 2.5.0 | `unarranged-accounts-overdraft/v2` | marco 100% 19/01/2026 | `conhecimento/specs/unarranged-accounts-overdraft-2.5.0.md` | `references/credito.md` |
| Renda Fixa Bancária | 1.1.0 | `bank-fixed-incomes/v1` | publicada 19/12/2025; marco 100% 02/03/2026 | `conhecimento/specs/bank-fixed-incomes-1.1.0.md` | `references/investimentos.md` |
| Renda Fixa Crédito | 1.1.0 | `credit-fixed-incomes/v1` | idem | `conhecimento/specs/credit-fixed-incomes-1.1.0.md` | `references/investimentos.md` |
| Fundos | 1.1.0 | `funds/v1` | idem | `conhecimento/specs/funds-1.1.0.md` | `references/investimentos.md` |
| Tesouro Direto | 1.1.0 | `treasure-titles/v1` | idem | `conhecimento/specs/treasure-titles-1.1.0.md` | `references/investimentos.md` |
| Renda Variável | 1.3.0 | `variable-incomes/v1` | idem | `conhecimento/specs/variable-incomes-1.3.0.md` | `references/investimentos.md` |
| Câmbio | 1.1.0 | `exchanges/v1` | publicada 09/02/2026; marco 100% 23/04/2026 | `conhecimento/specs/exchanges-1.1.0.md` | `references/cambio.md` |

Fichas em `conhecimento/specs/`; YAML em `conhecimento/openapi/<api>/<versao>.yaml` (pastas têm versões antigas e beta: abrir a versão exata da tabela). Paths completos: `/open-banking/` + base.

Leia a reference da família antes de responder sobre campo. Ao citar regra, cite o arquivo de origem.

## 2. Regras essenciais

1. **Schema válido não basta.** Muitas obrigatoriedades estão só na descrição, como `[Restrição]`: `branchCode` e `checkDigit` em contas, campos de portabilidade em loans, `issuerInstitutionCnpjNumber` em RV. Ler a descrição do campo, não só `required`.
2. **Campo sem informação**: opcional ausente é omitido. Vetados nulo, string vazia, "NA" e valor fora do domínio. Fonte: `conhecimento/docs/apis/padroes/obrigatoriedade-de-campos.md`.
3. **CNPJ é alfanumérico** nas versões atuais: `^[0-9A-Z]{12}[0-9]{2}$`. ISPB em customers e em `codeISPB` de contas: `^[0-9A-Z]{8}$`.
4. **Filtros de data de transações vão em par.** Em contas (transactions) e cartão (transactions), sem filtro a resposta é o dia atual, não os 12 meses. Em `/bills` de cartão, a spec descreve `fromDueDate` e `toDueDate` só como "Data inicial de filtragem." e "Data final de filtragem.", sem essa restrição.
5. **`transactions-current` cobre 7 dias (D-6)**; em contas, mais 12 meses futuros.
6. **Regra dos 12 meses**: produto encerrado nos últimos 12 meses fica `AVAILABLE`; ao passar disso vira `UNAVAILABLE` se já foi compartilhado e não aparece se nunca foi. Encerrado sem que o cliente tenha acesso aos canais eletrônicos: `UNAVAILABLE`. Crédito cancelado, em perda ou portado não segue essa regra: ver `references/credito.md`. Em contas, as orientações divergem sobre a conta encerrada: ver `references/contas.md`.
7. **Listagem só traz recurso `AVAILABLE`**, com 200 e lista vazia quando não há nada. O 403 aparece ao consultar o id.
8. **Percentual é fração**: 0.150000 = 15%, 1.000000 = 100%.
9. **Vazio e zero são diferentes**: limites de cartão e taxas de crédito usam lista vazia para "não há" e registro explícito com zero para "é zero".
10. **`x-fapi-interaction-id` obrigatório**: ausente ou inválido, a transmissora gera um e devolve com HTTP 400 (specs atuais; o BCLOG-F02-228, que tolerava a falta, está superado).
11. **Cadastro não gera recurso** em Resources; os 403 de múltipla alçada vêm da própria API.

### Tempestividade
Até cinco minutos em relação aos canais para saldo e transações de contas; até uma hora nas demais (`conhecimento/docs/dc/dados-cadastrais-e-transacionais/_index.md`). Renda Variável: D-1, podendo ser D-2. Saldo devedor de loans: ajustado até as 10:00 do dia.

### Limites operacionais
Contados por mês, por endpoint, no objeto mais granular, por cliente e por receptora. Só respostas 2XX contam. São opcionais para a transmissora, mas quem os aplica tem de garantir o mínimo; excedente recebe **423**. Não valem para Consents e Resources.

| Limite/mês | Onde |
|---|---|
| 420 | contas: balances, reserved-balances, overdraft-limits |
| 240 | contas: transactions-current; cartão: limits, transactions-current |
| 120 | cartão: `/accounts/{id}`; loans: payments; investimentos (exceto RV): balances, transactions-current |
| 30 | cartão: bills e bills/transactions; crédito: contracts, scheduled-instalments, payments (exceto loans); loans: `/contracts/{contractId}`; investimentos: lista; RV: balances, transactions-current, broker-notes; câmbio: operations, events |
| 8 | todo o cadastro; contas e cartão: lista e transactions; contas: `/accounts/{accountId}`; investimentos (inclusive RV): transactions; warranties; detalhe dos demais |

`pagination-key`: evita que páginas seguintes da mesma consulta contem de novo; validade máxima de 60 minutos; inválida ou expirada, a transmissora gera outra, responde com sucesso e contabiliza. Fontes: `conhecimento/docs/geral/requisitos-nao-funcionais/limites-operacionais.md` e `conhecimento/docs/geral/requisitos-nao-funcionais/referencia.md`.
`page-size`: 1 a 1000, padrão 25 na spec. Para Dados Cadastrais e Transacionais, "o comportamento esperado da transmissora/detentora é que o page size mínimo é 25 e o máximo é 1000, exceções se aplicam a primeira página, quando for única, e a última página" (`conhecimento/docs/apis/padroes/paginacao.md`).

## 3. Fluxos e máquinas de estado

### Consumo típico (receptora)
1. Consentimento `AUTHORISED` (skill `ofb-consentimento`).
2. `GET /resources`: 202 = lista em preparo, fazer polling com espera crescente; 200 = usar os `AVAILABLE`.
3. Listagem do produto, para marca, CNPJ e tipo; depois detalhe pelo id. `resourceId` = `investmentId` = `operationId` conforme o produto.
4. Em 403, ler `errors[].code` e reconsultar Resources.

### Status do recurso

| De | Para | Gatilho |
|---|---|---|
| `PENDING_AUTHORISATION` | `AVAILABLE` | todos os aprovadores autorizam |
| `PENDING_AUTHORISATION` | `UNAVAILABLE` | alçada recusada |
| `PENDING_AUTHORISATION` | `TEMPORARILY_UNAVAILABLE` | transição prevista nas orientações de Recursos, sem gatilho descrito |
| `TEMPORARILY_UNAVAILABLE` | `UNAVAILABLE` | transição prevista nas orientações de Recursos, sem gatilho descrito |
| `AVAILABLE` | `TEMPORARILY_UNAVAILABLE` | bloqueio temporário nos canais |
| `TEMPORARILY_UNAVAILABLE` | `AVAILABLE` | fim do bloqueio |
| `AVAILABLE` | `UNAVAILABLE` | 12 meses do encerramento; encerrado sem acesso do cliente aos canais eletrônicos; bloqueio definitivo; crédito cancelado, em perda ou portado |
| `UNAVAILABLE` | `AVAILABLE` | Fundos e RV: nova movimentação, com o mesmo `investmentId` |

### Transação de conta
`LANCAMENTO_FUTURO` ou `TRANSACAO_PROCESSANDO` (id pode mudar) → `TRANSACAO_EFETIVADA` (id imutável). Prazo por tipo, D0 ou D+1, em `references/contas.md`. Depois da mudança para `TRANSACAO_EFETIVADA`, "somente a transação com o identificador definitivo deve ser exposta".

### Transação de cartão
Futura ou agendada: sem `billId`, `billPostDate` `0001-01-01`. Faturada: com `billId` e data real. Em fatura aberta, `billPostDate` é a data real, ou `0001-01-01` enquanto não houver data de inserção na fatura; sobre o `billId`, orientações e spec divergem. Detalhe em `references/cartoes.md`.

## 4. Erros

| HTTP | Quando | Observação |
|---|---|---|
| 400 | parâmetro ou header inválido; `x-fapi-interaction-id` ausente ou inválido | devolver um id gerado |
| 401 | sem consentimento, consentimento não autorizado, revogado ou expirado | |
| 403 `RESOURCE_FORBIDDEN` | id inexistente ou fora do consentimento | não é 404 (BCLOG-F02-210 e 212) |
| 403 `STATUS_RESOURCE_PENDING_AUTHORISATION` | múltipla alçada pendente | |
| 403 `STATUS_RESOURCE_TEMPORARILY_UNAVAILABLE` | bloqueio temporário | orientações de contas e de crédito grafam `TEMPORARY`; ver `references/contas.md` e `references/credito.md` |
| 403 `STATUS_RESOURCE_UNAVAILABLE` | recurso indisponível | |
| 404 | endpoint não cadastrado no diretório; em contas, `reserved-balances` em instituição sem o produto | cliente sem reserva é 200 vazio |
| 422 | requisição não processável | a spec não o declara em qualifications e financial-relations; em contas e cartão, declara em todos os endpoints. As orientações mandam usá-lo quando um parâmetro for "enviado semanticamente incorreto": em contas, nas duas de transactions; em cartão, em bills e nas três de transações |
| 423 | limite operacional excedido | |
| 429 | limite de tráfego | |
| 529 | sobrecarga | skill de disponibilidade/monitoramento |

Corpo de erro: `errors[]` com `code`, `title`, `detail`. Sobre a grafia `status_RESOURCE_...`, o BCLOG-F02-215 manda "Utilizar o formato com letras maiúsculas". Em cadastro, as informações gerais v2.3.0 (2026-02-09) trazem `STATUS_PENDING_AUTHORISATION`, `STATUS_TEMPORARY_UNAVAILABLE` e `STATUS_UNAVAILABLE`: ver `references/cadastro.md`.

## 5. Armadilhas

- **Conflitos sem solução na base** (não inventar resposta; citar os dois lados):
  - `type` de juros e amortização em investimentos: `ENTRADA` nas orientações, `SAIDA` nas specs, mesma data.
  - `code` dos 403 de cadastro: ver `references/cadastro.md`.
  - Conta encerrada há menos de 12 meses: tabela x casos de uso, ver `references/contas.md`.
  - `billId` em fatura aberta: orientações admitem, spec não espera; ver `references/cartoes.md`.
  - A qual fatura o pagamento de cartão pertence: ver `references/cartoes.md`.
  - Grafia do `code` de indisponibilidade temporária em contas: ver `references/contas.md`.
- `loans`: `productSubTypeCategory` **não existe mais** na 2.7.0, embora as orientações de crédito (2025-09-25) ainda o citem.
- `variable-incomes` 1.3.0: `data` de `/balances` agora é objeto, não array.
- A permission é `ADITTIONALINFO`, com essa grafia.
- `credit-cards` é o nome da ficha; o path é `credit-cards-accounts`.
- Id `0000000000` em contas: o identificador "pode se repetir apenas para transações em status TRANSACAO_PROCESSANDO e LANCAMENTO_FUTURO".
- Os problemas conhecidos da fase 2 trazem orientações "até que se publiquem as correções". O que a spec atual diz sobre alguns deles: 216 e 219 em `references/cadastro.md`; 217, 218 e 222 em `references/credito.md`; 228 na regra 10.
- Informes de 2026 sobre contraparte (23/06) e filtros de faturas (22/07) só têm o título na base: indicar ao usuário o informe original.

## 6. Mapa de documentos

Raiz `conhecimento/docs/apis/especificacoes-de-apis/`.

| Pergunta | Arquivo |
|---|---|
| Cadastro: alçada, portabilidade de salário | `conhecimento/docs/dc/dc-api-dados-cadastrais/orientacoes-dc-dados-cadastrais.md` |
| Contas: contraparte, imutabilidade, reservas | `conhecimento/docs/dc/documentacao-tecnica-api-contas/orientacoes-dc-contas.md` |
| Contas: escopo negocial | `conhecimento/docs/dc/documentacao-negocial-api-de-con/documento-de-requisito-do-produto-prd-api-de.md` |
| Cartão: faturas, avulsos, limites | `conhecimento/docs/dc/documentacao-tecnica-api-cartao/orientacoes-dc-cartao-de-credito.md` |
| Crédito: modalidades, rotativos, portabilidade | `conhecimento/docs/dc/dc-apis-operacoes-de-credito/orientacoes-dc-operacoes-de-credito.md` |
| O que mudou na loans 2.7.0 | `conhecimento/docs/dc/v2.7.0-dc-emprestimos/changelog-dc-emprestimos-v2.7.0-2.6.0.md` |
| Investimentos: status, movimentações | `conhecimento/docs/dc/dc-apis-investimentos/orientacoes-dc-investimentos.md` |
| Câmbio: eventos, escopo | `conhecimento/docs/dc/dc-api-cambio/orientacoes-dc-cambio.md` |
| Problemas conhecidos, fase 2 | `conhecimento/docs/apis/problemas-conhecidos-fase-2/v2.0.1-problemas-conhecidos.md` |
| Problemas conhecidos, investimentos e câmbio (antigos) | `conhecimento/docs/apis/problemas-conhecidos-fase-4b/1.x.x-problemas-conhecidos.md` |
| Tipos comuns (datas, valores, ids) | `conhecimento/docs/apis/padroes/tipos-de-dados-comuns.md` |

## 7. Como buscar

```bash
python3 "<raiz>/scripts/buscar.py" "portabilitiesReceived" --em dados-cadastrais
python3 "<raiz>/scripts/buscar.py" "billForecastDate" --spec
grep -n -A12 'hasReservedBalance:' "conhecimento/openapi/accounts/2.5.1.yaml"
```

`--tudo` inclui páginas históricas: usar só para comparar versões.
