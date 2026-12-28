"""Variante de atualizar.sh: compara a wiki com a base e baixa só as páginas que mudaram.
Uso: scripts/atualizar.sh --alterados [--ver] [id ou URL da página ...]
  Sem páginas, procura tudo o que mudou. Com páginas, atualiza só as informadas.   --ver  mostra o que mudou e não grava nada
O texto sai dos mesmos conversores da atualização completa (convert.py, assets.py, compactar.py), sem edição: as skills não são tocadas.
Não cobre, e pede a atualização completa: versão nova de API (OpenAPI), anexo trocado sem editar a página e página que só incorpora trecho de outra."""
import json,os,re,shutil,subprocess,sys,tempfile,urllib.error,urllib.parse as U
R=os.path.dirname(os.path.dirname(os.path.abspath(__file__)));K=R+'/open-finance-brasil/conhecimento'
sys.path.insert(0,R+'/scripts');from crawl import get,nxt,atts,W
le=lambda f:json.load(open(f,encoding='utf-8'))
def grava(f,x,**k): os.makedirs(os.path.dirname(f),exist_ok=True);json.dump(x,open(f,'w',encoding='utf-8'),ensure_ascii=False,**k)
def lista():
    """Todas as páginas do espaço, sem o texto: id, título, versão e posição na árvore."""
    r={}
    for typ in('page','blogpost'):
        url=f'{W}/rest/api/content?spaceKey=OF&type={typ}&status=current&limit=200&expand=ancestors,version'
        while url:
            d=get(url)
            for p in d['results']:
                r[p['id']]=dict(id=p['id'],type=p['type'],title=p['title'],version=p['version'],ancestors=[dict(id=a['id'],title=a['title']) for a in p['ancestors']],_links=dict(webui=p['_links']['webui']),body=dict(storage=dict(value=''),export_view=dict(value='')))
            url=nxt(d,url)
    return r
def roda(T,nome,*a):
    x=subprocess.run([sys.executable,'-I',f'{T}/scripts/{nome}.py',*a],capture_output=True,text=True)
    if x.returncode: raise SystemExit(f'{nome}.py falhou; nada foi gravado\n{x.stdout[-1500:]}{x.stderr[-1500:]}')
    return x.stdout
def locais(arq,txt):
    """Destinos locais dos links de uma página, relativos a conhecimento/."""
    for m in re.finditer(r'\]\(<?([^)>\s]+)>?\)',txt):
        if not re.match(r'[a-z]+:|#',m[1]): yield os.path.normpath(os.path.join('docs',os.path.dirname(arq),U.unquote(m[1].split('#')[0])))
def main():
    ver='--ver' in sys.argv;ped=set()
    for a in sys.argv[1:]:
        if a=='--ver': continue
        m=re.search(r'/pages/(?:viewpage\.action\?pageId=)?(\d+)',a) or re.fullmatch(r'(\d+)',a)
        if not m: raise SystemExit(f'não é id nem URL de página: {a}')
        ped.add(m[1])
    base={x['id']:x for x in le(K+'/docs/index.json')};P=lista()
    if ped-set(P): raise SystemExit(f'fora da wiki: {sorted(ped-set(P))}')
    if len(set(base)-set(P))>0.05*len(base): raise SystemExit(f'coleta suspeita: {len(set(base)-set(P))} páginas não vistas; nada foi gravado')
    T=tempfile.mkdtemp(prefix='ofb-');D=T+'/open-finance-brasil/conhecimento'
    try:
        # árvore temporária: os conversores rodam nela sem mudança; página que não mudou entra só com título e posição
        shutil.copytree(R+'/scripts',T+'/scripts',ignore=shutil.ignore_patterns('__pycache__'));os.makedirs(D);os.symlink(K+'/openapi',D+'/openapi')
        for d in('pages','meta'): os.makedirs(f'{T}/raw/{d}')
        for i,p in P.items(): grava(f'{T}/raw/pages/{i}.json',p)
        roda(T,'convert');novo={x['id']:x for x in le(D+'/docs/index.json')}
        dif=lambda i:i not in base or any(novo[i].get(k)!=base[i].get(k) for k in(set(novo[i])|set(base[i]))-{'chars'})
        saiu=set(base)-set(P);mudou={i for i in P if dif(i)}
        estrutura=lambda i:i not in base or novo[i]['arquivo']!=base[i]['arquivo']
        print(f'{len(P)} páginas na wiki, {len(mudou)} alteradas, {len(saiu)} removidas')
        for i in sorted(mudou,key=lambda i:novo[i]['atualizado'],reverse=True):
            b=base.get(i);print(f"  {novo[i]['atualizado']}  {i}  {novo[i]['titulo']}  "+('NOVA' if not b else f"versão {b['versao_pagina']} -> {novo[i]['versao_pagina']}")+('' if not b or b['arquivo']==novo[i]['arquivo'] else '  (mudou de lugar)'))
        for i in sorted(saiu): print(f"  removida  {i}  {base[i]['titulo']}")
        if ped:
            fora=saiu|{i for i in mudou-ped if estrutura(i)}
            if fora and not ver: raise SystemExit(f'{len(fora)} páginas criadas, movidas ou removidas fora da lista: rode sem informar páginas, para não quebrar links')
            mudou=ped
        if ver: return
        if not mudou and not saiu: print('A base já está igual à wiki.');return
        # quem aponta para página criada, movida ou removida também precisa ser refeito
        movidas={'docs/'+base[i]['arquivo'] for i in saiu|{i for i in mudou if i in base and estrutura(i)}};novas={i for i in mudou if i not in base}
        alvo=set(mudou)|{P[i]['ancestors'][-1]['id'] for i in mudou if P[i]['ancestors'] and (estrutura(i) or novo[i]['titulo']!=base[i]['titulo'])}&set(P)
        if movidas or novas:
            for i in set(base)&set(P):
                t=open(f"{K}/docs/{base[i]['arquivo']}",encoding='utf-8').read()
                if movidas&set(locais(base[i]['arquivo'],t)) or novas&set(re.findall(r'/pages/(?:viewpage\.action\?pageId=)?(\d+)',t)): alvo.add(i)
        for n,i in enumerate(sorted(alvo),1):
            grava(f'{T}/raw/pages/{i}.json',get(f'{W}/rest/api/content/{i}?expand=body.storage,body.export_view,ancestors,version,metadata.labels'));print(f'baixada {n}/{len(alvo)}',flush=True)
        roda(T,'convert');ref=f'{T}/raw/meta/referenced.json'
        if le(ref):   # anexos: o inventário diz onde cada um já está; baixa só os que estas páginas citam
            atts(T,sorted({x[1] for x in le(ref)}));os.symlink(K+'/assets',T+'/raw/assets');roda(T,'assets','--plan');os.unlink(T+'/raw/assets')
            grava(ref,[x for x in le(ref) if not x[1].lower().endswith(('.mp4','.mov','.webm'))])
            print(roda(T,'assets_faltantes').strip().split('\n')[-1])
            falhou=[x for x in le(f'{T}/raw/meta/asset_ausentes.json') if x[2] not in(404,410,'página HTML (login ou erro)')]
            if falhou: raise SystemExit(f'{len(falhou)} anexos não baixaram; nada foi gravado. Se a rede bloqueia api.media.atlassian.com, libere esse site: {falhou[:3]}')
        print(roda(T,'convert').strip());roda(T,'compactar')
        # só aqui a base muda
        novo={x['id']:x for x in le(D+'/docs/index.json')};velhas=set();antes={}
        for i in(alvo&set(base))|saiu:
            f=f"{K}/docs/{base[i]['arquivo']}";antes[i]={x for x in locais(base[i]['arquivo'],open(f,encoding='utf-8').read()) if x.startswith('assets/')};velhas|=antes[i];os.remove(f)
        for i in alvo:
            f=f"{K}/docs/{novo[i]['arquivo']}";os.makedirs(os.path.dirname(f),exist_ok=True);shutil.copyfile(f"{D}/docs/{novo[i]['arquivo']}",f)
        idx=sorted([novo[i] if i in alvo else base[i] for i in P if i in alvo or i in base],key=lambda x:x['arquivo']);grava(K+'/docs/index.json',idx,indent=0)
        # anexo mais velho que a página da base já está nela: não regrava, porque recompactar muda o arquivo sem mudar a imagem
        if le(ref):
            mapa=le(f'{T}/raw/meta/asset_map.json');qd={(a['pageId'],a['title']):a['quando'] or '9' for a in le(f'{T}/raw/meta/attachments.json').values()};idade={}
            for p,n in le(ref): d=mapa.get(f'{p}/{n}');idade[d]=max(idade.get(d,''),qd.get((p,n),'9'))
            cita={i:set(locais(novo[i]['arquivo'],open(f"{K}/docs/{novo[i]['arquivo']}",encoding='utf-8').read())) for i in alvo}
            for d,q in idade.items():
                c=[i for i in alvo if d in cita[i]]
                if d and c and os.path.exists(f'{K}/{d}') and os.path.exists(f'{D}/{d}') and all(d in antes.get(i,()) and q[:10]<base[i]['atualizado'] for i in c): os.remove(f'{D}/{d}')
        shutil.copytree(D+'/assets',K+'/assets',dirs_exist_ok=True)
        citados={a for x in idx for a in locais(x['arquivo'],open(f"{K}/docs/{x['arquivo']}",encoding='utf-8').read()) if a.startswith('assets/')} if velhas else set()
        for a in velhas-citados:
            if os.path.exists(f'{K}/{a}'): os.remove(f'{K}/{a}')
        for r in(K+'/docs',K+'/assets'):
            for d,_,_ in os.walk(r,topdown=False):
                if not os.listdir(d): os.rmdir(d)
        print(f'gravadas {len(alvo)}, removidas {len(saiu)}. Confira com: git diff --stat')
    finally: shutil.rmtree(T,ignore_errors=True)
if __name__=='__main__': main()
