# Certificados: BRCAC, BRSeal, transição e revogação

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo).
- Padrão 3.0: `conhecimento/docs/seg/v3.0-padrao-de-certificados/pt-padrao-de-certificados-open-finance-brasi.md` (2026-09-15). Os exemplos do capítulo 7 são informativos: "Em caso de conflito entre exemplo e requisito normativo, prevalece o requisito normativo" (§7).
- Validação 1.0.0: `conhecimento/docs/seg/padrao-de-certificados/v1.0.0-diretrizes-para-validacao-de-certific.md` (2026-05-19)
- Padrão anterior 2.1: `conhecimento/docs/hist/seg/v2.0-padrao-de-certificados/pt-padrao-de-certificados-open-finance-brasi.md` (2025-05-09), útil para reconhecer BRCAC antigos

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
| Fase | O que o §6 diz |
|---|---|
| 1 Preparação | Participantes preparam aplicações, trust stores e processos para reconhecer a Família AE; "podem ser realizados testes" com ela; certificados atualmente válidos continuam |
| 2 Coexistência | **Aceitar ambos** "enquanto estiverem válidos e admitidos"; não implementar validações que rejeitem "a nova cadeia ou certificados da Família AE que atendam a esta especificação" |
| 3 Exclusiva | Novas emissões e renovações em AE; anteriores ainda válidos "podem permanecer aceitos até o marco formalmente definido, quando aplicável" |

O cronograma distingue quatro marcos que podem não coincidir: início da emissão, início da aceitação obrigatória, fim da emissão antiga e fim da aceitação antiga. **As datas não estão na base.** Informes relacionados: 15/09/2026 (atualização do padrão BRCAC) e 16/11/2026 (renovação antecipada e transição), só títulos em `conhecimento/docs/geral/comunicados-eventos-tecnicos/repositorio-de-informes.md`.

BRSeal: até instrução específica, emitir e renovar em V5; não exigir Família SE nem V12 (§5.7.3.3).

## Aceitar um BRCAC (§5.7.2.6)
1. Família AE ou perfil anterior ainda admitido.
2. Válido e não revogado.
3. Tem `organizationIdentifier` e `UID`.
4. OrganizationId e Software Statement ID existem no Diretório e estão vinculados.
5. Chave pública ou certificado corresponde ao material registrado, quando aplicável.

Participantes "não deveriam depender de detalhes não normativos de formatação textual do Subject DN quando houver alternativa baseada nos atributos normalizados do certificado, na chave pública, na impressão digital do certificado ou em metadados do Diretório".

## Qual certificado em cada endpoint (§8.6)
| Endpoint | Certificado | mTLS |
|---|---|---|
| well-known, `jwks_uri` | EV ou BRCAC conforme a fase | não indicado |
| `authorization_endpoint` | EV | não indicado |
| token, userinfo, PAR, registration, revocation | BRCAC conforme a fase | Obrigatório |
| APIs de produtos | BRCAC conforme a fase | Obrigatório |
| /webhooks/* | BRCAC conforme a fase | Obrigatório |

- Certificado do lado servidor, no mesmo documento (3.0, 2026-09-15): a tabela do §8.6 traz "BRCAC conforme a fase aplicável" para `token_endpoint` e APIs, onde a 2.1 (2025-05-09, §8.4) trazia "ICP WEB SSL". O §5.7.1 diz que "o certificado servidor deve ser utilizado para autenticar o servidor", conforme o perfil ICP-Brasil aplicável, e o §5.7.2.1 diz que o BRCAC "não deve ser utilizado como BRSeal, certificado servidor ou certificado front-end". A base não diz qual prevalece.
- Certificados em conexões TLS ou mTLS "devem ser enviados com a cadeia intermediária necessária para validação" (§5.6).
- Front-end: EV (§5.7.4). Na comunicação bilateral com parceiros é autorizada uma PKI privada, em comum acordo, "desde que observados os requisitos deste perfil para os certificados segurança, o que inclui sua formatação, os algoritmos e os atributos estabelecidos" (§5.7.5).
- ACs integradas na 3.0: CertiSign, Serpro, Soluti, Valid (§8.7). A 2.1 também listava Serasa.

## Trocar de Autoridade Certificadora
Alterações no `subjectDN` "podem causar impactos no acesso do portador do certificado ao ecossistema, caso o participante não observe as instruções da RFC7592". O guia dá como exemplo a divergência de localidades e o uso de maiúsculas e minúsculas. Guia em `conhecimento/docs/hist/seg/v2.0-padrao-de-certificados/pt-padrao-de-certificados-open-finance-brasi.md` §8.5.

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
| Tema | Um trecho | Outro trecho |
|---|---|---|
| OID do `UID` | `0.9.2342.19200300.100.1.1` (§5.7.2.4 e §5.7.3.4) | `0.7.2342.19200300.100.1.1` (exemplo do §8.3.6 e tabela do §8.4) |
| `keyUsage` do BRSeal | `critical,digitalSignature`; `nonRepudiation` e `contentCommitment` "devem seguir o perfil ICP-Brasil aplicável" (§5.7.3.4) | `critical,digitalSignature,nonRepudiation` (exemplo do §7.2), como na 2.1 |

Para o exemplo do §7.2, o §7 dá a ordem: "prevalece o requisito normativo". Para o OID, que está no capítulo 8, a base não diz qual prevalece; na 2.1 (2025-05-09) a tabela equivalente (§9.6) traz `0.9.2342.19200300.100.1.1`.
