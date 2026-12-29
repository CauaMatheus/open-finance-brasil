---
name: ofb-certificacao
description: "Certificação de conformidade no Open Finance Brasil: motor de conformidade funcional (test plan, 100% dos testes, log público), certificação de segurança OIDF (FAPI OP, DCR, RP, CIBA, FIDO Server), tipos (completa, simplificada, automática de Dados Abertos, não certificação), ticket 'Enviar pedido de certificado', prazos, validade de 12 meses, recertificação, custos, status PASS, PASS*, CONDITIONAL PASS, IN REVISION, Self-Certified e Rejected, marcos M25 a M100 e configuração do motor CIBA (alias, description OFB-<organizationId>, client1, client2, backchannel_client_notification_endpoint). Use para planejar, executar, submeter ou renovar certificações e para saber se uma versão pode ir ao Diretório. NÃO cobre o conteúdo do perfil FAPI-BR/CIBA e certificados digitais (ofb-seguranca), testes em produção da FVP (ofb-monitoramento) nem cadastro no Diretório (ofb-operacao)."
---

# Certificação de conformidade

> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.
> **Busca:** `python3 "<raiz>/scripts/buscar.py" "termos"`. No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` (versões antigas ficam em `conhecimento/docs/hist/`) e `conhecimento/specs/`.
> **Prazo, go live ou obrigatoriedade que a base não traz:** use a skill `ofb-informes`, que consulta os informes oficiais. Não deduza a data.
> **Especificação e motor de conformidade:** a especificação é a verdade absoluta. O motor serve como base para criar testes unitários, para desenvolver e para o que a especificação não diz. Procure nos testes dele com `python3 "<raiz>/scripts/buscar.py" --motor "termos"`. Se os dois divergirem, siga a especificação e sempre aponte a divergência, para que seja criado um ticket ao motor: onde abrir está na seção 8.

Base: `conhecimento/`. 

## 1. Versões e datas dos documentos

| Documento | Atualizado | Uso |
|---|---|---|
| `conhecimento/docs/cert/certificacao-de-conformidade/diretrizes-gerais-de-certificacao-de-conform.md` | 2026-08-07 | diretrizes gerais: tipos de certificação e fluxo |
| `conhecimento/docs/cert/certificacao-de-conformidade/guia-de-uso-do-motor-de-conformidade-ciba.md` | 2026-08-13 | configuração do motor CIBA, etapa preparatória |
| `conhecimento/docs/cert/certificacao-de-conformidade/guia-de-certificacao-de-conformidade.md` | 2024-08-14 | passo a passo, validade, status |
| `conhecimento/docs/cert/certificacao-de-conformidade/faq-testes-e-homologacao.md` | 2023-09-12 | dúvidas sobre testes e homologação |
| `conhecimento/docs/cert/certificacao-de-conformidade/diretrizes-tecnicas-de-certificacao-de-confo.md` | 2023-08-10 | links e materiais |
| `conhecimento/docs/apis/politica-de-versionamento/certificacao.md` | 2023-04-14 | marcos P1 a P5 e certificação por tipo de versão |

Informes de 2026 sobre testes e certificação (a base **só tem título e data**, em `conhecimento/docs/geral/comunicados-eventos-tecnicos/repositorio-de-informes.md`):

| Data | Título |
|---|---|
| 29/09/2026 | Disponibilização dos testes do perfil FAPI-BR 2.2.1 |
| 27/10/2026 | FAPI-BR 2.2.1: Lembrete do Prazo de Testes e Orientações |
| 04/11/2026 | Orientações sobre o pagamento da certificação CIBA |
| 06/11/2026 | Alterações nos planos de testes da API Consentimento v3.4.0 e de CIBA v2.1.0, postergação do marco de 100% e alteração do período de submissão de pedidos de certificação |
| 19/11/2026 | Alteração do Prazo para Submissão e Processamento de Pedidos de Certificação da OIDF |
| 18/12/2026 | Disponibilização da versão estável do motor de conformidade e orientações gerais para a certificação da API Consents v3.4.0 e CIBA v2.1.0 |

Para prazo atual de submissão à OIDF ou de Consents/CIBA, responda que a base não traz a data e indique o informe.

## 2. Quem precisa de quê

| Papel | Funcional | Segurança (OIDF) | Extra |
|---|---|---|---|
| Transmissora / detentora (OP) | sim, todas as APIs publicadas | FAPI OP **e** DCR | FIDO Server certificado se a detentora oferece JSR |
| Receptora (RP) | não | RP de Accounts **ou** de Payments | |
| Iniciadora (RP) | não | RP de **Payments** | |
| Quem oferta CIBA | plano `ciba_customer-data_PF-PJ_test-plan_v2-1`, segundo a wiki do motor | certificação CIBA da OIDF | oferta: ver abaixo |

Fontes: tabela 2.2.2 de `conhecimento/docs/cert/certificacao-de-conformidade/guia-de-certificacao-de-conformidade.md`; `conhecimento/docs/cert/certificacao-de-conformidade/faq-testes-e-homologacao.md` itens 1 e 5.

Oferta de CIBA, dois textos: a FAQ (2023-09-12, item 5) diz "A oferta de CIBA é opcional", com certificação da OIDF obrigatória para quem quiser disponibilizar. O PRD do CIBA em dados (2026-11-26, §3.2) diz "Obrigatório" para transmissoras e "Opcional" para receptoras (`conhecimento/docs/dc/documentacao-negocial/requisito-do-produto-prd-ciba.md`). A base não diz qual prevalece.

## 3. Regras essenciais

1. **Sem certificação de segurança e funcional, a versão não pode ser registrada no Diretório de produção.** As duas são independentes e têm regras de recertificação diferentes.
2. **RP de pagamentos (escopo signed) vale para dados (unsigned). O contrário não vale.**
3. **FAPI OP e DCR submetidos juntos = uma cobrança.** RP e CIBA são pagos à parte. A funcional não tem custo.
4. **Só vale teste no motor hospedado pelo OFB.** Teste local serve para desenvolvimento, não para pedido.
5. **100% de sucesso** nos testes obrigatórios e nos condicionais aplicáveis, na versão final do motor.
6. **Breaking change do motor**: módulo afetado só conta se passou **a partir da data da mudança**. As datas ficam nos release notes do motor.
7. **As diretrizes recomendam submeter à OIDF com pelo menos 2 meses de antecedência**: o processamento é por ordem de submissão. O informe de 19/11/2026 tem o título "Alteração do Prazo para Submissão e Processamento de Pedidos de Certificação da OIDF"; o conteúdo não está na base.
8. **Certificação é por implementação única.** Na segurança, por `issuer` do well-known. Na funcional, marcas só compartilham se tiverem a mesma infraestrutura.
9. **Usar provedor já certificado não dispensa a instituição** de se certificar.
10. **Chaves e certificados usados nos testes ficam públicos.** O guia diz que "é importante garantir que os dois certificados sejam invalidados após sua disponibilização" (3.1.3).
11. **O que está em produção deve ser o que foi certificado**; atualização da implementação pede nova certificação.

## 4. Fluxos

### Tipos de certificação funcional (`conhecimento/docs/cert/certificacao-de-conformidade/diretrizes-gerais-de-certificacao-de-conform.md`)

| Tipo | Quando | Ticket? | O que fazer |
|---|---|---|---|
| Completa | padrão, major | sim | 100% -> resultados públicos -> ticket -> aprovação gera link -> informar link no Diretório |
| Simplificada | costuma ser usada em minor, quando comunicada | não | 100% na última versão -> resultados públicos -> atualizar produção respeitando o go live |
| Automática | Dados Abertos | não | teste roda **ao publicar no Diretório de Produção**; se falhar, a publicação não é efetivada |
| Não certificação | mudança sem impacto técnico relevante | não | só atualizar a versão da API no Diretório, no cronograma |

### Dados Abertos: estados depois da publicação

`Self-Certified` -> (falha na reexecução **semanal**) -> `Rejected` -> (nova execução com sucesso) -> `Self-Certified`

Para antecipar a regularização: localizar a API no Diretório, Editar, mudar o status para "Self-Certified" e Salvar. Isso dispara o teste.

### Certificação completa, passo a passo

1. Ter conta no **Sandbox** do Diretório como administrador ou contato técnico.
2. Passar no motor de segurança (a FAQ exige isso antes do funcional).
3. Criar TPP de testes com dois clientes registrados por DCR.
4. Expor o Authorisation Server à internet, com acesso restrito aos certificados de teste.
5. Executar o plano no motor até 100%.
6. Tornar os resultados públicos.
7. Abrir ticket em **Requisições > Enviar pedido de certificado**. SLA na listagem: 3 dias úteis.
8. Informar o link aprovado no campo `Certification URL` do recurso no Diretório (skill `ofb-operacao`).

Detalhe de campos e planos da OIDF: [references/guia-de-execucao.md](references/guia-de-execucao.md).

### Marcos de maturidade

C e I (preparação) -> P1 25% -> P2 50% -> P3 75% -> P4 100% -> P5 certificação e submissão. O percentual usa a quantidade de testes no **início** do período: 16 testes no início de P1 exigem 4 aprovados; se em P2 houver 17, são 50% de 17. Referência de duas semanas por período e cinco para P5, ajustável. Cada API pode ter marcos próprios divulgados por informe.

### CIBA

Alias, clientes e formato de `description` têm regras próprias: [references/motor-ciba.md](references/motor-ciba.md).

## 5. Validade e recertificação

| | Segurança (FAPI, DCR, RP) | Funcional |
|---|---|---|
| Validade | **12 meses desde a data de submissão** | "a definir" na base |
| Recertificar também quando | mudança em documentos OIDF ou FAPI-BR exigida pela Estrutura; troca de plataforma de hospedagem; troca de tecnologia da plataforma OFB | nova versão da API; mudança interna de arquitetura (a instituição avalia); exigência do ecossistema |
| Prazo | submeter **e pagar até a expiração**; concluir em até **60 dias** depois | definido em comunicado |

Fonte: `conhecimento/docs/cert/certificacao-de-conformidade/guia-de-certificacao-de-conformidade.md`, seção 2.3.3. Por tipo de versão da API: major completa; minor simplificada; patch não exige, entra na próxima certificação planejada.

## 6. Status do pedido funcional e o que fazer

| Status | Significado | Ação |
|---|---|---|
| `PASS` | conforme e com documentação correta | publicar; pode virar `IN REVISION` se surgir problema crítico |
| `PASS*` | tecnicamente conforme, faltou documentação; só em recertificação | o guia não descreve a ação |
| `CONDITIONAL PASS` | ambiguidade na especificação, resposta diferente da maioria | recertificar em **2 semanas** |
| `IN REVISION` | não conformidade que pode afetar interoperabilidade | refazer testes no prazo dado pela Estrutura |

## 7. Armadilhas

- **Ambiente de teste**, três textos: a FAQ (2023-09-12, item 15) diz que "deve ser utilizado o ambiente de testes da instituição e do Diretório (sandbox)"; o guia (2024-08-14, 2.2.1) diz que as certificações "poderão ser realizadas em ambiente produtivo ou pré-produtivo (homologação)", este último "um espelho do ambiente de produção"; as diretrizes (2026-08-07) falam em soluções "testadas e certificadas em sandbox". A base não diz qual prevalece.
- **`Client Authentication Type`**: o passo a passo do guia aceita `private_key_jwt ou mtls`, mas os nomes das certificações exigidas no mesmo guia são "w/ Private Key, PAR (FAPI-BR v2)". A FAPI-BR 2.2.1 (2026-07-29, §5.1, item 1) diz que o AS "deve realizar a autenticação do cliente utilizando private_key_jwt".
- **Guia cita só Fases 2 e 3** e exemplos `/openbanking/...` sem hífen. O próprio guia pede a certificação funcional "englobando cada grupo de API que se deseja publicar no ecossistema" (2.1).
- **IP do motor funcional**: o guia informa 194.168.4.100#53, "no dia 25/06/2021". A wiki do motor lista 52.42.104.2 para a Conformance Suite em "Sandbox / certification" e pede para liberar esse IP em firewall ou WAF que restrinja por IP (`conhecimento/motor/wiki/Source-IP-Addresses.md`, verificada em 24/12/2026).
- **"CIBA – certificação ainda não disponível"** no formulário do Diretório (2025) é anterior aos informes de CIBA do fim de 2026.
- **Guia do motor CIBA é preparatório**: aponta para um ambiente de desenvolvimento e diz que a certificação virá na versão estável, anunciada em 18/12/2026. O guia diz que o ambiente de desenvolvimento "deverá ser utilizado até que sejam divulgadas novas orientações para a transição ao ambiente definitivo de certificação".
- **Desconto e membro OIDF**: valores não estão na base; estão no site da OIDF e nos informes.
- **Numeração da FAQ**: as referências cruzadas ("item 18", "item 22") não batem com os itens. Procure pelo assunto.

## 8. Especificação e motor de conformidade

1. **A especificação é a verdade absoluta.** Se o teste do motor disser outra coisa, vale a especificação.
2. **O motor é base** para criar testes unitários, para desenvolver e para o que a especificação não diz.
3. **Sempre aponte a divergência** entre a especificação e o teste do motor, para que seja criado um ticket ao motor.

Onde procurar: `conhecimento/motor/planos/` (lista de testes com o resumo de cada um), `conhecimento/motor/testes/` (código dos planos e testes) e `conhecimento/motor/wiki/`. A coleta usada está em `commit` e `data`, no começo de `conhecimento/motor/index.json`.

Onde abrir: na página de issues do motor funcional, `https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues`, que a wiki indica para "divergências encontradas no motor", ou no Service Desk (`conhecimento/docs/cert/certificacao-de-conformidade/diretrizes-gerais-de-certificacao-de-conform.md`). Como a issue é classificada e os prazos de resposta: `conhecimento/motor/wiki/GitLab-Issues-Guide.md`. Para o motor de segurança da OIDF, o guia indica `https://gitlab.com/openid/conformance-suite/-/issues/new` (`conhecimento/docs/cert/certificacao-de-conformidade/guia-de-certificacao-de-conformidade.md`). Entregue o texto; quem abre o ticket é a pessoa.

## 9. Mapa de documentos

| Pergunta | Arquivo (em `conhecimento/`) |
|---|---|
| Qual tipo de certificação se aplica? | `conhecimento/docs/cert/certificacao-de-conformidade/diretrizes-gerais-de-certificacao-de-conform.md` |
| Quando vence, o que obriga a renovar? | `conhecimento/docs/cert/certificacao-de-conformidade/guia-de-certificacao-de-conformidade.md` (2.3.3) |
| Campos dos planos de teste | `conhecimento/docs/cert/certificacao-de-conformidade/guia-de-certificacao-de-conformidade.md` (3.3.1) |
| Marca, issuer, conglomerado, provedor | `conhecimento/docs/cert/certificacao-de-conformidade/faq-testes-e-homologacao.md` |
| Configurar CIBA | `conhecimento/docs/cert/certificacao-de-conformidade/guia-de-uso-do-motor-de-conformidade-ciba.md` |
| Marcos e tipos de versão | `conhecimento/docs/apis/politica-de-versionamento/certificacao.md` |
| Recertificação e novidades 2026 | `conhecimento/docs/geral/comunicados-eventos-tecnicos/repositorio-de-informes.md` |

## 10. Como buscar

```
python3 "<raiz>/scripts/buscar.py" "recertificação validade submissão" --em certificacao-de-conformidade
python3 "<raiz>/scripts/buscar.py" "motor de conformidade estável" --em repositorio-de-informes
python3 "<raiz>/scripts/buscar.py" --motor "consents extends 422"
```
