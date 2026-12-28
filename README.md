# Open Finance Brasil para o Claude Code

Plugin que faz o Claude responder sobre regras e APIs do Open Finance Brasil com base na documentação oficial, citando a versão e a página de origem.

Inclui 14 skills, 6 agentes e uma cópia local da wiki da Área do Desenvolvedor e das especificações OpenAPI. Base coletada em **28/12/2026**.

## Instalação

**Você precisa de:** [Claude Code](https://code.claude.com/docs) com login feito, Git, Python 3 e cerca de 5 GB livres. O repositório é privado, então sua conta do GitHub precisa ter acesso a ele.

**1. Baixe o repositório** (cerca de 2,2 GB, quase tudo imagens):

```bash
git clone --depth 1 git@github.com:CauaMatheus/open-finance-brasil.git
```

**2. Entre na pasta:**

```bash
cd open-finance-brasil
```

**3. Registre o plugin:**

```bash
claude plugin marketplace add ./
```

**4. Instale:**

```bash
claude plugin install open-finance-brasil@ofb-local
```

**5. Confira.** O `open-finance-brasil` deve aparecer na lista:

```bash
claude plugin list
```

Abra uma nova sessão do Claude Code para usar. Mantenha a pasta clonada no lugar: o registro aponta para ela.

### Só experimentar, sem instalar

Dentro da pasta clonada:

```bash
claude --plugin-dir ./open-finance-brasil
```

## Como usar

Pergunte normalmente. A skill certa é acionada pelo assunto:

- "Um PATCH em `/consents/{consentId}/pix/payments` cancela pagamentos em PDNG?"
- "Recebi CLIENT 408 e SERVER 200 na PCM. Isso conta no SLA de 99%?"
- "O que vai no UID do BRSEAL?"

Para revisar código, peça: "use o agente ofb-revisor-implementacao para revisar o `ConsentService.java` contra a Consents 3.4.0".

### Agentes

| Agente | Para quê |
|---|---|
| `ofb-especialista-dados` | Consentimento, dados do cliente e dados abertos |
| `ofb-especialista-pagamentos` | Pix, pagamentos automáticos, jornada sem redirecionamento e portabilidade |
| `ofb-especialista-seguranca` | FAPI, DCR, CIBA e certificados |
| `ofb-especialista-conformidade` | PCM, monitoramento, SLA e certificação |
| `ofb-especialista-ux` | Guia de Experiência do Usuário |
| `ofb-revisor-implementacao` | Compara código com as regras e especificações |

### Skills

`ofb-fundamentos` (comece por ela), `ofb-seguranca`, `ofb-consentimento`, `ofb-dados-cliente`, `ofb-dados-abertos`, `ofb-pagamentos`, `ofb-pagamentos-automaticos`, `ofb-jsr`, `ofb-portabilidade-credito`, `ofb-experiencia-usuario`, `ofb-pcm-mqd`, `ofb-monitoramento`, `ofb-certificacao` e `ofb-operacao`.

### Busca direta na base

```bash
python3 open-finance-brasil/scripts/buscar.py "SALDO_INSUFICIENTE extradia"
```

## Problemas comuns

| Sintoma | O que fazer |
|---|---|
| `Permission denied (publickey)` no clone | Configure uma chave SSH no GitHub ou use `gh repo clone CauaMatheus/open-finance-brasil -- --depth 1` |
| `Repository not found` | Peça acesso ao repositório |
| `OAuth session expired` | Rode `claude auth login` |
| A skill não é acionada | Abra uma nova sessão e confira `claude plugin list` |

Para remover: `claude plugin uninstall open-finance-brasil@ofb-local`.

## Limites

- A versão mais recente na base não é necessariamente a obrigatória em produção. Várias datas de obrigatoriedade só saem nos informes, dos quais a base tem apenas título, data e link.
- A base tem a CIBA 2.1.0-beta2; a versão estável não foi encontrada na wiki pública.
- Protótipos do Figma estão só como links, e as normas do Banco Central não estão por inteiro. Em caso de divergência, valem as normas e a fonte oficial.

## Manutenção

`scripts/atualizar.sh` baixa de novo a wiki e as especificações, a no máximo 1 requisição por segundo, como pede o site. A primeira execução em um clone novo é demorada. As skills são texto escrito à mão: revise as dos assuntos que mudaram.

- `open-finance-brasil/`: o plugin ([detalhes](open-finance-brasil/README.md)).
- `scripts/`: coleta, conversão e verificação da base.

A documentação pertence ao Open Finance Brasil e às instituições autoras. Os certificados e chaves que aparecem nela são exemplos publicados na própria wiki.
