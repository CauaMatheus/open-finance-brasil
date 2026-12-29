---
name: ofb-jsr
description: "Guia para achar, na documentação oficial, tudo sobre a Jornada sem Redirecionamento (JSR) e o vínculo de dispositivo do Open Finance Brasil, API enrollments, com FIDO2/passkey, e a Jornada Otimizada. Use para /enrollments, risk-signals, fido-registration-options, fido-registration, fido-sign-options, /consents/{consentId}/authorise e /recurring-consents/{recurringConsentId}/authorise, enrollmentId, nrp-consents, FIDO_FLOW, Pix por aproximação (x-bcb-nfc), sinais de risco, transactionLimit e dailyLimit do vínculo, origin e rp, erros ORIGEM_FIDO_INVALIDA, RP_INVALIDA, STATUS_VINCULO_INVALIDO, FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA, CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO, linkId. NÃO usar para o pagamento em si, erros de /pix/payments ou webhook (ofb-pagamentos), Pix Automático (ofb-pagamentos-automaticos), FAPI/CIBA/DCR (ofb-seguranca) ou permissions de dados (ofb-consentimento)."
---

# Jornada sem Redirecionamento (enrollments) e Jornada Otimizada: como encontrar na documentação

> **Esta skill é um guia, não uma fonte.** Ela não traz regras, prazos, valores nem códigos. A resposta sai sempre do documento aberto agora em `conhecimento/`. Não responda de memória nem pelo resumo da busca.
> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.

## 1. Passo a passo

1. **Abra o mapa**: `conhecimento/mapas/ofb-jsr.md`. Ele é gerado pelo script de atualização e traz a versão atual de cada API, os documentos vigentes, a data, o link e a linha de cada seção. Se for longo, pesquise nele o nome do documento em vez de ler tudo.
2. **Situe a pergunta**: quem age (iniciadora ou detentora), se é criação do vínculo, uso do vínculo para autorizar um pagamento, edição ou revogação, e qual o estado atual do vínculo. Se a pessoa usa outra versão, veja a seção 4.
3. **Escolha os documentos** pela tabela da seção 2 e abra-os na linha indicada pelo mapa.
4. **Procure o termo exato em todos os documentos da linha escolhida**, por pesquisa de texto no arquivo, e leia **cada ocorrência**, inclusive em tabelas, notas e anexos. A busca da base mostra só os melhores trechos; ela não serve para concluir que algo não existe.
5. **Compare a especificação com a página da wiki**, e cada documento com ele mesmo, antes de concluir. Uma regra pode estar em mais de um lugar, com condições diferentes.
6. **Responda** como na seção 5.

## 2. Onde procurar

"Ficha" é a especificação da API em Markdown; o caminho está no início do mapa. Os outros nomes são títulos de documentos do mapa, inteiros ou em parte, sem a versão.

| Assunto | Documento | Termos para a busca |
|---|---|---|
| Endpoint, header, campo, enum | Ficha enrollments | nome do campo; `--spec` |
| Token e scope de cada endpoint | Ficha enrollments | `client_credentials`, `authorization_code` |
| Estados do vínculo e prazo de cada um | Máquina de estados; Ficha enrollments | nome do estado |
| Sequência das chamadas | Diagrama de Sequência | `diagrama` |
| FIDO: registro e assinatura | Ficha enrollments; FAQ - JSR | `challenge`, `origin`, `rp`, `fidoAssertion` |
| Sinais de risco | Ficha enrollments; FAQ - JSR | `riskSignals`, `FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA` |
| Autorização do consentimento com o vínculo | Ficha enrollments; Diagrama de Sequência | `authorise`, `STATUS_CONSENTIMENTO_INVALIDO` |
| Erros | Ficha enrollments | código do erro; veja a resposta do endpoint exato |
| Limites do vínculo | Ficha enrollments; FAQ - JSR; Edição do vínculo de dispositivo | `transactionLimit`, `dailyLimit` |
| Edição do vínculo | Edição do vínculo de dispositivo; Ficha enrollments | `edição`, `PATCH` |
| Pix por aproximação | Ficha enrollments; FAQ - JSR | `x-bcb-nfc`, `NFC` |
| Múltiplas alçadas | FAQ - JSR; Ficha enrollments | `alçada`, `PARTIALLY_ACCEPTED` |
| O que o vínculo permite pagar | Ficha enrollments; FAQ - JSR | `PAYMENTS_INITIATE`, `RECURRING_PAYMENTS_INITIATE` |
| Jornada Otimizada, regras gerais | Orientações Gerais - [JO] Jornada Otimizada | `journey`, `linkId` |
| Jornada Otimizada com vínculo | Jornada sem Redirecionamento - [JO] Jornada Otimizada | `enrollment`, `consentimento` |
| Jornada Otimizada com Transferências Inteligentes | Transferências Inteligentes - [JO] Jornada Otimizada | `sweeping` |
| Assinatura e idempotência | Como Assinar o Payload; Idempotência | `x-idempotency-key`, `BAD_SIGNATURE` |
| Notificação de mudança do vínculo | Pagamentos sem redirecionamento - Webhook; Informações Gerais - Webhook | `enrollments`, `notificação` |
| Piloto | Piloto de Jornada | `piloto`; confira a versão citada na página |
| Diferença entre versões | Changelog - [SV] Vínculo de dispositivo | nome do campo |
| SLA e limite de tráfego | Referência; Limites de tráfego; Timeout | `enrollments` |

Assuntos vizinhos: o pagamento depois da autorização em `ofb-pagamentos` e `ofb-pagamentos-automaticos`; telas em `ofb-experiencia-usuario`; datas em `ofb-informes`.

## 3. Como buscar

```bash
python3 "<raiz>/scripts/buscar.py" "vínculo de dispositivo limite"
python3 "<raiz>/scripts/buscar.py" "fidoAssertion" --spec
python3 "<raiz>/scripts/buscar.py" "challenge" --em vinculo-de-dispositivo
grep -n "termo exato" "<raiz>/<arquivo do mapa>"
```

- No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` e `conhecimento/specs/`.
- Poucos termos por vez. Se não achar, tente um sinônimo, o nome em português ou o nome do campo.
- Os mesmos códigos aparecem em respostas de endpoints diferentes. Compare o enum e o texto da descrição: se não baterem, mostre os dois.
- "Vínculo", "dispositivo", "conta salva" e `enrollment` tratam do mesmo assunto em documentos diferentes.

## 4. Outra versão da API

O mapa e a busca mostram só o vigente. Para versão anterior, use `--tudo`, abra o arquivo da versão em `conhecimento/openapi/` e consulte o changelog. Diga na resposta que o conteúdo é histórico.

"Publicada" não quer dizer "obrigatória em produção". Datas de entrada em vigor e fim de convivência: skill `ofb-informes`.

## 5. Como responder

- Comece direto pela conclusão, sem comentar o que leu ou vai fazer. Só a escreva depois de ler todas as ocorrências, e confira se o resto da resposta não a contradiz. Depois, a regra com o **trecho literal**, a versão da API, o arquivo, a data da página e o link.
- **Documentos divergentes** (ou um documento que se contradiz): a **primeira frase** diz que há divergência e quais são os lados. Não comece por "sim", "não" ou por um dos lados. Mostre os dois, com data e trecho, sem escolher nem sugerir qual seguir. Só diga qual prevalece se um documento da base der essa ordem, e cite-o.
- **"Não há divergência"** só pode ser dito dos trechos que você leu. Cite quais foram; se não leu todas as ocorrências, diga isso.
- **Não achou:** diga que não encontrou na base e quais termos e documentos consultou. Não complete por dedução. O que for conclusão sua, identifique como tal.
- **Especificação e motor de conformidade:** a especificação é a verdade absoluta. O motor serve como base para testes unitários, para desenvolver e para o que a especificação não diz; nesse caso, diga que veio do motor. Busque com `--motor`. Se os dois divergirem, siga a especificação e aponte a divergência, para abrir um ticket ao motor (skill `ofb-certificacao`, "Divergência entre especificação e motor"). Essa ordem vale só entre especificação e motor: entre a especificação e uma página da wiki, mostre os dois, como acima.
