# Open Finance Brasil para assistentes de código

Skills e agentes que respondem sobre regras e APIs do Open Finance Brasil com base na documentação oficial, citando a versão e a página de origem. Funciona no **Claude Code**, no **GitHub Copilot** e no **Codex**, em **Windows, macOS e Linux**.

Inclui 15 skills, 6 agentes e uma cópia local da wiki da Área do Desenvolvedor, das especificações OpenAPI e dos planos de teste do motor de conformidade. Base coletada em **29/12/2026**.

## Instalação

**Você precisa de:** acesso a este repositório no GitHub (ele é privado), Git e cerca de 1 GB livre. Python 3.8 ou mais novo é recomendado, para a busca na base.

Escolha a sua ferramenta. Os comandos são os mesmos nos três sistemas. O download tem cerca de 300 MB.

### Claude Code

```bash
claude plugin marketplace add CauaMatheus/open-finance-brasil
```

```bash
claude plugin install open-finance-brasil@ofb-local
```

### GitHub Copilot CLI

```bash
copilot plugin marketplace add CauaMatheus/open-finance-brasil
```

```bash
copilot plugin install open-finance-brasil@ofb-local
```

### Codex

```bash
codex plugin marketplace add CauaMatheus/open-finance-brasil --sparse .claude-plugin --sparse open-finance-brasil
```

Não omita os `--sparse`: sem eles o Codex baixa também o histórico, de mais de 2 GB.

```bash
codex plugin add open-finance-brasil@ofb-local
```

O Codex não recebe agentes por plugin. As 15 skills funcionam normalmente; para ter também os 6 agentes, use o instalador abaixo no lugar do plugin.

### Copilot no VS Code e em outros editores

Use o instalador. Ele copia as skills para `~/.agents/skills`, pasta lida pelo Copilot e pelo Codex, e os agentes para a pasta de cada um.

```bash
git clone --depth 1 https://github.com/CauaMatheus/open-finance-brasil.git
```

```bash
cd open-finance-brasil
```

No Windows:

```powershell
py -3 instalar.py
```

No macOS e no Linux:

```bash
python3 instalar.py
```

A base continua na pasta clonada: não a apague nem mova depois de instalar. Para desfazer, rode o mesmo comando com `--remover`. Não use o instalador junto com o plugin na mesma ferramenta, para as skills não aparecerem em dobro.

No VS Code também dá para instalar como plugin: ative `chat.plugins.enabled`, abra a Paleta de Comandos, escolha **Chat: Install Plugin from Source** e aponte para a pasta `open-finance-brasil` dentro do clone.

Depois de instalar, abra uma nova sessão.

## Atualização

Rode os comandos da sua ferramenta e abra uma nova sessão.

**Claude Code** (os dois comandos, nesta ordem; só o segundo não encontra a versão nova):

```bash
claude plugin marketplace update ofb-local
```

```bash
claude plugin update open-finance-brasil@ofb-local
```

**GitHub Copilot CLI:**

```bash
copilot plugin update open-finance-brasil@ofb-local
```

**Codex:**

```bash
codex plugin marketplace upgrade ofb-local
```

```bash
codex plugin add open-finance-brasil@ofb-local
```

**VS Code, como plugin:** na Paleta de Comandos, escolha **Chat: Update Plugins**. Se você aponta para a pasta clonada, rode `git pull` nela.

**Quem usou o `instalar.py` ou a pasta clonada:** rode `git pull` na pasta e repita o instalador ou os comandos de atualização acima.

### Atualizar automaticamente

Vem desligado para este repositório. Para ligar:

- **Claude Code:** abra `/plugin`, vá em **Marketplaces**, selecione `ofb-local` e ligue a atualização automática. O repositório é privado, então o Git precisa ter a sua credencial salva: rode `gh auth login` e depois `gh auth setup-git`. Sem isso, a atualização falha sem avisar.
- **Copilot CLI:** em `~/.copilot/settings.json`, acrescente `"autoUpdate": true` dentro de `extraKnownMarketplaces` → `ofb-local`, ao lado de `source`. Mesmo desligado, o painel `/plugin` indica quando há versão nova.
- **Codex:** a documentação consultada não descreve atualização automática.

## Como usar

As skills são guias: mostram em que documento está a resposta e como procurá-la. A resposta sai sempre da documentação, com trecho, versão, data e link.

Pergunte normalmente. A skill certa é acionada pelo assunto:

- "Um PATCH em `/consents/{consentId}/pix/payments` cancela pagamentos em PDNG?"
- "Recebi CLIENT 408 e SERVER 200 na PCM. Isso conta no SLA de 99%?"
- "O que vai no UID do BRSEAL?"
- "O que saiu de novo nos informes sobre certificados?"

Para revisar código: "use o agente ofb-revisor-implementacao para revisar o `ConsentService.java` contra a Consents 3.4.0".

| Agente | Para quê |
|---|---|
| `ofb-especialista-dados` | Consentimento, dados do cliente e dados abertos |
| `ofb-especialista-pagamentos` | Pix, pagamentos automáticos, jornada sem redirecionamento e portabilidade |
| `ofb-especialista-seguranca` | FAPI, DCR, CIBA e certificados |
| `ofb-especialista-conformidade` | PCM, monitoramento, SLA e certificação |
| `ofb-especialista-ux` | Guia de Experiência do Usuário |
| `ofb-revisor-implementacao` | Compara código com as regras e especificações |

**Skills:** `ofb-fundamentos` (comece por ela), `ofb-seguranca`, `ofb-consentimento`, `ofb-dados-cliente`, `ofb-dados-abertos`, `ofb-pagamentos`, `ofb-pagamentos-automaticos`, `ofb-jsr`, `ofb-portabilidade-credito`, `ofb-experiencia-usuario`, `ofb-pcm-mqd`, `ofb-monitoramento`, `ofb-certificacao`, `ofb-operacao` e `ofb-informes`.

**Busca direta na base**, a partir da pasta clonada (no Windows, `py -3` no lugar de `python3`):

```bash
python3 open-finance-brasil/scripts/buscar.py "SALDO_INSUFICIENTE extradia"
```

**Planos e testes do motor de conformidade** (`--motor`; sem a opção, os 2 melhores resultados do motor vêm no fim da busca):

```bash
python3 open-finance-brasil/scripts/buscar.py --motor "APDN DETALHE_PAGAMENTO_INVALIDO"
```

Para abrir um plano, um teste ou uma classe do motor já com o que cada um usa (testes e resumos, passos herdados e o OpenAPI da validação):

```bash
python3 open-finance-brasil/scripts/plano.py "loans_test-plan_v2-7"
```

Todas as ocorrências de um termo nos documentos de uma skill, com data, link e linha:

```bash
python3 open-finance-brasil/scripts/ocorrencias.py ofb-consentimento "AWAITING_AUTHORISATION" --doc "Ficha consents; Orientações"
```

**Informes oficiais**, consultados ao vivo na wiki:

```bash
python3 open-finance-brasil/scripts/informes.py "certificados" --desde 2026-10
```

## Problemas comuns

| Sintoma | O que fazer |
|---|---|
| `Repository not found` ou `Permission denied` | Peça acesso ao repositório e entre no GitHub com `gh auth login` |
| `Filename too long` ou `invalid path` no Windows | É de uma versão anterior a 1.1.0. Apague o clone e baixe de novo |
| `Git clone timed out` ou download interrompido | A rede está lenta para baixar direto. Siga [Rede lenta](#rede-lenta) |
| `python3` não é reconhecido no Windows | Use `py -3` ou `python` |
| A skill não é acionada | Abra uma nova sessão e confira a lista: `claude plugin list`, `copilot plugin list` ou `codex plugin list` |
| `Access denied by policy settings` no Copilot | A organização precisa liberar o Copilot CLI para a sua conta |

### Rede lenta

Baixe o repositório uma vez e registre o plugin a partir da pasta. Troque `claude` por `copilot` ou `codex`, se for o caso:

```bash
git clone --depth 1 https://github.com/CauaMatheus/open-finance-brasil.git
```

```bash
cd open-finance-brasil
```

```bash
claude plugin marketplace add ./
```

Depois, instale com o segundo comando da sua ferramenta e mantenha a pasta no lugar.

## Limites

- A versão mais recente na base não é necessariamente a obrigatória em produção. Várias datas de obrigatoriedade só saem nos informes, dos quais a base tem apenas título, data e link. A skill `ofb-informes` acha o informe certo e tenta abri-lo; se o site negar, ela pede que você cole o texto.
- A base tem a CIBA 2.1.0-beta2; a versão estável não foi encontrada na wiki pública.
- As imagens foram compactadas, e só estão aqui as que as páginas citam. Os originais ficam na tag `v1.0.0`. Vídeos e protótipos do Figma estão só como links.
- As normas do Banco Central não estão por inteiro. Em caso de divergência, valem as normas e a fonte oficial.

## Manutenção

`scripts/atualizar.sh` baixa de novo a wiki e as especificações, a no máximo 1 requisição por segundo, como pede o site. Roda em Linux, macOS ou WSL. As skills não guardam regras, prazos nem versões. Elas apontam para os mapas em `conhecimento/mapas/`, que a atualização refaz. No fim, `verificar.py` acusa a skill que apontar para documento ou termo que não existe mais; nesse caso, ajuste a skill ou o filtro em `scripts/mapas.py`. Para escrever ou mudar uma skill, siga `scripts/PADRAO_SKILLS.md`. **A cada publicação, inclusive só da base, aumente a versão nos dois `plugin.json`:** é por ela que o Claude Code percebe a novidade.

Para buscar só o que mudou desde a última coleta, nas páginas da wiki, nos arquivos OpenAPI e no motor de conformidade:

```bash
scripts/atualizar.sh --alterados
```

Com `--ver`, só lista o que mudou. Com o id ou a URL de uma ou mais páginas, atualiza só elas, sem olhar o resto. O texto sai dos mesmos conversores da atualização completa, sem edição. Continue usando a completa quando um anexo for trocado sem edição da página ou quando mudar um trecho que outras páginas incorporam.

- `open-finance-brasil/`: o plugin ([detalhes](open-finance-brasil/README.md)).
- `scripts/`: coleta, conversão, verificação e testes. `scripts/testar.py --clis` testa a instalação nas três ferramentas.

A documentação pertence ao Open Finance Brasil e às instituições autoras. O motor de conformidade (`conhecimento/motor/`) vem do [projeto no GitLab](https://gitlab.com/raidiam-conformance/open-finance/certification), sob a licença MIT copiada em `conhecimento/motor/LICENSE.txt`. Os certificados e chaves que aparecem nela são exemplos publicados na própria wiki.
