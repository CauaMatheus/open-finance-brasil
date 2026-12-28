# Plugin open-finance-brasil

Conhecimento técnico do Open Finance Brasil para o Claude Code. Base coletada em 23/12/2026 da wiki oficial (Área do Desenvolvedor) e dos repositórios OpenBanking-Brasil no GitHub.

## Conteúdo
- `skills/`: 14 skills. Comece por `ofb-fundamentos`, que tem a tabela assunto → skill e as versões atuais.
- `agents/`: especialistas em dados, pagamentos, segurança, conformidade e UX, e o revisor de implementação.
- `conhecimento/docs/`: a wiki em Markdown. `conhecimento/specs/`: fichas das APIs. `conhecimento/openapi/`: YAMLs. `conhecimento/assets/`: imagens e anexos.
- `scripts/buscar.py`: busca local, só com a biblioteca padrão do Python. Ex.: `python3 scripts/buscar.py "SALDO_INSUFICIENTE extradia"`.

## Instalação
Na pasta que contém `.claude-plugin/marketplace.json`:

    claude plugin marketplace add ./
    claude plugin install open-finance-brasil@ofb-local

## Limites conhecidos
- Informes: só título, data e link. O texto fica no Mailchimp, que bloqueia acesso automatizado.
- CIBA 2.1.0 estável: não encontrada na wiki pública; a base tem a 2.1.0-beta2.
- Protótipos do Figma: só links.
- A base não traz datas de obrigatoriedade para todas as versões. Normas do BCB prevalecem e não estão na base por inteiro.
