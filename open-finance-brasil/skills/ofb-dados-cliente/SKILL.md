---
name: ofb-dados-cliente
description: "Guia para achar, na documentação oficial, tudo sobre as APIs [DC] de produto do Open Finance Brasil, com consentimento do cliente: customers (cadastro, paychecksBankLink), accounts (balances, reserved-balances, transactions, overdraft-limits, transactionId, contraparte), credit-cards-accounts (bills, limits, billForecastDate), loans, financings, invoice-financings, unarranged-accounts-overdraft (contracts, payments, CET, IPOC), investimentos (bank-fixed-incomes, credit-fixed-incomes, funds, treasure-titles, variable-incomes, brokerNoteId) e exchanges. Use para preencher, validar ou consumir campos, enums, filtros, erros STATUS_RESOURCE_*, limites operacionais e mudanças de versão. NÃO use para criar consentimento, permissions e Resources (ofb-consentimento), tokens e FAPI (ofb-seguranca) nem APIs sem consentimento como opendata-*, channels e exchange no singular (ofb-dados-abertos)."
---

# APIs de dados do cliente: como encontrar na documentação

> **Esta skill é um guia, não uma fonte.** Ela não traz regras, prazos, valores nem códigos. A resposta sai sempre do documento aberto agora em `conhecimento/`. Não responda de memória nem pelo resumo da busca.
> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.

## 1. Passo a passo

1. **Situe a pergunta**: qual API de produto, qual endpoint, quem pergunta (transmissora que preenche ou receptora que consome) e se o cliente é pessoa física ou jurídica. Se a pessoa usa outra versão, veja a seção 4.
2. **Escolha na seção 2** a linha do assunto: os documentos e os termos.
3. **Pesquise tudo em um comando só**, com todos os documentos e termos da linha, mais os que a pergunta trouxer:
   `python3 "<raiz>/scripts/ocorrencias.py" ofb-dados-cliente "termo" "outro termo" --doc "Documento A; Documento B"`
   Ele traz cada ocorrência exata, com o título e a versão, a data, o link, a seção e a linha. Não precisa abrir o mapa antes.
4. **Leia cada ocorrência.** Abra o arquivo só se o trecho estiver cortado ou depender do que vem em volta, e leia apenas aquela seção, pela linha indicada. Se o comando listar linhas não mostradas que importam, repita só com aquele documento.
5. **Pare quando a regra estiver clara em todos os documentos da linha.** Não repita a mesma pesquisa com outra ferramenta. Se faltar algo, pesquise de novo sem `--doc`, que cobre todos os documentos da skill.
6. **Compare a especificação com a página da wiki**, e cada documento com ele mesmo, antes de concluir. Uma regra pode estar em mais de um lugar, com condições diferentes.
7. **Responda** como na seção 5.

## 2. Onde procurar

"Ficha" é a especificação da API em Markdown; o caminho está no início do mapa. Os outros nomes são títulos de documentos do mapa, inteiros ou em parte, sem a versão.

| Assunto | Documento | Termos para a busca |
|---|---|---|
| Campo, enum, tamanho, obrigatoriedade condicional | Ficha <api> | nome do campo, `[Restrição]`; `--spec` |
| Filtros, período padrão e paginação | Ficha <api>; Paginação | `fromTransactionDate`, `fromBookingDate`, `transactions-current`, `pagination-key` |
| Cadastro PF e PJ, portabilidade de salário | Orientações - [DC] Dados Cadastrais; Ficha customers | `paychecksBankLink`, `portabilitiesReceived` |
| Contas: transações, contraparte, imutabilidade, reservas | Orientações - [DC] Contas; Ficha accounts | `transactionId`, `reserved-balances`, `partie` |
| Contas: escopo e regra de negócio | (PRD) - API de Contas | `encerrada`, `escopo` |
| Cartão: faturas, limites, transações | Orientações - [DC] Cartão de Crédito; (PRD) - API de Cartão de Crédito; Ficha credit-cards | `billId`, `billForecastDate`, `limits` |
| Crédito: contratos, parcelas, taxas, garantias | Orientações - [DC] Operações de crédito; Ficha loans; Ficha financings; Ficha invoice-financings; Ficha unarranged-accounts-overdraft | `CET`, `ipocCode`, nome do campo |
| Investimentos: status e movimentações | Orientações - [DC] Investimentos; Ficha funds; Ficha bank-fixed-incomes; Ficha credit-fixed-incomes; Ficha treasure-titles; Ficha variable-incomes | `transactionType`, `investmentId`, `brokerNoteId` |
| Câmbio do cliente | Orientações - [DC] Câmbio; Ficha exchanges | `operationId`, `evento` |
| Recurso indisponível ou bloqueado | Ficha <api>; orientações da família | `STATUS_RESOURCE_UNAVAILABLE`, `bloqueio` |
| Produto encerrado | Orientações da família; Ficha <api> | `encerrado`, `encerramento` |
| Atualização dos dados em relação aos canais | Dados Cadastrais e Transacionais - DC | `tempestividade`, `canais eletrônicos` |
| Limite de chamadas por mês | Limites operacionais; Referência | nome do endpoint |
| Limite de tráfego e SLA | Limites de tráfego; Referência; Desempenho | nome do endpoint |
| Campo sem informação, nulo, NA | Obrigatoriedade de Campos; Ficha <api> | `null`, `NA` |
| Datas, percentuais e valores | Tipos de Dados Comuns; Ficha <api> | nome do tipo |
| Erros já conhecidos | Problemas conhecidos | `BCLOG`, nome do campo; confira se a ficha atual já incorporou |
| Diferença entre versões | Changelog - [DC] | nome da API |

Assuntos vizinhos: status em `GET /resources` e permissions em `ofb-consentimento`; versão pública do mesmo produto em `ofb-dados-abertos`; apuração de limites em `ofb-monitoramento`.

## 3. Como buscar

O comando do passo 3 procura termos exatos nos documentos da skill. Quando não souber o termo, use a busca por assunto, que mostra só os melhores trechos e não serve para concluir que algo não existe:

```bash
python3 "<raiz>/scripts/buscar.py" "portabilitiesReceived" --em dados-cadastrais
python3 "<raiz>/scripts/buscar.py" "billForecastDate" --spec
```

- Rode um comando por vez, sem `cd` e sem encadear com `;` ou `&&`: comandos encadeados podem ser barrados e custam uma nova tentativa.
- O mapa, `conhecimento/mapas/ofb-dados-cliente.md`, lista todos os documentos da skill com versões e seções. Consulte-o só para descobrir um documento, e pesquise nele em vez de ler tudo.

- No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` e `conhecimento/specs/`.
- Poucos termos por vez. Se não achar, tente um sinônimo, o nome em português ou o nome do campo.
- "Ficha <api>" é a ficha da API da pergunta, com o nome que aparece no mapa. O nome da ficha pode ser diferente do caminho da URL.
- Muitas obrigatoriedades estão só na descrição do campo. Leia a descrição inteira, não apenas a coluna de obrigatório.
- O mesmo nome de campo muda de regra entre APIs. Confira na ficha da API certa.
- Para regra de campo, confira também as orientações da família e os problemas conhecidos, com as datas.

## 4. Outra versão da API

O mapa e a busca mostram só o vigente. Para versão anterior, use `--tudo`, abra o arquivo da versão em `conhecimento/openapi/` e consulte o changelog. Diga na resposta que o conteúdo é histórico.

"Publicada" não quer dizer "obrigatória em produção". Datas de entrada em vigor e fim de convivência: skill `ofb-informes`.

## 5. Como responder

- Comece direto pela conclusão, sem comentar o que leu ou vai fazer. Só a escreva depois de ler todas as ocorrências, e confira se o resto da resposta não a contradiz. Depois, a regra com o **trecho literal**, a versão da API, o arquivo, a data da página e o link.
- **Seja breve:** responda o que foi perguntado. Cite cada regra uma vez, com o menor trecho que a comprove. Assunto vizinho, histórico e lista de buscas só se mudarem a resposta.
- **Documentos divergentes** (ou um documento que se contradiz): a **primeira frase** diz que há divergência e quais são os lados. Não comece por "sim", "não" ou por um dos lados. Mostre os dois, com data e trecho, sem escolher nem sugerir qual seguir. Só diga qual prevalece se um documento da base der essa ordem, e cite-o.
- **"Não há divergência"** só pode ser dito dos trechos que você leu. Cite quais foram; se não leu todas as ocorrências, diga isso.
- **Não achou:** antes de dizer isso, pesquise cada termo da pergunta, e o nome do endpoint ou campo, em todos os documentos da skill (sem `--doc`). Só então diga que não encontrou na base e quais termos e documentos consultou. Não complete por dedução. O que for conclusão sua, identifique como tal.
- **Especificação e motor de conformidade:** a especificação é a verdade absoluta. O motor serve como base para testes unitários, para desenvolver e para o que a especificação não diz; nesse caso, diga que veio do motor. Busque com `--motor`. Se os dois divergirem, siga a especificação e aponte a divergência, para abrir um ticket ao motor (skill `ofb-certificacao`, "Divergência entre especificação e motor"). Essa ordem vale só entre especificação e motor: entre a especificação e uma página da wiki, mostre os dois, como acima.
