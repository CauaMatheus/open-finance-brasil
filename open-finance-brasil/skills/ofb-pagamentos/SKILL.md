---
name: ofb-pagamentos
description: "Guia para achar, na documentação oficial, tudo sobre Iniciação de Pagamentos Pix do Open Finance Brasil (API payments) e Webhook. Use para consentimento de pagamento e /pix/payments, PATCH de cancelamento, Pix imediato, agendado e recorrente (schedule), QR Code (QRES, QRDN, APES, APDN, payloadJWS, COB/COBV), Pix Saque/Troco (WITHDRAW, CHANGE), endToEndId, x-idempotency-key, assinatura JWS do payload (BAD_SIGNATURE, jti), polling, fuso, múltiplas alçadas (PARTIALLY_ACCEPTED), estados do pagamento (RCVD, PDNG, SCHD, ACSC, RJCT), rejectionReason, erros 422, convivência entre versões e notificações webhook (retentativas, webhook_uris). NÃO usar para Pix Automático e Transferências Inteligentes (ofb-pagamentos-automaticos), vínculo de dispositivo/FIDO (ofb-jsr), consentimento de compartilhamento de dados (ofb-consentimento) ou FAPI, certificados e DCR (ofb-seguranca)."
---

# Iniciação de Pagamentos (payments) e Webhook: como encontrar na documentação

> **Esta skill é um guia, não uma fonte.** Ela não traz regras, prazos, valores nem códigos. A resposta sai sempre do documento aberto agora em `conhecimento/`. Não responda de memória nem pelo resumo da busca.
> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.

## 1. Passo a passo

1. **Situe a pergunta**: quem age (iniciadora ou detentora), qual endpoint, qual versão da API e em que momento do fluxo (consentimento, pagamento, liquidação, cancelamento ou notificação). Se a pessoa usa outra versão, veja a seção 4.
2. **Escolha na seção 2** a linha do assunto: os documentos e os termos.
3. **Pesquise tudo em um comando só**, com todos os documentos e termos da linha, mais os que a pergunta trouxer:
   `python3 "<raiz>/scripts/ocorrencias.py" ofb-pagamentos "termo" "outro termo" --doc "Documento A; Documento B"`
   Ele traz cada ocorrência exata, com o título e a versão, a data, o link, a seção e a linha. Não precisa abrir o mapa antes.
4. **Leia cada ocorrência.** Abra o arquivo só se o trecho estiver cortado ou depender do que vem em volta, e leia apenas aquela seção, pela linha indicada. Se o comando listar linhas não mostradas que importam, repita só com aquele documento.
5. **Pare quando a regra estiver clara em todos os documentos da linha.** Não repita a mesma pesquisa com outra ferramenta. Se faltar algo, pesquise de novo sem `--doc`, que cobre todos os documentos da skill.
6. **Compare a especificação com a página da wiki**, e cada documento com ele mesmo, antes de concluir. Uma regra pode estar em mais de um lugar, com condições diferentes.
7. **Responda** como na seção 5.

## 2. Onde procurar

"Ficha" é a especificação da API em Markdown; o caminho está no início do mapa. Os outros nomes são títulos de documentos do mapa, sem a versão.

| Assunto | Documento | Termos para a busca |
|---|---|---|
| Endpoint, header, campo, tipo, enum, tamanho | Ficha | nome do campo; `--spec` |
| Regra de negócio e ordem das validações | Ficha | `validações`, `payments`; leia a descrição geral e a seção do endpoint |
| Token e scope de cada endpoint | Ficha | `controle de acesso`, `client_credentials`, `authorization_code` |
| O que a API cobre | Escopo da API de Pagamentos | `escopo`, nome do produto |
| Estados do consentimento e do pagamento, expiração | Máquina de Estados | nome do estado |
| Sequência das chamadas | Diagrama de Sequência | `diagrama`, `etapa` |
| Erro no POST ou PATCH | Ficha | código do erro; veja a resposta do endpoint exato |
| Motivo de rejeição | Ficha; Máquina de Estados | `rejectionReason`, código do motivo |
| Conferência da chave Pix | Validação de informações no DICT; Ficha | `DICT`, `síncrona`, `assíncrona` |
| Agendado e recorrente | Ficha; Máquina de Estados | `schedule`, `recorrentes`, `agendamento` |
| Cancelamento | Ficha; Máquina de Estados | `cancelamento`, `cancellation` |
| Múltiplas alçadas | Ficha; Máquina de Estados | `múltipla alçada`, `PARTIALLY_ACCEPTED` |
| QR Code, NFC, Saque e Troco | Liquidação de QR Codes; Ficha | `localInstrument`, `purpose`, `payloadJWS`, `COBV`, `saque`, `troco` |
| Assinatura do payload | Como Assinar o Payload | `BAD_SIGNATURE`, `jti`, `iat`, `aud` |
| Idempotência | Idempotência; Assinatura de Mensagem vs Idempotência | `x-idempotency-key`, `ERRO_IDEMPOTENCIA` |
| Polling | Recomendação Uso de Polling; Máquina de Estados | `polling` |
| Data, hora e fuso | Convenções de formatação e fuso horário; Ficha | `fuso`, `endToEndId`, nome do campo |
| Diferença entre versões | Changelog - [SV] Pagamentos | nome do campo; há um changelog para cada versão comparada |
| Recurso criado em uma versão e consultado em outra | Adaptações para Consultas de Recursos | `adaptações`, `versões` |
| Quando notificar por webhook, tentativas | Informações Gerais - Webhook; Pagamentos - Webhook; Ficha | `webhook`, `notificação`, `retentativa` |
| Cadastro da URL do webhook | Registro do Webhook; Versionamento - Webhook | `webhook_uris` |
| SLA, timeout e limite de tráfego | Referência; Limites de tráfego; Timeout | nome do endpoint, `TPS` |

Assuntos vizinhos: telas e textos da jornada em `ofb-experiencia-usuario`; vínculo de dispositivo em `ofb-jsr`; certificação e motor em `ofb-certificacao`; prazos e obrigatoriedade em `ofb-informes`.

## 3. Como buscar

O comando do passo 3 procura termos exatos nos documentos da skill. Quando não souber o termo, use a busca por assunto, que mostra só os melhores trechos e não serve para concluir que algo não existe:

```bash
python3 "<raiz>/scripts/buscar.py" "cancelamento pagamento agendado" -n 8
python3 "<raiz>/scripts/buscar.py" "rejectionReason" --spec
```

- Rode um comando por vez, sem `cd` e sem encadear com `;` ou `&&`: comandos encadeados podem ser barrados e custam uma nova tentativa.
- O mapa, `conhecimento/mapas/ofb-pagamentos.md`, lista todos os documentos da skill com versões e seções. Consulte-o só para descobrir um documento, e pesquise nele em vez de ler tudo.

- No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` e `conhecimento/specs/`.
- Poucos termos por vez. Se não achar, tente o sinônimo: detentora e "detentor de conta"; iniciadora e ITP; agendado e `schedule`; alçada e "aprovador"; nome em português e nome do campo.
- A ficha é grande: ache a linha pelo mapa ou por busca de texto e leia o trecho em volta, até o fim da lista ou da tabela.
- Um mesmo código pode aparecer no erro do endpoint, na rejeição do consentimento e na rejeição do pagamento. Confira em qual deles a pergunta se encaixa.
- Diagramas ficam em `conhecimento/assets/`. Abra a imagem quando o texto remeter a ela.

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
