# Execução dos testes: funcional e segurança

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Fonte, salvo indicação: `conhecimento/docs/cert/certificacao-de-conformidade/guia-de-certificacao-de-conformidade.md` (2024-08-14). O texto é anterior ao FAPI-BR 2.2.1; confira o perfil em `ofb-seguranca`.

## Ferramentas

| Ferramenta | Endereço | Acesso |
|---|---|---|
| Motor funcional (OFB) | `https://web.conformance.directory.openbankingbrasil.org.br` | administrador ou contato técnico no Diretório de sandbox |
| Motor de segurança (OIDF) | `https://www.certification.openid.net/` | conta Google ou GitLab |
| Sandbox do Diretório | `https://web.sandbox.directory.openbankingbrasil.org.br/` | cadastro separado do de produção |
| Release notes do motor funcional | `https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/home` | datas, breaking changes, "Test Plan List" |

O motor funcional fica disponível 24/7, sem limite de execuções.

## Certificações de segurança exigidas (tabela 2.2.2)

| Nome | Para quem | Emissor |
|---|---|---|
| BR-OF Adv. OP w/ Private Key, PAR (FAPI-BR v2) | transmissoras e detentoras | OIDF |
| BR-OF Adv. OP DCR (FAPI-BR v2) | transmissoras e detentoras | OIDF |
| [Accounts] BR-OF Adv. RP w/ Private Key, PAR (FAPI-BR v2) | receptoras (ou a de Payments) | OIDF |
| [Payments] BR-OF Adv. RP w/ Private Key, PAR (FAPI-BR v2) | iniciadoras; serve também a receptoras | OIDF |
| Certificação FIDO Server | detentoras com JSR | FIDO Alliance |

Se a solução FIDO em uso já é certificada (própria ou de mercado), não é preciso outra.

## Preparação

1. **TPP de testes**: pode ser uma de exemplo já cadastrada ou própria. São necessários dois clientes registrados por DCR. Os certificados da TPP são os que vão nos campos do motor.
2. **Exposição**: AS acessível pela internet, com acesso só para os certificados de teste.
3. **Massa de dados**: configurar os dados que os testes consultam; referência em `src/test/resources/jsonResponses` do repositório do motor.
4. **AS no sandbox**: cadastro não é obrigatório para testar; dá para informar o well-known direto no motor.

## Segurança OP: os dois planos

| Plano | Campos de seleção |
|---|---|
| `FAPI1-Advanced-Final: Authorization Server test` | Client Authentication Type; Request Object Method; FAPI Profile = `openbanking_brazil`; FAPI Response Mode |
| `FAPI1-Advanced-Final: Brazil Dynamic Client Registration Authorization server test` | Client Authentication Type; Request Object Method; FAPI Response Mode; seção Directory |

O guia sugere `by_value` em Request Object Method, a menos que o servidor suporte PAR. As certificações exigidas citam PAR.

## Campos do motor

| Campo | Conteúdo |
|---|---|
| Alias, Description | nome e descrição do plano |
| Publish | `No` deixa o resultado privado; para submeter, os resultados precisam ser públicos |
| DiscoveryUrl | well-known do AS |
| Client_id | do software statement criado no sandbox |
| Scope | ex. `openid accounts` |
| Jwks | chaves de assinatura do cliente (e de `private_key_jwt`) |
| Organisation_jwks | BRSEAL usado para assinar mensagens de pagamento; pode ser igual ao Jwks |
| Mtls.cert, Mtls.key, Mtls.ca | BRCAC, chave privada, e certificados Root CA e issuer CA do Diretório |
| ResourceUrl, consentUrl | endpoints testados |
| brazilCpf, BrazilCnpj | usados na criação do consentimento |
| Resource server / Authorization server organization id | necessários em pagamentos |
| Payment consent request JSON, Payment initiation request JSON | corpos usados nos testes com escopo `payments` |
| Directory API base | sandbox: `https://matls-api.sandbox.directory.openbankingbrasil.org.br/` |
| Directory keystore base | sandbox: `https://keystore.sandbox.directory.openbankingbrasil.org.br/` |

Os dados do teste, "incluindo chaves públicas e privadas dos certificados", ficam visíveis aos demais participantes. Quem certifica em ambiente produtivo "é responsável por revogar os certificados utilizados durante os testes" (2.2.1). O guia do motor CIBA (2026-08-13) diz: "Nunca utilize chaves de produção em ambiente de teste" (`conhecimento/docs/cert/certificacao-de-conformidade/guia-de-uso-do-motor-de-conformidade-ciba.md`).

## Pedido funcional

1. 100% no motor hospedado. 2. Log público. 3. Ticket com os resultados. 4. Link aprovado vai ao Diretório.

O processamento tem automação; se discordar do resultado, a orientação é **abrir novo ticket** (`conhecimento/docs/cert/certificacao-de-conformidade/diretrizes-gerais-de-certificacao-de-conform.md`).

Categorias do Service Desk (`conhecimento/docs/ops/service-desk-open-finance-brasil/anexos-listas.md`):

| Categoria | Subcategoria | 3º nível | SLA (dias úteis) |
|---|---|---|---|
| Solicitação de Certificados | Enviar Pedido de Certificado | Certificado | 3 |
| Solicitação de Certificados | Enviar Pedido de Certificado | Evidência de homologação no ambiente pix tester | 3 |
| Solicitação de Informações | Conformidade | Motor de Conformidade | 5 |
| Incidentes | Motor de Conformidade | Erro | 10 |
| Incidentes | Motor de Conformidade | Lentidão ou Degradação | 2 |
| Incidentes | Motor de Conformidade | Indisponibilidade | 1 |
| Solicitação de Acessos | Acompanhamento de Certificação | Concessão de Acesso | 5 |

## Pedido de segurança

Submissão no site da OIDF. Dúvidas do motor de segurança: `certificate@oidf.org`, segundo o guia. Pagamento direto à OIDF; intermediação pela Chicago Advisory é exceção, sujeita a análise, com prazo de pagamento de até 20 dias.

Exceção (2.3.3.1): para FAPI e DCR emitidas até 27/06/2022, "será considerado o prazo de expiração mais longo dentre as duas".

## Checagem antes de submeter

- [ ] Versão da API igual à que será publicada
- [ ] 100% nos obrigatórios e condicionais aplicáveis
- [ ] Execuções posteriores à última breaking change dos módulos afetados
- [ ] Logs públicos
- [ ] Certificação de segurança válida na data do go live
- [ ] Certificados de teste marcados para invalidação
