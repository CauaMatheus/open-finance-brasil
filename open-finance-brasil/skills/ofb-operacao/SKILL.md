---
name: ofb-operacao
description: "Operação no Open Finance Brasil: Diretório Central (papéis DADOS, CONTA, PAGTO, Authorisation Server, API Resources, software statement, SSA, upload de BRCAC/BRSEAL, Deprecation Date, Retirement Date, /participants, /organisations, token directory:software, matls-auth/matls-api), Service Desk SysAid (categorias, SLA em dias úteis, pausa, reabertura, N1/N2/N3, status, API /api/v1/sr, erro 7005), aviso de indisponibilidade programada (12 horas), incidente crítico e Sala de Crise, MISP, prevenção a fraudes, onboarding de ITP e lançamento escalonado. Use para cadastrar ou descontinuar algo no Diretório, consultar participantes, abrir, atender ou calcular prazo de chamado, integrar com o Service Desk ou reagir a incidente. NÃO cobre padrão de certificados, DCR e FAPI (ofb-seguranca), motor e submissão (ofb-certificacao) nem FVP, consequências e metas de disponibilidade (ofb-monitoramento)."
---

# Operação: Diretório, Service Desk, incidentes

> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.
> **Busca:** `python3 "<raiz>/scripts/buscar.py" "termos"`. No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` (versões antigas ficam em `conhecimento/docs/hist/`) e `conhecimento/specs/`.
> **Prazo, go live ou obrigatoriedade que a base não traz:** use a skill `ofb-informes`, que consulta os informes oficiais. Não deduza a data.

Base: `conhecimento/`. 

## 1. Versões e datas

| Assunto | Versão | Ficha | Página | Atualizado |
|---|---|---|---|---|
| API Lista de participantes | 1.0.0 | `conhecimento/specs/participants-1.0.0.md` | `conhecimento/docs/integ/apis-do-diretorio/lista-de-participantes.md` | 2022-10-27 |
| APIs autenticadas do Diretório | v1.3 | não há | `conhecimento/docs/integ/v1.3-apis-do-diretorio/` | 2022-10-27 |
| Guia do Diretório | sem número | | `conhecimento/docs/ops/guia-de-operacao-do-diretorio-ce/` | quase tudo 2025-05-03 |
| Service Desk: SLAs | sem número | | `conhecimento/docs/ops/service-desk-open-finance-brasil/modelo-de-atendimento-e-gestao-de-slas.md` | 2026-11-26 |
| API do Service Desk | `/api/v1` | não há | `conhecimento/docs/ops/service-desk-open-finance-brasil/especificacao-api-service-desk.md` | 2026-11-24 |
| Indisponibilidade programada | sem número | `conhecimento/specs/common-2.0.1.md` (`/outages`) | `conhecimento/docs/geral/requisitos-nao-funcionais/indisponibilidade-programada.md` | 2026-05-21 |
| MISP | sem número | | `conhecimento/docs/integ/misp/` | 2023-06-06 |

## 2. Regras essenciais

### Diretório (detalhe em [references/diretorio.md](references/diretorio.md))

1. **Papéis**: `DADOS` (transmissora e/ou receptora), `CONTA` (detentora), `PAGTO` (iniciadora). `CCORR` não é utilizado atualmente. Uma organização pode ter vários. Registro: `[ISPB]-OBB-[FUNÇÃO]`, ex. `12345678-OBB-DADOS`.
2. **Não inative papel nem marca por conta própria**: excluir papel ou instituição passa por chamado (Gestão de Cadastro).
3. **Marca = Authorisation Server**; é vedado duplicar marca. Aplicação consumidora = Software Statement. Iniciadora pura não precisa de AS.
4. **Certificados**: BRSEAL fica na organização; BRCAC, no software statement. Em produção são ICP-Brasil, enviados com a opção EXTERNAL. **Nunca envie a chave privada (`.key`)**.
5. **Chave estável de um AS é o `AuthorisationServerId`**. Nome e descrição mudam.
6. **Descontinuar AS**: `Deprecation Date` com pelo menos 10 dias de antecedência; `Retirement Date` depois. Os campos **são só informativos**: a transmissora precisa recusar novos consentimentos por si.
7. **`/participants` é público, atualizado a cada 15 minutos e lista só AS ativos.** Respeite `Cache-Control: public, max-age=900`; use-o antes das APIs autenticadas.
8. Sandbox e produção têm cadastros, usuários e certificados separados.

### Service Desk (detalhe em [references/service-desk.md](references/service-desk.md))

9. **O dia da abertura não conta.** O prazo começa às 23:59:59 desse dia e vence às 23:59:59 do último dia. Só há feriados nacionais (ANBIMA).
10. **`AGUARDANDO REQUISITANTE` sem resposta em 5 dias úteis: chamado encerrado.** Reabertura até 3 dias úteis após o encerramento.
11. **Pausa não apaga atraso já ocorrido**, e pausa que começa e termina no mesmo dia não soma.
12. **IN BCB nº 588**: degradação até 2 dias úteis; erro de desconformidade até 10; demais erros até 30.

### Indisponibilidade

13. **Programada exige 12 horas de antecedência**, em `/outages` ou no Service Desk. Início em sábado, domingo ou feriado: comunicar até 12h00 do último dia útil anterior. Aviso incompleto equivale a ausente e a parada vira não programada. **Em qualquer caso conta no SLA de disponibilidade.** (`conhecimento/docs/geral/requisitos-nao-funcionais/indisponibilidade-programada.md`)

## 3. Fluxos

### Entrar no ecossistema (`conhecimento/docs/ops/guia-de-operacao-do-diretorio-ce/como-participar-do-open-finance.md`, 2026-04-07)

Chamado como convidado: Instituição Financeira Participante > Gestão de cadastro > Cadastro de Nova Instituição -> validação de documentos -> termo de adesão e termo da plataforma de disputas assinados -> administrador registrado -> ele cadastra usuários e publicações técnicas. Empresa do mesmo conglomerado: Requisições > Gestão de Cadastro > Cadastro de Nova Instituição.

### Publicar como transmissora ou detentora

Papel -> BRSEAL -> Authorisation Server -> certificações de segurança do AS -> API Resources (family type, versão, `Certification URL`, endpoints).

### Publicar como receptora ou iniciadora

Papel -> Software Statement -> claims -> certificação RP -> BRCAC -> SSA -> DCR em cada AS (skill `ofb-seguranca`).

### Descontinuar um Authorisation Server

Ativo -> `Deprecation Date` (não aceita novos consentimentos) -> convivência, boa prática de ao menos 1 mês -> `Retirement Date` -> Inativo. `SupersededByAuthorisationServerId` só se houver substituto. Marca encerrada com histórico ainda acessível: envia dados por 12 meses e depois o recurso vira `UNAVAILABLE`. A matriz dos 13 cenários está em `conhecimento/docs/ops/organizacoes-provedoras-de-dados/11.-ciclo-de-vida-de-authorization-server.md`.

### Atender um chamado como N2

`ENCAMINHADO N2 ATENDIMENTO` -> `EM ANÁLISE N2` -> `EM ATENDIMENTO N2` -> solução. Desvios:
- Falta informação: `ENCAMINHADO N1 ANÁLISE` com nota; o N1 muda para `AGUARDANDO REQUISITANTE`.
- Precisa desenvolver: `AGUARDANDO IMPLEMENTAÇÃO N2` com "Data Prevista para Implementação". **Só pausa o SLA em Solicitação de Melhorias.**
- Implementado: pedir validação; status `AGUARDANDO REQUISITANTE - VALIDAÇÃO DA IMPLEMENTAÇÃO`.
- Reclassificar para "Demais erros": apontar o trecho não previsto, divergente ou ambíguo da documentação.

### Incidente crítico (`conhecimento/docs/ops/plano-de-resposta-a-incidentes-c/`)

Critérios: interrupção dos serviços, perda financeira significativa, impacto na reputação.
1. Registrar no Service Desk **e** avisar a DTO por telefone e e-mail `tecnologia@openfinancebrasil.org.br` nos primeiros minutos.
2. A DTO decide: suporte normal ou Sala de Crise.
3. Sala de Crise: Incident Commander, representantes autorizados da instituição, GTs; canal privado no Teams.
4. Relatório da sala e reunião pós-crise.

Cobertura indicada: segunda a sexta, 09:00h às 18:00h. **A base não define prazo numérico de resolução.** Contatos de sobreaviso: consulte a página, não os copie para código ou documentos.

### Incidente de segurança (MISP)

Evento com TLP obrigatória e Sharing Group “Open Finance Brasil”; título `<Tipo de incidente>: [Instituição/Alvo] - <referência>`. MISP fora do ar: chamado em Incidentes > Segurança da Informação > Notificação. Detalhe em [references/incidentes-misp-e-outros.md](references/incidentes-misp-e-outros.md).

## 4. Erros comuns

| Sintoma | Causa provável | Ação |
|---|---|---|
| Erro `7005` ao entrar no Service Desk pelo Diretório | usuário sem vínculo com nenhuma instituição no Diretório | administrador da instituição faz o vínculo |
| Entra pelo Diretório, mas sem as telas de N2 | falta a função PSDC ou SSDC | incluir a função no Diretório |
| Senha local do Service Desk parou | o primeiro acesso via Diretório descarta a senha local | entrar pelo Diretório; para API, usar usuário N2 local exclusivo |
| `Wrong Captcha` na API do Service Desk | 5 tentativas de senha erradas | aguardar 60 minutos |
| Chamado aberto por API volta como `AGUARDANDO REQUISITANTE` | validação automática (campos vazios ou fora do padrão), ativa desde 28/11/2025 | corrigir campos obrigatórios do template |
| API de Dados Abertos não publica no Diretório | teste automático falhou ao salvar | ver skill `ofb-certificacao` |
| Diretório rejeita BRSEAL | UID do subject diferente do Organisation ID, ou AC não credenciada | conferir com `openssl x509 -noout -subject -issuer` |

## 5. Armadilhas

- **Host das APIs do Diretório diverge**: guias 18 a 21 usam `matls-auth`; o de boas práticas (23) e o guia de certificação usam `matls-api`. As datas são iguais, então a base não decide. Leia o `token_endpoint` no well-known e teste o host em sandbox.
- **`openfinance.ae`** aparece em exemplos do guia 23: é outro ecossistema. Não use.
- **Lista de family types do guia é antiga** (v1/v2, sem enrollments, pagamentos automáticos, portabilidade). Consulte `/config/apiresources`.
- **`customers-bussines`** e `UNAVAIABLE` são erros de digitação da wiki; o status correto é `UNAVAILABLE`. Confirme o family type em `/config/apiresources`.
- **Webhook do Diretório x API Webhook**: `Notification Webhook Endpoint` avisa mudanças no Diretório. A API Webhook avisa mudanças de pagamento.
- **`CORREÇÃO IMPLEMENTADA`**: pausa o SLA segundo o modelo (26/11/2026) e não pausa segundo os anexos (24/11/2026). O modelo é mais novo.
- **SLA "a partir de 10"** em Erro na Jornada ou Dados: começa em 10 e pode ir a 30 se reclassificado.
- **Lista de categorias é de 24/11/2026**; informes de 27/11 e 09/12/2026 anunciam categorias novas que podem faltar nela.
- **Lançamento escalonado** (R$ 1.000,00, erro 425) é da estreia da Fase 3. Não aplique a pagamentos atuais.

## 6. Mapa de documentos

| Pergunta | Onde |
|---|---|
| Campos e passos do Diretório | [references/diretorio.md](references/diretorio.md) |
| Endpoints, token, JWKS, cache | [references/api-diretorio.md](references/api-diretorio.md) |
| Categorias, SLA, cálculo, status | [references/service-desk.md](references/service-desk.md) |
| Integrar com o Service Desk | [references/service-desk-api.md](references/service-desk-api.md) |
| Incidente, MISP, fraude, ITP, cache | [references/incidentes-misp-e-outros.md](references/incidentes-misp-e-outros.md) |
| Reexecução e contestação da FVP | `conhecimento/docs/ops/service-desk-open-finance-brasil/processos-do-ecossistema-atendidos-pelo-serv.md` |
| Aviso de parada | `conhecimento/docs/geral/requisitos-nao-funcionais/indisponibilidade-programada.md` |

## 7. Como buscar

```
python3 "<raiz>/scripts/buscar.py" "software statement claims" --em guia-de-operacao-do-diretorio-central
python3 "<raiz>/scripts/buscar.py" "reclassificação SLA pausa" --em service-desk
```
