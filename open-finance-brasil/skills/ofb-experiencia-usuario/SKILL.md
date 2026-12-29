---
name: ofb-experiencia-usuario
description: "Guia de Experiência do Usuário (Guia de UX) v26.00.00 do Open Finance Brasil: o que a tela é obrigada a mostrar (REQ) e o que é recomendado (REC), por jornada e papel. Use para desenhar, implementar, revisar ou contestar telas, textos, notificações e mensagens de erro: consentimento de dados PF/PJ, hybrid flow, hand-off, CIBA e fallback, múltiplos aprovadores, gestão e renovação, Pix, Pix Automático, Agendado, Saque/Troco, Transferências Inteligentes, JSR/vinculação de conta, Jornada Otimizada, portabilidade de crédito; uso da marca e logotipo, termos e condições, opt-in, glossário, desktop; IDs REQ.DC, REQ.PG, REQ.VC, REQ.PC; mudanças da v24 para a v26; ciclo de monitoramento UX. NÃO use para API, campos ou segurança: ofb-consentimento, ofb-pagamentos, ofb-jsr, ofb-seguranca, ofb-portabilidade-credito."
---

# Guia de Experiência do Usuário (v26.00.00)

> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.
> **Busca:** `python3 "<raiz>/scripts/buscar.py" "termos"`. No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` (versões antigas ficam em `conhecimento/docs/hist/`) e `conhecimento/specs/`.
> **Prazo, go live ou obrigatoriedade que a base não traz:** use a skill `ofb-informes`, que consulta os informes oficiais. Não deduza a data.

Siglas: IR Receptora, IT Transmissora, ITP Iniciadora, ID Detentora, IP Proponente, IC Credora.

## 1. Versões

| Documento | Versão | Situação segundo a base | Página |
|---|---|---|---|
| Guia de UX | 26.00.00 | mais recente; informe de 29/10/2026; versão do 17º ciclo de monitoramento | `conhecimento/docs/ux/v.26.00.00-guia-de-experiencia-d/_index.md` |
| Guia de UX | 25.00.00 | informe de 08/10/2026; **não está na base** | sem página |
| Guia de UX | 24.00.00 e 23.00.00 | superadas; só para comparação | pastas `v.24.00.00-*` e `v.23.00.00-*` |

Não há ficha de API: o Guia não é uma especificação OpenAPI. A partir da v26, os prazos de adequação são por produto e **a base não traz essas datas no changelog**. Não afirme data de obrigatoriedade.

## 2. Regras essenciais

Como ler: `REQ` é obrigatório e `REC` é facultativo. O ID é permanente e não indica ordem. Famílias: DC dados, PG pagamentos, VC vinculação de conta, PC portabilidade. Telas e textos com "Ex." são ilustrativos.

Cada regra vale nas páginas que trazem os IDs citados (DC, PG e VC). No CIBA de pagamentos, "não aplicar os requisitos das etapas de direcionamento e redirecionamento à jornada CIBA" (REQ.PG-11900).
1. **Não criar atrito.** Autenticação igual à de fora do Open Finance, sem etapa adicional (REQ.DC-07400, REQ.DC-07500, REQ.PG-03700, REQ.PG-03900, REQ.VC-02900, REQ.VC-03100).
2. **Uma única confirmação** na IT/ID (REQ.DC-09500, REQ.PG-05600, REQ.VC-05200).
3. **Sem Termos e Condições na confirmação** da IT/ID (REQ.DC-09600, REQ.PG-05800, REQ.VC-05400). Na IR/ITP são opcionais e **sem opt-in** (REQ.DC-06400, REQ.PG-02300, REQ.VC-00400).
4. **Interromper é possível, sem ser mais proeminente** que prosseguir (REQ.DC-09800, REQ.PG-06000, REQ.VC-05900), e devolve o usuário à origem.
5. **Seleção por marca**, cada marca uma única vez (REQ.DC-04900, REQ.DC-05100, REQ.PG-00500, REQ.PG-00700, REQ.VC-01500, REQ.VC-01700).
6. **Direcionamento informativo**: em andamento e seguro, sem clique extra (REQ.DC-06800 a REQ.DC-07100, REQ.PG-03200 a REQ.PG-03400, REQ.VC-02400 a REQ.VC-02600), direto ao app no celular (REQ.DC-07200, REQ.PG-03600, REQ.VC-02800).
7. **Ambiente Open Finance no primeiro nível do menu principal** (REQ.DC-00100, REQ.PG-08200, REQ.VC-07500).
8. **Jornada Otimizada** (saldo e limite) é opcional e vem desabilitada por padrão (REQ.PG-02502, REQ.VC-00800).

Prazos que aparecem na tela:

| Jornada | Prazo | ID |
|---|---|---|
| Pix e Pix Agendado, na ID | 5 minutos | REQ.PG-03500 |
| Pix Automático e Transferências Inteligentes | 60 minutos | REQ.PG-03401 |
| Vinculação de conta | 15 minutos | REQ.VC-02700 |
| Consentimento de dados via CIBA | 24 horas | REQ.DC-06640, REQ.DC-15100 |
| Aprovadores de dados PJ | 15 dias corridos | REQ.DC-12300 |
| Contraproposta de portabilidade | 9h do 3º dia útil | REQ.PC-03300 |

## 3. Fluxos

**Dados**: Consentimento (IR) -> Direcionamento -> Autenticação (IT) -> Confirmação (IT) -> Redirecionamento -> Efetivação (IR).
**Dados CIBA**: Consentimento (IR) -> Conclusão da solicitação (IR) -> Notificação (IT) -> Autenticação -> Confirmação -> Efetivação (IT; em PJ via CIBA, também na IR, REQ.DC-16300). Sem redirecionamento.
**Pagamento**: Solicitação (ITP) -> Direcionamento -> Autenticação e confirmação (ID) -> Redirecionamento -> Efetivação (ITP). Em JSR, a confirmação ocorre na ITP com a credencial do dispositivo.
**Vinculação (JSR)**: mesmas etapas, terminando com a criação da chave no dispositivo.
**Portabilidade**: Solicitação -> (análise) -> Oferta -> Formalização -> Contraproposta na IC -> Efetivação.

Status exibidos:

| Jornada | Rótulos |
|---|---|
| Dados PF | Ativo, Pendente, Cancelado (REQ.DC-00400) |
| Dados PJ | mais Carregando dados e Ativo/Dados em aprovação (REQ.DC-30200) |
| Pagamentos | matriz por status da API (REQ.PG-08701 a REQ.PG-08704) |
| Portabilidade, IP | Pedido em análise, Sem proposta disponível, Proposta disponível, Portabilidade em andamento, Portabilidade cancelada, Portabilidade concluída (REQ.PC-04100) |
| Portabilidade, IC | só os três últimos (REQ.PC-07000) |

## 4. Erros

Toda mensagem diz o que houve, por quê, e o que fazer.

| Situação | Comportamento |
|---|---|
| Titularidade divergente, dados | interromper, não exibir resumo, explicar e orientar (REQ.DC-07800 a REQ.DC-08000) |
| CPF divergente, vinculação | impedir e explicar (REQ.VC-03200) |
| Conta inapta | desabilitar com motivo (REQ.PG-04300, REQ.PG-09700) |
| Sem saldo nem limite, Pix | informar e impedir (REQ.PG-09800) |
| Prazo expirado | informar (REQ.PG-10100, REQ.VC-10100) |
| Resultado incerto | avisar que pode ter sido processado (REQ.PG-10700, REQ.VC-10500) |
| Renovação simplificada recusada | mensagem por código de erro (REQ.DC-03400) |

Textos de exemplo nas references.

## 5. Armadilhas

1. **SMS e e-mail mudam por jornada.** CIBA de dados PF: proibidos (REQ.DC-06695). PJ: SMS proibido, e-mail só sem deeplink (REQ.DC-13800, REQ.DC-13900). CIBA de pagamentos: ambos aceitos (REQ.PG-12500).
2. **20 ou 60 segundos.** PF, MEI e sócio único: 20 s. Demais PJ: 60 s (REQ.DC-06710, REQ.DC-14100, REQ.DC-14200).
3. **24 horas e 15 dias** são prazos diferentes: consentimento CIBA e aprovação de dados por alçada.
4. **O alerta pós-login agora leva à gestão**, não à confirmação (REQ.DC-06760, mudou na v26). O deeplink da IT leva à confirmação (REQ.DC-06712 em PF, REQ.DC-14000 em PJ).
5. **A IT não oferece alteração nem renovação** (REQ.DC-03500 a REQ.DC-03700).
6. **Renovação simplificada é vedada** com múltiplas alçadas (REQ.DC-03200) ou solicitante diferente do aprovador original (REQ.DC-33000).
7. **Rótulos de status em conflito** no próprio Guia: REQ.DC-00400 e REQ.DC-03800. Ver `references/gestao-de-consentimentos.md`.
8. **ID repetido**: `REQ.PG-09900` tem dois significados (erros de Pix e erros de vinculação).
9. **R$ 500,00 no vínculo de conta**: a partir de 01/10/2026 (IN BCB 746), o valor padrão de R$ 500,00 para o limite por transação não deve mais ser apresentado, e limite não preenchido é "não há limite adicional", não zero. O REQ.VC-08405 da v24 não existe na v26. Ver `references/jsr-vinculacao-de-conta.md`.
10. **Seleção de origem** na IT só para contas e cartões (REQ.DC-08700, REQ.DC-08800).
11. **Portabilidade**: consentimento que expira em até 15 dias **úteis** (REQ.PC-00200); o PRD da API fala em 15 dias corridos.
12. **Links antigos**: as páginas de UX das APIs de portabilidade apontam para versões anteriores do Guia: v.23.00.00 (crédito pessoal) e v.22.00.01 (consignado federal).
13. **Trechos ausentes**: a gestão de Pix Agendado, a gestão de vinculação de conta (JSR) e o hand-off de dados PJ trazem o marcador "[Trecho ausente na fonte oficial]".

## 6. Mapa de documentos

| Pergunta | Arquivo |
|---|---|
| Telas de consentimento, CIBA, fallback, alçadas | `references/compartilhamento-de-dados.md` |
| Histórico, status, revogação, renovação | `references/gestao-de-consentimentos.md` |
| Pix, Automático, Agendado, Saque/Troco, TI, CIBA, erros | `references/pagamentos.md` |
| Vínculo de conta, limites, Jornada Otimizada | `references/jsr-vinculacao-de-conta.md` |
| Oferta, contraproposta, gestão da portabilidade | `references/portabilidade.md` |
| Marca, logotipo, termos, glossário, desktop | `references/marca-termos-desktop.md` |
| O que mudou, prazos, monitoramento e tickets | `references/mudancas-v24-v26.md` |
| Changelog oficial | `conhecimento/docs/ux/v.26.00.00-sobre-o-guia/v.26.00.00-changelog.md` |

Ao responder: cite o ID, o papel (IR, IT, ITP, ID, IP, IC) e a página. Diga se é REQ ou REC. Em revisão de tela, liste por ID: atende, não atende, não se aplica, sem evidência.

## 7. Como buscar

```bash
python3 "<raiz>/scripts/buscar.py" "múltiplos aprovadores prazo" --em v.26.00.00
grep -rn "REQ.DC-06760" "conhecimento/docs/ux/v.26.00.00-guia-de-experiencia-d/"
python3 "<raiz>/scripts/buscar.py" "REQ.VC-08405" --tudo
```

O mesmo ID aparece em várias páginas; confira a do produto e da variação (hybrid, JSR, CIBA, hand-off) em questão. `--tudo` inclui v23 e v24.
