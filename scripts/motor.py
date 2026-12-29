"""Motor de conformidade funcional (GitLab) -> conhecimento/motor: wiki, planilhas de planos de teste e código dos testes. Reexecutável.
  wiki/      páginas da wiki do motor, sem edição, com as imagens e planilhas que elas citam
  planos/    o texto das planilhas citadas (lista de testes com o resumo de cada um), célula a célula
  testes/    código dos planos (plans) e dos testes (testmodules), sem edição; index.json traz o caminho de origem
  comum/     classes do resto do motor que os testes usam, direta ou indiretamente (chamada HTTP, token, validações), sem edição
  swagger/   OpenAPI que os testes usam para validar as respostas: é a cópia do motor, não a especificação oficial (essa fica em conhecimento/openapi)"""
import json,os,re,shutil,subprocess,sys,zipfile,zlib,urllib.parse as U,xml.etree.ElementTree as X
R=os.path.dirname(os.path.dirname(os.path.abspath(__file__)));M=R+'/open-finance-brasil/conhecimento/motor'
G='https://gitlab.com/raidiam-conformance/open-finance/certification';JM='src/main/java/';JC=JM+'net/openid/conformance/';J=JC+'openbanking_brasil/';RS='src/main/resources/'
sys.path.insert(0,R+'/scripts');from nomes import anexo
LIM=140-len('conhecimento/motor/')
def git(*a):
    r=subprocess.run(['git',*a],capture_output=True,text=True,timeout=600,env={**os.environ,'GIT_TERMINAL_PROMPT':'0'})
    if r.returncode: raise SystemExit(f'motor de conformidade não baixou; nada foi gravado\n{r.stderr[-400:]}')
    return r.stdout.strip()
def planilha(p):
    """[(aba, linhas)] com o texto de cada célula; células mescladas repetem o valor."""
    z=zipfile.ZipFile(p);tag=lambda e:e.tag.split('}')[-1];txt=lambda e:''.join(t.text or '' for t in e.iter() if tag(t)=='t')
    ss=[txt(s) for s in X.fromstring(z.read('xl/sharedStrings.xml')) if tag(s)=='si'] if 'xl/sharedStrings.xml' in z.namelist() else []
    rel={r.get('Id'):r.get('Target') for r in X.fromstring(z.read('xl/_rels/workbook.xml.rels'))};out=[]
    def pos(c): m=re.match(r'([A-Z]+)(\d+)',c);n=0;[n:=n*26+ord(x)-64 for x in m[1]];return int(m[2]),n
    for s in X.fromstring(z.read('xl/workbook.xml')).iter():
        if tag(s)!='sheet': continue
        a=rel[next(v for k,v in s.items() if k.endswith('}id'))];a=a.lstrip('/') if a.startswith('/') else 'xl/'+a
        if 'worksheets/' not in a: continue
        r=X.fromstring(z.read(a));g={}
        for c in r.iter():
            if tag(c)!='c' or not c.get('r'): continue
            v=next((e.text or '' for e in c if tag(e)=='v'),'');t=c.get('t')
            v=ss[int(v)] if t=='s' and v else txt(c) if t=='inlineStr' else v
            if v.strip(): g[pos(c.get('r'))]=v
        for m in r.iter():
            if tag(m)=='mergeCell':
                (y0,x0),(y1,x1)=(pos(q) for q in (m.get('ref')+':'+m.get('ref')).split(':')[:2])
                if (y0,x0) in g and (y1-y0+1)*(x1-x0+1)<5000:
                    for y in range(y0,y1+1):
                        if x0==x1 or y==y0: g.setdefault((y,x0),g[y0,x0])
        ys=sorted({y for y,_ in g});L=max((x for _,x in g),default=0);out.append((s.get('name'),[[g.get((y,x),'') for x in range(1,L+1)] for y in ys]))
    return out
def texto(p,titulo,fonte):
    o=[f'# {titulo}','',f'Fonte: `{fonte}`','']
    for aba,ls in planilha(p):
        o+=[f'## {aba}',''];cab=None
        for l in ls:
            n=[c.strip() for c in l]
            if 'Test Module' in n and any(c.startswith('Summary') for c in n): cab=n;o.append('');continue
            m=n[cab.index('Test Module')] if cab else ''
            if m:
                o+=[f'### {m}','']
                for k,v in zip(cab,l):
                    if v.strip() and k!='Test Module': o+=[f'**{k}:**'+('\n\n' if '\n' in v else ' ')+v.strip(),''] if k else [v.strip(),'']
            elif cab: o+=[' | '.join(dict.fromkeys(c for c in n if c)),'']
            else: o.append('| '+' | '.join(re.sub(r'\s*\n\s*','<br>',c.replace('|','\\|')) for c in n)+' |')
        o.append('')
    return re.sub(r'\n{3,}','\n\n','\n'.join(o)).strip()+'\n'
def dependencias(C):
    """Classes do motor fora de plans e testmodules que os testes alcançam, e os OpenAPI que eles citam."""
    fs=[f for f in git('-C',C,'ls-files',JC[:-1]).split('\n') if f.endswith('.java')];S={f:open(f'{C}/{f}',encoding='utf-8').read() for f in fs};pk={}
    for f in fs: pk.setdefault(os.path.dirname(f),{})[os.path.basename(f)[:-5]]=f
    def usa(f):
        t=S[f];w=set(re.findall(r'\b[A-Z]\w*',t));o={v for k,v in pk[os.path.dirname(f)].items() if k in w}
        for n,tudo in re.findall(r'^import (?:static )?(net\.openid[\w.]+?)(\.\*)?;',t,re.M):
            p=n.replace('.','/')
            if tudo and JM+p in pk: o|={v for k,v in pk[JM+p].items() if k in w};continue
            while p and JM+p+'.java' not in S: p=os.path.dirname(p)   # import de membro ou de classe interna
            if p: o.add(JM+p+'.java')
        return o
    base={f for f in fs if f.startswith((J+'plans/',J+'testmodules/'))};vis=set(base);fila=list(base)
    while fila:
        for g in usa(fila.pop())-vis: vis.add(g);fila.append(g)
    ys={y for f in vis for y in re.findall(r'"(swagger/[^"]+\.ya?ml)"',S[f])}
    return sorted(vis-base),sorted(y for y in ys if os.path.isfile(f'{C}/{RS}{y}'))
def main():
    C=R+'/raw/motor';shutil.rmtree(C,ignore_errors=True);os.makedirs(C)
    git('clone','-q','--depth','1','--filter=blob:none','--sparse',G+'.git',C+'/codigo');git('-C',C+'/codigo','sparse-checkout','set',JC[:-1],RS+'swagger')
    git('clone','-q','--depth','1',G+'.wiki.git',C+'/wiki')
    N=M+'.novo';shutil.rmtree(N,ignore_errors=True);os.makedirs(N);idx=[]
    def poe(o,d): d=f'{N}/{d}';os.makedirs(os.path.dirname(d),exist_ok=True);shutil.copyfile(o,d)
    poe(C+'/codigo/LICENSE.txt','LICENSE.txt');cit={}
    for f in git('-C',C+'/wiki','-c','core.quotePath=false','ls-files','*.md').split('\n'):
        if len('wiki/'+f)>LIM or not f.isascii(): raise SystemExit(f'nome de página fora do padrão do plugin: {f}')
        t=open(f'{C}/wiki/{f}',encoding='utf-8').read();poe(f'{C}/wiki/{f}','wiki/'+f);h=re.search(r'^#+\s+(.+)$',t,re.M)
        idx.append(dict(arquivo='wiki/'+f,tipo='wiki',titulo=f[:-3].split('/')[-1].replace('-',' '),url=G+'/-/wikis/'+U.quote(f[:-3])))
        for u in re.findall(r'uploads/[0-9a-f]{32}/[^)\s"\'>\]]+',t): cit.setdefault(U.unquote(u),'wiki/'+f)
    usados=set()
    for u,f in sorted(cit.items()):
        o=f'{C}/wiki/{u}'
        if not os.path.isfile(o): continue
        if len('wiki/'+u)<=LIM and u.isascii() and not re.search(r'[<>:"|?*\\]',u): poe(o,'wiki/'+u)
        elif not u.lower().endswith('.xlsx'): print('aviso: anexo da wiki do motor com nome que o Windows não aceita, ficou de fora:',u)
        if u.lower().endswith('.xlsx'):
            n=anexo(os.path.basename(u)[:-5]+'.md',70);n=n if n not in usados else n[:-3]+'-'+u.split('/')[1][:6]+'.md';usados.add(n)
            try: t=texto(o,os.path.basename(u)[:-5].replace('_',' '),'wiki/'+u)
            except Exception as e: raise SystemExit(f'planilha ilegível; nada foi gravado: {u} ({type(e).__name__}: {e})')
            os.makedirs(N+'/planos',exist_ok=True);open(f'{N}/planos/{n}','w',encoding='utf-8').write(t);idx.append(dict(arquivo='planos/'+n,tipo='plano',titulo=os.path.basename(u)[:-5].replace('_',' '),url=G+'/-/wikis/'+U.quote(f[5:-3])))
    tem=set()
    for f in git('-C',C+'/codigo','ls-files',J+'plans',J+'testmodules').split('\n'):
        d='testes/'+f[len(J):]
        if len(d)>LIM: p=d.split('/');d='/'.join(p[:3]+p[-1:])   # caminho curto o bastante para o Windows; o original fica no index.json
        if d.lower() in tem or len(d)>LIM: d=f'testes/nomes-longos/{os.path.basename(f)[:-5][:80]}-{zlib.crc32(f.encode()):08x}.java'
        tem.add(d.lower());poe(f'{C}/codigo/{f}',d);t=open(f'{C}/codigo/{f}',encoding='utf-8').read();q=re.search(r'@PublishTest(Plan|Module)\s*\(',t)
        nome=re.search(r'test(?:Plan)?Name\s*=\s*"([^"]+)"',t[q.end():]) if q else None;dis=re.search(r'displayName\s*=\s*"([^"]+)"',t[q.end():]) if q else None
        idx.append(dict(arquivo=d,tipo='teste' if q else 'auxiliar',titulo=(nome[1]+(': '+dis[1] if dis else '')) if nome else os.path.basename(f)[:-5],url=f'{G}/-/blob/master/{f}'))
    cl,ys=dependencias(C+'/codigo')
    if len(cl)<300 or len(ys)<30: raise SystemExit(f'coleta suspeita: {len(cl)} classes comuns e {len(ys)} OpenAPI no motor; nada foi gravado')
    for f in cl:
        d='comum/'+f[len(JC):]
        if len(d)>LIM: d=f'comum/nomes-longos/{os.path.basename(f)[:-5][:80]}-{zlib.crc32(f.encode()):08x}.java'
        poe(f'{C}/codigo/{f}',d);idx.append(dict(arquivo=d,tipo='auxiliar',titulo=os.path.basename(f)[:-5],url=f'{G}/-/blob/master/{f}'))
    for y in ys:
        if len(y)>LIM or not y.isascii(): raise SystemExit(f'nome de OpenAPI do motor fora do padrão do plugin: {y}')
        poe(f'{C}/codigo/{RS}{y}',y);idx.append(dict(arquivo=y,tipo='openapi',titulo=os.path.basename(y),url=f'{G}/-/blob/master/{RS}{y}'))
    if sum(x['tipo']=='teste' for x in idx)<500: raise SystemExit('coleta suspeita: poucos testes no motor; nada foi gravado')
    idx.sort(key=lambda x:x['arquivo']);json.dump(dict(commit=git('-C',C+'/codigo','rev-parse','HEAD'),data=git('-C',C+'/codigo','log','-1','--format=%cs'),itens=idx),open(N+'/index.json','w',encoding='utf-8'),ensure_ascii=False,indent=0)
    shutil.rmtree(M,ignore_errors=True);os.rename(N,M);shutil.rmtree(C,ignore_errors=True)
    print('motor:',{k:sum(x['tipo']==k for x in idx) for k in('wiki','plano','teste','openapi','auxiliar')})
if __name__=='__main__':main()
