---
name: ofb-fundamentos
description: "Porta de entrada do Open Finance Brasil (OFB): indica qual skill ofb-* usar e onde achar, na documentação oficial, o que vale para todas as APIs. Use para papéis (transmissora, receptora, detentora, iniciadora/ITP), siglas e glossário, URI, cabeçalhos (x-v, x-fapi-interaction-id, x-idempotency-key), códigos HTTP, paginação (page-size, PAGE_NOT_FOUND), tipos e fuso de datas, obrigatoriedade de campos, null e NA, estabilidade de ID, extensibilidade, versionamento (major, minor, patch, beta, release candidate, convivência), 'qual a versão atual da API X' e 'o que mudou'. NÃO cobre campos e regras de uma API específica (skill da API), FAPI, DCR e certificados (ofb-seguranca), certificação (ofb-certificacao), Diretório e Service Desk (ofb-operacao) nem prazos e informes (ofb-informes)."
---

# Open Finance Brasil, fundamentos: como encontrar na documentação

> **Esta skill é um guia, não uma fonte.** Ela não traz regras, prazos, valores nem códigos. A resposta sai sempre do documento aberto agora em `conhecimento/`. Não responda de memória nem pelo resumo da busca.
> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.

## Qual skill usar

| Assunto | Skill |
|---|---|
| FAPI-BR, DCR/DCM, protocolo CIBA, certificados, mTLS, assinatura, tokens | `ofb-seguranca` |
| API Consents e Resources, permissions, renovação e revogação | `ofb-consentimento` |
| Dados cadastrais, contas, cartão, crédito, investimentos, câmbio do cliente | `ofb-dados-cliente` |
| Dados Abertos, canais, tarifas, Discovery e Admin | `ofb-dados-abertos` |
| Pix imediato e agendado, QR Code, webhook | `ofb-pagamentos` |
| Pix Automático e Transferências Inteligentes | `ofb-pagamentos-automaticos` |
| Jornada sem redirecionamento, enrollments, FIDO, Jornada Otimizada | `ofb-jsr` |
| Portabilidade de crédito | `ofb-portabilidade-credito` |
| Telas, textos e Guia de Experiência do Usuário | `ofb-experiencia-usuario` |
| Reporte à PCM, MQD, Dashboard do Cidadão | `ofb-pcm-mqd` |
| Requisitos não funcionais, FVP, monitoramento, gestão de consequências | `ofb-monitoramento` |
| Certificação e motor de conformidade | `ofb-certificacao` |
| Datas, prazos, prorrogações e novidades | `ofb-informes` |
| Diretório Central, Service Desk, incidentes, MISP, fraudes | `ofb-operacao` |

## 1. Passo a passo

1. **Situe a pergunta**: se é regra comum a todas as APIs ou de uma API só. Se for de uma API, vá para a skill dela na tabela abaixo; volte aqui apenas para o padrão comum. Se a pessoa usa outra versão, veja a seção 4.
2. **Escolha na seção 2** a linha do assunto: os documentos e os termos.
3. **Pesquise tudo em um comando só**, com todos os documentos e termos da linha, mais os que a pergunta trouxer:
   `python3 "<raiz>/scripts/ocorrencias.py" ofb-fundamentos "termo" "outro termo" --doc "Documento A; Documento B"`
   Ele traz cada ocorrência exata, com o título e a versão, a data, o link, a seção e a linha. Não precisa abrir o mapa antes.
4. **Leia cada ocorrência.** Abra o arquivo só se o trecho estiver cortado ou depender do que vem em volta, e leia apenas aquela seção, pela linha indicada. Se o comando listar linhas não mostradas que importam, repita só com aquele documento.
5. **Pare quando a regra estiver clara em todos os documentos da linha.** Não repita a mesma pesquisa com outra ferramenta. Se faltar algo, pesquise de novo sem `--doc`, que cobre todos os documentos da skill.
6. **Compare a especificação com a página da wiki**, e cada documento com ele mesmo, antes de concluir. Uma regra pode estar em mais de um lugar, com condições diferentes.
7. **Responda** como na seção 5.

## 2. Onde procurar

Os nomes são títulos de documentos do mapa, inteiros ou em parte, sem a versão.

| Assunto | Documento | Termos para a busca |
|---|---|---|
| Versão atual de uma API | (seção "Especificações" do mapa) | nome da API |
| Cabeçalhos | Cabeçalhos HTTP | nome do cabeçalho |
| Quando usar cada código HTTP | Códigos de Resposta HTTP | número do código |
| Paginação | Paginação | `page-size`, `links`, `meta` |
| Campo obrigatório, condicional, nulo ou sem informação | Obrigatoriedade de Campos | `x-regulatory-required`, `null`, `NA` |
| Datas, valores, moeda, documentos | Tipos de Dados Comuns | nome do tipo, `RFC-3339` |
| Estabilidade e formato de IDs | Formação e Estabilidade do ID | `imutável`, `identificador` |
| Endereço, nomes e corpo das mensagens | Estrutura da URI; Convenções de Nomenclatura; Convenções de Payload | `URI`, `payload` |
| Campos e endpoints próprios da instituição | Extensibilidade | `extensibilidade` |
| Princípios de desenho das APIs | Princípios | nome do princípio |
| O que é major, minor e patch | Tipos de Versionamento | `major`, `minor`, `patch` |
| Beta, release candidate, estável, convivência e desligamento | Ciclo de Vida | `convivência`, `release candidate` |
| O que quebra compatibilidade | Retrocompatibilidade | `compatib`, `breaking` |
| Instituição que está entrando agora | Novos Entrantes | `novos entrantes` |
| Pedido de mudança em uma especificação | Registro de Tickets no Service Desk | `ticket` |
| Erros já conhecidos nas especificações | Problemas conhecidos | nome do campo ou da API; confira a data da página |
| O que mudou | Changelog; changelog da API, no mapa da skill dela | nome da API |
| Siglas e termos | Glossário; FAQ Geral | a sigla |

## 3. Como buscar

O comando do passo 3 procura termos exatos nos documentos da skill. Quando não souber o termo, use a busca por assunto, que mostra só os melhores trechos e não serve para concluir que algo não existe:

```bash
python3 "<raiz>/scripts/buscar.py" "convivência versões" --em politica-de-versionamento
python3 "<raiz>/scripts/buscar.py" "x-fapi-interaction-id" --spec
```

- Rode um comando por vez, sem `cd` e sem encadear com `;` ou `&&`: comandos encadeados podem ser barrados e custam uma nova tentativa.
- O mapa, `conhecimento/mapas/ofb-fundamentos.md`, lista todos os documentos da skill com versões e seções. Consulte-o só para descobrir um documento, e pesquise nele em vez de ler tudo.

- No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` e `conhecimento/specs/`.
- Poucos termos por vez. Se não achar, tente um sinônimo, o nome em português ou o nome do campo.
- Para "qual a versão atual", leia a seção "Especificações" do mapa e diferencie estável de pré-versão.
- O padrão comum pode ter exceção na especificação da API. Antes de concluir sobre uma API, confira a ficha dela e mostre os dois se divergirem.

## 4. Outra versão

O mapa e a busca mostram só o vigente. Para versão anterior, use `--tudo` e diga na resposta que o conteúdo é histórico. Datas de entrada em vigor: skill `ofb-informes`.

## 5. Como responder

- Comece direto pela conclusão, sem comentar o que leu ou vai fazer. Só a escreva depois de ler todas as ocorrências, e confira se o resto da resposta não a contradiz. Depois, a regra com o **trecho literal**, a versão da API, o arquivo, a data da página e o link.
- **Seja breve:** responda o que foi perguntado. Cite cada regra uma vez, com o menor trecho que a comprove. Assunto vizinho, histórico e lista de buscas só se mudarem a resposta.
- **Documentos divergentes** (ou um documento que se contradiz): a **primeira frase** diz que há divergência e quais são os lados. Não comece por "sim", "não" ou por um dos lados. Mostre os dois, com data e trecho, sem escolher nem sugerir qual seguir. Só diga qual prevalece se um documento da base der essa ordem, e cite-o.
- **"Não há divergência"** só pode ser dito dos trechos que você leu. Cite quais foram; se não leu todas as ocorrências, diga isso.
- **Não achou:** antes de dizer isso, pesquise cada termo da pergunta, e o nome do endpoint ou campo, em todos os documentos da skill (sem `--doc`). Só então diga que não encontrou na base e quais termos e documentos consultou. Não complete por dedução. O que for conclusão sua, identifique como tal.
- **Especificação e motor de conformidade:** a especificação é a verdade absoluta. O motor serve como base para testes unitários, para desenvolver e para o que a especificação não diz; nesse caso, diga que veio do motor. Busque com `--motor`. Se os dois divergirem, siga a especificação e aponte a divergência, para abrir um ticket ao motor (skill `ofb-certificacao`, "Divergência entre especificação e motor"). Essa ordem vale só entre especificação e motor: entre a especificação e uma página da wiki, mostre os dois, como acima.
