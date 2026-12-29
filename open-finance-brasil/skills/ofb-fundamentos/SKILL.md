---
name: ofb-fundamentos
description: "Porta de entrada do Open Finance Brasil (OFB): papéis (transmissora, receptora, detentora, iniciadora/ITP), siglas, padrões comuns a todas as APIs (URI /open-banking/<api>/v1, cabeçalhos x-v, x-fapi-interaction-id, x-idempotency-key, códigos HTTP 400/404/422/429, paginação page-size e PAGE_NOT_FOUND, tipos e fuso de datas, campos obrigatórios e x-regulatory-required, null/NA, estabilidade de ID, extensibilidade CAIX), versionamento (major/minor/patch, beta/rc/estável, convivência, 90 dias), versão atual de cada API. Use quando a dúvida for transversal, 'qual a versão atual', 'o que mudou', 'isso já está em vigor', ou para descobrir qual skill ofb-* usar. NÃO cobre campos e regras de uma API específica, FAPI/DCR/certificados (ofb-seguranca), motor e submissão (ofb-certificacao) nem Diretório e Service Desk (ofb-operacao) nem busca de informes e prazos (ofb-informes)."
---

# Open Finance Brasil: fundamentos

> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.
> **Busca:** `python3 "<raiz>/scripts/buscar.py" "termos"`. No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` (versões antigas ficam em `conhecimento/docs/hist/`) e `conhecimento/specs/`.
> **Prazo, go live ou obrigatoriedade que a base não traz:** use a skill `ofb-informes`, que consulta os informes oficiais. Não deduza a data.
> **Especificação e motor de conformidade:** a especificação é a verdade absoluta. O motor serve como base para criar testes unitários, para desenvolver e para o que a especificação não diz. Procure nos testes dele com `python3 "<raiz>/scripts/buscar.py" --motor "termos"`. Se os dois divergirem, siga a especificação e sempre aponte a divergência, para que seja criado um ticket ao motor: onde abrir está na skill `ofb-certificacao`, seção 8.

Base: `conhecimento/`. Fontes entre parênteses são relativas a essa pasta. 

## Assunto -> qual skill

| Assunto | Skill |
|---|---|
| FAPI-BR, DCR/DCM, CIBA (perfil), certificados BRCAC/BRSEAL, assinatura JWS, mTLS, tokens | `ofb-seguranca` |
| API Consents e Resources, permissões, estados do consentimento, renovação | `ofb-consentimento` |
| Dados cadastrais, contas, cartão, operações de crédito, investimentos, câmbio (dados do cliente) | `ofb-dados-cliente` |
| Dados Abertos: canais, tarifas, produtos, seguros, previdência, câmbio online | `ofb-dados-abertos` |
| Payments v5, Pix, agendado, QR Code, webhook de pagamentos | `ofb-pagamentos` |
| Automatic Payments, Pix Automático, transferências inteligentes (sweeping) | `ofb-pagamentos-automaticos` |
| Jornada sem redirecionamento, Enrollments, FIDO, vínculo de dispositivo | `ofb-jsr` |
| Portabilidade de crédito (CPC, consignado federal) | `ofb-portabilidade-credito` |
| Guia de Experiência do Usuário, telas, textos, app-to-app | `ofb-experiencia-usuario` |
| Reporte à PCM, Motor de Qualidade de Dados | `ofb-pcm-mqd` |
| FVP, monitoramento, gestão de consequências, disponibilidade, limites, SLA de API | `ofb-monitoramento` |
| Motor de conformidade, OIDF, submissão, validade, recertificação | `ofb-certificacao` |
| Informes oficiais: datas de go live, prorrogação, suspensão, novidades | `ofb-informes` |
| Diretório Central, Service Desk, incidentes, MISP, fraudes, onboarding ITP | `ofb-operacao` |

Se a pergunta cruza áreas, comece pela skill da API e volte aqui só para o padrão comum.

## 1. Versões

"Atual" abaixo é a **publicada mais recente estável na base**, não a obrigatória em produção. Tabela completa, com página da wiki de cada API: [references/versoes-e-ciclo-de-vida.md](references/versoes-e-ciclo-de-vida.md).

| Grupo | API (chave em `conhecimento/specs/`) e versão |
|---|---|
| Consentimento | consents 3.4.0, resources 3.1.0 |
| Cadastro, contas, cartão | customers 2.3.0, accounts 2.5.1, credit-cards 2.4.0 |
| Crédito | loans 2.7.0, financings 2.4.0, invoice-financings 2.4.0, unarranged-accounts-overdraft 2.5.0 |
| Investimentos | bank-fixed-incomes 1.1.0, credit-fixed-incomes 1.1.0, funds 1.1.0, treasure-titles 1.1.0, variable-incomes 1.3.0 |
| Câmbio do cliente | exchanges 1.1.0 (não confundir com exchange, de Dados Abertos) |
| Pagamentos | payments 5.0.0, automatic-payments 2.2.1 (pré: 3.0.0-beta.1), enrollments 2.3.0, webhook 1.3.0 |
| Portabilidade | credit-portability 1.1.0, payroll-credit-portability (só pré: 1.0.0-RC.1) |
| Dados Abertos | channels 2.1.0, capitalization-bonds 2.1.0, insurances 2.1.0, pension 2.1.0, acquiring-services 1.1.0, exchange 1.1.0, investments 1.1.0, opendata-accounts, opendata-creditcards, opendata-financings, opendata-invoicefinancings, opendata-loans, opendata-unarranged (todas 1.1.0) |
| Comuns e apoio | common 2.0.1 (status/outages), admin 2.0.1 (métricas), participants 1.0.0, pcm 3.9.3 |

Fonte: `conhecimento/specs/versoes.json`. Fichas: `conhecimento/specs/<api>-<versao>.md`.

## 2. Papéis e siglas essenciais

| Papel no fluxo | O que faz | Papel no Diretório | Segurança |
|---|---|---|---|
| Transmissora de dados | compartilha os dados do cliente | `DADOS` | OP |
| Receptora de dados | pede e recebe os dados | `DADOS` | RP |
| Detentora de conta | mantém a conta do cliente | `CONTA` | OP |
| Iniciadora (ITP) | inicia a transação de pagamento | `PAGTO` | RP |

Fontes: `conhecimento/docs/ops/guia-de-operacao-do-diretorio-ce/papeis-regulatorios.md`; `conhecimento/docs/cert/certificacao-de-conformidade/diretrizes-gerais-de-certificacao-de-conform.md`. Nas regras de versionamento, "fornecedores" = detentoras e transmissoras; "consumidores" = iniciadoras e receptoras (`conhecimento/docs/apis/politica-de-versionamento/tipos-de-versionamento.md`). Siglas e termos de negócio: [references/glossario.md](references/glossario.md).

## 3. Regras essenciais

Detalhe e tabelas completas em [references/padroes-api.md](references/padroes-api.md).

1. **URI**: `<host>/open-banking/<api>/<versão>/<recurso>`. A versão na URI é só `v` + major. A versão completa vai no header de resposta `x-v` (ex.: `1.0.2`) (`conhecimento/docs/apis/padroes/estrutura-da-uri.md`, `conhecimento/docs/apis/padroes/cabecalhos-http.md`).
2. **x-fapi-interaction-id**: os documentos divergem. A página geral (`conhecimento/docs/apis/padroes/cabecalhos-http.md`, 2025-09-25) diz "Não" obrigatório. As especificações accounts 2.5.1 (página de 2026-07-10), payments 5.0.0 (2026-05-05) e consents 3.4.0 (2026-11-26) têm `required: true`. Em accounts 2.5.1, se ausente ou inválido, a transmissora gera um valor e o devolve **com HTTP 400**. A base não diz qual prevalece.
3. **429** exige `Retry-After` em segundos (`conhecimento/docs/apis/padroes/cabecalhos-http.md`).
4. **Endpoint não ofertado não se cadastra** no Diretório; consulta a ele responde **404** (`conhecimento/docs/apis/padroes/codigos-de-resposta-http.md`).
5. **Paginação**: padrão `page=1`, `page-size=25`, máximo 1000 salvo a API dizer outro. Em dados cadastrais e transacionais o mínimo é 25, exceto na primeira página, quando for única, e na última. Página além do total: **422 `PAGE_NOT_FOUND`** (exceto a primeira) (`conhecimento/docs/apis/padroes/paginacao.md`).
6. **`links.self`** reflete o `page-size` **efetivamente aplicado**, não o pedido. `prev` não vai na primeira página; `next` não vai na última.
7. **Nulos, string vazia, "NA" e valores fictícios são vetados**. Exceção: transição das Fases 1 e 4A (`conhecimento/docs/apis/padroes/obrigatoriedade-de-campos.md`).
8. **Campo regulatoriamente obrigatório que faz sentido no contexto deve ser enviado, mesmo se opcional no Swagger** (índice 4 da tabela). `required` é a obrigação técnica; `x-regulatory-required` é a regulatória e exige que o "próprio desenvolvedor implemente as validações de cumprimento da regulação". Nos YAML mais recentes, o atributo aparece em consents, resources, channels 2.1.0, capitalization-bonds, insurances, pension e `opendata-*`; nas demais APIs (accounts, payments, acquiring-services, exchange, investments etc.) ele não aparece.
9. **Fusos diferentes**: `DateString` é horário de Brasília (UTC-3); `DateTimeString` é UTC (`conhecimento/docs/apis/padroes/tipos-de-dados-comuns.md`).
10. **RateString**: 100% = 1 (`conhecimento/docs/apis/padroes/tipos-de-dados-comuns.md`).
11. **IDs de recurso** devem ser estáveis e imutáveis, independente da data de consulta e do consentimento; pode haver exceções, documentadas no Swagger das APIs. Se mudar a identificação natural do recurso, é gerado um novo ID. Não contêm dado pessoal e não usam o nome genérico `id` (`conhecimento/docs/apis/padroes/formacao-e-estabilidade-do-id.md`).
12. **Extensões da Caixa** usam o prefixo `CAIX`; não se altera campo nem enum existente (`conhecimento/docs/apis/padroes/extensibilidade.md`).

## 4. Fluxos e estados: ciclo de vida de uma versão

`Design` -> `Implementing` (publicada, unstable) -> `Certifying` (motor liberado) -> `Current` (entrou em produção) -> `Deprecated` (a próxima entrou em produção) -> `Retired` (`conhecimento/docs/apis/politica-de-versionamento/ciclo-de-vida.md`)

| Estágio de publicação | Sai do anterior quando | O que a base diz |
|---|---|---|
| `(x+1).0.0-beta.N` | publicação da nova versão | iniciar o desenvolvimento; ainda pode mudar muito |
| `(x+1).0.0-rc.N` | marco de 50% de sucesso nos testes | só correções de bug e segurança |
| estável | marco de 100% de sucesso nos testes | início da certificação: ver abaixo |

Quando começa a certificação, os documentos divergem:
- `conhecimento/docs/apis/politica-de-versionamento/tipos-de-versionamento.md` (2024-10-22): o RC é o estágio "em que é iniciado o período de certificação após o atingimento da maturidade do motor de conformidade".
- `conhecimento/docs/apis/politica-de-versionamento/certificacao.md` (2023-04-14): a liberação do motor "para que os participantes iniciem o processo de certificação das APIs" promove a versão "de RC para stable".

A base não diz qual prevalece.

**A base não define estágio "alfa"**: só beta e release candidate (`conhecimento/docs/apis/politica-de-versionamento/tipos-de-versionamento.md`).

| Tipo | Convivência | Certificação | Prazo |
|---|---|---|---|
| Major | 90 dias do início em produção; com piloto, dura o piloto | completa | fornecedores no início, consumidores até o fim |
| Minor planejada | não há | simplificada | fornecedores sim; consumidores sem data limite |
| Minor crítica não sincronizada | não há | simplificada | ambos, até a data limite estabelecida em informa |
| Minor crítica sincronizada | não há | simplificada | ambos, na data e hora estabelecida em informa |
| Patch | não há | não | fornecedores: 7 dias úteis após o Informa |

Na convivência, detentoras e transmissoras mantêm as **duas** versões desde o primeiro dia. A antiga é desligada entre 00:00 e 23:59 de d+1, e nesse dia ninguém deve chamá-la. Aposentar exige descadastrar do Diretório **e** remover do gateway.

## 5. Como saber o que está vigente

1. Versão publicada: `conhecimento/specs/versoes.json` e a página da API na wiki.
2. Datas de go live, marcos, suspensões: skill `ofb-informes`, que consulta o índice ao vivo. Resumo de 2026 até a coleta: [references/informes-2026.md](references/informes-2026.md) (só título, data e link).
3. Changelog da wiki (`conhecimento/docs/geral/historico-de-alteracoes/changelog.md`) **parou em 28/11/2025**: ausência ali não prova que algo não mudou.
4. Calendário oficial: a base só tem a legenda (`conhecimento/docs/geral/comunicados-eventos-tecnicos/calendario-de-eventos.md`), sem as datas.

Ao responder, diga qual destes casos é:
- **Go live informado em título**: ex. Pagamentos v5.0.0 em 20/05/2026; fim da convivência noticiado em 19/08/2026.
- **Publicada, sem go live na base**: ex. Consents v3.4.0 (estável em 26/11/2026; motor estável em 18/12/2026). Não afirme que é obrigatória.
- **Suspensa**: ex. cronograma do Consignado Federal, suspenso no informe de 27/05/2026. Não há título posterior de retomada até 25/12/2026.

## 6. Erros HTTP: quando usar

| Código | Quando |
|---|---|
| 400 | requisição malformada ou atributo obrigatório ausente |
| 401 | autenticação ausente/inválida ou token inválido |
| 403 | escopo incorreto ou política de segurança violada |
| 404 | recurso inexistente, não implementado ou endpoint não cadastrado |
| 406 / 415 | `Accept` ou charset não aceito / formato do payload não aceito (só POST) |
| 422 | bem formada, mas recusada por regra de negócio; com payload de erro |
| 429 | limite excedido, com `Retry-After` |
| 504 | tempo esgotado e reenvio viável; se não for viável, 500 |

Corpo de erro: `errors[]` com `code`, `title` e `detail` obrigatórios (`conhecimento/docs/apis/padroes/convencoes-de-payload.md`). Os `code` de negócio estão na ficha de cada API.

## 7. Armadilhas

- **Atributo omitido e "NA", dois documentos divergem**: `conhecimento/docs/geral/suporte/faq-geral.md` (2022-12-21) diz, sem citar fase, que atributo omitido equivale a `null` e que campo obrigatório que a instituição não possui recebe "NA", exceto ENUM. `conhecimento/docs/apis/padroes/obrigatoriedade-de-campos.md` (2023-11-28) veta nulos e "NA" e traz essas duas regras só no quadro de transição das Fases 1 e 4A. A base não diz qual prevalece.
- **channels e products-services 3.0.0**: há YAML `3.0.0` em `conhecimento/openapi/channels`, mas a versão publicada na wiki é 2.1.0. O arquivo se descreve como das "APIs da fase OpenData do Open Finance Brasil", com servidor `/open-banking/channels/v1`. products-services também tem YAML `3.0.0`, com a mesma descrição, e a wiki parou na v1.0.2, em histórico. Segundo `conhecimento/docs/geral/da-api-produtos-e-servicos/_index.md` (2024-03-14), a API "será descontinuada em 27/05/2024, após período de convivência, e substituída pela versão corrente (1.0.0) das APIs de Contas, Cartão de Créditos, Financiamentos, Empréstimos, Direitos Creditórios Descontados e Adiantamento a Depositantes".
- **`PAGE_NOT_FOUND`** só está na página geral de paginação; nenhum YAML nem ficha da base o lista.
- **Minor pode quebrar contrato** (bug crítico, adequação regulatória, enum). A numeração é idêntica à do *semantic versioning*, "no entanto, a definição utilizada diverge" (`conhecimento/docs/apis/politica-de-versionamento/tipos-de-versionamento.md`).
- **Renda Variável 1.3.1** aparece em informe de 16/03/2026 (prorrogação), mas não existe na base; a publicada é 1.3.0.
- **"API Webhook 3.1.0"** no informe de 04/02/2026 não existe na base; os de 14/01 e 16/01/2026 falam em v1.3.0.
- **Enum em minor**: a minor "permite ajustes (adição, alteração, exclusão) para valores dos campos do tipo ENUM, mesmo que haja quebra de contrato, sendo necessário análise de risco/retorno pelo GT responsável" (`conhecimento/docs/apis/politica-de-versionamento/tipos-de-versionamento.md`).

## 8. Mapa de documentos

| Pergunta | Arquivo (em `conhecimento/`) |
|---|---|
| Cabeçalhos | `conhecimento/docs/apis/padroes/cabecalhos-http.md` |
| Códigos HTTP | `conhecimento/docs/apis/padroes/codigos-de-resposta-http.md` |
| Paginação | `conhecimento/docs/apis/padroes/paginacao.md` |
| Obrigatoriedade, null, NA | `conhecimento/docs/apis/padroes/obrigatoriedade-de-campos.md` |
| Tipos e datas | `conhecimento/docs/apis/padroes/tipos-de-dados-comuns.md` |
| IDs | `conhecimento/docs/apis/padroes/formacao-e-estabilidade-do-id.md` |
| Extensões próprias | `conhecimento/docs/apis/padroes/extensibilidade.md` |
| Convivência e desligamento | `conhecimento/docs/apis/politica-de-versionamento/ciclo-de-vida.md` |
| Major, minor, patch | `conhecimento/docs/apis/politica-de-versionamento/tipos-de-versionamento.md` |
| Entrei agora, qual versão? | `conhecimento/docs/apis/politica-de-versionamento/novos-entrantes.md` |
| Problemas conhecidos (2022 a 2024) | `conhecimento/docs/apis/problemas-conhecidos-das-especif/` |
| Informes | `conhecimento/docs/geral/comunicados-eventos-tecnicos/repositorio-de-informes.md` |
| Glossário completo | `conhecimento/docs/geral/suporte/glossario.md` |

## 9. Como buscar

```
python3 "<raiz>/scripts/buscar.py" "convivência major 90 dias" --em politica-de-versionamento
python3 "<raiz>/scripts/buscar.py" "x-fapi-interaction-id" --spec
```

`--tudo` inclui histórico; use só para comparar versões. Todo documento tem `atualizado` no frontmatter: cite a data quando houver conflito.
