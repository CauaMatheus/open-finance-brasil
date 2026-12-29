---
name: ofb-consentimento
description: "Guia para achar, na documentação oficial, tudo sobre a API Consents e a API Resources do Open Finance Brasil (dados do cliente): POST /consents, GET e DELETE /consents/{consentId}, /extends, /extensions, GET /resources; permissions e agrupamentos, expirationDateTime, status AWAITING_AUTHORISATION, AUTHORISED, REJECTED, motivo de rejeição, renovação, revogação, múltiplas alçadas, PENDING_AUTHORISATION, polling e regras de negócio do CIBA em dados. Use ao criar, renovar, revogar ou depurar consentimento e em erros COMBINACAO_PERMISSOES_INCORRETA, SEM_PERMISSOES_FUNCIONAIS_RESTANTES, DATA_EXPIRACAO_INVALIDA, DEPENDE_MULTIPLA_ALCADA, CONSENT_MISSING_INFORMATION, RETRY_EXCEDIDO. NÃO use para FAPI, DCR, tokens e protocolo CIBA (ofb-seguranca), consentimento de pagamento (ofb-pagamentos, ofb-pagamentos-automaticos), APIs de produto (ofb-dados-cliente) nem telas (ofb-experiencia-usuario)."
---

# Consentimento e recursos (consents e resources): como encontrar na documentação

> **Esta skill é um guia, não uma fonte.** Ela não traz regras, prazos, valores nem códigos. A resposta sai sempre do documento aberto agora em `conhecimento/`. Não responda de memória nem pelo resumo da busca.
> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.

## 1. Passo a passo

1. **Situe a pergunta**: quem age (receptora ou transmissora), se o cliente é pessoa física ou jurídica, qual API (Consents ou Resources) e em que momento (criação, autorização, consulta, renovação ou revogação). Se a pessoa usa outra versão, veja a seção 4.
2. **Escolha na seção 2** a linha do assunto: os documentos e os termos.
3. **Pesquise tudo em um comando só**, com todos os documentos e termos da linha, mais os que a pergunta trouxer:
   `python3 "<raiz>/scripts/ocorrencias.py" ofb-consentimento "termo" "outro termo" --doc "Documento A; Documento B"`
   Ele traz cada ocorrência exata, com o título e a versão, a data, o link, a seção e a linha. Não precisa abrir o mapa antes.
4. **Leia cada ocorrência.** Abra o arquivo só se o trecho estiver cortado ou depender do que vem em volta, e leia apenas aquela seção, pela linha indicada. Se o comando listar linhas não mostradas que importam, repita só com aquele documento.
5. **Pare quando a regra estiver clara em todos os documentos da linha.** Não repita a mesma pesquisa com outra ferramenta. Se faltar algo, pesquise de novo sem `--doc`, que cobre todos os documentos da skill.
6. **Compare a especificação com a página da wiki**, e cada documento com ele mesmo, antes de concluir. Uma regra pode estar em mais de um lugar, com condições diferentes.
7. **Responda** como na seção 5.

## 2. Onde procurar

"Ficha" é a especificação da API em Markdown; o caminho está no início do mapa. Os outros nomes são títulos de documentos do mapa, inteiros ou em parte, sem a versão.

| Assunto | Documento | Termos para a busca |
|---|---|---|
| Endpoint, campo, enum, tamanho | Ficha consents; Ficha resources | nome do campo; `--spec` |
| Token e scope de cada endpoint | Ficha consents; Ficha resources | `client_credentials`, `authorization_code` |
| Agrupamento de permissions e produto não oferecido | Orientações - [DC] Consentimento; Ficha consents | `agrupamento`, nome da permission |
| Erro ao criar, consultar, renovar ou revogar | Ficha consents; Orientações - [DC] Consentimento | código do erro |
| Estados e motivos de rejeição do consentimento | Máquina de Estados – API Consentimento; Ficha consents | nome do estado, `rejection` |
| Prazo para o cliente autorizar | Ficha consents; Orientações - [DC] Consentimento; (PRD) - API de Consentimento; (PRD) - CIBA; Casos de Erro | `minutos`, `horas`, `AWAITING_AUTHORISATION` |
| Validade do consentimento | Ficha consents; (PRD) - API de Consentimento | `expirationDateTime`, `prazo indeterminado` |
| Renovação | (PRD) - API de Consentimento; Ficha consents | `renovação`, `extends`, `extensions` |
| Revogação | (PRD) - API de Consentimento; Ficha consents | `revogação`, `DELETE` |
| Pessoa jurídica e múltiplos aprovadores | (PRD) - API de Consentimento; (PRD) - API de Recursos; Ficha consents | `businessEntity`, `alçada`, `aprovador` |
| Estados do recurso | Orientações - [DC] Recursos; (PRD) - API de Recursos | nome do estado |
| Lista de recursos em preparo e polling | Orientações - [DC] Recursos; Ficha resources | `polling`, `RETRY_EXCEDIDO` |
| CIBA em dados: papéis, obrigatoriedade, notificação | (PRD) - CIBA; Workshop CIBA | `CIBA`, `obrigatório`, `CONSENT_MISSING_INFORMATION` |
| Sequência das chamadas | Diagrama de Sequencia da Jornada FAPI; Diagrama de Sequencia da Jornada CIBA | `diagrama` |
| Campo exigido por regulação | Campos regulatórios - [DC] | nome do campo |
| Diferença entre versões | Changelog - [DC] Consentimento; Changelog - [DC] Recursos | nome do campo |
| SLA e limite de tráfego | Referência; Limites de tráfego | `consents`, `resources` |

Assuntos vizinhos: protocolo CIBA e tokens em `ofb-seguranca`; telas em `ofb-experiencia-usuario`; dados de cada produto em `ofb-dados-cliente`; datas em `ofb-informes`.

## 3. Como buscar

O comando do passo 3 procura termos exatos nos documentos da skill. Quando não souber o termo, use a busca por assunto, que mostra só os melhores trechos e não serve para concluir que algo não existe:

```bash
python3 "<raiz>/scripts/buscar.py" "DEPENDE_MULTIPLA_ALCADA" --spec
python3 "<raiz>/scripts/buscar.py" "renovação múltiplas alçadas" --em consentimento
```

- Rode um comando por vez, sem `cd` e sem encadear com `;` ou `&&`: comandos encadeados podem ser barrados e custam uma nova tentativa.
- O mapa, `conhecimento/mapas/ofb-consentimento.md`, lista todos os documentos da skill com versões e seções. Consulte-o só para descobrir um documento, e pesquise nele em vez de ler tudo.

- No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` e `conhecimento/specs/`.
- Poucos termos por vez. Se não achar, tente um sinônimo, o nome em português ou o nome do campo.
- Regra de consentimento costuma estar em três lugares: ficha, Orientações e PRD. Leia os três antes de concluir; prazos e renovação são os casos em que isso mais importa.
- Copie as permissions da ficha, letra por letra, mesmo que pareçam ter erro de grafia.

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
