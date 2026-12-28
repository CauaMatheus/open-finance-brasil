# Plugin open-finance-brasil

Conhecimento técnico do Open Finance Brasil para assistentes de código. Base coletada em 28/12/2026 da wiki oficial (Área do Desenvolvedor) e dos repositórios OpenBanking-Brasil no GitHub.

## Conteúdo
- `skills/`: 15 skills. Comece por `ofb-fundamentos`, que tem a tabela assunto → skill e as versões atuais.
- `agents/`: especialistas em dados, pagamentos, segurança, conformidade e UX, e o revisor de implementação.
- `conhecimento/docs/`: a wiki em Markdown, com as versões antigas em `docs/hist/`. `conhecimento/specs/`: fichas das APIs. `conhecimento/openapi/`: YAMLs. `conhecimento/assets/`: imagens e anexos.
- `scripts/informes.py`: procura informes por assunto e data, no índice da wiki ao vivo.
- `scripts/buscar.py`: busca local, só com a biblioteca padrão do Python. Ex.: `python3 scripts/buscar.py "SALDO_INSUFICIENTE extradia"`.

## Compatibilidade
- Claude Code usa `.claude-plugin/plugin.json` e `agents/`.
- Copilot usa `.github/plugin/plugin.json` e `copilot-agents/`.
- Codex usa `.claude-plugin/plugin.json`; os agentes de `codex-agents/` são copiados pelo `instalar.py`.
- Os três formatos de agente são gerados por `scripts/agentes.py`, na raiz do repositório. Não edite à mão.

A instalação está no README da raiz do repositório.

## Limites conhecidos
- Informes: só título, data e link. O texto fica em sites externos que proíbem coleta por robôs; a skill `ofb-informes` orienta a abrir ou colar o informe necessário.
- CIBA 2.1.0 estável: não encontrada na wiki pública; a base tem a 2.1.0-beta2.
- Protótipos do Figma: só links.
- A base não traz datas de obrigatoriedade para todas as versões. Normas do BCB prevalecem e não estão na base por inteiro.
