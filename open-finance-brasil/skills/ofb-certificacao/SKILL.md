---
name: ofb-certificacao
description: "Guia para achar, na documentação oficial, tudo sobre certificação de conformidade no Open Finance Brasil: motor de conformidade funcional (test plan, log público), certificação de segurança OIDF (FAPI OP, DCR, RP, CIBA, FIDO Server), tipos (completa, simplificada, automática de Dados Abertos, não certificação), pedido de certificado no Service Desk, prazos, validade, recertificação, custos, status PASS, CONDITIONAL PASS, IN REVISION, Self-Certified e Rejected, marcos de maturidade e configuração do motor CIBA (alias, description, client1, client2, backchannel_client_notification_endpoint). Use para planejar, executar, submeter ou renovar certificações, saber se uma versão pode ir ao Diretório e montar o ticket quando o motor diverge da especificação. NÃO cobre o perfil FAPI-BR/CIBA e certificados digitais (ofb-seguranca), testes em produção da FVP (ofb-monitoramento) nem cadastro no Diretório (ofb-operacao)."
---

# Certificação de conformidade: como encontrar na documentação

> **Esta skill é um guia, não uma fonte.** Ela não traz regras, prazos, valores nem códigos. A resposta sai sempre do documento aberto agora em `conhecimento/`. Não responda de memória nem pelo resumo da busca.
> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.

## 1. Passo a passo

1. **Situe a pergunta**: qual certificação (funcional ou de segurança), qual API e versão, qual papel da instituição e em que etapa (planejar, configurar, executar, submeter ou renovar). Se a pessoa usa outra versão, veja a seção 4.
2. **Escolha na seção 2** a linha do assunto: os documentos e os termos.
3. **Pesquise tudo em um comando só**, com todos os documentos e termos da linha, mais os que a pergunta trouxer:
   `python3 "<raiz>/scripts/ocorrencias.py" ofb-certificacao "termo" "outro termo" --doc "Documento A; Documento B"`
   Ele traz cada ocorrência exata, com o título e a versão, a data, o link, a seção e a linha. Não precisa abrir o mapa antes.
4. **Leia cada ocorrência.** Abra o arquivo só se o trecho estiver cortado ou depender do que vem em volta, e leia apenas aquela seção, pela linha indicada. Se o comando listar linhas não mostradas que importam, repita só com aquele documento.
5. **Pare quando a regra estiver clara em todos os documentos da linha.** Não repita a mesma pesquisa com outra ferramenta. Se faltar algo, pesquise de novo sem `--doc`, que cobre todos os documentos da skill.
6. **Compare a especificação com a página da wiki**, e cada documento com ele mesmo, antes de concluir. Uma regra pode estar em mais de um lugar, com condições diferentes.
7. **Responda** como na seção 5.

## 2. Onde procurar

Os nomes são títulos de documentos do mapa, inteiros ou em parte, sem a versão.

| Assunto | Documento | Termos para a busca |
|---|---|---|
| Que tipo de certificação se aplica | Diretrizes Gerais de Certificação de Conformidade | `simplificada`, `completa`, `não certificação` |
| Como executar e submeter, passo a passo | Guia de Certificação de Conformidade | `submissão`, `test plan`, `log` |
| Requisitos técnicos do teste | Diretrizes Técnicas de Certificação de Conformidade | `testes`, nome da API |
| Validade e recertificação | Guia de Certificação de Conformidade; Diretrizes Gerais de Certificação de Conformidade | `validade`, `recertificação` |
| Prazo de análise e status do pedido | Diretrizes Gerais de Certificação de Conformidade; Guia de Certificação de Conformidade | `prazo`, nome do status |
| Custo | Guia de Certificação de Conformidade; FAQ - Testes e Homologação | `custo`, `OIDF` |
| Segurança: FAPI, DCR, RP, FIDO | Guia de Certificação de Conformidade | `FAPI`, `DCR`, `FIDO` |
| Marca, issuer, conglomerado, fornecedor | FAQ - Testes e Homologação; Diretrizes Gerais de Certificação de Conformidade | `marca`, `conglomerado` |
| Configuração do motor CIBA | Guia de uso do motor de conformidade CIBA | `alias`, `client1`, nome do campo |
| Marcos de maturidade do motor | Certificação; Ciclo de Vida | `marco`, `motor` |
| Dados Abertos: certificação automática | Diretrizes Gerais de Certificação de Conformidade | `automática`, `Dados Abertos` |
| O que um plano ou teste verifica | (seção "Motor de conformidade" do mapa) | `--motor`; nome do plano, do teste ou da classe |
| Uso do motor e do Mock Bank | (seção "Wiki do motor de conformidade" do mapa) | `--motor`; `Mock Bank` |

Assuntos vizinhos: testes em produção em `ofb-monitoramento`; publicação no Diretório em `ofb-operacao`; datas de motor estável e de recertificação em `ofb-informes`.

## 3. Como buscar

O comando do passo 3 procura termos exatos nos documentos da skill. Quando não souber o termo, use a busca por assunto, que mostra só os melhores trechos e não serve para concluir que algo não existe:

```bash
python3 "<raiz>/scripts/buscar.py" "recertificação validade" --em certificacao-de-conformidade
python3 "<raiz>/scripts/buscar.py" --motor "consents extends"
python3 "<raiz>/scripts/plano.py" "loans_test-plan_v2-7"
```

- Rode um comando por vez, sem `cd` e sem encadear com `;` ou `&&`: comandos encadeados podem ser barrados e custam uma nova tentativa.
- O mapa, `conhecimento/mapas/ofb-certificacao.md`, lista todos os documentos da skill com versões e seções. Consulte-o só para descobrir um documento, e pesquise nele em vez de ler tudo.

- No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` e `conhecimento/specs/`.
- Poucos termos por vez. Se não achar, tente um sinônimo, o nome em português ou o nome do campo.
- O FAQ e o guia têm datas diferentes. Compare antes de concluir.
- Teste do motor é código, e a classe do plano só lista outras classes. Abra com `plano.py`: o nome do plano traz os testes e o resumo de cada um; o nome do teste traz os passos, com os herdados, e o OpenAPI usado na validação; o nome de outra classe traz o código dela.
- O resumo diz a intenção do teste; o código, o que ele faz. Para afirmar o comportamento, abra o teste, e a classe da validação quando a pergunta depender dela.
- `conhecimento/motor/swagger/` é a cópia de OpenAPI do motor. A especificação oficial está em `conhecimento/openapi/`, e o `plano.py` mostra o arquivo da mesma versão e a ficha, quando existe. Ao responder o que uma validação do motor exige, confira na especificação cada campo citado, de uma vez, com `grep -n -E "campo1|campo2"` na ficha, e siga a seção 6. Só diga que uma regra não está na especificação depois de procurar o campo.
- A coleta do motor tem data e commit no começo de `conhecimento/motor/index.json`. Cite-os quando usar um teste.

## 4. Outra versão

O mapa e a busca mostram só o vigente. Para versão anterior, use `--tudo` e diga na resposta que o conteúdo é histórico. Datas de entrada em vigor: skill `ofb-informes`.

## 5. Como responder

- Comece direto pela conclusão, sem comentar o que leu ou vai fazer. Só a escreva depois de ler todas as ocorrências, e confira se o resto da resposta não a contradiz. Depois, a regra com o **trecho literal**, a versão da API, o arquivo, a data da página e o link.
- **Seja breve:** responda o que foi perguntado. Cite cada regra uma vez, com o menor trecho que a comprove. Assunto vizinho, histórico e lista de buscas só se mudarem a resposta.
- **Documentos divergentes** (ou um documento que se contradiz): a **primeira frase** diz que há divergência e quais são os lados. Não comece por "sim", "não" ou por um dos lados. Mostre os dois, com data e trecho, sem escolher nem sugerir qual seguir. Só diga qual prevalece se um documento da base der essa ordem, e cite-o.
- **"Não há divergência"** só pode ser dito dos trechos que você leu. Cite quais foram; se não leu todas as ocorrências, diga isso.
- **Não achou:** antes de dizer isso, pesquise cada termo da pergunta, e o nome do endpoint ou campo, em todos os documentos da skill (sem `--doc`). Só então diga que não encontrou na base e quais termos e documentos consultou. Não complete por dedução. O que for conclusão sua, identifique como tal.
- **Especificação e motor de conformidade:** a especificação é a verdade absoluta. O motor serve como base para testes unitários, para desenvolver e para o que a especificação não diz; nesse caso, diga que veio do motor. Busque com `--motor`. Se os dois divergirem, siga a especificação e aponte a divergência, para abrir um ticket ao motor (skill `ofb-certificacao`, "Divergência entre especificação e motor"). Essa ordem vale só entre especificação e motor: entre a especificação e uma página da wiki, mostre os dois, como acima.

## 6. Divergência entre especificação e motor

1. **A especificação é a verdade absoluta.** Se o teste do motor disser outra coisa, vale a especificação.
2. **O motor é base** para criar testes unitários, para desenvolver e para o que a especificação não diz. Nesse último caso, diga que a informação veio do motor e cite o teste.
3. **Sempre aponte a divergência**, para que seja criado um ticket ao motor.

Procure com `plano.py` e em `conhecimento/motor/planos/`, `conhecimento/motor/testes/`, `conhecimento/motor/swagger/` e `conhecimento/motor/wiki/`. Compare a mesma versão da API nos dois lados; se o teste for de outra versão, diga isso em vez de tratar como divergência.

O que entregar, pronto para o ticket:

| Item | Conteúdo |
|---|---|
| Especificação | documento e versão, arquivo da base, URL e o trecho literal |
| Teste do motor | nome do teste e do plano, arquivo da base, URL, data da coleta e o trecho literal |
| Diferença | o que a especificação pede, o que o teste espera e em que situação os dois se separam |

Onde abrir e como a issue é classificada: `conhecimento/motor/wiki/GitLab-Issues-Guide.md` e os documentos "Diretrizes Gerais" e "Guia de Certificação" do mapa. Entregue o texto; quem abre o ticket é a pessoa.
