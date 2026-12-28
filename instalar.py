#!/usr/bin/env python3
"""Instala as skills e os agentes sem usar o sistema de plugins. Só biblioteca padrão; Windows, macOS e Linux.

  python instalar.py              Copilot (VS Code, JetBrains, CLI) e Codex: skills em ~/.agents/skills e agentes de cada um
  python instalar.py --remover    desfaz

A base continua nesta pasta: não a mova nem apague depois de instalar (se mover, rode de novo)."""
import argparse,os,shutil,sys
from pathlib import Path
for s in (sys.stdout,sys.stderr):
    if hasattr(s,'reconfigure'): s.reconfigure(encoding='utf-8',errors='replace')
RAIZ=Path(__file__).resolve().parent/'open-finance-brasil'
MARCA='.instalado-por-open-finance-brasil'
def main():
    a=argparse.ArgumentParser(description=__doc__,formatter_class=argparse.RawDescriptionHelpFormatter)
    a.add_argument('--remover',action='store_true');a.add_argument('--casa',type=Path,default=Path.home(),help=argparse.SUPPRESS);o=a.parse_args()
    copilot=Path(os.environ.get('COPILOT_HOME') or o.casa/'.copilot');codex=Path(os.environ.get('CODEX_HOME') or o.casa/'.codex')
    raiz=RAIZ.as_posix();n=0
    for d in sorted((RAIZ/'skills').iterdir()):
        alvo=o.casa/'.agents'/'skills'/d.name
        if alvo.exists():
            if not (alvo/MARCA).exists(): sys.exit(f'{alvo} já existe e não foi criado por este instalador. Nada foi alterado nela; renomeie-a e rode de novo.')
            shutil.rmtree(alvo)
        if o.remover: continue
        shutil.copytree(d,alvo);(alvo/MARCA).write_text(raiz,encoding='utf-8');n+=1
        for f in alvo.rglob('*.md'):   # fora do plugin, o caminho relativo não vale: grava o absoluto
            t=f.read_text(encoding='utf-8').replace('que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`.',f'que fica em `{raiz}`.').replace('(`../../../` a partir deste arquivo)',f'(`{raiz}`)')
            f.write_text(t,encoding='utf-8',newline='\n') if sys.version_info>=(3,10) else f.write_bytes(t.encode('utf-8'))
    for origem,destino in((RAIZ/'copilot-agents',copilot/'agents'),(RAIZ/'codex-agents',codex/'agents')):
        for f in sorted(origem.iterdir()):
            alvo=destino/f.name
            if o.remover: alvo.unlink(missing_ok=True);continue
            destino.mkdir(parents=True,exist_ok=True)
            t=f.read_text(encoding='utf-8').replace('duas pastas acima do SKILL.md. Todos os caminhos abaixo partem dessa raiz (não no projeto aberto)',f'`{raiz}`. Todos os caminhos abaixo partem dessa raiz, não do projeto aberto')
            alvo.write_bytes(t.encode('utf-8'))
    print('Removido.' if o.remover else f'{n} skills em {o.casa/".agents"/"skills"}\nAgentes em {copilot/"agents"} e {codex/"agents"}\nAbra uma nova sessão no Copilot ou no Codex.')
if __name__=='__main__': main()
