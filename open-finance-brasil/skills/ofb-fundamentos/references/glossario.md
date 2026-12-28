# Siglas e termos

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). O glossário oficial (`conhecimento/docs/geral/suporte/glossario.md`) cobre termos de negócio e não define boa parte das siglas técnicas; por isso cada linha traz a fonte.

## Siglas técnicas e de operação

| Sigla | Significado | Fonte (em `conhecimento/docs/`) |
|---|---|---|
| OFB | Open Finance Brasil | `conhecimento/docs/geral/suporte/glossario.md` |
| AOFB / AOF | Associação Open Finance Brasil | `conhecimento/docs/ops/service-desk-open-finance-brasil/visao-geral-do-service-desk.md` |
| GT | Grupo de Trabalho | `conhecimento/docs/geral/suporte/glossario.md` |
| PRD | Documento de Requisitos do Produto | `conhecimento/docs/geral/suporte/glossario.md` |
| DTO | Diretoria de Tecnologia e Operações | `conhecimento/docs/ops/plano-de-resposta-a-incidentes-c/03.-analise-e-comunicacao.md` |
| OP | OpenID Provider: transmissoras e detentoras | `conhecimento/docs/cert/certificacao-de-conformidade/diretrizes-gerais-de-certificacao-de-conform.md` |
| RP | Relying Party: receptoras e iniciadoras | idem |
| OIDF | OpenID Foundation | `conhecimento/docs/cert/certificacao-de-conformidade/faq-testes-e-homologacao.md` |
| FAPI | Financial-grade API | `conhecimento/docs/cert/certificacao-de-conformidade/guia-de-certificacao-de-conformidade.md` |
| DCR | Dynamic Client Registration | idem |
| CIBA | Client Initiated Backchannel Authentication | `conhecimento/docs/cert/certificacao-de-conformidade/faq-testes-e-homologacao.md` |
| FVP | Ferramenta de Validação em Produção | idem |
| PCM | Plataforma de Coleta de Métricas | `conhecimento/docs/ops/service-desk-open-finance-brasil/anexos-listas.md` |
| MQD | Motor de Qualidade de Dados | `conhecimento/docs/ops/service-desk-open-finance-brasil/modelo-de-atendimento-e-gestao-de-slas.md` |
| JSR | Jornada sem Redirecionamento | `conhecimento/docs/cert/certificacao-de-conformidade/diretrizes-gerais-de-certificacao-de-conform.md` |
| ITP | Iniciador de Transação de Pagamento | `conhecimento/docs/ops/diretrizes-tecnicas-e-operaciona/faq-onboarding-itp.md` |
| AS | Authorisation Server; representa a marca provedora | `conhecimento/docs/ops/guia-de-operacao-do-diretorio-ce/organizacoes-provedoras-de-dados-transmissor.md` |
| SSA | Software Statement Assertion, assinado pelo Diretório | `conhecimento/docs/ops/api-s-do-diretorio/23.-apis-do-diretorio-boas-praticas.md` |
| BRCAC / BRSEAL | certificado de transporte / de assinatura | `conhecimento/docs/ops/guia-de-operacao-do-diretorio-ce/certificado-de-assinatura.md`; padrão na skill `ofb-seguranca` |
| N1, N2, N3 | níveis de atendimento do Service Desk | `conhecimento/docs/ops/service-desk-open-finance-brasil/visao-geral-do-service-desk.md` |

## Negócio e crédito (todas em `conhecimento/docs/geral/suporte/glossario.md`)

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
