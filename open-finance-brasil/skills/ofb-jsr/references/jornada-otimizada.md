# Jornada Otimizada v1.0

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Fontes (2025-09-15): `conhecimento/docs/apis/jornada-otimizada/orientacoes-gerais-jo-jornada-otimizada-v1.0.md` (GERAL); `conhecimento/docs/apis/jornada-otimizada/transferencias-inteligentes-jo-jornada-otimi.md` (TI); `conhecimento/docs/apis/jornada-otimizada/jornada-sem-redirecionamento-jo-jornada-otim.md` (JSR).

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
| Vínculo rejeitado também revoga o de dados | JSR |
| TI em `CONSUMED` revoga o de dados | TI |
| TI: não se altera prazo de validade | TI |
| Vínculo: mudar o prazo estende o de dados para a mesma data | JSR |
| Refresh funciona se ao menos um consentimento estiver válido; senão, `invalid_grant` | GERAL, TI, JSR |

## Contradições na base

- GERAL admite aprovar o serviço e rejeitar os dados; TI e JSR listam como cenários possíveis só a aprovação simultânea e a rejeição simultânea. GERAL diz que "cada produto poderá adotar adaptações específicas conforme suas particularidades, e essas variações estarão detalhadas nas páginas específicas da respectiva Jornada Otimizada".
- TI e JSR (15/09/2025) escrevem o campo como `linkId` e `linkedId`. As fichas `conhecimento/specs/automatic-payments-2.2.1.md` (08/09/2026) e `conhecimento/specs/enrollments-2.3.0.md` (24/09/2026) trazem `linkId`. A base não diz qual prevalece.
- TI e JSR (15/09/2025) dizem que o consentimento de dados aprovado muda para `APPROVED`. O enum de `data.status` em `conhecimento/specs/consents-3.4.0.md` (26/11/2026) tem `AUTHORISED`, `AWAITING_AUTHORISATION` e `REJECTED`. A base não diz qual prevalece.
- GERAL (15/09/2025) lista a jornada "Vínculo de dispositivo e Transferências Inteligentes com JSR". Em `conhecimento/specs/enrollments-2.3.0.md` (24/09/2026), `RECURRING_PAYMENTS_INITIATE` é descrita como "iniciação de Pix Automático sem redirecionamento". A base não diz qual prevalece.
- TI e JSR (15/09/2025) iniciam o pagamento com `POST /payments` e retorno `Initiated`. A ficha `conhecimento/specs/payments-5.0.0.md` (05/05/2026) tem `POST /pix/payments` e os status `RCVD`, `CANC`, `ACCP`, `ACPD`, `RJCT`, `ACSC`, `PDNG`, `SCHD`. A base não diz qual prevalece.
