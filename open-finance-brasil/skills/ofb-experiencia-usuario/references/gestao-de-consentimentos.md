# Jornada: gestão de consentimentos de dados

Caminhos relativos à raiz do plugin. Guia de UX v26.00.00.
G = `conhecimento/docs/diretrizes-tecnicas-e-operacionais/v.26.00.00-guia-de-experiencia-do-usuario`

- PF: `G/v.26.00.00-compartilhamento-de-dados/v.26.00.00-compartilhamento-de-dados-pf/v.26.00.00-gestao-de-compartilhamento-de-dados-pf.md`
- PJ: `G/v.26.00.00-compartilhamento-de-dados/v.26.00.00-compartilhamento-de-dados-pj/v.26.00.00-gestao-de-compartilhamento-de-dados-pj.md`
- Ambiente: `G/v.26.00.00-ambiente-open-finance/v.26.00.00-acesso-e-gestao-do-open-finance.md`

## O que cada papel oferece

| Ação | IR (Receptora) | IT (Transmissora) |
|---|---|---|
| Consultar histórico e detalhes | obrigatório | obrigatório |
| Revogar | obrigatório (REQ.DC-01000) | obrigatório |
| Cancelar solicitação pendente | obrigatório (REQ.DC-00990) | obrigatório (REQ.DC-00990) |
| Alterar | opcional | **proibido** (REQ.DC-03500) |
| Renovação padrão | opcional | **proibido** (REQ.DC-03600) |
| Renovação simplificada | opcional | **proibido** (REQ.DC-03700) |

O ambiente Open Finance fica no primeiro nível do menu principal (REQ.DC-00100). Na IT, termos de uso aparecem somente na área de gestão (REQ.DC-00101).

## Histórico e detalhes
- Seção com histórico completo (REQ.DC-00200), separando transmitidos e recebidos (REQ.DC-00300).
- Filtros (REQ.DC-20100) e logotipo da outra instituição (REQ.DC-20200 na IR; REQ.DC-33100 na IT).
- Detalhes: validade (REQ.DC-00600), escopo (REQ.DC-00700), finalidade (REQ.DC-00800), prazos anteriores se houve renovação simplificada (REQ.DC-00900), motivo do cancelamento (REQ.DC-20300).
- Pendente: dizer que há ação necessária e onde (REQ.DC-00950), com data e hora limite, 24 horas após a conclusão da solicitação (REQ.DC-00970, REQ.DC-00997).

## Status exibidos

PF (REQ.DC-00400): **Ativo**, **Pendente**, **Cancelado** (revogado ou expirado). "Liberando acesso" é recomendação (REC.DC-04500, REC.DC-04600).
PJ (REQ.DC-30200): os três acima, mais **Carregando dados** e **Ativo/Dados em aprovação**.

### De/para técnico (REQ.DC-03800, REQ.DC-03900)
Precedência: `PENDING AUTHORISATION` > `AVAILABLE` > `TEMPORARILY UNAVAILABLE` > `UNAVAILABLE`.

| Consentimento | Recursos | Rótulo |
|---|---|---|
| AUTHORISED | algum AVAILABLE, nenhum PENDING | Ativo |
| AUTHORISED | todos UNAVAILABLE, com relacionamento mantido na IT | Ativo |
| AUTHORISED | TEMPORARILY UNAVAILABLE, com permissão de dados cadastrais | Ativo |
| AUTHORISED | TEMPORARILY UNAVAILABLE, sem permissão de dados cadastrais | Temporariamente indisponível |
| AUTHORISED | qualquer PENDING AUTHORISATION | Aguardando aprovação |
| AWAITING_AUTHORISATION | não se aplica | Aguardando aprovação |
| REJECTED, `CONSENT_MAX_DATE_REACHED` | não se aplica | Vencido |
| REJECTED, `CUSTOMER_MANUALLY_REVOKED` | não se aplica | Encerrado |

A tabela completa, por tipo de recurso, está na página PF.

Motivos de rejeição (REQ.DC-03950):
- `INTERNAL_SECURITY_REASON`: não usar termos que afirmem fraude.
- `CONSENT_EXPIRED`, `CUSTOMER_MANUALLY_REJECTED`, `CONSENT_TECHNICAL_ISSUE`: não precisam aparecer na consulta.

**Conflito interno do Guia**: REQ.DC-00400 pede Ativo/Pendente/Cancelado; REQ.DC-03800 usa Aguardando aprovação/Vencido/Encerrado. A base não diz qual rótulo prevalece. Um caminho compatível é agrupar pelos três status e mostrar o rótulo específico no detalhe; valide com a governança antes de tratar como conformidade.

## Revogar e cancelar
- Revogar ativo, ou "Liberando acesso" (REQ.DC-01000); PJ inclui os status de alçada (REQ.DC-32900).
- Tela de confirmação com as consequências (REQ.DC-01100); revoga todos os dados (REQ.DC-01200); respeita poderes (REQ.DC-01300); mantém no histórico (REQ.DC-01400); notifica a outra instituição (REQ.DC-01500).
- Cancelar pendente segue o mesmo desenho (REQ.DC-20500 a REQ.DC-20900), com mensagem de sucesso (REQ.DC-00995).

## Alterar e renovar (somente IR, se oferecer)

| | Alteração | Renovação padrão | Renovação simplificada |
|---|---|---|---|
| Passa pela IT | sim, nova confirmação (REQ.DC-01600) | sim (REQ.DC-01650) | não: comunicação entre as instituições (REQ.DC-02800) |
| Resultado | revoga e cria outro (REQ.DC-02200) | revoga e cria outro (REQ.DC-02600) | mesmo consentimento, novo prazo |
| Muda escopo ou IT | escopo, conforme a página | não (REQ.DC-02300) | não (REQ.DC-02900) |
| Finalidade | conforme a página | só se a IR precisar atualizar (REQ.DC-02400) | idem (REQ.DC-03000) |
| Nova data | conforme a página | posterior à vigente (REQ.DC-02500) | posterior à vigente ou indeterminada (REQ.DC-03100) |
| Só para ativos | sim (REQ.DC-01900) | confira a página | sim (REQ.DC-02700) |

Renovação simplificada é **vedada** com múltiplas alçadas (REQ.DC-03200) e, em PJ, quando o solicitante é diferente do aprovador original (REQ.DC-33000).

### Mensagens de insucesso da renovação simplificada (REQ.DC-03400, exemplos do Guia)

| Erro | Mensagem |
|---|---|
| `DEPENDE_MULTIPLA_ALCADA` | "O compartilhamento de dados não pôde ser renovado pois depende de múltipla alçada." |
| `DATA_EXPIRACAO_INVALIDA` | texto longo sobre data final inválida; copie da página PF |
| `REFRESH_TOKEN_JWT` | "O compartilhamento de dados não pôde ser renovado com esta Instituição Transmissora." |
| `ESTADO_CONSENTIMENTO_INVALIDO` | "O compartilhamento de dados não pôde ser renovado pois está encerrado ou foi cancelado." |
| erro genérico | "O compartilhamento de dados não pôde ser renovado devido a problemas técnicos. Tente novamente mais tarde." |

## Múltiplos aprovadores na gestão (PJ)
- Usar "Ativo/Dados em aprovação" após aprovar o consentimento e verificar que há alçadas (REQ.DC-30600); "Carregando dados" entre a aprovação e o carregamento (REQ.DC-32200).
- Os requisitos REQ.DC-30700 a REQ.DC-32100 detalham o que mostrar nesse status; REQ.DC-32600 e REQ.DC-32700 tratam de consentimento ativo com parte dos dados cancelada. Leia na página PJ.
- IT informa todos os aprovadores do consentimento (REQ.DC-33500).

## Atenção
REC.DC-00500 trata filtros como opcionais, mas REQ.DC-20100, novo na v26, exige filtros na gestão. Siga o requisito.
