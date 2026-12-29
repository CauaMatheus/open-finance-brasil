---
name: ofb-monitoramento
description: "Guia para achar, na documentação oficial, tudo sobre monitoramento, requisitos não funcionais e testes em produção do Open Finance Brasil: tempo de resposta (percentil), disponibilidade, limite de tráfego (TPM, TPS), limites operacionais, pagination-key, timeout, /outages e indisponibilidade programada, itens monitorados, limiares e notas, IQD, taxa de conversão e efetivação, contestação, Relatório de Desconformidade, Plano de Adequação, ocorrência reiterada, FVP manual (ciclo aberto/restrito) e automática, waiver, Software Statements da FVP, ciclo de UX, piloto, onboarding, flag Homologacao, painéis QuickSight. Use para saber se uma métrica está conforme, responder ticket de gestão de consequência, tratar falha de FVP ou dimensionar APIs. NÃO use para como reportar à PCM ou instalar o MQD (ofb-pcm-mqd), certificação pré-produção (ofb-certificacao) ou regras de cada API."
---

# Monitoramento, requisitos não funcionais, FVP e testes em produção: como encontrar na documentação

> **Esta skill é um guia, não uma fonte.** Ela não traz regras, prazos, valores nem códigos. A resposta sai sempre do documento aberto agora em `conhecimento/`. Não responda de memória nem pelo resumo da busca.
> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.

## 1. Passo a passo

1. **Abra o mapa**: `conhecimento/mapas/ofb-monitoramento.md`. Ele é gerado pelo script de atualização e traz a versão atual de cada API, os documentos vigentes, a data, o link e a linha de cada seção. Se for longo, pesquise nele o nome do documento em vez de ler tudo.
2. **Situe a pergunta**: se é requisito técnico da API, apuração de item monitorado, ticket recebido ou teste em produção; e o papel da instituição. Se a pessoa usa outra versão, veja a seção 4.
3. **Escolha os documentos** pela tabela da seção 2 e abra-os na linha indicada pelo mapa.
4. **Procure o termo exato em todos os documentos da linha escolhida**, por pesquisa de texto no arquivo, e leia **cada ocorrência**, inclusive em tabelas, notas e anexos. A busca da base mostra só os melhores trechos; ela não serve para concluir que algo não existe.
5. **Compare a especificação com a página da wiki**, e cada documento com ele mesmo, antes de concluir. Uma regra pode estar em mais de um lugar, com condições diferentes.
6. **Responda** como na seção 5.

## 2. Onde procurar

Os nomes são títulos de documentos do mapa, inteiros ou em parte, sem a versão.

| Assunto | Documento | Termos para a busca |
|---|---|---|
| SLA, tráfego e limite de um endpoint | Referência | nome do endpoint |
| Tempo de resposta exigido e apurado | Desempenho; Tempo de resposta de APIs | `percentil`, `SLA` |
| Disponibilidade exigida e apurada | Disponibilidade; Disponibilidade das APIs | `disponibilidade`, `média móvel` |
| TPM e TPS | Limites de tráfego; Volume de requisições com status code | `TPM`, `TPS` |
| Limite de chamadas por mês, pagination-key | Limites operacionais; Referência | `pagination-key`, `limite operacional` |
| Timeout | Timeout | `timeout` |
| Parada programada | Indisponibilidade Programada; Informações Gerais - API Comum (Discovery) | `antecedência`, `outages` |
| Versões, marcos e modalidades | Acompanhamento de implementação de versões iniciais; Acompanhamento de versões implementadas; Cumprimento regulatório das modalidades; Retirada das versões antigas | `marco`, `versão` |
| Prazo de tickets | Metas de prazo máximo para atendimento de tickets | `tickets` |
| Reporte à PCM e ao MQD, como item apurado | Reporte de Informações | `reporte` |
| Qualidade de dados | Índice de Qualidade dos Dados (IQD) | `IQD` |
| Conversão e efetivação | Taxa de Conversão; Efetivação de Pagamento; Funil de Conversão; Funil de Efetivação | `conversão`, `denominador` |
| Tempo de autorização e efetivação | Tempo de Experiência de Autorização; Tempo de Experiência de Efetivação | `tempo` |
| Jornada do cliente | Experiência do cliente - Jornada do cliente; Ciclo de Monitoramento da Jornada UX; Gestão dos tickets de Não Conformidade | `não conformidade` |
| Contestar uma desconformidade | Análise da Desconformidade Apontada e Contestação | `contestação`, `prazo` |
| Relatório, plano e reiteração | Relatório de Situações de Desconformidade; Guia de preenchimento do Modelo de Plano de Adequação; Procedimento Operacional Padrão | `reiterada`, `plano de adequação` |
| Avaliação específica | Avaliação Específica / Diagnóstico; Taxa de Conversão | `avaliação específica` |
| FVP: ciclos e quem executa | O que é Ciclo de Monitoramento?; FVP Manual; Quem executa os testes? | `ciclo`, `restrito` |
| FVP: configuração de um plano | Planos e suas configurações; Pré-requisitos e configurações para execução; Planos de execução | nome do plano |
| FVP: falha, reexecução, contestação | Ciclo Aberto; Ciclo Restrito; Reexecução e Contestação; Erros comuns nos testes | `reexecução` |
| FVP: dispensa de teste | Solicitações de dispensas - Waiver | `waiver` |
| FVP automática | Tabela de testes; Escopos de testes e base teórica; Fluxo de tickets; Deleção de clients | nome do teste, `software statement` |
| Testes antes de publicar em produção | Diretrizes gerais dos testes em produção; Critérios de Onboarding; Critérios de Piloto; Critérios para novas versões | `onboarding`, `piloto` |
| Painéis e acesso | Painel Unificado de Produtos; Visão Geral Painel Consolidador; Modelo de Especificação do Painel | `QuickSight` |

Assuntos vizinhos: campos e envio do reporte em `ofb-pcm-mqd`; abertura de chamado e aviso de parada em `ofb-operacao`; requisitos de tela em `ofb-experiencia-usuario`; mudanças de regra em `ofb-informes`.

## 3. Como buscar

```bash
python3 "<raiz>/scripts/buscar.py" "disponibilidade média móvel"
python3 "<raiz>/scripts/buscar.py" "plano de adequação prazo" --em monitoramento-e-gestao
python3 "<raiz>/scripts/buscar.py" "pagination-key" --em requisitos-nao-funcionais
grep -n "termo exato" "<raiz>/<arquivo do mapa>"
```

- No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` e `conhecimento/specs/`.
- Poucos termos por vez. Se não achar, tente um sinônimo, o nome em português ou o nome do campo.
- O requisito técnico e o item monitorado têm páginas separadas e podem usar cálculos diferentes. Leia as duas e diga de qual veio cada número.
- Várias fórmulas são imagens e não aparecem na busca. Abra a imagem em `conhecimento/assets/`; se não estiver lá, dê o link da página.
- Confira exclusões, arredondamento e nível de apuração (marca, instituição ou conglomerado) na mesma página do limiar.
- Separe dias úteis de dias corridos, como no texto.

## 4. Outra versão

O mapa e a busca mostram só o vigente. Para versão anterior, use `--tudo` e diga na resposta que o conteúdo é histórico. Datas de entrada em vigor: skill `ofb-informes`.

## 5. Como responder

- Comece direto pela conclusão, sem comentar o que leu ou vai fazer. Só a escreva depois de ler todas as ocorrências, e confira se o resto da resposta não a contradiz. Depois, a regra com o **trecho literal**, a versão da API, o arquivo, a data da página e o link.
- **Documentos divergentes** (ou um documento que se contradiz): a **primeira frase** diz que há divergência e quais são os lados. Não comece por "sim", "não" ou por um dos lados. Mostre os dois, com data e trecho, sem escolher nem sugerir qual seguir. Só diga qual prevalece se um documento da base der essa ordem, e cite-o.
- **"Não há divergência"** só pode ser dito dos trechos que você leu. Cite quais foram; se não leu todas as ocorrências, diga isso.
- **Não achou:** diga que não encontrou na base e quais termos e documentos consultou. Não complete por dedução. O que for conclusão sua, identifique como tal.
- **Especificação e motor de conformidade:** a especificação é a verdade absoluta. O motor serve como base para testes unitários, para desenvolver e para o que a especificação não diz; nesse caso, diga que veio do motor. Busque com `--motor`. Se os dois divergirem, siga a especificação e aponte a divergência, para abrir um ticket ao motor (skill `ofb-certificacao`, "Divergência entre especificação e motor"). Essa ordem vale só entre especificação e motor: entre a especificação e uma página da wiki, mostre os dois, como acima.
