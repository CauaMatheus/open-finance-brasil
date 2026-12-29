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
2. **Inativar papel**: "só ocorre mediante autorização explícita da Associação Open Finance", pedida por ticket no Service Desk. Excluir papel ou instituição tem categoria própria em Gestão de Cadastro.
3. **Marca = Authorisation Server**; é vedado duplicar marca. Aplicação consumidora = Software Statement. Iniciadora pura não precisa de AS.
4. **Certificados**: BRSEAL fica na organização; BRCAC, no software statement. Em produção são ICP-Brasil, enviados com a opção EXTERNAL. **Nunca envie a chave privada (`.key`)**.
5. **Chave forte de um AS**: o guia recomenda o `AuthorisationServerId`. Nome e descrição "são especialmente susceptíveis a atualizações pelas organizações e não devem ser utilizados para esse fim".
6. **Descontinuar AS**: `Deprecation Date` informada "com pelo menos 10 dias antes do início da descontinuação", e também `Retirement Date`. As datas "devem ser informadas e acordadas com o regulador". Os campos **são só informativos**: a transmissora precisa recusar novos consentimentos por si.
7. **`/participants` é público, atualizado a cada 15 minutos e lista só AS ativos.** Respeite `Cache-Control: public, max-age=900`; use-o antes das APIs autenticadas.
8. Sandbox e produção têm cadastros, usuários e certificados separados.

### Service Desk (detalhe em [references/service-desk.md](references/service-desk.md))

9. **O dia da abertura não conta.** O prazo começa às 23:59:59 desse dia e vence às 23:59:59 do último dia. Só há feriados nacionais (ANBIMA).
10. **`AGUARDANDO REQUISITANTE` sem atualização em até 5 dias úteis: chamado encerrado e arquivado.** Após o arquivamento, "não será possível reabrir o chamado, sendo necessário registrar uma nova solicitação". O requisitante pode reabrir um chamado encerrado em até 3 dias úteis após o encerramento; depois disso, ele é arquivado.
11. **Pausa não apaga atraso já ocorrido**, e pausa que começa e termina no mesmo dia não soma.
12. **IN BCB nº 588**: degradação até 2 dias úteis; erro de desconformidade até 10; demais erros até 30.

### Indisponibilidade

13. **Programada exige 12 horas de antecedência**, em `/outages` ou no Service Desk. Início em sábado, domingo ou feriado: comunicar até 12h00 do último dia útil anterior. Aviso incompleto equivale a ausente e a parada vira não programada. **Em qualquer caso conta no SLA de disponibilidade.** (`conhecimento/docs/geral/requisitos-nao-funcionais/indisponibilidade-programada.md`)

## 3. Fluxos

### Entrar no ecossistema (`conhecimento/docs/ops/guia-de-operacao-do-diretorio-ce/como-participar-do-open-finance.md`, 2026-04-07)

Chamado como convidado: Instituição Financeira Participante > Gestão de cadastro > Cadastro de Nova Instituição -> validação de documentos -> termo de adesão e termo da plataforma de disputas assinados -> administrador registrado -> ele cadastra usuários e publicações técnicas. Empresa do mesmo conglomerado: Requisições > Gestão de Cadastro > Cadastro de Nova Instituição.

### Publicar como transmissora ou detentora

Papel DADOS ou CONTA -> Authorisation Server -> certificação de segurança (OP) -> registro da certificação OP no servidor -> desenvolvimento das APIs -> certificação funcional das APIs (sandbox) -> integração com ferramentas do perímetro central -> API Resources no Diretório de produção (family type, versão, `Certification URL`, endpoints). Na linha geral: papéis -> usuários e contatos de notificação -> upload do BRSEAL. (Imagem `conhecimento/assets/941817857/image-20250428-180944.png`.)

Criar o AS em produção e publicar os recursos "deve ocorrer apenas após as etapas mencionadas acima realizadas em ambiente sandbox": testes funcionais, certificação funcional e de segurança e integrações com o perímetro central (`conhecimento/docs/ops/guia-de-operacao-do-diretorio-ce/organizacoes-provedoras-de-dados-transmissor.md`).

### Publicar como receptora ou iniciadora

Papel DADOS ou PAGTO -> Software Statement -> upload do BRCAC -> certificação de segurança RP -> SSA -> integração com ferramentas do perímetro central -> onboarding de ITP (iniciadoras) -> entrada em produção. (Mesma imagem.)

As claims do software definem as funções regulatórias que serão inseridas no SSA (guia 13). O SSA é utilizado no DCR (skill `ofb-seguranca`).

### Descontinuar um Authorisation Server

Ativo -> `Deprecation Date` (não aceita novos consentimentos) -> convivência, boa prática sugerida de pelo menos 1 mês (30 dias corridos), "a ser validada caso a caso junto ao regulador" -> `Retirement Date` -> Inativo. `SupersededByAuthorisationServerId` só se houver substituto. Marca encerrada com histórico ainda acessível: envia dados por 12 meses e depois o recurso vira `UNAVAILABLE`. A matriz dos 13 cenários está em `conhecimento/docs/ops/organizacoes-provedoras-de-dados/11.-ciclo-de-vida-de-authorization-server.md`.

### Atender um chamado como N2

`ENCAMINHADO N2 ATENDIMENTO` -> `EM ATENDIMENTO N2` -> solução. `EM ANÁLISE N2` é "para os tickets que não possuem uma tratativa imediata". Desvios:
- Falta informação: `ENCAMINHADO N1 ANÁLISE` com nota; o N1 muda para `AGUARDANDO REQUISITANTE`.
- Precisa desenvolver: `AGUARDANDO IMPLEMENTAÇÃO N2` com "Data Prevista para Implementação". **Só pausa o SLA em Solicitação de Melhorias.**
- Implementado: o N2 "poderá solicitar a validação ao requisitante ou encerrar o ticket". Para validar, muda para `ENCAMINHADO N1 ANÁLISE` com o pedido em **Notas**; o N1 altera para `AGUARDANDO REQUISITANTE - VALIDAÇÃO DA IMPLEMENTAÇÃO`.
- Reclassificar para "Demais erros": apontar o trecho não previsto, divergente ou ambíguo da documentação.

### Incidente crítico (`conhecimento/docs/ops/plano-de-resposta-a-incidentes-c/`)

Critérios: interrupção dos serviços, perda financeira significativa, impacto na reputação.
1. Registrar no Service Desk **e**, em seguida, reportar à DTO por telefone e e-mail `tecnologia@openfinancebrasil.org.br`, com o número do incidente, "preferencialmente" nos primeiros minutos após a identificação.
2. A DTO decide: suporte normal ou Sala de Crise.
3. Sala de Crise: Incident Commander, representantes autorizados da instituição, GTs; canal privado no Teams.
4. Relatório da sala e reunião pós-crise.

Cobertura indicada: segunda a sexta, 09:00h às 18:00h. **A base não define prazo numérico de resolução.** Lista de Sobreaviso: `conhecimento/docs/ops/plano-de-resposta-a-incidentes-c/02.-registro-e-reporte-do-incidente.md`.

### Incidente de segurança (MISP)

Evento com TLP obrigatória e Sharing Group “Open Finance Brasil”; título `<Tipo de incidente>: [Instituição/Alvo] - <referência>`. MISP fora do ar: chamado em Incidentes > Segurança da Informação > Notificação. Detalhe em [references/incidentes-misp-e-outros.md](references/incidentes-misp-e-outros.md).

## 4. Erros comuns

| Sintoma | Causa | Ação |
|---|---|---|
| Erro `7005` ao entrar no Service Desk pelo Diretório | usuário sem vínculo com nenhuma instituição no Diretório | administrador da instituição faz o vínculo |
| Entra pelo Diretório, mas sem as telas de N2 | falta a função PSDC ou SSDC | incluir a função no Diretório |
| Senha local do Service Desk parou | o primeiro acesso via Diretório descarta a senha local | entrar pelo Diretório; para API, usuário N2 com credenciais locais ("recomenda-se utilizar um usuário exclusivo") |
| `Wrong Captcha` na API do Service Desk | 5 tentativas de senha erradas | aguardar 60 minutos |
| Chamado aberto por API volta como `AGUARDANDO REQUISITANTE` | validação automática (campos vazios ou fora do padrão), ativa desde 28/11/2025 | corrigir campos obrigatórios do template |
| API de Dados Abertos não publica no Diretório | teste automático falhou ao salvar | ver skill `ofb-certificacao` |
| Diretório rejeita BRSEAL | UID do subject diferente do Organisation ID, ou AC não credenciada | conferir com `openssl x509 -noout -subject -issuer` |

## 5. Armadilhas

- **Host das APIs do Diretório diverge**: os guias 18 a 21 (2025-05-03) usam `matls-auth`; o de boas práticas (23, 2025-05-03), o guia de certificação (2024-08-14) e o guia do usuário para receptoras e iniciadoras (2023-12-15) usam `matls-api`. A base não diz qual prevalece. O endpoint de token é localizado no well-known (guia 17).
- **`openfinance.ae`** aparece no guia 23 nos endpoints de token (`https://matls-auth.directory.openfinance.ae/token`) e nas URLs do host da API (`https://matls-api.directory.openfinance.ae`). A mesma página dá `https://matls-api.directory.openbankingbrasil.org.br/{endpoint}` como URL base das APIs protegidas.
- **Family types do guia 10** (2025-05-03): as tabelas são de exemplo e não trazem enrollments, pagamentos automáticos nem portabilidade. `/config/apiresources` informa os recursos de API disponíveis para publicação.
- **Grafias divergentes na wiki**: o guia 10 traz `Customers-business` no texto e `customers-bussines` na tabela; a matriz do guia 11 traz `UNAVAIABLE` no cenário 1 e `UNAVAILABLE` nos cenários 5 e 12. A API Resources define `UNAVAILABLE` (`conhecimento/specs/resources-3.1.0.md`).
- **Webhook do Diretório x API Webhook**: `Notification Webhook Endpoint` avisa mudanças no Diretório. A API Webhook avisa mudanças de pagamento.
- **`CORREÇÃO IMPLEMENTADA`**: pausa o SLA segundo o modelo (26/11/2026), a página de abertura (24/11/2026) e a de gestão dos tickets de não conformidade (02/04/2026); não pausa segundo os anexos (24/11/2026). A base não diz qual prevalece.
- **SLA "a partir de 10"** em Erro na Jornada ou Dados: começa em 10 e pode ir a 30 se reclassificado.
- **Lista de categorias é de 24/11/2026**; informes de 27/11 e 09/12/2026 anunciam novas categorias, em data posterior à da lista.
- **Lançamento escalonado** (R$ 1.000,00, erro 425): limite "estabelecido nesta fase inicial" da Fase 3. A página é de 2022-10-27 e está na base como histórico.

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
