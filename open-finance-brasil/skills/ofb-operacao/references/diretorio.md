# Diretório Central: cadastros

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Quase tudo de 2025-05-03.

## Quem é quem

| Conceito | Representa | Onde |
|---|---|---|
| Organisation | pessoa jurídica participante | `conhecimento/docs/ops/guia-de-operacao-do-diretorio-ce/organizacao.md` |
| Organização filha | empresa do conglomerado; `Parent Organisation Reference ID` = CNPJ da mãe | `conhecimento/docs/ops/guia-de-operacao-do-diretorio-ce/organizacao.md` |
| Role claim | papel regulatório, autodeclarado e monitorado | `conhecimento/docs/ops/guia-de-operacao-do-diretorio-ce/papeis-regulatorios.md` |
| Authorisation Server | marca que provê dados ou conta | `conhecimento/docs/ops/guia-de-operacao-do-diretorio-ce/organizacoes-provedoras-de-dados-transmissor.md` |
| API Resource | API e versão publicada em um AS | `conhecimento/docs/ops/organizacoes-provedoras-de-dados/10.-cadastrando-recursos-de-uma-api.md` |
| Software Statement | aplicação consumidora | `conhecimento/docs/ops/organizacoes-consumidoras-de-dad/12.-criando-um-software-statements.md` |

Marca comum a várias empresas do grupo: um único AS, em uma das organizações. Filha sem marca própria presume-se atendida pela mãe.

## Usuários e contatos (`conhecimento/docs/ops/guia-de-operacao-do-diretorio-ce/usuarios-e-contatos-de-notificacao.md`, 2026-05-28)

- **Administrador**: gerencia todo o cadastro da organização.
- **Usuário de domínio**: primário acessa o Diretório e cadastra secundários; secundário não acessa.
- **Contato de notificação**: Negócio, Técnico, Cobrança, Incidente, Segurança, Monitoramento, Diretor de Open Finance.
- Função **PSDC** ou **SSDC** dá perfil N2 no Service Desk por acesso via Diretório.

## Papel regulatório (`conhecimento/docs/ops/papeis-regulatorios/03.-cadastrando-reivindicacoes-de-autoridade.md`)

Authority Domain Role Claims > New Role Claim. Campos: `Authority Name*` (Banco Central do Brasil), `Authorisation Domain Name*` (Open Finance Brasil), `Role*` (CONTA, DADOS, CCORR ou PAGTO), `Registration ID*` (`[ISPB]-OBB-[FUNÇÃO]`; ISPB = 8 primeiros dígitos do CNPJ).

## Authorisation Server (`conhecimento/docs/ops/organizacoes-provedoras-de-dados/09.-cadastrando-um-authorisation-server.md`)

| Campo | Obrig. | Regra |
|---|---|---|
| `Customer Friendly Server Name` | sim | marca exibida ao cliente, sem abreviação; até 40 caracteres |
| `OpenID Discovery Document URL` | sim | well-known |
| `Payload Signing Certificate URL` | sim | JWKS |
| `Customer Friendly Logo URL` | sim | SVG, mínimo 512px x 512px, sem sombra, até 1 mega |
| `Description` | sim | até 256 caracteres, sem links |
| `Developer Portal URL`, `Terms Of Service URL` | não | |
| `Notification Webhook Endpoint` | não | recebe eventos do Diretório |
| `Deprecation Date`, `Retirement Date`, `SupersededByAuthorisationServerId` | na descontinuação | ver abaixo |

**Certificação do AS** (Server Certifications > Add New Certification): ao menos uma Redirect (FAPI) e uma DCR. Campos: `Certification type`, `Certification type variant`, `Profile version`, `Certification payload` (URL do zip na OIDF), `Start date of certification` (dd/mm/yyyy, a mesma da tabela da OIDF).

### Descontinuação

| Campo | Para a transmissora/detentora | Para a receptora/iniciadora |
|---|---|---|
| `Deprecation Date` | início da descontinuação; informar com pelo menos 10 dias | limite para pedir novos consentimentos |
| `Retirement Date` | aposentadoria do servidor | limite para consultar consentimentos |
| `SupersededByAuthorisationServerId` | AS substituto; obrigatório só em substituição | para onde levar novos consentimentos |

As datas "devem ser informadas e acordadas com o regulador". Boa prática sugerida: `Deprecation Date` anterior a `Retirement Date` em pelo menos 1 mês (30 dias corridos), "a ser validada caso a caso junto ao regulador".

Migrar AS para outra instituição "não é recomendável" no patamar atual. Entre CNPJs do mesmo conglomerado, o pedido vai ao Banco Central, de preferência antes do fato gerador ou em no máximo 10 dias corridos. Migrar instância dentro do mesmo CNPJ mantém os consentimentos.

## API Resources (guia 10)

- Um registro por family type e versão; versão no formato major.minor.patch.
- `Certification URL` obrigatória a partir da Fase 2: `https://openbanking-brasil.github.io/conformance/submissions/functional/<family-type>/<version>/<file-name>.zip`.
- `API Discovery Endpoints`: URLs completas de cada endpoint. Em consents, uma entrada serve a GET e DELETE.
- Dados Abertos de investimentos, câmbio, credenciamento, previdência etc.: um family type **por endpoint**, ex. `opendata-investments_funds`, `opendata-exchange_online-rates`, `opendata-pension_risk-coverages`.
- Lista vigente de family types: `https://web.directory.openbankingbrasil.org.br/config/apiresources`.

## Software Statement (guias 12 a 14)

- Obrigatórios: `Version`, `Client Name`, `Client URL`, `Logo URL`, `Redirect URL`.
- Opcionais relevantes: `Policy URL`, `Terms of Service URL`, `API Webhook URL` (notificações de pagamento; opcional para iniciadoras), `software_origin_uris` (jornada com FIDO).
- **Certificação RP**: `Certification type`, `variant`, `Profile version`, `Certification payload`, `Start date`.
- **Claims** (guia 13): definem as funções regulatórias que serão inseridas no SSA; exigem o papel já cadastrado na organização.
- **SSA** (guia 14): JWT assinado pelo Diretório, usado no DCR.

## Certificados (guias 07 e 08)

| | Transporte | Assinatura |
|---|---|---|
| Nome | BRCAC | BRSEAL |
| Nível | software statement | organização |
| UID do subject | ID do software | Organisation ID |
| Opção em produção | `EXTERNAL BRCAC` | `BRSEAL EXTERNAL` (guia 08) ou EXTERNAL BRSEAL (página geral) |
| Opção em sandbox | `BRCAC_2022` (emitido pelo Diretório) | `BRSEAL` |

Formato, ACs credenciadas e atualizações de 2026 do padrão BRCAC: skill `ofb-seguranca`.
