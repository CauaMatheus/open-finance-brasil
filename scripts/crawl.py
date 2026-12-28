"""Baixa páginas (storage + export_view) e inventário de anexos do espaço OF. Retomável."""
import json,time,sys,os,urllib.request,urllib.error,urllib.parse
ROOT=os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
H='https://openfinancebrasil.atlassian.net'; W=H+'/wiki'
last=0
def get(url,tries=7):
    global last
    for i in range(tries):
        time.sleep(max(0,1-(time.time()-last))); last=time.time()
        try:
            r=urllib.request.urlopen(urllib.request.Request(url,headers={'User-Agent':'docs-mirror/1.0','Accept':'application/json'}),timeout=120)
            return json.load(r)
        except urllib.error.HTTPError as e:
            if e.code in(405,429,500,502,503,504): time.sleep(int(e.headers.get('Retry-After') or 0) or 5*2**i); continue
            raise
        except Exception as e: print('retry',e,flush=True); time.sleep(5*2**i)
    raise RuntimeError(url)
def nxt(d,cur):
    n=d.get('_links',{}).get('next')
    if not n: return None
    return n if n.startswith('http') else (H+n if n.startswith('/wiki') else W+n)
def pages(typ):
    url=f'{W}/rest/api/content?spaceKey=OF&type={typ}&status=current&limit=25&expand=body.storage,body.export_view,ancestors,version,metadata.labels'
    n=0;ids=set()
    while url:
        d=get(url)
        for p in d['results']:
            json.dump(p,open(f'{ROOT}/raw/pages/{p["id"]}.json','w'),ensure_ascii=False); n+=1; ids.add(p['id'])
        print(typ,n,flush=True); url=nxt(d,url)
    return ids
def limpar(vistos):
    """Tira da base o que saiu da wiki (move para raw/removidas). Se faltar mais de 5%, desconfia da coleta e não mexe."""
    fora=[f for f in os.listdir(ROOT+'/raw/pages') if f.endswith('.json') and f[:-5] not in vistos]
    if len(fora)>0.05*max(1,len(vistos)): raise SystemExit(f'coleta suspeita: {len(fora)} páginas não vistas; nada removido')
    os.makedirs(ROOT+'/raw/removidas',exist_ok=True)
    for f in fora: os.replace(f'{ROOT}/raw/pages/{f}',f'{ROOT}/raw/removidas/{f}')
    print('removidas da wiki',len(fora),fora[:20],flush=True)
def atts(raiz=ROOT,titulos=None):
    """Inventário de anexos. Com titulos, só os que têm esses nomes."""
    q='space=OF and type=attachment';lotes=[q] if titulos is None else [q+' and title in ('+','.join('"'+t.replace('\\','\\\\').replace('"','\\"')+'"' for t in titulos[i:i+15])+')' for i in range(0,len(titulos),15)]
    out={}; urls=[f'{W}/rest/api/content/search?cql={urllib.parse.quote(x)}&limit=250&expand=container,extensions,version' for x in lotes]
    url=urls.pop(0) if urls else None
    while url:
        d=get(url)
        for a in d['results']:
            x=a.get('extensions',{});out[a['id']]=dict(id=a['id'],title=a['title'],fileSize=x.get('fileSize'),mediaType=x.get('mediaType'),pageId=str(a.get('container',{}).get('id','')),downloadLink=a['_links'].get('download'),quando=a.get('version',{}).get('when'))
        print('att',len(out),flush=True); url=nxt(d,url) or (urls.pop(0) if urls else None)
    json.dump(out,open(f'{raiz}/raw/meta/attachments.json','w'),ensure_ascii=False)
if __name__=='__main__':
    ('--atts' in sys.argv) or limpar(pages('page')|pages('blogpost')); atts(); print('DONE',flush=True)
