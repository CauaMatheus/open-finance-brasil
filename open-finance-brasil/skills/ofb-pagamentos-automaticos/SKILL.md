---
name: ofb-pagamentos-automaticos
description: "Guia para achar, na documentação oficial, tudo sobre a API automatic-payments do Open Finance Brasil: Pix Automático e Transferências Inteligentes (sweeping). Use para /recurring-consents, /pix/recurring-payments e /retry, recurringConfiguration (automatic, sweeping, vrp), firstPayment, paymentReference, localInstrument AUTO, periodicLimits, isRetryAccepted, tentativas intradia e extradia, edição (maximumVariableAmount, expirationDateTime), revogação (REVOGADO_USUARIO, REVOGADO_RECEBEDOR), cancelamento de recorrente, diferenças entre versões e erros como LIMITE_PERIODO_VALOR_EXCEDIDO, LIMITE_TENTATIVAS_EXCEDIDO, FORA_PRAZO_PERMITIDO, DETALHE_TENTATIVA_INVALIDO, TITULARIDADE_INCONSISTENTE. NÃO usar para Pix avulso, agendamento recorrente (schedule), QR Code, assinatura, idempotência ou webhook em geral (ofb-pagamentos), nem para vínculo de dispositivo/FIDO e Jornada Otimizada (ofb-jsr)."
---

# Pagamentos Automáticos (Pix Automático e Transferências Inteligentes): como encontrar na documentação

> **Esta skill é um guia, não uma fonte.** Ela não traz regras, prazos, valores nem códigos. A resposta sai sempre do documento aberto agora em `conhecimento/`. Não responda de memória nem pelo resumo da busca.
> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.

## 1. Passo a passo

1. **Situe a pergunta**: qual produto (Pix Automático ou Transferências Inteligentes), quem age (iniciadora, detentora ou recebedor) e em que momento (consentimento, primeiro pagamento, agendamento, liquidação, nova tentativa, edição ou cancelamento). Se a pessoa usa outra versão, veja a seção 4.
2. **Escolha na seção 2** a linha do assunto: os documentos e os termos.
3. **Pesquise tudo em um comando só**, com todos os documentos e termos da linha, mais os que a pergunta trouxer:
   `python3 "<raiz>/scripts/ocorrencias.py" ofb-pagamentos-automaticos "termo" "outro termo" --doc "Documento A; Documento B"`
   Ele traz cada ocorrência exata, com o título e a versão, a data, o link, a seção e a linha. Não precisa abrir o mapa antes.
4. **Leia cada ocorrência.** Abra o arquivo só se o trecho estiver cortado ou depender do que vem em volta, e leia apenas aquela seção, pela linha indicada. Se o comando listar linhas não mostradas que importam, repita só com aquele documento.
5. **Pare quando a regra estiver clara em todos os documentos da linha.** Não repita a mesma pesquisa com outra ferramenta. Se faltar algo, pesquise de novo sem `--doc`, que cobre todos os documentos da skill.
6. **Compare a especificação com a página da wiki**, e cada documento com ele mesmo, antes de concluir. Uma regra pode estar em mais de um lugar, com condições diferentes.
7. **Responda** como na seção 5.

## 2. Onde procurar

"Ficha" é a especificação da API em Markdown; o caminho está no início do mapa. Os outros nomes são títulos de documentos do mapa, inteiros ou em parte, sem a versão.

| Assunto | Documento | Termos para a busca |
|---|---|---|
| Endpoint, header, campo, enum | Ficha automatic-payments | nome do campo; `--spec` |
| Token e scope de cada endpoint | Ficha automatic-payments | `client_credentials`, `authorization_code` |
| Regras do Pix Automático, notificações, mensagens do SPI | Pix Automático; Ficha automatic-payments | `PACS.008`, `notificação`, `recebedor` |
| Regras de Transferências Inteligentes | Ficha automatic-payments; [SV] API - Pagamentos Automáticos | `sweeping`, `titularidade` |
| Estados do consentimento e do pagamento | Máquina de Estados | nome do estado |
| Valores e limites do consentimento | Ficha automatic-payments; Pix Automático | `fixedAmount`, `maximumVariableAmount`, `minimumVariableAmount`, `periodicLimits`, `totalAllowedAmount` |
| Quando agendar e referência do ciclo | Ficha automatic-payments; Pix Automático; Tentativas Intradia e Extradia | `paymentReference`, `referenceStartDate`, `antecedência` |
| Primeiro pagamento | Ficha automatic-payments; Pix Automático | `firstPayment` |
| Novas tentativas | Tentativas Intradia e Extradia; Ficha automatic-payments | `isRetryAccepted`, `retry`, `extradia` |
| Edição do consentimento | Edição do consentimento; Ficha automatic-payments | `edição`, `CAMPO_NAO_PERMITIDO` |
| Revogação e cancelamento | Ficha automatic-payments; Máquina de Estados | `REVOGADO_USUARIO`, `cancelamento` |
| Erro no POST ou PATCH e motivo de rejeição | Ficha automatic-payments | código do erro; veja a resposta do endpoint exato |
| Recurso criado em uma versão e consultado em outra | Adaptações para consultas de recursos | `versões` |
| Diferença entre versões | Changelog - [SV] Pagamentos Automáticos; Ficha automatic-payments | nome do campo |
| Assinatura, idempotência, polling e datas | Como Assinar o Payload; Idempotência; Recomendação Uso de Polling; Convenções de formatação e fuso horário | `x-idempotency-key`, `polling` |
| Notificação por webhook | Pagamentos automáticos - Webhook; Informações Gerais - Webhook | `recurring` |
| Dados e transferência na mesma jornada | Transferências Inteligentes - [JO] Jornada Otimizada | `journey` |
| SLA e limite de tráfego | Referência; Limites de tráfego; Timeout | `automatic-payments` |

Assuntos vizinhos: autorização com vínculo de dispositivo em `ofb-jsr`; telas em `ofb-experiencia-usuario`; certificação em `ofb-certificacao`; datas em `ofb-informes`.

## 3. Como buscar

O comando do passo 3 procura termos exatos nos documentos da skill. Quando não souber o termo, use a busca por assunto, que mostra só os melhores trechos e não serve para concluir que algo não existe:

```bash
python3 "<raiz>/scripts/buscar.py" "tentativa extradia endToEndId"
python3 "<raiz>/scripts/buscar.py" "edição consentimento" --em pagamentos-automaticos
```

- Rode um comando por vez, sem `cd` e sem encadear com `;` ou `&&`: comandos encadeados podem ser barrados e custam uma nova tentativa.
- O mapa, `conhecimento/mapas/ofb-pagamentos-automaticos.md`, lista todos os documentos da skill com versões e seções. Consulte-o só para descobrir um documento, e pesquise nele em vez de ler tudo.

- No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` e `conhecimento/specs/`.
- Poucos termos por vez. Se não achar, tente um sinônimo, o nome em português ou o nome do campo.
- Os dois produtos usam a mesma API. Em cada regra, confira se o texto fala de `automatic`, de `sweeping` ou dos dois.
- Se o mapa tiver uma pré-versão, a busca traz trechos das duas fichas. Confira de qual versão é o trecho.
- Se um tipo existir na ficha sem documentação de produto, diga isso em vez de deduzir a regra.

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
