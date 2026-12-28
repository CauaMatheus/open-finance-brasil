#!/usr/bin/env python3
"""Busca na base do Open Finance Brasil (wiki + specs). Só biblioteca padrão.
Uso: buscar.py "termos" [-n 8] [--tudo] [--em pasta-ou-seção-da-wiki] [--spec]
  --tudo  inclui versões históricas (padrão: só vigentes)   --spec  só fichas de API
  --reindexar  recria o índice"""
import sqlite3,os,re,sys,json,argparse,tempfile,hashlib,unicodedata
for s in (sys.stdout,sys.stderr):
    if hasattr(s,'reconfigure'): s.reconfigure(encoding='utf-8',errors='replace')   # console do Windows
slug=lambda s:re.sub(r'[^a-z0-9./]+','-',unicodedata.normalize('NFKD',s).encode('ascii','ignore').decode().lower())
B=os.path.join(os.path.dirname(os.path.dirname(os.path.abspath(__file__))),'conhecimento')
def dbpath():
    h=hashlib.sha1(B.encode()).hexdigest()[:10]
    d=os.path.join(os.environ.get('XDG_CACHE_HOME') or os.environ.get('LOCALAPPDATA') or os.path.expanduser('~/.cache'),'ofb-busca')
    try: os.makedirs(d,exist_ok=True)
    except OSError: d=tempfile.gettempdir()
    return os.path.join(d,h+'-v2.db')
def partes(t,n=3500):
    """Divide por título, mantendo o cabeçalho do trecho."""
    out=[];tit='';buf=[];ini=1;tam=0;cerca=False
    for i,l in enumerate(t.split('\n'),1):
        if l.startswith('```'):cerca=not cerca
        novo=not cerca and re.match(r'#{1,6} ',l)
        if buf and (novo or tam>n): out.append((tit,ini,'\n'.join(buf)));buf=[];tam=0;ini=i
        if novo:tit=l.lstrip('# ').strip()
        buf.append(l);tam+=len(l)
    if buf:out.append((tit,ini,'\n'.join(buf)))
    return out
def indexar(p):
    tmp=p+f'.{os.getpid()}';c=sqlite3.connect(tmp)
    c.execute("create virtual table t using fts5(titulo,secao,texto,arquivo unindexed,linha unindexed,hist unindexed,data unindexed,url unindexed,rota unindexed,tokenize='unicode61 remove_diacritics 2')")
    for x in json.load(open(B+'/docs/index.json',encoding='utf-8')):
        s=open(f"{B}/docs/{x['arquivo']}",encoding='utf-8').read();fim=s.index('\n---\n',4)+5;off=s[:fim].count('\n')
        c.executemany('insert into t values(?,?,?,?,?,?,?,?,?)',[(x['titulo'],a,b,'docs/'+x['arquivo'],l+off,int(x['historico']),x['atualizado'],x['url'],slug(x['caminho'].replace('/',' ').replace(' > ','/')+'/'+x['titulo'].replace('/',' '))) for a,l,b in partes(s[fim:]) if len(b)>40])
    for d,rot in (('specs','Especificação'),('seguranca-repo','Segurança (repositório)')):
        for f in sorted(os.listdir(f'{B}/{d}')) if os.path.isdir(f'{B}/{d}') else []:
            if f.endswith('.md'):
                s=open(f'{B}/{d}/{f}',encoding='utf-8').read()
                c.executemany('insert into t values(?,?,?,?,?,?,?,?,?)',[(f'{rot} {f[:-3]}',a,b,f'{d}/{f}',l,0,'','','') for a,l,b in partes(s)])
    c.commit();c.close();os.replace(tmp,p)
def main():
    a=argparse.ArgumentParser(description=__doc__,formatter_class=argparse.RawDescriptionHelpFormatter)
    a.add_argument('q',nargs='*');a.add_argument('-n',type=int,default=8);a.add_argument('--tudo',action='store_true');a.add_argument('--em',default='');a.add_argument('--spec',action='store_true');a.add_argument('--reindexar',action='store_true')
    o=a.parse_args();p=dbpath()
    if o.reindexar or not os.path.exists(p) or os.path.getmtime(p)<os.path.getmtime(B+'/docs/index.json'): indexar(p)
    if not o.q:return
    c=sqlite3.connect(p);tk=[w for w in re.findall(r'[\w]+',' '.join(o.q),re.U)]
    tk=[w for w in tk if len(w)>2 or w.isdigit()] or tk
    w='';ar=[]
    if not o.tudo:w+=' and hist=0'
    if o.em:w+=' and (arquivo like ? or rota like ?)';ar+=[f'%{o.em}%',f'%{slug(o.em)}%']
    if o.spec:w+=" and arquivo like 'specs/%'"
    r=[]
    for op in(' AND ',' OR '):
        q=op.join(f'"{x}"' + ('' if x.isupper() or len(x)<5 else '*') for x in tk)
        r=c.execute(f"select titulo,secao,arquivo,linha,hist,data,url,snippet(t,2,'«','»',' … ',40) from t where t match ?{w} order by bm25(t,6,4,1) limit ?",[q]+ar+[o.n]).fetchall()
        if r:break
    if not r:print('Nada encontrado.'+('' if o.tudo else ' Tente --tudo (inclui histórico).'));return
    for t,s,f,l,h,d,u,sn in r:
        print(f"## {t}{' › '+s if s and s!=t else ''}{'  [HISTÓRICO]' if h else ''}\n{os.path.join(B,*f.split('/'))}:{l}"+(f'  (atualizado {d})' if d else '')+(f'\n{u}' if u else '')+'\n'+re.sub(r'\s+',' ',sn)+'\n')
if __name__=='__main__':main()
