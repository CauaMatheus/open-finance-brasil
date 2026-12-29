# Permissions e agrupamentos (Consents 3.4.0)

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Fontes: `conhecimento/docs/dc/documentacao-tecnica-api-consent/orientacoes-dc-consentimento.md` (2026-11-26) e a tabela da ficha `conhecimento/specs/consents-3.4.0.md`.

## Grupos válidos
Todo grupo inclui `RESOURCES_READ`.

| Categoria | Grupo | Permissions além de RESOURCES_READ | Scope | Seleção |
|---|---|---|---|---|
| Cadastro | Dados Cadastrais PF | CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ | customers | Por recurso |
| Cadastro | Informações complementares PF | CUSTOMERS_PERSONAL_ADITTIONALINFO_READ | customers | Por recurso |
| Cadastro | Dados Cadastrais PJ | CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ | customers | Por recurso |
| Cadastro | Informações complementares PJ | CUSTOMERS_BUSINESS_ADITTIONALINFO_READ | customers | Por recurso |
| Contas | Saldos | ACCOUNTS_READ, ACCOUNTS_BALANCES_READ | accounts | Por recurso |
| Contas | Limites | ACCOUNTS_READ, ACCOUNTS_OVERDRAFT_LIMITS_READ | accounts | Por recurso |
| Contas | Extratos | ACCOUNTS_READ, ACCOUNTS_TRANSACTIONS_READ | accounts | Por recurso |
| Cartão de Crédito | Limites | CREDIT_CARDS_ACCOUNTS_READ, CREDIT_CARDS_ACCOUNTS_LIMITS_READ | credit-cards-accounts | Por recurso |
| Cartão de Crédito | Transações | CREDIT_CARDS_ACCOUNTS_READ, CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ | credit-cards-accounts | Por recurso |
| Cartão de Crédito | Faturas | CREDIT_CARDS_ACCOUNTS_READ, CREDIT_CARDS_ACCOUNTS_BILLS_READ, CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ | credit-cards-accounts | Por recurso |
| Operações de Crédito | Dados do Contrato | as 16 da lista abaixo | loans, financings, unarranged-accounts-overdraft, invoice-financings | Por agrupamento de produtos |
| Investimento | Dados da Operação | BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ | bank-fixed-incomes, credit-fixed-incomes, funds, variable-incomes, treasure-titles | Por agrupamento de produtos |
| Câmbio | Listar, Detalhes da Operação, Eventos | EXCHANGES_READ | exchanges | Por agrupamento de recursos |

O scope `resources` acompanha todos.

### Operações de Crédito: as 16, sempre juntas
- LOANS_READ, LOANS_WARRANTIES_READ, LOANS_SCHEDULED_INSTALMENTS_READ, LOANS_PAYMENTS_READ
- FINANCINGS_READ, FINANCINGS_WARRANTIES_READ, FINANCINGS_SCHEDULED_INSTALMENTS_READ, FINANCINGS_PAYMENTS_READ
- UNARRANGED_ACCOUNTS_OVERDRAFT_READ, UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ, UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ, UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ
- INVOICE_FINANCINGS_READ, INVOICE_FINANCINGS_WARRANTIES_READ, INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ, INVOICE_FINANCINGS_PAYMENTS_READ

Não dá para pedir só empréstimos: faltando uma, 422 `COMBINACAO_PERMISSOES_INCORRETA`. O mesmo vale para investimentos.

## Validação na transmissora
Casos de 422 no `POST /consents`, pelas Orientações. A base não dá uma ordem entre eles.
- Permissions cadastrais de PF e PJ em conjunto: `PERMISSAO_PF_PJ_EM_CONJUNTO`.
- `CUSTOMERS_BUSINESS_*` sem `businessEntity`: `INFORMACOES_PJ_NAO_INFORMADAS`.
- `businessEntity` com `CUSTOMERS_PERSONAL_*`: `PERMISSOES_PJ_INCORRETAS`.
- Permissions divergentes do agrupamento da tabela: `COMBINACAO_PERMISSOES_INCORRETA` (400 ou 422: ver SKILL.md, seção 4).
- `expirationDateTime` no passado ou maior que um ano: `DATA_EXPIRACAO_INVALIDA`.
- Sem permissões funcionais após a remoção de um agrupamento: `SEM_PERMISSOES_FUNCIONAIS_RESTANTES`.

No 201, a transmissora deve retornar "apenas o subconjunto de permissions por ela suportada". A exceção são os produtos agrupados (Operações de Crédito, Investimentos e Câmbio), em que todas as permissões do agrupamento devem ser mantidas.

## Manter ou remover
Pelas Orientações (2026-11-26):

| Situação | Contas e cartões | Crédito, investimento e câmbio |
|---|---|---|
| Transmissora não oferece o produto | Remove o grupo | Mantém |
| Oferece, cliente não tem | Mantém | Mantém |
| Cliente contrata depois | Recurso novo não entra sozinho (seleção individual) | Entra na lista de recursos |

- Até a 2.1.0, os grupos não oferecidos eram sempre removidos. Consentimentos antigos mantêm as permissions da época.
- **Conflito**, contas e cartões que a transmissora não oferece: o PRD (RF-CRI-004, 2026-11-26) diz "Manter as permissions do agrupamento solicitado, mesmo quando a transmissora não comercialize o produto", sem separar os tipos. As Orientações (2026-11-26) dizem que os produtos com seleção por identificador "devem ter o agrupamento de permissões removidos quando a instituição transmissora não oferecer o produto", e o swagger 3.4.0 (2026-11-26) também manda remover, exceto nos agrupados. A base não diz qual prevalece.
- Consequência no AS: o well-known declara os escopos de crédito, investimento e câmbio mesmo sem produto (skill `ofb-seguranca`).

## Marcas na jornada
PJ só vê marcas com "Suporta Contas PJ" ou ambos; PF, o equivalente. A informação vem da flag de seleção de público no Diretório (`conhecimento/docs/dc/documentacao-tecnica-api-consent/orientacoes-dc-consentimento.md`, itens 7 e 8).
