---
name: ofb-experiencia-usuario
description: "Guia para achar, no Guia de Experiência do Usuário (Guia de UX) do Open Finance Brasil, o que a tela é obrigada a mostrar (REQ) e o que é recomendado (REC), por jornada e papel. Use para desenhar, implementar, revisar ou contestar telas, textos, notificações e mensagens de erro: consentimento de dados PF/PJ, hybrid flow, hand-off, CIBA e fallback, múltiplos aprovadores, gestão e renovação, Pix, Pix Automático, Agendado, Saque/Troco, Transferências Inteligentes, JSR/vinculação de conta, Jornada Otimizada, portabilidade de crédito; uso da marca e logotipo, termos e condições, opt-in, glossário, desktop; IDs REQ.DC, REQ.PG, REQ.VC, REQ.PC; mudanças entre versões do guia; ciclo de monitoramento UX. NÃO use para API, campos ou segurança: ofb-consentimento, ofb-pagamentos, ofb-jsr, ofb-seguranca, ofb-portabilidade-credito."
---

# Guia de Experiência do Usuário: como encontrar na documentação

> **Esta skill é um guia, não uma fonte.** Ela não traz regras, prazos, valores nem códigos. A resposta sai sempre do documento aberto agora em `conhecimento/`. Não responda de memória nem pelo resumo da busca.
> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.

## 1. Passo a passo

1. **Situe a pergunta**: qual jornada, qual variação (hybrid flow, hand-off, CIBA ou JSR), qual papel da instituição, pessoa física ou jurídica, e se é tela, notificação, gestão ou erro. Se a pessoa usa outra versão, veja a seção 4.
2. **Escolha na seção 2** a linha do assunto: os documentos e os termos.
3. **Pesquise tudo em um comando só**, com todos os documentos e termos da linha, mais os que a pergunta trouxer:
   `python3 "<raiz>/scripts/ocorrencias.py" ofb-experiencia-usuario "termo" "outro termo" --doc "Documento A; Documento B"`
   Ele traz cada ocorrência exata, com o título e a versão, a data, o link, a seção e a linha. Não precisa abrir o mapa antes.
4. **Leia cada ocorrência.** Abra o arquivo só se o trecho estiver cortado ou depender do que vem em volta, e leia apenas aquela seção, pela linha indicada. Se o comando listar linhas não mostradas que importam, repita só com aquele documento.
5. **Pare quando a regra estiver clara em todos os documentos da linha.** Não repita a mesma pesquisa com outra ferramenta. Se faltar algo, pesquise de novo sem `--doc`, que cobre todos os documentos da skill.
6. **Compare a especificação com a página da wiki**, e cada documento com ele mesmo, antes de concluir. Uma regra pode estar em mais de um lugar, com condições diferentes.
7. **Responda** como na seção 5.

## 2. Onde procurar

Os nomes são títulos de documentos do mapa, inteiros ou em parte, sem a versão.

| Assunto | Documento | Termos para a busca |
|---|---|---|
| Como ler requisitos, IDs e papéis | Como ler o Guia de UX; Requisitos, recomendações, telas ilustrativas | `REQ`, `REC` |
| Compartilhamento de dados PF | Compartilhamento de Dados PF | nome da variação; `REQ.DC` |
| Compartilhamento de dados PJ e aprovadores | Compartilhamento de Dados PJ | `aprovadores`, nome da variação |
| Consulta, renovação e revogação de consentimento | Gestão de Compartilhamento de Dados PF; Gestão de Compartilhamento de Dados PJ | `renovar`, `cancelar` |
| Erros no compartilhamento | Casos de erro de Compartilhamento de Dados | `erro`, nome da etapa |
| Pix imediato | Pix via hybrid flow; Pix via JSR; Gestão de Pix; Notificações de Pix; Casos de erro de Pix | `REQ.PG` |
| Pix Automático | Pix Automático via; Gestão de Pix Automático; Notificações de Pix Automático; Casos de erro de Pix Automático | `REQ.PG`, nome da etapa |
| Pix Agendado | Pix Agendado via; Gestão de Pix Agendado; Notificações de Pix Agendado | `agendado` |
| Pix com vencimento, Saque e Troco | Pix com vencimento através de QR Code dinâmico; Pix Saque e Pix Troco | `vencimento`, `saque`, `troco` |
| Transferências Inteligentes e Temporizadas | Transferências Inteligentes; Transações Temporizadas | nome do produto |
| Pagamento PJ com aprovadores | Pagamentos com Múltiplos Aprovadores | `aprovador` |
| Pagamento via CIBA e contas salvas | Pagamentos via CIBA; Gestão de Contas Salvas via CIBA | `CIBA` |
| Vinculação de conta | Vinculação de Conta (JSR) | `REQ.VC`, `limite` |
| Jornada Otimizada | Jornada Otimizada em Vinculação de Conta; Jornada Otimizada em Transferências Inteligentes | `otimizada` |
| Portabilidade de crédito | Jornada de Crédito Pessoal sem Consignação; Jornada de Consignado Federal; Motivos de Cancelamento do Pedido de Portabilidade | `REQ.PC` |
| Marca e logotipo | Manual de uso da marca; Requisitos para uso e disponibilização de logotipos | `logotipo` |
| Termos, consentimento e opt-in | Termos e condições de uso; Premissas de implementação | `termos`, `opt-in` |
| Nome da marca e da instituição | Diferenciação entre "marca" e "instituição" | `marca` |
| Palavras a usar na tela | Glossário | o termo |
| Desktop | Boas práticas para desktop | `desktop` |
| Acesso ao ambiente do Open Finance no aplicativo | Acesso e gestão do Open Finance | `ambiente` |
| Dados exibidos por permissão | Tabela de Dados | nome do agrupamento |
| O que mudou no guia | Changelog | ID do requisito, nome da jornada |
| Avaliação das telas e tickets | Ciclo de Monitoramento da Jornada UX; Gestão dos tickets de Não Conformidade | `não conformidade` |

Assuntos vizinhos: regra técnica por trás da tela na skill da API; apuração do item de experiência em `ofb-monitoramento`; datas de adequação em `ofb-informes`.

## 3. Como buscar

O comando do passo 3 procura termos exatos nos documentos da skill. Quando não souber o termo, use a busca por assunto, que mostra só os melhores trechos e não serve para concluir que algo não existe:

```bash
python3 "<raiz>/scripts/buscar.py" "múltiplos aprovadores" --em guia-de-experiencia-do-usuario
python3 "<raiz>/scripts/buscar.py" "revogação confirmação" --em gestao-de-compartilhamento
```

- Rode um comando por vez, sem `cd` e sem encadear com `;` ou `&&`: comandos encadeados podem ser barrados e custam uma nova tentativa.
- O mapa, `conhecimento/mapas/ofb-experiencia-usuario.md`, lista todos os documentos da skill com versões e seções. Consulte-o só para descobrir um documento, e pesquise nele em vez de ler tudo.

- No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` e `conhecimento/specs/`.
- Poucos termos por vez. Se não achar, tente um sinônimo, o nome em português ou o nome do campo.
- Pelo ID, pesquise o texto exato na pasta do guia: `grep -rn "REQ.DC-" "<raiz>/conhecimento/docs/ux/"`. Pelo assunto, use a busca com `--em` e o nome da jornada.
- O mesmo ID pode aparecer em várias páginas. Confira a da jornada e da variação em questão.
- Leia também as páginas gerais da jornada e as orientações transversais: parte dos requisitos está só nelas.
- As telas estão em `conhecimento/assets/`. Tela é ilustração; o que obriga é o texto do requisito.

## 4. Outra versão

O mapa e a busca mostram só o vigente. Para versão anterior, use `--tudo` e diga na resposta que o conteúdo é histórico. Datas de entrada em vigor: skill `ofb-informes`.

## 5. Como responder

- **Revisão de tela:** cite o ID, o papel e a página. Diga se é requisito ou recomendação. Liste por ID: atende, não atende, não se aplica ou sem evidência. Não aprove o que não dá para ver no material recebido.
- Comece direto pela conclusão, sem comentar o que leu ou vai fazer. Só a escreva depois de ler todas as ocorrências, e confira se o resto da resposta não a contradiz. Depois, a regra com o **trecho literal**, a versão da API, o arquivo, a data da página e o link.
- **Seja breve:** responda o que foi perguntado. Cite cada regra uma vez, com o menor trecho que a comprove. Assunto vizinho, histórico e lista de buscas só se mudarem a resposta.
- **Documentos divergentes** (ou um documento que se contradiz): a **primeira frase** diz que há divergência e quais são os lados. Não comece por "sim", "não" ou por um dos lados. Mostre os dois, com data e trecho, sem escolher nem sugerir qual seguir. Só diga qual prevalece se um documento da base der essa ordem, e cite-o.
- **"Não há divergência"** só pode ser dito dos trechos que você leu. Cite quais foram; se não leu todas as ocorrências, diga isso.
- **Não achou:** antes de dizer isso, pesquise cada termo da pergunta, e o nome do endpoint ou campo, em todos os documentos da skill (sem `--doc`). Só então diga que não encontrou na base e quais termos e documentos consultou. Não complete por dedução. O que for conclusão sua, identifique como tal.
- **Especificação e motor de conformidade:** a especificação é a verdade absoluta. O motor serve como base para testes unitários, para desenvolver e para o que a especificação não diz; nesse caso, diga que veio do motor. Busque com `--motor`. Se os dois divergirem, siga a especificação e aponte a divergência, para abrir um ticket ao motor (skill `ofb-certificacao`, "Divergência entre especificação e motor"). Essa ordem vale só entre especificação e motor: entre a especificação e uma página da wiki, mostre os dois, como acima.
