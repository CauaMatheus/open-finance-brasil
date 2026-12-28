"""Baixa anexos citados nas páginas que o inventário da busca do Confluence não listou. 1 req/s, retomável.
Grava raw/meta/asset_ausentes.json com os que a própria wiki não entrega (404 etc.)."""
import json,os,re,time,urllib.request,urllib.error,urllib.parse as U
R=os.path.dirname(os.path.dirname(os.path.abspath(__file__)));K=R+'/open-finance-brasil/conhecimento'
D=K+'/docs';alvo={}
for r,_,fs in os.walk(D):
    for f in fs:
        if not f.endswith('.md'):continue
        t=open(os.path.join(r,f),encoding='utf8').read()
        for m in re.finditer(r'\]\(<?([^)>\s]*assets/[^)>]*)>?\)',t):
            if m[1].startswith('http'):continue
            q=os.path.normpath(os.path.join(r,U.unquote(m[1].split('#')[0])));g=re.match(re.escape(K)+r'/assets/(\d+)/([^/]+)$',q)
            if g and not os.path.exists(q):alvo[g[1],g[2]]='historico: true' in t[:1500] and alvo.get((g[1],g[2]),True)
AUS=R+'/raw/meta/asset_ausentes.json'
for p,n,_ in (json.load(open(AUS)) if os.path.exists(AUS) else []): alvo.setdefault((p,n),True)
print('faltantes únicos',len(alvo),'em páginas vigentes',sum(not v for v in alvo.values()),flush=True)
aus=[];ok=0;last=0
for (p,n) in sorted(alvo,key=lambda k:alvo[k]):
    for i in range(4):
        time.sleep(max(0,1-(time.time()-last)));last=time.time()
        try:
            x=urllib.request.urlopen(urllib.request.Request(f'https://openfinancebrasil.atlassian.net/wiki/download/attachments/{p}/{U.quote(n)}?api=v2',headers={'User-Agent':'docs-mirror/1.0'}),timeout=60)
            b=x.read();ct=x.headers.get('Content-Type','')
            if 'text/html' in ct and not n.lower().endswith(('.html','.htm')):aus.append((p,n,'página HTML (login ou erro)'));break
            o=f'{K}/assets/{p}/{n}';os.makedirs(os.path.dirname(o),exist_ok=True);open(o+'.part','wb').write(b);os.replace(o+'.part',o);ok+=1;break
        except urllib.error.HTTPError as e:
            if e.code in(429,500,502,503,504):time.sleep(int(e.headers.get('Retry-After') or 0) or 5*2**i);continue
            aus.append((p,n,e.code));break
        except Exception:time.sleep(5*2**i)
    else:aus.append((p,n,'esgotou tentativas'))
    if (ok+len(aus))%25==0:print(ok,'ok',len(aus),'ausentes',flush=True)
json.dump(aus,open(R+'/raw/meta/asset_ausentes.json','w'),ensure_ascii=False,indent=0);print('FIM',ok,'baixados',len(aus),'ausentes')
