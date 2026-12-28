"""raw/pages/*.json -> docs/**/*.md + docs/index.json. Reexecutável."""
import json,glob,re,os,sys,shutil,unicodedata,urllib.parse as U
from bs4 import BeautifulSoup
from markdownify import MarkdownConverter
R=os.path.dirname(os.path.dirname(os.path.abspath(__file__)));H='https://openfinancebrasil.atlassian.net';K=R+'/open-finance-brasil/conhecimento'
def slug(s,n=70):
    s=unicodedata.normalize('NFKD',s).encode('ascii','ignore').decode().lower()
    return re.sub(r'[^a-z0-9.]+','-',s).strip('-.')[:n].strip('-.') or 'sem-titulo'
P={}
for f in glob.glob(R+'/raw/pages/*.json'):
    try:p=json.load(open(f));P[p['id']]=p
    except ValueError:pass
root='17367041'
def folder(a): return slug(a['title'],45)
kids={p['ancestors'][-1]['id'] for p in P.values() if p['ancestors']}
longo={};used=set()   # caminho longo: só para reconhecer páginas (lista SUP); não vai para o disco
for i,p in P.items():
    anc=[folder(a) for a in p['ancestors'] if a['id']!=root]
    s=slug(p['title'])
    b='/'.join(anc+([slug(p['title'],45),'_index'] if i in kids and i!=root else [s]))
    if p['type']=='blogpost': b='blog/'+p['version']['when'][:10]+'-'+s
    if b in used: b+='-'+i
    used.add(b);longo[i]=b+'.md'
HISTRE=re.compile(r'(?i)hist[óo]rico d(e|as) (espec|guias|seguran)|hist[óo]rico da p[áa]gina|.*arquivo hist[óo]rico')
def titulos(p): return [a['title'] for a in p['ancestors'] if a['id']!=root]+[p['title']]
def superado(i): return next((b for a,b in SUP if a.search('/'+longo[i])),None)
def historico(i): return bool(superado(i)) or any(HISTRE.match(b) or 'Versões Anteriores' in b or re.match(r'v\.2[0-5]\.',b.strip()) for b in titulos(P[i]))
# Caminho em disco: docs/[hist/]<área>/<seção>/<página>.md, curto o bastante para o limite de 260 caracteres do Windows
AREAS=[(r'especificacoes-de-apis/dados-cadastrais','dc'),(r'especificacoes-de-apis/dados-abertos','da'),(r'especificacoes-de-apis/servicos-sv','sv'),(r'especificacoes-de-apis/portabilidade','pc'),(r'especificacoes-de-apis/webhook','webhook'),(r'especificacoes-de-apis/','apis'),
 (r'especificacoes-de-integracao/plataforma-de-coleta','pcm'),(r'especificacoes-de-integracao/','integ'),(r'diretrizes-tecnicas-e-operacionais/v\.2\d\.','ux'),(r'diretrizes-tecnicas-e-operacionais/monitoramento','monit'),(r'diretrizes-tecnicas-e-operacionais/','ops'),
 (r'seguranca/','seg'),(r'certificacao','cert'),(r'blog/','blog')]
def area(l): return next((n for r,n in AREAS if re.match(r,l)),'geral')
def montar():
    pastas={};usadas={};paths={};nomes=set()
    sec={i:(P[i]['title'],historico(i),area(longo[i])) for i in kids&set(P) if i!=root}
    for i,p in P.items():   # pastas do Confluence não têm página própria, mas também são seções
        for n,a in enumerate(p['ancestors']):
            if a['id'] in P or a['id']==root: continue
            t=[x['title'] for x in p['ancestors'][:n+1] if x['id']!=root]
            sec.setdefault(a['id'],(a['title'],any(HISTRE.match(b) or 'Versões Anteriores' in b or re.match(r'v\.2[0-5]\.',b.strip()) for b in t),area(longo[i])))
    for i in sorted(sec,key=int):
        t,velha,ar=sec[i];d=('hist/' if velha else '')+ar+'/'+slug(t,32)
        if d in usadas: d+='-'+i
        usadas[d]=i;pastas[i]=d
    for i in sorted(P,key=int):
        p=P[i];h='hist/' if historico(i) else '';pai=p['ancestors'][-1]['id'] if p['ancestors'] else None
        if i in pastas and i in P: b=pastas[i]+'/_index'
        elif p['type']=='blogpost': b='blog/'+p['version']['when'][:10]+'-'+slug(p['title'],44)
        else:
            d=pastas.get(pai) or h+area(longo[i])
            if h and not d.startswith('hist/'): d='hist/'+d
            b=d+'/'+slug(p['title'],44)
        if b in nomes: b+='-'+i
        nomes.add(b);paths[i]=b+'.md'
    return paths
def speclocal(u):
    m=re.search(r'openapi/(?:swagger-apis/)?([\w-]+)/\?urls\.primaryName=([\w.\-]+)',u) or re.search(r'swagger-apis/([\w-]+)/([\w.\-]+)\.ya?ml',u)
    n=re.search(r'all-services-repo/api_([^/]+)/\?urls\.primaryName=([\w.\-]+)',u)
    if n: m=(0,ASR.get(U.unquote(n[1]).strip('\u200b').replace('_-_open_finance_brasil',''),'?'),n[2])
    if m:
        f=f'openapi/{m[1]}/{m[2]}.yaml'
        return 'conhecimento/'+f if os.path.exists(K+'/'+f) else None
sys.path.insert(0,R+'/scripts')
from specs import AS as ASR
missing=set();assets=set()
SUP=[(re.compile(a),b) for a,b in [
 (r'/v2\.6\.0-beta\.1-dc-emprestimos/','Empréstimos v2.6.0 e v2.7.0'),
 (r'/problemas-conhecidos-das-especificacoes/.*(fase-1|fase-3|v1\.0\.x)','páginas das versões atuais de cada API'),
 (r'/lancamento-escalonado/','sem substituto: histórico da Fase 3'),
 (r'guias-de-implement/(agendamento-recorrente|transferencias-inteligentes)\.md','specs payments-5.0.0 e automatic-payments-2.2.1'),
 (r'/2\.6\.2-taxa-de-conversao-v[23]\.md','2.6.2 Taxa de conversão v4 (vigente)'),
 (r'/efetivacao-de-pagamento-v1\.md','Efetivação de pagamento v2 (vigente)'),
 (r'proximos-ciclos-de-monitoramento-da-jornada','17º ciclo de monitoramento da jornada')]]
paths=montar()
sys.path.insert(0,R+'/scripts');import nomes
AMAP=json.load(open(R+'/raw/meta/asset_map.json')) if os.path.exists(R+'/raw/meta/asset_map.json') else {}
AUS={(x[0],x[1]) for x in json.load(open(R+'/raw/meta/asset_ausentes.json'))} if os.path.exists(R+'/raw/meta/asset_ausentes.json') else set()
def destino(p,n,here):
    if (p,n) in AUS or n.lower().endswith(('.mp4','.mov','.webm')):   # ausente na wiki ou vídeo: link para o original
        return f'https://openfinancebrasil.atlassian.net/wiki/download/attachments/{p}/{U.quote(n)}'
    return U.quote(os.path.relpath(AMAP.get(f'{p}/{n}',f'assets/{p}/{nomes.anexo(n)}'),'docs/'+here))
class C(MarkdownConverter):
    def convert_pre(self,el,text,parent_tags=None,**k): return '\n\n```\n'+el.get_text().strip('\n')+'\n```\n\n'
def conv(p):
    here=os.path.dirname(paths[p['id']])
    s=BeautifulSoup(p['body']['export_view']['value'],'lxml')
    for t in s(['style','script']): t.decompose()
    for t in s.select('.expand-control-icon,.toc-macro,.confluence-information-macro-icon'): t.decompose()
    er=[d for d in s.select('div.error') if 'excerpt-include' in d.get_text()]
    if er:
        st=p['body']['storage']['value'];mm=[m for m in re.findall(r'<ac:structured-macro[^>]*ac:name="excerpt-include".*?</ac:structured-macro>',st,re.S) if 'ri:content-title' not in m or 'GDEDU:' in m]
        for k,d in enumerate(er):
            nm=re.search(r'ac:name="name">([^<]*)',mm[k]) if len(mm)==len(er) else None
            d.name='p';ok=nm and nm[1] in st.replace(mm[k],'')
            d.string=f'[{nm[1]}: texto definido nesta mesma página]' if ok else f'[Trecho ausente na fonte oficial'+(f': {nm[1]}' if nm else '')+']'
    for t in s.select('.expand-control'):
        h=s.new_tag('p');b=s.new_tag('strong');b.string='▸ '+t.get_text(' ',strip=True);h.append(b);t.replace_with(h)
    for t in s.find_all('iframe'):
        u=t.get('src','');l=speclocal(u);n=s.new_tag('p')
        n.append(f'[Conteúdo incorporado: {u}'+(f' — cópia local: {l}' if l else '')+']');t.replace_with(n)
        if not l:missing.add(u)
    for t in s.find_all('img'):
        u=t.get('src','');m=re.search(r'/(?:download/(?:attachments|thumbnails))/(\d+)/([^?]+)',u)
        if m:
            fn=U.unquote_plus(m[2]) if '%' in m[2] or '+' in m[2] else m[2]
            assets.add((m[1],fn))
            t['src']=destino(m[1],fn,here);t['alt']=t.get('alt') or fn
        elif 'api.media' in u or '/images/icons' in u or '/emoticons' in u: t.replace_with(t.get('alt') or '')
    for t in s.find_all('a',href=True):
        u=t['href'];m=re.search(r'/pages/(?:viewpage\.action\?pageId=)?(\d+)',u)
        a=re.search(r'/download/attachments/(\d+)/([^?]+)',u)
        if a: assets.add((a[1],U.unquote_plus(a[2])));t['href']=destino(a[1],U.unquote_plus(a[2]),here)
        elif m and m[1] in paths: t['href']=U.quote(os.path.relpath(paths[m[1]],here or '.'))
        elif u.startswith('/wiki'): t['href']=H+u
    # tabelas: expande mesclas, achata blocos dentro das células
    for tb in reversed(s.find_all('table')):
        grid={};rows=[r for r in tb.find_all('tr') if r.find_parent('table') is tb];W=0
        for y,r in enumerate(rows):
            x=0
            for c in r.find_all(['td','th'],recursive=False):
                while (y,x) in grid:x+=1
                num=lambda k:max(1,int(re.sub(r'\D','',str(c.get(k,1))) or 1))
                rs,cs=min(num('rowspan'),len(rows)-y),num('colspan')
                h=c.decode_contents()
                for d in range(rs):
                    for e in range(cs): grid[y+d,x+e]=h if e==0 else ''
                x+=cs;W=max(W,x)
        if not W: continue
        out=[]
        for y in range(len(rows)):
            L=[]
            for x in range(W):
                q=BeautifulSoup(grid.get((y,x),''),'lxml')
                md=C(heading_style='ATX',bullets='-',escape_underscores=False,escape_asterisks=False).convert_soup(q).strip()
                md=re.sub(r'```\w*\n?','`',md)
                md=re.sub(r'\s*\n\s*','<br>',re.sub(r'(?<!\\)\|',r'\\|',md));L.append(md)
            if any(L) : out.append('| '+' | '.join(L)+' |')
        if tb.find_parent('table'): tb.replace_with(' '.join(o.strip('| ') for o in out)); continue
        if out: out.insert(1,'|'+'---|'*W)
        n=s.new_tag('pre');n['data-t']='1';n.string='\n'.join(out);tb.replace_with(n)
    keep=[]
    for n in s.select('pre[data-t]'): keep.append(n.string or '');n.replace_with(f'\n\nTTBL{len(keep)-1}ENDT\n\n')
    md=C(heading_style='ATX',bullets='-',escape_underscores=False,escape_asterisks=False).convert_soup(s)
    md=re.sub(r'TTBL(\d+)ENDT',lambda m:'\n\n'+keep[int(m[1])]+'\n\n',md)
    return re.sub(r'\n{3,}','\n\n',re.sub(r'[ \t]+\n','\n',md)).strip()
import hashlib
SIG=hashlib.sha1(open(os.path.abspath(__file__),'rb').read()+open(R+'/scripts/specs.py','rb').read()+(open(R+'/raw/meta/asset_map.json','rb').read() if AMAP else b'')+repr(sorted(AUS)).encode()).hexdigest()
PSIG=hashlib.sha1((repr(sorted(paths.items()))+open(R+'/scripts/nomes.py').read()).encode()).hexdigest()
def one(i):
    h=hashlib.sha1((SIG+PSIG+paths[i]+json.dumps(P[i],sort_keys=True)).encode()).hexdigest();cf=f'{R}/raw/cache/{i}.json'
    if os.path.exists(cf):
        c=json.load(open(cf))
        if c['h']==h:
            o=f'{K}/docs.novo/{paths[i]}';os.makedirs(os.path.dirname(o),exist_ok=True);open(o,'w').write(c['t']);return c['m'],[tuple(b) for b in c['b']],set(c['mi']),{tuple(a) for a in c['a']}
    r=_one(i);m,b,mi,a=r
    json.dump(dict(h=h,m=m,b=b,mi=sorted(mi),a=sorted(a),t=open(f'{K}/docs.novo/{paths[i]}').read()),open(cf,'w'),ensure_ascii=False);return r
FILHAS={}
for i in sorted(P,key=lambda i:(longo[i],int(i))):
    if P[i]['ancestors']: FILHAS.setdefault(P[i]['ancestors'][-1]['id'],[]).append(i)
def filhas(i):
    if i not in FILHAS or i==root: return ''
    here=os.path.dirname(paths[i]);return '\n## Páginas desta seção\n\n'+''.join(f"- [{P[f]['title'].strip()}]({U.quote(os.path.relpath(paths[f],here))})\n" for f in FILHAS[i])
def _one(i):
    p=P[i];bad=[];missing.clear();assets.clear()
    md=conv(p);bc=[a['title'] for a in p['ancestors'] if a['id']!=root]
    hist=historico(i)
    meta=dict(id=i,titulo=p['title'].strip(),url=H+'/wiki'+p['_links']['webui'],atualizado=p['version']['when'][:10],versao_pagina=p['version']['number'],caminho=' > '.join(bc),historico=hist)
    if superado(i): meta['superado_por']=superado(i)
    o=f'{K}/docs.novo/{paths[i]}';os.makedirs(os.path.dirname(o),exist_ok=True)
    open(o,'w').write('---\n'+''.join(f'{k}: {json.dumps(v,ensure_ascii=False)}\n' for k,v in meta.items())+'---\n\n# '+meta['titulo']+'\n\n'+md+'\n'+filhas(i))
    words=lambda t:set(re.findall(r'\w{4,}',t))
    q=BeautifulSoup(p['body']['export_view']['value'],'lxml');[t.decompose() for t in q(['style','script'])];[t.decompose() for t in q.select('.toc-macro')]
    a=words(q.get_text(' '));miss=a-words(md)
    if a and len(miss)/len(a)>.02: bad.append((round(len(miss)/len(a),2),longo[i],sorted(miss)[:5]))
    if not md and len(p['body']['storage']['value'])>0: bad.append((1,'VAZIA '+paths[i],re.findall(r'ac:name="(\w+)"',p['body']['storage']['value'])[:3]))
    return meta|{'arquivo':paths[i],'chars':len(md)},bad,set(missing),set(assets)
if __name__=='__main__':
    os.makedirs(R+'/raw/cache',exist_ok=True);shutil.rmtree(K+'/docs.novo',ignore_errors=True);idx=[];bad=[]
    import multiprocessing as mp
    AM=set();MM=set()
    with mp.get_context('fork').Pool(max(1,min(14,(os.cpu_count() or 2)-2))) as pool:
        for m,b,mi,ass in pool.imap_unordered(one,list(P),chunksize=16):
            idx.append(m);bad+=b;MM|=mi;AM|=ass
    missing=MM;assets=AM
    idx.sort(key=lambda x:x['arquivo']);json.dump(idx,open(K+'/docs.novo/index.json','w'),ensure_ascii=False,indent=0)
    shutil.rmtree(K+'/docs.velho',ignore_errors=True)
    if os.path.exists(K+'/docs'): os.rename(K+'/docs',K+'/docs.velho')
    os.rename(K+'/docs.novo',K+'/docs');shutil.rmtree(K+'/docs.velho',ignore_errors=True)
    json.dump(sorted(assets),open(R+'/raw/meta/referenced.json','w'),ensure_ascii=False)
    print('paginas',len(idx),'historicas',sum(x['historico'] for x in idx),'chars atuais',sum(x['chars'] for x in idx if not x['historico']),'hist',sum(x['chars'] for x in idx if x['historico']))
    print('anexos referenciados',len(assets));print('iframes sem copia',len(missing),*sorted(missing)[:30],sep='\n ')
    bad.sort(reverse=True);print('perda de texto',len(bad),*bad[:25],sep='\n ')
