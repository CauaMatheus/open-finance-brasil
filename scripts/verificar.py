"""Verifica as skills: caminhos citados, literais e frontmatter."""
import re,os,glob,json,sys
R=os.path.dirname(os.path.dirname(os.path.abspath(__file__)));P=R+'/open-finance-brasil';K=P+'/conhecimento'
blob='\n'.join(open(f,encoding='utf-8-sig',errors='ignore').read() for g in('docs/**/*.md','specs/*.md','seguranca-repo/*.md') for f in glob.glob(K+'/'+g,recursive=True))
V=json.load(open(K+'/specs/versoes.json'))
for n,v in V.items():
    for z in {v['estavel'],v['pre']}-{None}:blob+=open(K+'/'+v['arquivos'][z],encoding='utf-8-sig').read()
tok=set(re.findall(r'[A-Za-zÀ-ÿ0-9_]+(?:-[A-Za-z0-9_]+)*',blob));hist={x['arquivo'] for x in json.load(open(K+'/docs/index.json')) if x['historico']}
tot=0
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
    tot+=q;print(f'{n:28}{q:5} refs  linhas {s.count(chr(10)):4}  caminhos ruins {len(bp)} {sorted(bp)[:4]}  literais fora da base {len(bl)} {sorted(bl)[:8]}  cita historico {sorted(hs)[:4]}')
print('total conferido',tot)
