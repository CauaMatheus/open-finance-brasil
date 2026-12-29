---
name: ofb-dados-abertos
description: "APIs [DA] do Open Finance Brasil, públicas e sem consentimento: opendata-accounts, creditcards, loans, financings, invoicefinancings, unarranged, acquiring-services, investments, exchange (online-rates, vet-values), pension, insurances, capitalization-bonds, channels 2.1.0 (branches, banking-agents, electronic-channels, phone-channels, shared-automated-teller-machines), a antiga products-services, e as APIs comum/Discovery (/discovery/v2/status, /outages) e Admin (/admin/v2/metrics). Use para tarifas, distribuição de frequência (1_FAIXA a 4_FAIXA, mediana, M-1), serviceBundles, VET, MDR, IPs da Admin, campos regulatórios e CNPJ alfanumérico nessas APIs. NÃO use para dados do cliente com consentimento, como accounts, credit-cards-accounts, funds ou exchanges no plural (ofb-dados-cliente), nem para cálculo de SLA e relatórios (ofb-monitoramento, ofb-pcm-mqd)."
---

# Dados Abertos [DA], Comum e Admin

> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.
> **Busca:** `python3 "<raiz>/scripts/buscar.py" "termos"`. No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` (versões antigas ficam em `conhecimento/docs/hist/`) e `conhecimento/specs/`.
> **Prazo, go live ou obrigatoriedade que a base não traz:** use a skill `ofb-informes`, que consulta os informes oficiais. Não deduza a data.
> **Especificação e motor de conformidade:** a especificação é a verdade absoluta. O motor serve como base para criar testes unitários, para desenvolver e para o que a especificação não diz. Procure nos testes dele com `python3 "<raiz>/scripts/buscar.py" --motor "termos"`. Se os dois divergirem, siga a especificação e sempre aponte a divergência, para que seja criado um ticket ao motor: onde abrir está na skill `ofb-certificacao`, seção 8.

## 1. Versões

| API | Versão | Prefixo | Ficha | Detalhe |
|---|---|---|---|---|
| Contas | 1.1.0 | `/opendata-accounts/v1` | `conhecimento/specs/opendata-accounts-1.1.0.md` | `references/produtos-bancarios-e-tarifas.md` |
| Cartão de Crédito | 1.1.0 | `/opendata-creditcards/v1` | `conhecimento/specs/opendata-creditcards-1.1.0.md` | idem |
| Empréstimos | 1.1.0 | `/opendata-loans/v1` | `conhecimento/specs/opendata-loans-1.1.0.md` | idem |
| Financiamentos | 1.1.0 | `/opendata-financings/v1` | `conhecimento/specs/opendata-financings-1.1.0.md` | idem |
| Direitos Creditórios | 1.1.0 | `/opendata-invoicefinancings/v1` | `conhecimento/specs/opendata-invoicefinancings-1.1.0.md` | idem |
| Adiantamento a Depositantes | 1.1.0 | `/opendata-unarranged/v1` | `conhecimento/specs/opendata-unarranged-1.1.0.md` | idem |
| Canais de Atendimento | 2.1.0 | `/channels/v2` | `conhecimento/specs/channels-2.1.0.md` | `references/canais.md` |
| Credenciamento | 1.1.0 | `/opendata-acquiring-services/v1` | `conhecimento/specs/acquiring-services-1.1.0.md` | `references/investimentos-cambio-credenciamento-seguros.md` |
| Câmbio | 1.1.0 | `/opendata-exchange/v1` | `conhecimento/specs/exchange-1.1.0.md` | idem |
| Investimentos | 1.1.0 | `/opendata-investments/v1` | `conhecimento/specs/investments-1.1.0.md` | idem |
| Previdência | 2.1.0 | `/opendata-pension/v2` | `conhecimento/specs/pension-2.1.0.md` | idem |
| Seguros | 2.1.0 | `/opendata-insurance/v2` | `conhecimento/specs/insurances-2.1.0.md` | idem |
| Títulos de Capitalização | 2.1.0 | `/opendata-capitalization/v2` | `conhecimento/specs/capitalization-bonds-2.1.0.md` | idem |
| Comum (Discovery) | 2.0.1 | `/discovery/v2` | `conhecimento/specs/common-2.0.1.md` | `references/comum-e-admin.md` |
| Admin | 2.0.1 | `/admin/v2` | `conhecimento/specs/admin-2.0.1.md` | idem |

Fichas em `conhecimento/specs/`; páginas em `conhecimento/docs/da/dados-abertos-da/` e `conhecimento/docs/apis/relatorios-e-metricas/`.

Marcos das versões 1.1.0/2.1.0 (títulos em `conhecimento/docs/geral/comunicados-eventos-tecnicos/repositorio-de-informes.md`): estáveis em 17/04/2026, motor em 04/05/2026, lembrete de "Marco 100%" em 28/05/2026. A data exata de obrigatoriedade está no calendário externo; a base não a traz.

### Versões que enganam
- **channels 3.0.0**: o arquivo existe em `conhecimento/openapi/channels/3.0.0.yaml`, mas a página de Canais de Atendimento da wiki não a lista; fora do histórico, ela traz a **2.1.0**.
- **products-services** (inclusive a 3.0.0): a wiki anunciou a descontinuação em 27/05/2024, substituída pelas APIs `opendata-*` de Contas, Cartão, Financiamentos, Empréstimos, Direitos Creditórios e Adiantamento. Fonte: `conhecimento/docs/geral/da-api-produtos-e-servicos/_index.md`. A tabela de SLA a menciona (`conhecimento/docs/geral/requisitos-nao-funcionais/referencia.md`, 2026-10-28).

## 2. Regras essenciais

1. **Sem autenticação e sem consentimento**: só GET, dados públicos, sem Resources e sem permissions. Exceção de público: a Admin é consumida apenas pela Governança e pode ser restrita por IP.
2. **Limites operacionais mensais não se aplicam** a Dados Abertos. Valem TPM 500 e TPS 300 nos produtos.
3. **SLA de 4000 ms**, exceto `/online-rates`: 1500 ms.
4. **Paginação**: `page` (padrão 1) e `page-size` (1 a 1000, padrão 25).
5. **Única mudança da 1.1.0/2.1.0**: CNPJ de `^\d{14}$` para `^[0-9A-Z]{12}[0-9]{2}$`.
6. **Distribuição de frequência**: 10 valores (mínimo, máximo, 4 medianas, 4 percentuais), com 4 faixas de igual amplitude, sobre M-1. Admite-se atualização mensal, divulgada no décimo dia útil de cada mês.
7. **Tarifa isenta é `0.00`**, não ausência. Serviço que a instituição não oferece não é enviado.
8. **Produto de parceiro também se divulga** em previdência, seguros e capitalização.
9. **Discovery e Admin são obrigatórias para todos** e cobrem todas as APIs da instituição, não só as abertas.

## 3. Fluxos

### Publicação mensal de tarifas e taxas
1. Fechar M-1 e separar PN de PJ.
2. Tarifas avulsas e juros de operações concedidas: um valor por cliente, com média aritmética se houver mais de um evento. Investimentos e câmbio: um valor por operação.
3. Calcular faixas, medianas e percentuais.
4. Divulgação: a Instrução Normativa nº 32 admite base atualizada mensalmente, "divulgada no décimo dia útil de cada mês".

Fórmula e casos especiais em `references/produtos-bancarios-e-tarifas.md`.

### Status do ambiente (Discovery)

Significado de cada `code` e hierarquia em casos concomitantes: `references/comum-e-admin.md`.

## 4. Erros

| HTTP | Quando |
|---|---|
| 400 | parâmetro inválido |
| 404 | recurso não encontrado |
| 405 | método não permitido (só GET) |
| 429 | limite de tráfego |
| 500, 504, 529 | erro interno, tempo esgotado, sobrecarga |

As specs de credenciamento, câmbio, investimentos, previdência, seguros e capitalização não declaram 504 nem `default`. Não há 401, 403, 422 ou 423 nas specs dos produtos de Dados Abertos.

## 5. Armadilhas

- **Nomes quase iguais aos do dado do cliente**, com semântica e enums próprios:

  | Dados Abertos | Dados do Cliente |
  |---|---|
  | `exchange` | `exchanges` |
  | `/opendata-investments/v1/funds` | `funds/v1/investments` |
  | `CARTAO_PRE_PAGO`, `TELETRANSMISSAO_SWIFT` | `CARTAO_PREPAGO`, `TELETRANSMISSAO` |

- **Conflitos na base** (citar os dois lados):
  - `serviceBundles` em poupança sem pacote: spec x tabela-verdade.
  - Operação de renda fixa com CDI mais spread: spec manda ignorar, a página geral manda considerar.
  - PRE_FIXADO com percentual do indexador diferente de 100%: spec manda usar o cupom, a página geral manda desconsiderar.
  - Mês sem nenhuma ocorrência: os exemplos da página geral trazem `NA`; `conhecimento/docs/apis/padroes/obrigatoriedade-de-campos.md` veta o uso de "NA".
  - Campos regulatórios de canais: `postalCode` na página, `postCode` na spec.
- Taxas: algumas descrições falam em 4 casas decimais (`0.1500` = 15%) e o pattern dos mesmos campos tem 6 (`^\d{1}\.\d{6}$`).
- Horários de canais são UTC.
- `averageResponse` é em milissegundos e os downtimes em segundos.
- Datas da Discovery não aceitam milissegundos.
- Literais irregulares nas specs: `DIÁRIO` com acento, `IGPM` x `IGP_M`, `paymentMethodAdittionalInfo`.
- Os exemplos numéricos de cálculo de frequência estão em imagens, em `conhecimento/assets/17367790/`, citadas em `conhecimento/docs/da/dados-abertos-da/_index.md`.

## 6. Mapa de documentos

| Pergunta | Arquivo |
|---|---|
| Como calcular faixas de tarifa, juros, investimento e VET | `conhecimento/docs/da/dados-abertos-da/_index.md` |
| O que enviar se a tarifa é isenta ou o serviço não existe | `conhecimento/docs/da/dados-abertos-da/tabela-verdade-para-envio-de-informacoes-rel.md` |
| Canais: regras gerais | `conhecimento/docs/da/v2.1.0-da-canais-de-atendimento/informacoes-gerais-canais-de-atendimento-v2.md` |
| Escopo de investimentos | `conhecimento/docs/da/da-api-investimentos/orientacoes-da-investimentos.md` |
| Campos regulatórios de contas (há páginas irmãs) | `conhecimento/docs/da/da-api-contas/campos-regulatorios-da-contas.md` |
| Status e indisponibilidade programada | `conhecimento/docs/apis/v2.0.1-api-comum-discovery/informacoes-gerais-api-comum-discovery-v2.0.md` |
| Métricas e IPs a liberar | `conhecimento/docs/apis/v2.0.1-api-admin/informacoes-gerais-api-admin-v2.0.1.md` |
| SLA e tráfego | `conhecimento/docs/geral/requisitos-nao-funcionais/referencia.md` |
| Cálculo de disponibilidade | `conhecimento/docs/geral/requisitos-nao-funcionais/disponibilidade.md` |
| Código-fonte de apoio para consumir as APIs | `conhecimento/docs/da/dados-abertos-da/disponibilizacao-do-codigo-fonte-para-auxili.md` |

## 7. Como buscar

```bash
python3 "<raiz>/scripts/buscar.py" "serviceBundles poupança" --em dados-abertos
python3 "<raiz>/scripts/buscar.py" "vetAmount" --spec
grep -n -A15 'rangeTransactionCategory' "conhecimento/openapi/exchange/1.1.0.yaml"
```

Ordem de consulta: YAML da versão da tabela, informações gerais da API, `_index.md` de Dados Abertos.
