# Certificados: BRCAC, BRSeal, transição e revogação

Caminhos relativos à raiz do plugin.
- Padrão 3.0: `conhecimento/docs/seguranca/padrao-de-certificados/v3.0-padrao-de-certificados/pt-padrao-de-certificados-open-finance-brasil-3.0.md` (2026-09-15). Em conflito entre exemplo e requisito, vale o requisito (§7).
- Validação 1.0.0: `conhecimento/docs/seguranca/padrao-de-certificados/v1.0.0-diretrizes-para-validacao-de-certificados-digitais-no-open-fina.md` (2026-05-19)
- Padrão anterior 2.1: `conhecimento/docs/seguranca/padrao-de-certificados/historico-da-pagina-padrao-de-certificados/v2.0-padrao-de-certificados/pt-padrao-de-certificados-open-finance-brasil-2.1.md` (2025-05-09), útil para reconhecer BRCAC antigos

## Perfis
| | BRCAC (transporte) | BRSeal (assinatura) |
|---|---|---|
| Uso | mTLS e identificação da aplicação cliente | Assinatura JWS |
| Padrão atual | Família AE, com coexistência do anterior | Inalterado, cadeia **V5** |
| Cadeia no padrão 2.1 | V10 | V5 |
| `UID` | Software Statement ID | **OrganizationId** |
| `organizationIdentifier` (2.5.4.97) | OrganizationId | - |
| `serialNumber` (2.5.4.5) | CNPJ | - |
| `commonName` | FQDN ou Wildcard | Razão social |
| `keyUsage` | critical,digitalSignature,keyEncipherment | critical,digitalSignature (ver fim) |
| `extendedKeyUsage` | clientAuth | - |
| CNPJ do titular | `serialNumber` | otherName `2.16.76.1.3.3` |
| Chave e hash | RSA 2048, SHA-256 | RSA 2048, SHA-256 |

BRCAC e BRSeal são perfis do Open Finance, não tipos de certificado da ICP-Brasil (§5.2). BRSeal não pode ser usado como BRCAC, servidor ou front-end (§5.7.3.1).

## Transição do BRCAC (§6)
| Fase | O que fazer |
|---|---|
| 1 Preparação | Atualizar trust stores e testar Família AE; certificados atuais continuam |
| 2 Coexistência | **Aceitar ambos**; proibido implementar validação que rejeite a nova cadeia |
| 3 Exclusiva | Novas emissões e renovações em AE; antigos aceitos até o marco formal |

O cronograma distingue quatro marcos que podem não coincidir: início da emissão, início da aceitação obrigatória, fim da emissão antiga e fim da aceitação antiga. **As datas não estão na base.** Informes relacionados: 15/09/2026 (atualização do padrão BRCAC) e 16/11/2026 (renovação antecipada e transição), só títulos em `conhecimento/docs/comunicados-eventos-tecnicos/repositorio-de-informes.md`.

BRSeal: até instrução específica, emitir e renovar em V5; não exigir Família SE nem V12 (§5.7.3.3).

## Aceitar um BRCAC (§5.7.2.6)
1. Família AE ou perfil anterior ainda admitido.
2. Válido e não revogado.
3. Tem `organizationIdentifier` e `UID`.
4. OrganizationId e Software Statement ID existem no Diretório e estão vinculados.
5. Chave pública ou certificado corresponde ao material registrado, quando aplicável.

Não dependa da formatação textual do Subject DN. Extraia os atributos.

## Qual certificado em cada endpoint (§8.6)
| Endpoint | Certificado | mTLS |
|---|---|---|
| well-known, `jwks_uri` | EV ou BRCAC conforme a fase | não indicado |
| `authorization_endpoint` | EV | não indicado |
| token, userinfo, PAR, registration, revocation | BRCAC conforme a fase | Obrigatório |
| APIs de produtos | BRCAC conforme a fase | Obrigatório |
| /webhooks/* | BRCAC conforme a fase | Obrigatório |

- A tabela usa "BRCAC" também do lado servidor, onde a 2.1 dizia "ICP WEB SSL"; o §5.7.1 trata o certificado servidor à parte, sob o perfil ICP-Brasil aplicável. Na dúvida, siga o §5.7.1.
- Enviar sempre a cadeia intermediária (§5.6). Falta dela é causa típica de falha de handshake.
- Front-end: EV (§5.7.4). Parceiros bilaterais podem usar PKI privada em comum acordo (§5.7.5).
- ACs integradas na 3.0: CertiSign, Serpro, Soluti, Valid (§8.7). A 2.1 também listava Serasa.

## Trocar de Autoridade Certificadora
Mudar caixa, cidade ou razão social altera o `subjectDN` e pode bloquear o acesso se o cliente não fizer DCM. Guia em `conhecimento/docs/seguranca/padrao-de-certificados/historico-da-pagina-padrao-de-certificados/v2.0-padrao-de-certificados/pt-padrao-de-certificados-open-finance-brasil-2.1.md` §8.5.

## Revogação (validação 1.0.0)
Base regulatória citada: **IN BCB nº 720, de 2 de abril de 2026** (Manual de Segurança 5.0), itens 3.28 a 3.30 e 6.18, com vigência a partir de **3 de novembro de 2026**.

- Mecanismo primário à escolha (OCSP, LCR, encapsulado), mais um alternativo.
- Fallback preferencial: **LCR** com cópia local válida (§7).
- Sem LCR: OCSP Stapling + cache + soft-fail controlado.
- OCSP Stapling ou OCSP direto não podem ser a única solução.
- Soft-fail: janela limitada de, no mínimo, **1 hora**, com informação válida obtida antes (§8).
- Queda da AC **não isenta** o SLA das APIs.
- Método diferente: informar formalmente à governança e comprovar equivalência (§10).

Evidências a manter (§11): mecanismo primário; alternativo; parâmetros de atualização; TTL, expiração e descarte do cache; tolerância a falhas; testes do fallback; monitoramento e logs de incidentes.

## Pontos de atenção no texto da 3.0
| Tema | Texto | Exemplo | Conduta |
|---|---|---|---|
| OID do `UID` | `0.9.2342.19200300.100.1.1` (§5.7.2.4) | `0.7.2342...` em exemplo/tabela | Usar `0.9.2342.19200300.100.1.1` |
| `keyUsage` do BRSeal | `critical,digitalSignature`; `nonRepudiation` e `contentCommitment` seguem o perfil ICP-Brasil (§5.7.3.4) | `critical,digitalSignature,nonRepudiation` (§7.2), como na 2.1 | Não rejeitar por ter ou não `nonRepudiation` |
