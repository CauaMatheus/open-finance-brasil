---
name: ofb-dados-abertos
description: "Guia para achar, na documentação oficial, tudo sobre as APIs [DA] do Open Finance Brasil, públicas e sem consentimento: opendata-accounts, creditcards, loans, financings, invoicefinancings, unarranged, acquiring-services, investments, exchange (online-rates, vet-values), pension, insurances, capitalization-bonds, channels (branches, banking-agents, electronic-channels, phone-channels, shared-automated-teller-machines), a antiga products-services, e as APIs comum/Discovery (/discovery, /status, /outages) e Admin (/admin, /metrics). Use para tarifas, distribuição de frequência (1_FAIXA a 4_FAIXA, mediana), serviceBundles, VET, MDR, IPs da Admin, campos regulatórios e CNPJ alfanumérico nessas APIs. NÃO use para dados do cliente com consentimento, como accounts, credit-cards-accounts, funds ou exchanges no plural (ofb-dados-cliente), nem para cálculo de SLA e relatórios (ofb-monitoramento, ofb-pcm-mqd)."
---

# Dados Abertos, API Comum e API Admin: como encontrar na documentação

> **Esta skill é um guia, não uma fonte.** Ela não traz regras, prazos, valores nem códigos. A resposta sai sempre do documento aberto agora em `conhecimento/`. Não responda de memória nem pelo resumo da busca.
> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.

## 1. Passo a passo

1. **Situe a pergunta**: qual API aberta, qual endpoint e se a dúvida é de preenchimento, de cálculo ou de disponibilidade. Se a pessoa usa outra versão, veja a seção 4.
2. **Escolha na seção 2** a linha do assunto: os documentos e os termos.
3. **Pesquise tudo em um comando só**, com todos os documentos e termos da linha, mais os que a pergunta trouxer:
   `python3 "<raiz>/scripts/ocorrencias.py" ofb-dados-abertos "termo" "outro termo" --doc "Documento A; Documento B"`
   Ele traz cada ocorrência exata, com o título e a versão, a data, o link, a seção e a linha. Não precisa abrir o mapa antes.
4. **Leia cada ocorrência.** Abra o arquivo só se o trecho estiver cortado ou depender do que vem em volta, e leia apenas aquela seção, pela linha indicada. Se o comando listar linhas não mostradas que importam, repita só com aquele documento.
5. **Pare quando a regra estiver clara em todos os documentos da linha.** Não repita a mesma pesquisa com outra ferramenta. Se faltar algo, pesquise de novo sem `--doc`, que cobre todos os documentos da skill.
6. **Compare a especificação com a página da wiki**, e cada documento com ele mesmo, antes de concluir. Uma regra pode estar em mais de um lugar, com condições diferentes.
7. **Responda** como na seção 5.

## 2. Onde procurar

"Ficha" é a especificação da API em Markdown; o caminho está no início do mapa. Os outros nomes são títulos de documentos do mapa, inteiros ou em parte, sem a versão.

| Assunto | Documento | Termos para a busca |
|---|---|---|
| Campo, enum, tamanho | Ficha <api> | nome do campo; `--spec` |
| Cálculo das faixas de tarifa, juros e VET | Dados Abertos - DA | `distribuição de frequência`, `mediana`, `faixa` |
| Tarifa isenta ou serviço não oferecido | Tabela verdade para envio de informações | `isento`, `tarifa` |
| Pacotes de serviço | Tabela verdade para envio de informações; Ficha opendata-accounts | `serviceBundles` |
| Canais de atendimento | Informações Gerais - Canais de Atendimento; Ficha channels | `branches`, `postCode`, `horário` |
| Investimentos: escopo e taxas | Orientações - [DA] Investimentos; Ficha investments; Dados Abertos - DA | `indexer`, `CDI` |
| Câmbio e VET | Informações Gerais - [DA] Câmbio; Ficha exchange | `vetAmount`, `online-rates` |
| Credenciamento, MDR | Informações Gerais - [DA] Credenciamento; Ficha acquiring-services | `MDR` |
| Seguros, previdência, capitalização | Informações Gerais - [DA] Seguros; Informações Gerais - [DA] Previdência; Informações Gerais - [DA] Títulos de Capitalização; Ficha <api> | nome do produto |
| Campo exigido por regulação | Campos Regulatórios - [DA] | nome do campo |
| Status do ambiente e parada programada | Informações Gerais - API Comum (Discovery); Ficha common; Indisponibilidade Programada | `SCHEDULED_OUTAGE`, `outages` |
| Métricas e IPs da Admin | Informações Gerais - API Admin; Ficha admin | `metrics`, `IP` |
| SLA, tráfego e limites | Referência; Limites de tráfego; Limites operacionais; Desempenho | `Dados Abertos` |
| Código de apoio para consumir as APIs | Disponibilização do código-fonte | `código-fonte` |
| API antiga de produtos e serviços | [DA] API - Produtos e Serviços; Ficha products-services | `products-services` |
| Diferença entre versões | Changelog - [DA]; Changelog - Comum (Discovery); Changelog - Admin | nome da API |

Assuntos vizinhos: o mesmo produto com consentimento em `ofb-dados-cliente`; apuração de disponibilidade em `ofb-monitoramento`; certificação automática em `ofb-certificacao`.

## 3. Como buscar

O comando do passo 3 procura termos exatos nos documentos da skill. Quando não souber o termo, use a busca por assunto, que mostra só os melhores trechos e não serve para concluir que algo não existe:

```bash
python3 "<raiz>/scripts/buscar.py" "serviceBundles poupança" --em dados-abertos
python3 "<raiz>/scripts/buscar.py" "vetAmount" --spec
```

- Rode um comando por vez, sem `cd` e sem encadear com `;` ou `&&`: comandos encadeados podem ser barrados e custam uma nova tentativa.
- O mapa, `conhecimento/mapas/ofb-dados-abertos.md`, lista todos os documentos da skill com versões e seções. Consulte-o só para descobrir um documento, e pesquise nele em vez de ler tudo.

- No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` e `conhecimento/specs/`.
- Poucos termos por vez. Se não achar, tente um sinônimo, o nome em português ou o nome do campo.
- "Ficha <api>" é a ficha da API da pergunta, com o nome que aparece no mapa.
- Dados Abertos e dados do cliente têm nomes parecidos e enums diferentes. Confira se abriu a ficha certa.
- Copie os literais da ficha, mesmo que pareçam irregulares.
- Alguns exemplos de cálculo são imagens. Se o texto remeter a uma que não está em `conhecimento/assets/`, dê o link da página.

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
