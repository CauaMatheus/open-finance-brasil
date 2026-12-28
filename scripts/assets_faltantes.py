"""Baixa anexos citados nas páginas que o inventário da busca do Confluence não listou. 1 req/s, retomável.
Grava raw/meta/asset_ausentes.json com os que a própria wiki não entrega (404 etc.)."""
import json,os,sys,time,urllib.request,urllib.error,urllib.parse as U
R=os.path.dirname(os.path.dirname(os.path.abspath(__file__)));sys.path.insert(0,R+'/scripts');from nomes import anexo
M=json.load(open(R+'/raw/meta/asset_map.json'))
loc=lambda p,n:f"{R}/raw/{M.get(f'{p}/{n}',f'assets/{p}/{anexo(n)}')}"
alvo=[(p,n) for p,n in json.load(open(R+'/raw/meta/referenced.json')) if not os.path.exists(loc(p,n))]
print('faltantes',len(alvo),flush=True);aus=[];ok=0;last=0
for p,n in alvo:
    for i in range(4):
        time.sleep(max(0,1-(time.time()-last)));last=time.time()
        try:
            x=urllib.request.urlopen(urllib.request.Request(f'https://openfinancebrasil.atlassian.net/wiki/download/attachments/{p}/{U.quote(n)}?api=v2',headers={'User-Agent':'docs-mirror/1.0'}),timeout=60)
            b=x.read()
            if 'text/html' in x.headers.get('Content-Type','') and not n.lower().endswith(('.html','.htm')):aus.append((p,n,'página HTML (login ou erro)'));break
            o=loc(p,n);os.makedirs(os.path.dirname(o),exist_ok=True);open(o+'.part','wb').write(b);os.replace(o+'.part',o);ok+=1;break
        except urllib.error.HTTPError as e:
            if e.code in(429,500,502,503,504):time.sleep(int(e.headers.get('Retry-After') or 0) or 5*2**i);continue
            aus.append((p,n,e.code));break
        except Exception:time.sleep(5*2**i)
    else:aus.append((p,n,'esgotou tentativas'))
json.dump(aus,open(R+'/raw/meta/asset_ausentes.json','w'),ensure_ascii=False,indent=0);print('FIM',ok,'baixados',len(aus),'ausentes')
