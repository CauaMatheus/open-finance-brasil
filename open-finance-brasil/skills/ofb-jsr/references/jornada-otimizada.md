# Jornada Otimizada v1.0

Caminhos relativos à raiz do plugin. Fontes (2025-09-15): `conhecimento/docs/especificacoes-de-apis/jornada-otimizada/orientacoes-gerais-jo-jornada-otimizada-v1.0.md` (GERAL); `conhecimento/docs/especificacoes-de-apis/jornada-otimizada/transferencias-inteligentes-jo-jornada-otimizada-v1.0.md` (TI); `conhecimento/docs/especificacoes-de-apis/jornada-otimizada/jornada-sem-redirecionamento-jo-jornada-otimizada-v1.0.md` (JSR).

Uma única autenticação aprova dois consentimentos: dados (saldo e limites) e um serviço de pagamento.

| Papel | Consentimento | Ligação |
|---|---|---|
| Secundário, criado primeiro | Dados (POST `/consents`) | `isLinked=true` |
| Primário | TI (POST `/recurring-consents`) ou vínculo (POST `/enrollments`) | `journey.isLinked=true` e `journey.linkId` = `consentId` de dados |

## Sequência

1. Criar o consentimento de dados e, depois, o primário.
2. POST `/par` com os escopos dos dois.
3. Usuário autentica, escolhe a conta e aprova. A conta é a mesma nos dois.
4. Trocar o code por um token com os escopos combinados.

## Regras

| Regra | Fonte |
|---|---|
| Permissões de dados restritas a `ACCOUNTS_READ`, `ACCOUNTS_BALANCES_READ`, `ACCOUNTS_OVERDRAFT_LIMITS_READ`, `RESOURCES_READ`; fora disso, 422 `COMBINACAO_PERMISSOES_INCORRETA` | TI, JSR |
| Estender o secundário diretamente: 422 `ALTERACAO_NAO_PERMITIDA` | TI, JSR |
| Revogar o primário revoga o de dados; o inverso não | TI, JSR |
| TI em `CONSUMED` revoga o de dados | TI |
| TI: não se altera prazo de validade | TI |
| Vínculo: mudar o prazo estende o de dados para a mesma data | JSR |
| Refresh funciona se ao menos um consentimento estiver válido; senão, `invalid_grant` | GERAL, TI, JSR |

## Contradições na base

- GERAL admite aprovar o serviço e rejeitar os dados; TI e JSR falam em aprovação simultânea. A base não resolve; conferir o guia de experiência em `conhecimento/docs/diretrizes-tecnicas-e-operacionais/v.26.00.00-guia-de-experiencia-do-usuario/v.26.00.00-vinculacao-de-conta-jsr/_index.md`.
- O campo aparece como `linkId` e `linkedId`. Vale `linkId`, como nas fichas `conhecimento/specs/automatic-payments-2.2.1.md` e `conhecimento/specs/enrollments-2.3.0.md`.
- Aparece `APPROVED` no lugar de `AUTHORISED`. Valem os enums das fichas.
- GERAL cita TI com JSR, mas a permissão do vínculo só cobre Pix Automático.
- Os exemplos `POST /payments` e status `Initiated` são ilustrativos; não existem na API payments 5.0.0.
