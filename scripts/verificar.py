"""Verifica as skills: caminhos citados, literais e frontmatter."""
import re,os,glob,json,sys
R=os.path.dirname(os.path.dirname(os.path.abspath(__file__)));P=R+'/open-finance-brasil';K=P+'/conhecimento'
blob='\n'.join(open(f,encoding='utf-8-sig',errors='ignore').read() for g in('docs/**/*.md','specs/*.md','seguranca-repo/*.md') for f in glob.glob(K+'/'+g,recursive=True))
V=json.load(open(K+'/specs/versoes.json'))
for n,v in V.items():
    for z in {v['estavel'],v['pre']}-{None}:blob+=open(K+'/'+v['arquivos'][z],encoding='utf-8-sig').read()
tok=set(re.findall(r'[A-Za-zÀ-ÿ0-9_]+(?:-[A-Za-z0-9_]+)*',blob));hist={x['arquivo'] for x in json.load(open(K+'/docs/index.json')) if x['historico']}
tot=0
sys.path.insert(0,R+'/scripts');from mapas import MAPAS,gera
sys.path.insert(0,P+"/scripts");import ocorrencias as oc
def acha(n,ts,docs):
    """Os termos da linha aparecem em algum dos documentos dela?"""
    ds=oc.documentos(n);qs=[re.sub(r'^\(seção "(.+)" do mapa\)$',r'\1',q.strip()) for q in docs.split(';')];ts=[oc.plano(x) for x in ts]
    for d in ds:
        if any(oc.plano(q) in oc.plano(d[0]) or oc.plano(q)==oc.plano(d[3]) for q in qs):
            x=oc.plano(open(P+'/'+d[1],encoding='utf-8').read())
            if any(y in x for y in ts):return True
def guia(n,t):
    """Skill em formato de guia: só aponta para a documentação. Devolve o que ela afirma por conta própria e os apontamentos quebrados."""
    e=[];m=K+f'/mapas/{n}.md';atual=gera(n,MAPAS[n])
    if not os.path.exists(m) or open(m,encoding='utf-8').read()!=atual:e.append('mapa desatualizado: rode scripts/mapas.py')
    if glob.glob(P+f'/skills/{n}/references/*'):e.append('tem references/: resumo de documentação não entra em guia')
    tit=re.findall(r'^- \*\*(.+?)\*\* \(\d{4}',atual,re.M);api=set(re.findall(r'^- \*\*([\w-]+) \d',atual,re.M))
    for tb in re.findall(r'^\| Assunto \| Documento \|.*\n\|[-|]+\|\n((?:\|.*\n?)+)',t,re.M):
        for l in tb.strip().split('\n'):
            cs=l.strip('| ').split(' | ');ts=[x for x in re.findall(r'`([^`]+)`',cs[2]) if not x.startswith('--')] if len(cs)>2 else []
            if ts and '<api>' not in cs[1] and not acha(n,ts,cs[1]):e.append(f'linha da tabela não acha nada no documento: {cs[0]}')
            for d in l.strip('| ').split(' | ')[1].split('; '):
                f=re.match(r'Ficha(?: (\S+))?$',d)
                if f and (f[1] in api|{None,'<api>'}) and api or re.match(r'\(seção "(.+)" do mapa\)$',d) and '\n## '+d[8:-10]+'\n' in atual or re.search(r'[Oo]rientações da família$|no mapa da skill dela$',d) or any(d in x for x in tit):continue
                e.append(f'documento fora do mapa: {d}')
    # Código HTTP só pode aparecer como termo de busca: na descrição da skill e na última coluna da tabela.
    corpo=re.sub(r'(?m)^(\| .* \| )[^|]*\|$',r'\1|',re.sub(r'(?m)^description: .*$','',t))
    for rot,rx in(('versão',r'\bv?\d+\.\d+(?:\.\d+)?\b|\bv\d+\b'),('data',r'\b\d{4}-\d{2}\b|\b\d{1,2}/\d{1,2}(?:/\d{2,4})?\b|\b20\d\d\b'),('código HTTP',r'\b[2345]\d\d\b'),('prazo ou valor',r'(?i)\bD[+-]\d|R\$|\b\d[\d.,]*\s*(?:%|ms\b|s\b|seg|min|h\b|hora|dia|m[eê]s|ano|caracter|d[ií]gito|tps|tpm|tentativa|pagamento)')):
        y=corpo if rot=='código HTTP' else t
        for x in re.finditer(rx,y):e.append(f'{rot} no texto: "{y[max(0,x.start()-25):x.end()+15]}"'.replace('\n',' '))
    return e
falhas=[]
for d in sorted(glob.glob(P+'/skills/*')):
    n=os.path.basename(d);bp=set();bl=set();hs=set();q=0
    s=open(d+'/SKILL.md').read();fm=re.match(r'---\nname: (\S+)\ndescription: (.*)\n---\n',s)
    if not fm or fm[1]!=n or len(fm[2])>1024:print(n,'FRONTMATTER',fm and len(fm[2]))
    for f in glob.glob(d+'/**/*.md',recursive=True):
        t=open(f).read()
        for c in re.findall(r'conhecimento/[\w./\-ºª]+',t):
            c=c.rstrip('./-');q+=1
            if not os.path.exists(P+'/'+c) and not glob.glob(P+'/'+c+'*'):bp.add(c)
            if c[18:] in hist:hs.add(c[18:].split('/')[-1])
        for l in re.findall(r'`([A-Z][A-Z0-9_]{5,}|[a-z]+[A-Z][A-Za-z]+)`',t):
            q+=1
            if l not in tok:bl.add(l)
        for r in re.findall(r'\]\((references/[^)#]+)\)',t):
            if not os.path.exists(d+'/'+r):bp.add(r)
    if n in MAPAS:
        g=guia(n,s)+[f'caminho ruim: {x}' for x in sorted(bp)]+[f'termo que não existe mais na base: {x}' for x in sorted(bl)];falhas+=[f'{n}: {x}' for x in g]
    tot+=q;print(f'{n:28}{q:5} refs  linhas {s.count(chr(10)):4}  caminhos ruins {len(bp)} {sorted(bp)[:4]}  literais fora da base {len(bl)} {sorted(bl)[:8]}  cita historico {sorted(hs)[:4]}')
print('total conferido',tot)
if falhas:sys.exit('\nGUIAS COM PROBLEMA\n'+'\n'.join(falhas))
