#!/usr/bin/env bash
# Roda em Linux, macOS ou WSL.
# Atualiza a base a partir da wiki e dos repositórios oficiais. Uso: scripts/atualizar.sh   (respeita 1 req/s; só baixa anexos novos)
# Só o que mudou na wiki, nas APIs e no motor de conformidade: scripts/atualizar.sh --alterados [--ver] [id ou URL ...]   (detalhes em alterados.py)
set -euo pipefail
cd "$(dirname "$0")/.."
[ -x .venv/bin/python ] || { python3 -m venv .venv; .venv/bin/pip -q install beautifulsoup4 lxml markdownify pyyaml; }
if [ "${1:-}" = --alterados ]; then
  shift; .venv/bin/python -I -c 'import PIL' 2>/dev/null || .venv/bin/pip -q install pillow
  exec .venv/bin/python -I scripts/alterados.py "$@"
fi
mkdir -p raw/pages raw/meta raw/extra raw/repos
[ -f raw/meta/referenced.json ] || echo '[]' > raw/meta/referenced.json
while read -r u; do d="raw/repos/$(basename "$u" .git)"; [ -d "$d" ] || echo "$u $d"; done < scripts/repos.txt | xargs -r -P 6 -L1 git clone -q --depth 1
ls -d raw/repos/*/ | xargs -P 6 -I{} sh -c 'git -C "{}" pull -q --ff-only || echo "aviso: não atualizou {}"' &
curl -sSf -o raw/extra/pcm-3.9.3.yaml https://raw.githubusercontent.com/OpenBanking-Brasil/pcm-specs/refs/heads/feature/correct-paths/PCM-current.openapi.yaml || echo "aviso: PCM não atualizada"
python3 -I scripts/crawl.py
wait
.venv/bin/python -I -c 'import PIL' 2>/dev/null || .venv/bin/pip -q install pillow
.venv/bin/python -I scripts/specs.py
.venv/bin/python -I scripts/convert.py
.venv/bin/python -I scripts/assets.py             # originais em raw/assets
.venv/bin/python -I scripts/convert.py
.venv/bin/python -I scripts/assets_faltantes.py
.venv/bin/python -I scripts/convert.py
.venv/bin/python -I scripts/compactar.py          # versão leve, só do que as páginas citam
python3 -I scripts/motor.py                       # wiki, planos e testes do motor de conformidade
python3 -I scripts/agentes.py
python3 -I scripts/mapas.py                       # lista de documentos, versões e datas que as skills usam
.venv/bin/python -I scripts/verificar.py
echo "Base e mapas atualizados. Se verificar.py apontou problema, ajuste a skill ou o filtro em scripts/mapas.py."
