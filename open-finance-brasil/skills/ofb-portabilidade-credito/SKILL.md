---
name: ofb-portabilidade-credito
description: "Guia para achar, na documentação oficial, tudo sobre portabilidade de crédito no Open Finance Brasil: crédito pessoal sem consignação (API credit-portability) e consignado federal/SIAPE (payroll-credit-portability). Use para implementar, revisar ou depurar proponente ou credora: /portabilities, /portability-eligibility, /account-data, /payment, /cancel, /request-discharge, /registering-entity; estados RECEIVED, PENDING, ACCEPTED_SETTLEMENT_IN_PROGRESS, PAYMENT_ISSUE, AWAITING_CONTRACT_DISCHARGE; prazos, contraproposta e retenção, liquidação e estorno por STR, motivos de rejeição, erros PRAZO_ACIMA_LIMITE, SEM_EVIDENCIA_ASSINATURA, CONTRATO_NAO_ELEGIVEL, idempotência, JWS, cenários de teste, piloto e vigência. NÃO use para: API loans (ofb-dados-cliente), consentimento (ofb-consentimento), Pix, nem telas (ofb-experiencia-usuario)."
---

# Portabilidade de Crédito: como encontrar na documentação

> **Esta skill é um guia, não uma fonte.** Ela não traz regras, prazos, valores nem códigos. A resposta sai sempre do documento aberto agora em `conhecimento/`. Não responda de memória nem pelo resumo da busca.
> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.

## 1. Passo a passo

1. **Situe a pergunta**: qual produto (crédito pessoal sem consignação ou consignado federal), quem age (proponente ou credora), a versão e em que estado está o pedido. Se a pessoa usa outra versão, veja a seção 4.
2. **Escolha na seção 2** a linha do assunto: os documentos e os termos.
3. **Pesquise tudo em um comando só**, com todos os documentos e termos da linha, mais os que a pergunta trouxer:
   `python3 "<raiz>/scripts/ocorrencias.py" ofb-portabilidade-credito "termo" "outro termo" --doc "Documento A; Documento B"`
   Ele traz cada ocorrência exata, com o título e a versão, a data, o link, a seção e a linha. Não precisa abrir o mapa antes.
4. **Leia cada ocorrência.** Abra o arquivo só se o trecho estiver cortado ou depender do que vem em volta, e leia apenas aquela seção, pela linha indicada. Se o comando listar linhas não mostradas que importam, repita só com aquele documento.
5. **Pare quando a regra estiver clara em todos os documentos da linha.** Não repita a mesma pesquisa com outra ferramenta. Se faltar algo, pesquise de novo sem `--doc`, que cobre todos os documentos da skill.
6. **Compare a especificação com a página da wiki**, e cada documento com ele mesmo, antes de concluir. Uma regra pode estar em mais de um lugar, com condições diferentes.
7. **Responda** como na seção 5.

## 2. Onde procurar

"Ficha" é a especificação da API em Markdown; o caminho está no início do mapa. Os outros nomes são títulos de documentos do mapa, inteiros ou em parte, sem a versão.

| Assunto | Documento | Termos para a busca |
|---|---|---|
| Endpoint, campo, enum | Ficha credit-portability; Ficha payroll-credit-portability | nome do campo; `--spec` |
| Regras de negócio, participação, proposta | PRD - API Portabilidade de Crédito; PRD - CF | `credora`, `proponente`, `proposta` |
| Elegibilidade do contrato | PRD - API Portabilidade de Crédito; Ficha credit-portability; [PC] API - Crédito Pessoal sem Consignação | `elegível`, `isEligible`, `garantia` |
| Estados, transições e prazos | Máquina de Estados - API Portabilidade de Crédito; [PC] Portabilidade de Crédito - CF; Ficha <api> | nome do estado, `dia útil` |
| Contraproposta e retenção | PRD - API Portabilidade de Crédito; Máquina de Estados - API Portabilidade de Crédito; Aceite da contraproposta | `contraproposta`, `RETENCAO_DO_CLIENTE` |
| Liquidação, divergência de valor e estorno | PRD - API Portabilidade de Crédito; Máquina de Estados - API Portabilidade de Crédito; Efetivação da portabilidade | `STR0052`, `STR0010`, `PAYMENT_ISSUE` |
| Cancelamento | Cancelamento pelo cliente; Máquina de Estados - API Portabilidade de Crédito; Ficha <api> | `cancel`, `CANCELLED` |
| Desaverbação e averbadora (consignado) | PRD - CF; [PC] Portabilidade de Crédito - CF | `desaverbação`, `SouGov`, `AWAITING_CONTRACT_DISCHARGE` |
| Erros | Ficha credit-portability; Ficha payroll-credit-portability; Cenário | código do erro; veja a resposta do endpoint exato |
| Assinatura do payload | Como assinar o payload | `BAD_SIGNATURE`, `iss`, `jti` |
| Idempotência | Idempotência | `x-idempotency-key`, `ERRO_IDEMPOTENCIA` |
| Cenário de teste | Cenário de testes - API Portabilidade de Crédito; Cenários de teste - CF | nome do cenário ou do módulo |
| Dúvidas frequentes e situação do produto | [PC] API - Crédito Pessoal sem Consignação; [PC] API - Crédito Consignado Federal | `FAQ`, `suspensão` |
| Vigência, piloto e testes em produção | Portabilidade de Crédito sem Consignação; Piloto de Portabilidade de Crédito sem Consignação | `piloto`, `vigência` |
| Onboarding | Onboarding de Credora de Crédito; Onboarding de Proponente de Crédito | `onboarding` |
| Dados do contrato na API de empréstimos | Orientações - [DC] Operações de crédito; Changelog - [DC] Empréstimos | `portabilidade`, nome do campo |
| O que mudou | Changelog - API Portabilidade de Crédito; Changelog - PRD - CF | nome do campo |
| SLA e limite de tráfego | Referência; Limites de tráfego | `portabilit`, `credit-operations` |

Assuntos vizinhos: telas em `ofb-experiencia-usuario`; reporte de métricas em `ofb-pcm-mqd`; execução dos testes em `ofb-certificacao` e `ofb-monitoramento`; datas em `ofb-informes`.

## 3. Como buscar

O comando do passo 3 procura termos exatos nos documentos da skill. Quando não souber o termo, use a busca por assunto, que mostra só os melhores trechos e não serve para concluir que algo não existe:

```bash
python3 "<raiz>/scripts/buscar.py" "contraproposta dia útil" --em portabilidade
python3 "<raiz>/scripts/buscar.py" "statusReason" --spec
```

- Rode um comando por vez, sem `cd` e sem encadear com `;` ou `&&`: comandos encadeados podem ser barrados e custam uma nova tentativa.
- O mapa, `conhecimento/mapas/ofb-portabilidade-credito.md`, lista todos os documentos da skill com versões e seções. Consulte-o só para descobrir um documento, e pesquise nele em vez de ler tudo.

- No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` e `conhecimento/specs/`.
- Poucos termos por vez. Se não achar, tente um sinônimo, o nome em português ou o nome do campo.
- Os dois produtos têm documentos próprios. Não aplique a regra de um no outro: confira no documento do produto da pergunta. No mapa, os do consignado terminam em "CF".
- "Ficha <api>" é a ficha do produto da pergunta.
- Prazo e hora costumam aparecer no PRD, na máquina de estados e na ficha. Compare os três.
- O FAQ da página inicial e o PRD têm datas diferentes. Se não concordarem, mostre os dois.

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
