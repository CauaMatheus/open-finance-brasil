---
name: ofb-consentimento
description: "API Consents 3.4.0 e API Resources 3.1.0 do Open Finance Brasil (dados do cliente): POST /consents, GET/DELETE /consents/{consentId}, /extends, /extensions, GET /resources; permissions e agrupamentos, expirationDateTime, status AWAITING_AUTHORISATION, AUTHORISED, REJECTED, rejection reason, renovação, revogação, múltiplas alçadas, PENDING_AUTHORISATION, 202 e polling, e regras de negócio do CIBA no compartilhamento de dados. Use ao criar, renovar, revogar ou depurar consentimento e em erros COMBINACAO_PERMISSOES_INCORRETA, SEM_PERMISSOES_FUNCIONAIS_RESTANTES, DATA_EXPIRACAO_INVALIDA, DEPENDE_MULTIPLA_ALCADA, CONSENT_MISSING_INFORMATION, RETRY_EXCEDIDO. NÃO use para FAPI, DCR, tokens, assinatura e protocolo CIBA (ofb-seguranca), consentimento de pagamento (ofb-pagamentos, ofb-pagamentos-automaticos), APIs de produto (ofb-dados-cliente) nem telas (ofb-experiencia-usuario)."
---

# Consentimento e recursos (dados do cliente)

> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.
> **Busca:** `python3 "<raiz>/scripts/buscar.py" "termos"`. No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` (versões antigas ficam em `conhecimento/docs/hist/`) e `conhecimento/specs/`.
> **Prazo, go live ou obrigatoriedade que a base não traz:** use a skill `ofb-informes`, que consulta os informes oficiais. Não deduza a data.
> **Especificação e motor de conformidade:** a especificação é a verdade absoluta. O motor serve como base para criar testes unitários, para desenvolver e para o que a especificação não diz. Procure nos testes dele com `python3 "<raiz>/scripts/buscar.py" --motor "termos"`. Se os dois divergirem, siga a especificação e sempre aponte a divergência, para que seja criado um ticket ao motor: onde abrir está na skill `ofb-certificacao`, seção 8.

As siglas entre colchetes apontam para os arquivos da seção 6. Detalhe em `references/`:
- `references/permissoes-agrupamentos.md`: grupos exatos de permissions, escopos e como validar.
- `references/renovacao-revogacao.md`: /extends, /extensions, DELETE e motivos de rejeição.
- `references/recursos-e-alcadas.md`: API Resources, estados, polling e múltiplas alçadas.
- `references/ciba-dados.md`: papéis, prazos, obrigatoriedade e fallback do CIBA em dados.

## 1. Versões

| API / documento | Versão | Ficha | Página |
|---|---|---|---|
| Consents | **3.4.0** estável (2026-11-26) | `conhecimento/specs/consents-3.4.0.md` | [SWAGGER-C] |
| Resources | **3.1.0** estável (2025-11-14) | `conhecimento/specs/resources-3.1.0.md` | [TEC-R] |
| PRD Consentimento | v3.4.0 (2026-11-26) | - | [PRD-C] |
| PRD Recursos | v3.1.0 (2026-09-11) | - | [PRD-R] |
| PRD CIBA | sem número (2026-11-26) | - | [PRD-CIBA] |

- Caminhos base: `/open-banking/consents/v3` e `/open-banking/resources/v3`.
- A publicação da 3.4.0 saiu no informe de 26/11/2026; motor estável e orientações de certificação em 18/12/2026 [INFORMES]. A base **não informa a data em que a 3.4.0 é obrigatória em produção**; o último go live da API citado em informe é o da 3.3.1 (lembrete de 19/01/2026).
- Mudança da 3.3.1 para a 3.4.0: `loggedUser.name` e o motivo `CONSENT_MISSING_INFORMATION`. Da 3.4.0-rc.1 para a estável mudaram só descrições.

## 2. Regras essenciais

1. **Token certo por operação** [SPEC-C]: criar, consultar e revogar usam `client_credentials` (scope `consents`). **Renovar usa `authorization_code`** (scopes `openid` e `consent:<consentId>`).
2. **`x-fapi-interaction-id`** obrigatório e espelhado. Ausente ou inválido: a transmissora gera um e o devolve com 400.
3. **Permissions vão em grupos completos**, sempre com `RESOURCES_READ`. Grupo incompleto ou misturado: 422 `COMBINACAO_PERMISSOES_INCORRETA` [ORIENT-C].
4. **O que a transmissora faz com produto que não oferece** [ORIENT-C]:
   - Contas e cartões (seleção individual): **remove** as permissions do grupo.
   - Crédito, investimento e câmbio (seleção agrupada): **mantém sempre**.
   - Oferece contas/cartões mas o cliente não tem: **mantém**.
   - Não sobrou permission funcional: 422 `SEM_PERMISSOES_FUNCIONAIS_RESTANTES`.
5. **PF e PJ não se misturam**: `CUSTOMERS_PERSONAL_*` e `CUSTOMERS_BUSINESS_*` no mesmo pedido dão 422. PJ exige `businessEntity`.
6. **Prazo**: até um ano à frente, ou **omitir** `expirationDateTime` para prazo indeterminado. O valor `2300-01-01T00:00:00Z` só existia na 2.2.0.
7. **Prazo para autorizar**: o PRD fixa **24 horas**; o swagger e as Orientações dizem **60 minutos**. Ver Armadilhas, item 1.
8. **Reutilizar o mesmo consentimento** ao trocar de hybrid flow para CIBA. É proibido criar outro sem anuência do usuário presente na jornada [PRD-C §3.1.1.3].
9. **CIBA com PJ exige `loggedUser.name`** (máximo 50 caracteres). Sem ele, a transmissora rejeita o consentimento com `CONSENT_MISSING_INFORMATION` [PRD-C RF-CRI-011].
10. **Consentimento `AUTHORISED` não garante recurso disponível.** Consulte `GET /resources`: pode haver `PENDING_AUTHORISATION`.
11. **PJ de sócio único** (MEI, EI, SLU): vedado exigir poderes ou etapas extras [PRD-C RF-CRI-012].
12. **`REJECTED` é terminal.** Não há reativação; para voltar a compartilhar, criar novo consentimento.

## 3. Fluxos e máquinas de estado

### Consentimento [ESTADOS]
| De | Para | Quando |
|---|---|---|
| (criação) | `AWAITING_AUTHORISATION` | `POST /consents` 201 |
| `AWAITING_AUTHORISATION` | `AUTHORISED` | Cliente aprova na transmissora. Em PJ com vários aprovadores via CIBA, basta o primeiro |
| `AWAITING_AUTHORISATION` | `REJECTED` | Prazo esgotado, rejeição do cliente ou erro que impeça continuar |
| `AUTHORISED` | `REJECTED` | Vencimento, revogação (em qualquer das pontas) ou fraude |
| `REJECTED` | - | Terminal |

Não existem estados `CONSUMED`, `REVOKED` ou `EXPIRED` nesta API: revogado e vencido são `REJECTED`, distinguidos por `rejection`.

### Recurso [ORIENT-R]
| De | Para |
|---|---|
| `PENDING_AUTHORISATION` (só inicial) | `AVAILABLE`, `TEMPORARILY_UNAVAILABLE`, `UNAVAILABLE` |
| `AVAILABLE` | `TEMPORARILY_UNAVAILABLE`, `UNAVAILABLE` |
| `TEMPORARILY_UNAVAILABLE` | `AVAILABLE`, `UNAVAILABLE` |
| `UNAVAILABLE` | Final, exceto Fundos e Renda Variável |

### Jornada
1. `POST /consents` com `client_credentials`.
2. Autorização por hybrid flow ou CIBA (protocolo em `ofb-seguranca`).
3. Troca por tokens.
4. `GET /resources`. Enquanto a transmissora monta a lista: 202 com corpo vazio, por até **5 minutos**; depois disso, 504 `RETRY_EXCEDIDO`.
5. Consumo das APIs de produto com os `resourceId` em `AVAILABLE`.
6. `GET /resources` periódico: novos produtos e mudanças de status aparecem ali.
7. Renovação por `/extends` ou revogação por `DELETE`.

### Motivos de rejeição
`rejection.rejectedBy`: `USER`, `ASPSP`, `TPP`.
`rejection.reason.code`: `CONSENT_EXPIRED`, `CUSTOMER_MANUALLY_REJECTED`, `CUSTOMER_MANUALLY_REVOKED`, `CONSENT_MAX_DATE_REACHED`, `CONSENT_TECHNICAL_ISSUE`, `INTERNAL_SECURITY_REASON`, `CONSENT_MISSING_INFORMATION`. Uso de cada um em `references/renovacao-revogacao.md`.

## 4. Erros 422 e afins

| Endpoint | Código | Quando |
|---|---|---|
| POST /consents | `SEM_PERMISSOES_FUNCIONAIS_RESTANTES` | Após remover grupos não oferecidos, nada funcional sobrou |
| | `INFORMACOES_PJ_NAO_INFORMADAS` | Permissions `CUSTOMERS_BUSINESS_*` sem `businessEntity` |
| | `PERMISSOES_PJ_INCORRETAS` | `businessEntity` presente com `CUSTOMERS_PERSONAL_*` |
| | `PERMISSAO_PF_PJ_EM_CONJUNTO` | Cadastro PF e PJ no mesmo pedido |
| | `COMBINACAO_PERMISSOES_INCORRETA` | Fora dos agrupamentos |
| | `DATA_EXPIRACAO_INVALIDA` | No passado ou acima de um ano |
| | `ERRO_NAO_MAPEADO` | Só o que não tem código próprio |
| DELETE | `CONSENTIMENTO_EM_STATUS_REJEITADO` | Já está em `REJECTED` |
| POST .../extends | `ESTADO_CONSENTIMENTO_INVALIDO` | Não está `AUTHORISED` |
| | `DEPENDE_MULTIPLA_ALCADA` | PJ que exige múltiplas aprovações |
| | `DATA_EXPIRACAO_INVALIDA` | No passado, menor ou igual à expiração atual, ou acima do limite máximo (ex.: superior a 1 ano quando não for prazo indeterminado) |
| | `ERRO_NAO_MAPEADO` | Idem |

- **Renovação, segurança antes de negócio** [ORIENT-C]: acesso inválido por questões de segurança, 401 ou 403. "Tipicamente, erros de segurança tem precedência, pois são avaliados primeiro, ao invés de erros de negócio": o 401 ocorre mesmo que exista outro erro funcional (422) na requisição.
- **Permissions fora dos agrupamentos, 400 ou 422.** O swagger 3.4.0 (2026-11-26) manda 400 para "permissões não existentes nos agrupamentos especificados na tabela" e, na lista de códigos do 422, traz `COMBINACAO_PERMISSOES_INCORRETA` para combinação ou agrupamento "desalinhado com a matriz oficial". [ORIENT-C] (2026-11-26) manda 422 para "permissões divergentes ao agrupamento". A base não diz qual prevalece.
- `/resources` sem recursos a listar: **200** com lista vazia, não 404 [ORIENT-R].
- Tokens de consentimento `REJECTED`: 401 [PRD-C RF-REV-005]. Não insista com o token.

## 5. Armadilhas

1. **60 minutos ou 24 horas.** Swagger 3.4.0 (2026-11-26), [ORIENT-C] (2026-11-26) e [ERROS] (2023-12-15) dizem 60 minutos. [PRD-C] RF-CRI-007 (2026-11-26) e [PRD-CIBA] §6.2 (2026-11-26) dizem 24 horas, assim como o Guia de UX v26 (2026-11-12, REQ.DC-15100) nas jornadas com CIBA. A [ESTADOS] (2026-11-26) não traz número: remete ao "SLA estabelecido, conforme as regras definidas no PRD do Consentimento". A base não diz qual prevalece.
2. **Quem pode renovar em PJ.** Swagger: qualquer `loggedUser` com permissão, sem redirecionar. [PRD-C] RF-REN-004 e 006: novo fluxo se o operador for diferente do aprovador original ou houver múltiplas alçadas.
3. **`DEPENDE_MULTIPLA_ALCADA`**: o swagger diz que "a extensão direta não é permitida para este perfil" e manda criar novo consentimento, com redirecionamento ou CIBA; o PRD fala em novo fluxo de aprovação, por hybrid flow ou CIBA.
4. **Prazo acima de 12 meses**: o PRD cita a Resolução Conjunta nº 7/2023 como permitindo, mas a API rejeita data acima de um ano.
5. **Grafia literal**: `CUSTOMERS_PERSONAL_ADITTIONALINFO_READ` e `CUSTOMERS_BUSINESS_ADITTIONALINFO_READ` (com "ADITTIONAL").
6. **Permission truncada em [ORIENT-C]**: a tabela traz `UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_RE`. No swagger 3.4.0 o valor é `UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ`.
7. **Revogação de `AUTHORISED`.** [PRD-C] §3.2.1.3 (2026-11-26) diz que a revogação é "não aplicável a estados finais como `REJECTED` ou `AUTHORISED`". A [ESTADOS] (2026-11-26) diz que `AUTHORISED` pode ir para `REJECTED` "quando o cliente solicitar sua revogação". A base não diz qual prevalece.
8. **CNPJ alfanumérico**: `businessEntity` aceita `^[0-9A-Z]{12}[0-9]{2}$`.
9. **Deduzir produtos pelas permissions.** Desde a v3 elas ficam mesmo sem produto; use `/resources`.
10. **`UNAVAILABLE` é ambíguo**: conta encerrada ou recurso negado pelo aprovador [PRD-R ADR-004].
11. **`page-size` menor que 25** é tratado como 25.
12. **CIBA opcional ou obrigatório.** O [FAQ] (2023-09-12) diz "A oferta de CIBA é opcional". O [PRD-CIBA] §3.2 (2026-11-26) diz obrigatório para transmissoras e opcional para receptoras. A base não diz qual prevalece.

## 6. Mapa de documentos

| Sigla | Pergunta | Arquivo |
|---|---|---|
| SPEC-C | Campos, enums e erros da Consents | `conhecimento/specs/consents-3.4.0.md` |
| - | OpenAPI da Consents | `conhecimento/openapi/consents/3.4.0.yaml` |
| SWAGGER-C | Página do swagger 3.4.0 | `conhecimento/docs/dc/documentacao-tecnica-api-consent/swagger-api-consentimento-v3.4.0.md` |
| ORIENT-C | Agrupamentos, casos de erro, mapa de 422 | `conhecimento/docs/dc/documentacao-tecnica-api-consent/orientacoes-dc-consentimento.md` |
| ESTADOS | Máquina de estados do consentimento | `conhecimento/docs/dc/documentacao-tecnica-api-consent/maquina-de-estados-api-consentimento.md` |
| PRD-C | Regras de negócio: criar, revogar, renovar | `conhecimento/docs/dc/documentacao-negocial-api-de-con-2122743821/documento-de-requisito-do-produto-prd-api-de.md` |
| - | Mudanças rc.1 para 3.4.0 | `conhecimento/docs/dc/documentacao-tecnica-api-consent/changelog-dc-consentimento-v3.4.0-v3.4.0-rc.md` |
| - | Mudanças 3.3.1 para 3.4.0-rc.1 | `conhecimento/docs/dc/documentacao-tecnica-api-consent/changelog-dc-consentimento-v3.4.0-rc.1-v3.3.md` |
| - | Sequência da jornada CIBA | `conhecimento/docs/dc/dc-api-consentimento/diagrama-de-sequencia-da-jornada-ciba.md` |
| - | Sequência da jornada FAPI | `conhecimento/docs/dc/dc-api-consentimento/diagrama-de-sequencia-da-jornada-fapi.md` |
| - | Campos obrigatórios por regulação | `conhecimento/docs/dc/dc-api-consentimento/campos-regulatorios-dc-consentimento.md` |
| SPEC-R | Campos e enums da Resources | `conhecimento/specs/resources-3.1.0.md` |
| TEC-R | Página técnica da Resources 3.1.0 | `conhecimento/docs/dc/v3.1.0-dc-recursos/informacoes-tecnicas-dc-recursos-v3.1.0.md` |
| ORIENT-R | Estados, polling, 202, uso recomendado | `conhecimento/docs/dc/dc-api-recursos/orientacoes-dc-recursos.md` |
| PRD-R | Alçadas, SLA de 15 dias, ADRs | `conhecimento/docs/dc/documentacao-negocial-api-de-rec/documento-de-requisito-do-produto-prd-api-de.md` |
| PRD-CIBA | Papéis, obrigatoriedade, prazos do CIBA | `conhecimento/docs/dc/documentacao-negocial/requisito-do-produto-prd-ciba.md` |
| - | Workshop CIBA (18/09/2026) | `conhecimento/docs/dc/workshop-ciba/workshop-ciba-18-09-2026.md` |
| ERROS | Casos de erro do fluxo (2023) | `conhecimento/docs/seg/casos-de-erro/v1.0-casos-de-erro.md` |
| FAQ | FAQ de testes e homologação (2023) | `conhecimento/docs/cert/certificacao-de-conformidade/faq-testes-e-homologacao.md` |
| INFORMES | Datas de publicação e marcos | `conhecimento/docs/geral/comunicados-eventos-tecnicos/repositorio-de-informes.md` |

Telas das jornadas PF e PJ via CIBA: `conhecimento/docs/ux/v.26.00.00-compartilhamento-de-d/` e skill `ofb-experiencia-usuario`.

## 7. Como buscar

```bash
python3 "<raiz>/scripts/buscar.py" "DEPENDE_MULTIPLA_ALCADA" --spec
python3 "<raiz>/scripts/buscar.py" "renovação consentimento múltiplas alçadas" --em dc-api-consentimento
python3 "<raiz>/scripts/buscar.py" "PENDING_AUTHORISATION" --em dc-api-recursos
python3 "<raiz>/scripts/buscar.py" "Consentimento v3" --em comunicados -n 15
```
Se a pessoa usa outra versão (ex.: 3.3.1), acrescente `--tudo` e compare com `conhecimento/openapi/consents/<versao>.yaml`.
