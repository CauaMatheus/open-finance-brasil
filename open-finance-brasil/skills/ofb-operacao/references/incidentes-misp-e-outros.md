# Incidentes, MISP, fraudes, ITP e boas práticas

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo).

## Que canal usar

| Situação | Canal |
|---|---|
| API de outra instituição fora ou lenta | Service Desk, Incidentes > APIs (1 ou 2 dias úteis) |
| Erro em jornada ou dado de outra instituição | Service Desk, Erro na Jornada ou Dados |
| Parada planejada da sua API | `/outages` ou Service Desk, pelo menos 12 horas antes; para sábado, domingo ou feriado, até as 12h00 do último dia útil anterior |
| Interrupção ampla, perda financeira ou dano à reputação | plano de incidente crítico: chamado + telefone + e-mail à DTO |
| Incidente de segurança da informação | MISP; em contingência, Incidentes > Segurança da Informação > Notificação (1 dia útil) |

## Incidente crítico (`conhecimento/docs/ops/plano-de-resposta-a-incidentes-c/`)

| Etapa | O que acontece | Arquivo |
|---|---|---|
| 1 | identificar por critérios e árvore de decisão (em imagem) | `01.-identificacao-do-incidente.md` |
| 2 | registrar no Service Desk e reportar à DTO | `02.-registro-e-reporte-do-incidente.md` |
| 3 | análise da DTO; convocação | `03.-analise-e-comunicacao.md` |
| 4 | Sala de Crise e tratativa | `04.-tratativa-do-incidente-critico.md` |
| 5 | relatório e pós-crise | `05.-conclusao.md` |

A instituição precisa manter representantes autorizados a decidir, indicados na Matriz de Escalonamento.

## MISP (`conhecimento/docs/integ/misp/`, 2023-06-06)

| Tema | Regra |
|---|---|
| Instância | própria ou compartilhada da Estrutura |
| Versão | recomendado: até 5 versões (considerando o *revision*) anteriores à atual |
| Sistema | Linux LTS recomendado; hardening obrigatório |
| Conexão | HTTPS obrigatório, certificado de CA pública, sem autoassinado; HSTS recomendado |
| Classificação | TLP obrigatória; ECSIRT e RSIT complementares |
| Compartilhamento | Sharing Group “Open Finance Brasil” obrigatório |
| Título | `<Tipo de incidente>: [Instituição/Alvo] - <referência>` |
| Escopo | inclui incidentes em terceiros contratados |

Credenciamento por Service Desk (Solicitação de Acessos > MISP, 5 dias úteis):
- **Instância própria**: ORGNAME, CNPJ, UUID, URL, IP, descrição e Authkey do SYNC USER.
- **Compartilhada**: ORGNAME, CNPJ, range de IPs, descrição e até 3 usuários.

## Prevenção a fraudes (`conhecimento/docs/ops/diretrizes-tecnicas-e-operaciona/guia-de-prevencao-a-fraudes.md`, 2025-04-15)

Recomendações, não norma, com foco em iniciação de pagamento. Quatro pilares: Prevenção, Detecção, Remediação, Repressão. O conteúdo detalhado está só no PDF `20250225_Guia_Prev_Fraudes_Consolidado.pdf`, ligado na página; o texto da wiki não traz controles específicos.

## Onboarding de ITP (`conhecimento/docs/ops/diretrizes-tecnicas-e-operaciona/faq-onboarding-itp.md`, 2024-12-02)

- Antes do ticket, a ITP cumpre os requisitos do Manual de Onboarding ligado na página.
- O onboarding vale para o conglomerado se o software for o mesmo, com autodeclaração no Diretório e mesmo link de certificação RP.
- A Caixa consta na página entre as detentoras voluntárias.
- Categoria: Processo de Onboarding > Solicitação de Interesse em Participação > Iniciadora (sem SLA).
- Critérios de onboarding e piloto mais novos: `conhecimento/docs/ops/politica-de-testes-em-producao/` (skill `ofb-monitoramento`).

## Boas práticas de implementação (`conhecimento/docs/ops/diretrizes-tecnicas-e-operaciona/guia-de-boas-praticas.md`, 2024-11-22)

- **OCSP**: a resposta pode ser cacheada, conforme a política de risco da instituição.
- **Callback do authorization code**: implementações "as mais simples possíveis". Entre outras, "deve-se evitar (em ordem decrescente de criticidade)": dependências externas ao domínio da URL (exemplo: captcha, analytics); conteúdo da página cacheado no lado do usuário; dependências externas ao host da URL; páginas com várias imagens; demais implementações que possam não funcionar por indisponibilidade de rede ou dependência a partir da máquina do usuário.
- **Payload**: pode ser cacheado no gateway se a arquitetura invalidar registros desatualizados.
- Navegadores no Android e hybrid flow: `conhecimento/docs/ops/diretrizes-tecnicas-e-operaciona/solucao-de-contorno-de-hybrid-flow-em-navega.md`.

## Lançamento escalonado (`conhecimento/docs/hist/ops/lancamento-escalonado/`, 2022-10-27): histórico

Restrições da estreia da Fase 3: 422 `DETALHE_PGTO_INVALIDO` acima de R$ 1.000,00, 422 `FORMA_PGTO_INVALIDA` por funcionalidade, 425 fora do horário, 429 por limite de público. Para limites atuais, use `ofb-pagamentos` e `ofb-monitoramento`.
