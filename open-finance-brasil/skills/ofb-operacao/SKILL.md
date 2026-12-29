---
name: ofb-operacao
description: "Guia para achar, na documentação oficial, tudo sobre operação no Open Finance Brasil: Diretório Central (papéis DADOS, CONTA, PAGTO, Authorisation Server, API Resources, software statement, SSA, upload de BRCAC/BRSEAL, Deprecation Date, Retirement Date, /participants, /organisations, token directory:software, matls-auth/matls-api), Service Desk SysAid (categorias, SLA, pausa, reabertura, N1/N2/N3, status, API de chamados, erro de acesso), aviso de indisponibilidade programada, incidente crítico e Sala de Crise, MISP, prevenção a fraudes, onboarding de ITP. Use para cadastrar ou descontinuar algo no Diretório, consultar participantes, abrir, atender ou calcular prazo de chamado, integrar com o Service Desk ou reagir a incidente. NÃO cobre padrão de certificados, DCR e FAPI (ofb-seguranca), motor e submissão (ofb-certificacao) nem FVP, consequências e metas de disponibilidade (ofb-monitoramento)."
---

# Operação do Open Finance (Diretório, Service Desk e incidentes): como encontrar na documentação

> **Esta skill é um guia, não uma fonte.** Ela não traz regras, prazos, valores nem códigos. A resposta sai sempre do documento aberto agora em `conhecimento/`. Não responda de memória nem pelo resumo da busca.
> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.

## 1. Passo a passo

1. **Situe a pergunta**: qual sistema (Diretório, Service Desk ou MISP), qual ambiente (sandbox ou produção), o papel da instituição e a ação que a pessoa quer fazer. Se a pessoa usa outra versão, veja a seção 4.
2. **Escolha na seção 2** a linha do assunto: os documentos e os termos.
3. **Pesquise tudo em um comando só**, com todos os documentos e termos da linha, mais os que a pergunta trouxer:
   `python3 "<raiz>/scripts/ocorrencias.py" ofb-operacao "termo" "outro termo" --doc "Documento A; Documento B"`
   Ele traz cada ocorrência exata, com o título e a versão, a data, o link, a seção e a linha. Não precisa abrir o mapa antes.
4. **Leia cada ocorrência.** Abra o arquivo só se o trecho estiver cortado ou depender do que vem em volta, e leia apenas aquela seção, pela linha indicada. Se o comando listar linhas não mostradas que importam, repita só com aquele documento.
5. **Pare quando a regra estiver clara em todos os documentos da linha.** Não repita a mesma pesquisa com outra ferramenta. Se faltar algo, pesquise de novo sem `--doc`, que cobre todos os documentos da skill.
6. **Compare a especificação com a página da wiki**, e cada documento com ele mesmo, antes de concluir. Uma regra pode estar em mais de um lugar, com condições diferentes.
7. **Responda** como na seção 5.

## 2. Onde procurar

"Ficha" é a especificação da API em Markdown; o caminho está no início do mapa. Os outros nomes são títulos de documentos do mapa, inteiros ou em parte, sem a versão.

| Assunto | Documento | Termos para a busca |
|---|---|---|
| Entrar no ecossistema | Como participar do Open Finance?; Regras e obrigações das instituições participantes | `adesão`, `cadastro` |
| Papéis regulatórios | Papéis regulatórios; Cadastrando reivindicações de autoridade | `DADOS`, `CONTA`, `PAGTO` |
| Usuários, contatos e administradores | Registrando um usuário no Diretório; Cadastrando contatos de notificação; Cadastrando administradores da organização | `contato`, `administrador` |
| Authorisation Server | Cadastrando um Authorisation Server; Ciclo de Vida de Authorization Server | `Authorisation Server`, nome do campo |
| Publicar uma API e a certificação dela | Cadastrando recursos de uma API | `API Resources`, `family type` |
| Descontinuar um servidor ou versão | Ciclo de Vida de Authorization Server | `Deprecation Date`, `Retirement Date` |
| Software Statement e SSA | Criando um Software Statements; Criando uma nova reivindicação de autoridade de software; Obtendo um Software Statements Assertion | `software statement`, `claims` |
| Certificados no Diretório | Criando certificados de transporte e assinatura em Sandbox; Carregando certificados emitidos por autoridade de certificação em Produção | `BRCAC`, `BRSEAL`, `CSR` |
| APIs do Diretório: token e consultas | Obtendo um token de acesso para as APIs do Diretório; Listando as organizações cadastradas; Listando os servidores de autorização; APIs do Diretório - Boas Práticas; Informações Técnicas - APIs do Diretório | `matls`, `directory:software` |
| Lista pública de participantes | Lista de Participantes; Ficha participants; APIs do Diretório - Boas Práticas | `participants`, `cache` |
| Abrir e acompanhar chamado | Abertura e Acompanhamento de Chamados; [Anexos] Listas | `categoria`, `status` |
| Atender um chamado | Guia de Atendimento de Chamados; [Anexos] Listas | nome do status |
| Prazo, pausa e reabertura | Modelo de Atendimento e Gestão de SLAs; [Anexos] Listas | `SLA`, `pausa`, `reabertura` |
| Processos atendidos pelo Service Desk | Processos do Ecossistema Atendidos pelo Service Desk | nome do processo |
| Integração com o Service Desk | Especificação API Service Desk; APIs Service Desk | nome do endpoint ou do campo |
| Acesso ao Service Desk | Visão Geral do Service Desk; Guia de Atendimento de Chamados; Especificação API Service Desk | código ou texto do erro, `acesso` |
| Avisar parada programada | Indisponibilidade Programada | `antecedência`, `notificação` |
| Incidente crítico | Plano de Resposta a Incidentes Críticos; Identificação do Incidente; Registro e Reporte do Incidente; Tratativa do Incidente Crítico | `Sala de Crise` |
| Incidente de segurança e MISP | Papéis e Responsabilidades; Definição de objetos a serem compartilhados; Meio alternativo para comunicação de incidentes | `TLP`, `Sharing Group` |
| Fraudes | Guia de Prevenção a Fraudes | `fraude`, nome do controle |
| Onboarding de ITP | FAQ Onboarding ITP; Onboarding de Iniciadores de Transações de Pagamentos | `onboarding` |
| Boas práticas de consumo e cache | Guia de Boas Práticas; APIs do Diretório - Boas Práticas | `cache` |

Assuntos vizinhos: conteúdo dos certificados e DCR em `ofb-seguranca`; submissão da certificação em `ofb-certificacao`; metas de atendimento de tickets em `ofb-monitoramento`; mudanças recentes em `ofb-informes`.

## 3. Como buscar

O comando do passo 3 procura termos exatos nos documentos da skill. Quando não souber o termo, use a busca por assunto, que mostra só os melhores trechos e não serve para concluir que algo não existe:

```bash
python3 "<raiz>/scripts/buscar.py" "software statement claims" --em diretorio
python3 "<raiz>/scripts/buscar.py" "SLA pausa" --em service-desk
```

- Rode um comando por vez, sem `cd` e sem encadear com `;` ou `&&`: comandos encadeados podem ser barrados e custam uma nova tentativa.
- O mapa, `conhecimento/mapas/ofb-operacao.md`, lista todos os documentos da skill com versões e seções. Consulte-o só para descobrir um documento, e pesquise nele em vez de ler tudo.

- No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` e `conhecimento/specs/`.
- Poucos termos por vez. Se não achar, tente um sinônimo, o nome em português ou o nome do campo.
- Guias do Diretório são passo a passo com telas. Abra a imagem em `conhecimento/assets/` quando o texto remeter a ela.
- Endereços e listas aparecem em mais de um guia e podem divergir. Para o endereço de uma API, abra o passo a passo de cada operação **e** a página de boas práticas, pesquise o domínio em todos e compare antes de responder.
- Contatos de sobreaviso: indique a página, para a pessoa ver o dado atual.
- Nunca peça nem envie chave privada, senha ou token.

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
