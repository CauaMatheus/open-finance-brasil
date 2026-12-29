---
name: ofb-seguranca
description: "Guia para achar, na documentação oficial, tudo sobre segurança do Open Finance Brasil: FAPI-BR (private_key_jwt, PAR, request_uri, PKCE, id_token criptografado, acr, access token, refresh token, x-fapi-interaction-id), DCR/DCM-BR (/register, software_statement, SSA, webhook_uris, scopes por role), CIBA-BR (bc-authorize, auth_req_id, login_hint, ping, poll), certificados BRCAC e BRSeal (Família AE, OCSP, LCR), mTLS, JWS, JWE, app-to-app e hybrid flow no Android. Use ao implementar ou depurar Authorization Server ou cliente, invalid_client, invalid_client_metadata, invalid_webhook_uris, BAD_SIGNATURE, access_denied, authorization_pending, erro de token, handshake ou well-known. NÃO use para a API Consents/Resources, permissions e regras de negócio do CIBA em dados (ofb-consentimento), passo a passo no Diretório (ofb-operacao) nem certificação OIDF e motor (ofb-certificacao)."
---

# Segurança do Open Finance Brasil: como encontrar na documentação

> **Esta skill é um guia, não uma fonte.** Ela não traz regras, prazos, valores nem códigos. A resposta sai sempre do documento aberto agora em `conhecimento/`. Não responda de memória nem pelo resumo da busca.
> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.

## 1. Passo a passo

1. **Situe a pergunta**: de que lado está o problema (Authorization Server ou cliente), qual perfil (FAPI, DCR, CIBA ou certificados) e em que etapa (registro, PAR, autorização, token ou recurso). Se a pessoa usa outra versão, veja a seção 4.
2. **Escolha na seção 2** a linha do assunto: os documentos e os termos.
3. **Pesquise tudo em um comando só**, com todos os documentos e termos da linha, mais os que a pergunta trouxer:
   `python3 "<raiz>/scripts/ocorrencias.py" ofb-seguranca "termo" "outro termo" --doc "Documento A; Documento B"`
   Ele traz cada ocorrência exata, com o título e a versão, a data, o link, a seção e a linha. Não precisa abrir o mapa antes.
4. **Leia cada ocorrência.** Abra o arquivo só se o trecho estiver cortado ou depender do que vem em volta, e leia apenas aquela seção, pela linha indicada. Se o comando listar linhas não mostradas que importam, repita só com aquele documento.
5. **Pare quando a regra estiver clara em todos os documentos da linha.** Não repita a mesma pesquisa com outra ferramenta. Se faltar algo, pesquise de novo sem `--doc`, que cobre todos os documentos da skill.
6. **Compare a especificação com a página da wiki**, e cada documento com ele mesmo, antes de concluir. Uma regra pode estar em mais de um lugar, com condições diferentes.
7. **Responda** como na seção 5.

## 2. Onde procurar

Os nomes são títulos de documentos do mapa, inteiros ou em parte, sem a versão.

| Assunto | Documento | Termos para a busca |
|---|---|---|
| Regras do servidor de autorização e do cliente | Open Finance Brasil Financial-grade API Security Profile | `servidor de autorização`, `cliente confidencial`, nome do parâmetro |
| PAR, request object, PKCE | Open Finance Brasil Financial-grade API Security Profile | `request_uri`, `pushed`, `PKCE` |
| Validade de access token e refresh token | Open Finance Brasil Financial-grade API Security Profile | `refresh_token`, `expires_in`, `rotação` |
| Token e status do consentimento | Open Finance Brasil Financial-grade API Security Profile | `consentimento`, `revogar` |
| id_token, claims, acr | Open Finance Brasil Financial-grade API Security Profile; Analise requisitos de criptografia ID_TOKEN | `id_token`, `acr`, `sub` |
| Assinatura e criptografia de mensagens | Open Finance Brasil Financial-grade API Security Profile; Assinaturas | `BAD_SIGNATURE`, `jti`, `kid`, `PS256`, `RSA-OAEP` |
| Cifras e TLS | Open Finance Brasil Financial-grade API Security Profile | `TLS`, `cipher` |
| Registro e alteração de cliente | Open Finance Brasil Dynamic Client Registration | `software_statement`, `registration`, `jwks_uri` |
| Escopos por papel regulatório | Open Finance Brasil Dynamic Client Registration | `scope`, `DADOS`, `PAGTO`, `CONTA` |
| URL do webhook no registro | Open Finance Brasil Dynamic Client Registration | `webhook_uris` |
| Comparação do DN do certificado | Open Finance Brasil Dynamic Client Registration; Padrão de Certificados Open Finance Brasil | `distinguishedNameMatch`, `tls_client_auth_subject_dn` |
| Protocolo CIBA | Open Finance Brasil Client Initiated Backchannel Authentication | `login_hint`, `auth_req_id`, `ping`, `user_code` |
| Como implementar o CIBA na receptora | Guia de Implementação CIBA; Jornada de Dados do Cliente com CIBA | `callback`, `polling`, `interval` |
| Regra de negócio do CIBA em dados | Requisito do Produto (PRD) - CIBA | `CIBA`, `prazo`, `notificação` |
| Emissão e campos de BRCAC e BRSeal | Padrão de Certificados Open Finance Brasil | `BRCAC`, `BRSEAL`, `UID`, `organizationIdentifier` |
| Troca de cadeia ou de autoridade certificadora | Padrão de Certificados Open Finance Brasil | `Família AE`, `coexistência`, `fase` |
| Revogação de certificado, OCSP e LCR | Diretrizes para validação de certificados digitais | `OCSP`, `LCR`, `fallback` |
| Retorno para o aplicativo | Redirecionamento App-to-App | `deep link`, `universal link` |
| request_uri consumido no Android | Solução de contorno de Hybrid flow; Open Finance Brasil Financial-grade API Security Profile | `Android`, `Chrome`, `uso único` |
| Erro no fluxo de autorização | Casos de Erro; Open Finance Brasil Financial-grade API Security Profile | código do erro |
| Passo a passo para quem recebe ou transmite | Guia do Usuário para | etapa do fluxo; confira a data da página |
| Estado e ciclo das versões de segurança | Ciclo de Vida (Segurança); Change log (Segurança) | nome do perfil |

Assuntos vizinhos: permissions e status do consentimento em `ofb-consentimento`; cadastro no Diretório e upload de certificado em `ofb-operacao`; certificação OIDF em `ofb-certificacao`; datas das fases em `ofb-informes`.

## 3. Como buscar

O comando do passo 3 procura termos exatos nos documentos da skill. Quando não souber o termo, use a busca por assunto, que mostra só os melhores trechos e não serve para concluir que algo não existe:

```bash
python3 "<raiz>/scripts/buscar.py" "request_uri uso único" --em seguranca
python3 "<raiz>/scripts/buscar.py" "invalid_webhook_uris" --em seguranca
```

- Rode um comando por vez, sem `cd` e sem encadear com `;` ou `&&`: comandos encadeados podem ser barrados e custam uma nova tentativa.
- O mapa, `conhecimento/mapas/ofb-seguranca.md`, lista todos os documentos da skill com versões e seções. Consulte-o só para descobrir um documento, e pesquise nele em vez de ler tudo.

- No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` e `conhecimento/specs/`.
- Poucos termos por vez. Se não achar, tente um sinônimo, o nome em português ou o nome do campo.
- FAPI, DCR e CIBA têm texto em português e em inglês no mapa. Se a frase em português for ambígua, compare com a outra e diga se divergirem.
- As regras são numeradas. Cite o número da seção e do item.
- Exemplos de payload podem estar defasados em relação ao texto normativo do mesmo documento. Confira o exemplo contra a regra e mostre os dois se divergirem.
- `conhecimento/seguranca-repo/` é uma cópia do repositório antigo de segurança. Use só para comparar com o histórico e diga que veio dele.

## 4. Outra versão

O mapa e a busca mostram só o vigente. Para versão anterior, use `--tudo` e diga na resposta que o conteúdo é histórico. Datas de entrada em vigor: skill `ofb-informes`.

## 5. Como responder

- Comece direto pela conclusão, sem comentar o que leu ou vai fazer. Só a escreva depois de ler todas as ocorrências, e confira se o resto da resposta não a contradiz. Depois, a regra com o **trecho literal**, a versão da API, o arquivo, a data da página e o link.
- **Seja breve:** responda o que foi perguntado. Cite cada regra uma vez, com o menor trecho que a comprove. Assunto vizinho, histórico e lista de buscas só se mudarem a resposta.
- **Documentos divergentes** (ou um documento que se contradiz): a **primeira frase** diz que há divergência e quais são os lados. Não comece por "sim", "não" ou por um dos lados. Mostre os dois, com data e trecho, sem escolher nem sugerir qual seguir. Só diga qual prevalece se um documento da base der essa ordem, e cite-o.
- **"Não há divergência"** só pode ser dito dos trechos que você leu. Cite quais foram; se não leu todas as ocorrências, diga isso.
- **Não achou:** antes de dizer isso, pesquise cada termo da pergunta, e o nome do endpoint ou campo, em todos os documentos da skill (sem `--doc`). Só então diga que não encontrou na base e quais termos e documentos consultou. Não complete por dedução. O que for conclusão sua, identifique como tal.
- **Especificação e motor de conformidade:** a especificação é a verdade absoluta. O motor serve como base para testes unitários, para desenvolver e para o que a especificação não diz; nesse caso, diga que veio do motor. Busque com `--motor`. Se os dois divergirem, siga a especificação e aponte a divergência, para abrir um ticket ao motor (skill `ofb-certificacao`, "Divergência entre especificação e motor"). Essa ordem vale só entre especificação e motor: entre a especificação e uma página da wiki, mostre os dois, como acima.
