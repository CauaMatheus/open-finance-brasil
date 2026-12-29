---
name: ofb-pcm-mqd
description: "Guia para achar, na documentação oficial, tudo sobre a PCM (Plataforma de Coleta de Métricas) e o MQD (Motor de Qualidade de Dados) do Open Finance Brasil: o que reportar como CLIENT ou SERVER, /report-api, opendata, hybrid-flow, ciba, payments/status, consents/stock, credit-portabilities, /token da PCM, additionalInfo por API (dropReason, tokenId, paymentList, errorCodes, authorisationFlowIntent), pareamento por fapiInteractionId (PAIRED, UNPAIRED, SINGLE, PAIRED_INCONSISTENT, DISCARDED), SLA de envio, tickets de qualidade, descarte, MQD /ValidateResponse, serverOrgId, endpointName, IQD na origem, planilhas do Dashboard do Cidadão. Use ao implementar, depurar ou auditar reportes à PCM ou a instalação do mqd-client. NÃO use para limiares regulatórios, notas, FVP, requisitos não funcionais ou penalidades (ofb-monitoramento), nem para as regras das APIs reportadas (skill da própria API)."
---

# PCM, MQD e Dashboard do Cidadão: como encontrar na documentação

> **Esta skill é um guia, não uma fonte.** Ela não traz regras, prazos, valores nem códigos. A resposta sai sempre do documento aberto agora em `conhecimento/`. Não responda de memória nem pelo resumo da busca.
> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.

## 1. Passo a passo

1. **Situe a pergunta**: qual plataforma (PCM ou MQD), quem reporta (CLIENT ou SERVER), qual domínio (dados, pagamentos, consentimentos, CIBA, portabilidade, segurança) e se é envio, descarte, pareamento ou ticket. Se a pessoa usa outra versão, veja a seção 4.
2. **Escolha na seção 2** a linha do assunto: os documentos e os termos.
3. **Pesquise tudo em um comando só**, com todos os documentos e termos da linha, mais os que a pergunta trouxer:
   `python3 "<raiz>/scripts/ocorrencias.py" ofb-pcm-mqd "termo" "outro termo" --doc "Documento A; Documento B"`
   Ele traz cada ocorrência exata, com o título e a versão, a data, o link, a seção e a linha. Não precisa abrir o mapa antes.
4. **Leia cada ocorrência.** Abra o arquivo só se o trecho estiver cortado ou depender do que vem em volta, e leia apenas aquela seção, pela linha indicada. Se o comando listar linhas não mostradas que importam, repita só com aquele documento.
5. **Pare quando a regra estiver clara em todos os documentos da linha.** Não repita a mesma pesquisa com outra ferramenta. Se faltar algo, pesquise de novo sem `--doc`, que cobre todos os documentos da skill.
6. **Compare a especificação com a página da wiki**, e cada documento com ele mesmo, antes de concluir. Uma regra pode estar em mais de um lugar, com condições diferentes.
7. **Responda** como na seção 5.

## 2. Onde procurar

"Ficha" é a especificação da API em Markdown; o caminho está no início do mapa. Os outros nomes são títulos de documentos do mapa, inteiros ou em parte, sem a versão.

| Assunto | Documento | Termos para a busca |
|---|---|---|
| Integrar, autenticar, ambientes | Manual de Integração; Especificação Técnica; Ficha pcm | `token`, `mTLS`, `sandbox` |
| Endpoint aceito no reporte | Endpoints aceitos pela PCM | caminho do endpoint |
| Endpoint, campo e resposta da API da PCM | Ficha pcm; Informações Técnicas - [PCM] Telemetria | nome do campo; `--spec` |
| Visão geral dos campos | Visão Geral dos Campos da PCM; Reporte | nome do campo |
| Campos por domínio | Campos Obrigatórios e Opcionais | nome do campo, sigla do domínio |
| additionalInfo de dados | Regras de Obrigatoriedade (additionalInfo) - DC; Contas - Regras de Obrigatoriedade; Cartão de Crédito - Regras de Obrigatoriedade; Consentimento - Regras de Obrigatoriedade | nome do campo |
| additionalInfo de pagamentos | Iniciação de Pagamentos - Regras de Obrigatoriedade; Iniciação de Pagamentos Sem Redirecionamento - Regras de Obrigatoriedade; Pagamentos Automáticos - Regras de Obrigatoriedade | `paymentList`, `errorCodes` |
| Motivo de descarte | Regras de Descarte; Reportes Descartados; Troubleshooting - PCM | `DISCARDED`, mensagem de descarte |
| Validação e ticket de qualidade | Regras de Validação; Qualidade de Dados | nome do campo ou da regra |
| Quem reporta, papel de cada lado | Processamento; Regras de Validação; Campos Obrigatórios e Opcionais | `CLIENT`, `SERVER`, sigla do domínio |
| Pareamento | Processamento; Reporte, Processamento e Divergências; Reportes Não Pareados | `PAIRED`, `UNPAIRED`, `fapiInteractionId` |
| Prazo de envio | SLA de Envio de Reportes; SLA de Envio - Estados de Pagamento | `SLA` |
| Estados de pagamento | Dados Relativos aos Estados de Pagamento; Comportamento e Qualidade Pagamentos x Estados de Pagamento; Campos Obrigatórios e Opcionais - EP | nome do estado |
| Estoque de consentimentos | Estoque de Consentimentos Ativos | `estoque` |
| Abandono da jornada | Campo dropReason; Campos Obrigatórios e Opcionais - HF | `dropReason` |
| CIBA | Reportes CIBA na PCM; Campos Obrigatórios e Opcionais - CIBA | `ciba` |
| Portabilidade de crédito | Funcionalidade e Campos - PC; Campos Obrigatórios e Opcionais - PC | nome do campo |
| Token e registro (segurança) | Campos Obrigatórios e Opcionais - SG; Regras de Obrigatoriedade (additionalInfo) - SG | `tokenId` |
| Jornada Otimizada | Jornada Otimizada - DC; Jornada Otimizada - SV | `otimizada` |
| O que mudou e o que vem | Changelog Completo; Release Notes; Release Candidate; Calendário de releases | nome do campo, nome da release |
| MQD: instalar e configurar | MQD Manual de Instalação; MQD - Proxy reverso | nome da variável |
| MQD: erros | MQD Troubleshooting; FAQ - MQD | mensagem do erro |
| MQD: API e endpoints validados | MQD - Documentação da API; Tabela de endpoints validados | `ValidateResponse`, `endpointName` |
| Planilhas do Dashboard do Cidadão | Processo de coleta de dados de indicadores | `planilha`, `indicador` |

Assuntos vizinhos: limiar regulatório e nota de cada item em `ofb-monitoramento`; protocolo CIBA em `ofb-seguranca`; datas de release em `ofb-informes`.

## 3. Como buscar

O comando do passo 3 procura termos exatos nos documentos da skill. Quando não souber o termo, use a busca por assunto, que mostra só os melhores trechos e não serve para concluir que algo não existe:

```bash
python3 "<raiz>/scripts/buscar.py" "dropReason" --em plataforma-de-coleta-de-metricas
python3 "<raiz>/scripts/buscar.py" "ValidateResponse" --em motor-de-qualidade-de-dados
```

- Rode um comando por vez, sem `cd` e sem encadear com `;` ou `&&`: comandos encadeados podem ser barrados e custam uma nova tentativa.
- O mapa, `conhecimento/mapas/ofb-pcm-mqd.md`, lista todos os documentos da skill com versões e seções. Consulte-o só para descobrir um documento, e pesquise nele em vez de ler tudo.

- No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` e `conhecimento/specs/`.
- Poucos termos por vez. Se não achar, tente um sinônimo, o nome em português ou o nome do campo.
- As páginas se repetem por domínio, com uma sigla no fim do título: DC, DA, SV, EP, HF, CO, PC, SG e CIBA. Confira se abriu a do domínio certo.
- Um campo costuma ter três páginas: obrigatoriedade, validação e descarte. Para achar todas: `grep -rn "nomeDoCampo" "<raiz>/conhecimento/docs/pcm/"`.
- Desconsidere resultados em pasta de arquivo histórico, que ficam em `conhecimento/docs/hist/`.
- A regra pode depender da data de uma release. Confira o changelog.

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
