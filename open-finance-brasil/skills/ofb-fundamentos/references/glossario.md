# Siglas e termos

Caminhos relativos à raiz do plugin. O glossário oficial (`conhecimento/docs/suporte/glossario.md`) cobre termos de negócio e não define boa parte das siglas técnicas; por isso cada linha traz a fonte.

## Siglas técnicas e de operação

| Sigla | Significado | Fonte (em `conhecimento/docs/`) |
|---|---|---|
| OFB | Open Finance Brasil | `suporte/glossario.md` |
| AOFB / AOF | Associação Open Finance Brasil | `diretrizes-tecnicas-e-operacionais/service-desk-open-finance-brasil/visao-geral-do-service-desk.md` |
| GT | Grupo de Trabalho | `suporte/glossario.md` |
| PRD | Documento de Requisitos do Produto | `suporte/glossario.md` |
| DTO | Diretoria de Tecnologia e Operações | `diretrizes-tecnicas-e-operacionais/plano-de-resposta-a-incidentes-criticos-de-ne/03.-analise-e-comunicacao.md` |
| OP | OpenID Provider: transmissoras e detentoras | `certificacao-de-conformidade/diretrizes-gerais-de-certificacao-de-conformidade.md` |
| RP | Relying Party: receptoras e iniciadoras | idem |
| OIDF | OpenID Foundation | `certificacao-de-conformidade/faq-testes-e-homologacao.md` |
| FAPI | Financial-grade API | `certificacao-de-conformidade/guia-de-certificacao-de-conformidade.md` |
| DCR | Dynamic Client Registration | idem |
| CIBA | Client Initiated Backchannel Authentication | `certificacao-de-conformidade/faq-testes-e-homologacao.md` |
| FVP | Ferramenta de Validação em Produção | idem |
| PCM | Plataforma de Coleta de Métricas | `diretrizes-tecnicas-e-operacionais/service-desk-open-finance-brasil/anexos-listas.md` |
| MQD | Motor de Qualidade de Dados | `diretrizes-tecnicas-e-operacionais/service-desk-open-finance-brasil/modelo-de-atendimento-e-gestao-de-slas.md` |
| JSR | Jornada sem Redirecionamento | `certificacao-de-conformidade/diretrizes-gerais-de-certificacao-de-conformidade.md` |
| ITP | Iniciador de Transação de Pagamento | `diretrizes-tecnicas-e-operacionais/faq-onboarding-itp.md` |
| AS | Authorisation Server; representa a marca provedora | `diretrizes-tecnicas-e-operacionais/guia-de-operacao-do-diretorio-central/organizacoes-provedoras-de-dados-transmissoras-detentoras.md` |
| SSA | Software Statement Assertion, assinado pelo Diretório | `diretrizes-tecnicas-e-operacionais/guia-de-operacao-do-diretorio-central/etapas-operacionais/api-s-do-diretorio/23.-apis-do-diretorio-boas-praticas.md` |
| BRCAC / BRSEAL | certificado de transporte / de assinatura | `diretrizes-tecnicas-e-operacionais/guia-de-operacao-do-diretorio-central/certificado-de-assinatura.md`; padrão na skill `ofb-seguranca` |
| N1, N2, N3 | níveis de atendimento do Service Desk | `diretrizes-tecnicas-e-operacionais/service-desk-open-finance-brasil/visao-geral-do-service-desk.md` |

## Negócio e crédito (todas em `conhecimento/docs/suporte/glossario.md`)

| Termo | Significado |
|---|---|
| CPC | Crédito Pessoal Clean (nas APIs: crédito pessoal sem consignação) |
| PC | Portabilidade de Crédito |
| RCO | Ressarcimento de Custo de Originação |
| CET | Custo Efetivo Total |
| CCB | Cédula de Crédito Bancário |
| Núclea | plataforma de registro de operações de crédito |
| STR | Sistema de Transferência de Reservas |
| IPOC | CNPJ da instituição + modalidade + tipo do cliente + código do cliente + código do contrato |
| Ente consignante | empresa ou órgão que desconta a parcela em folha (`CnpjConsignee`) |

## Inglês das APIs

| Nome na API | Produto |
|---|---|
| Unarranged Account Overdraft | adiantamento a depositante |
| Arranged Overdraft | cheque especial |
| Overdraft | crédito rotativo |
| Invoice Financing | direito creditório descontado |
| Loan / Financing | empréstimo / financiamento |
| Payroll Loan | empréstimo cartão consignado |
| Prepaid Payment Account | conta de pagamento pré-paga |
| Joint Account And / Or | conta conjunta não solidária / solidária |
| Banking Agent | correspondente bancário |
| Warranty | garantia |
| Instalment | prestação regular |
| Bill | fatura |

"Overdraft" isolado não é cheque especial no glossário: confira a definição antes de mapear produto.
