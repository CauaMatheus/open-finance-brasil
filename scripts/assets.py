"""Baixa anexos únicos (nome+tamanho+tipo), referenciados e atuais primeiro. Retomável. Respeita 1 req/s."""
import json,os,re,time,urllib.request,urllib.error,sys,collections
R=os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
K=R+'/open-finance-brasil/conhecimento'
A=json.load(open(R+'/raw/meta/attachments.json'));ref={tuple(x) for x in json.load(open(R+'/raw/meta/referenced.json'))}
idx={x['id']:x for x in json.load(open(K+'/docs/index.json'))}
sys.path.insert(0,R+'/scripts');from nomes import anexo as safe
G=collections.defaultdict(list)
for a in A.values():
    p=str(a.get('pageId') or a.get('blogPostId') or '')
    if p in idx: G[a['title'],a['fileSize'],a['mediaType']].append((p,a))
def pri(k):
    v=G[k];r=[(p,k[0]) in ref for p,_ in v];cur=any(x and not idx[p]['historico'] for x,(p,_) in zip(r,v))
    return (0 if cur else 1 if any(r) else 2, -max(int(idx[p]['atualizado'].replace('-','')) for p,_ in v))
order=sorted(G,key=pri);tot=sum(k[1] for k in order)
c=collections.Counter(pri(k)[0] for k in order);print('no espaço OF',sum(map(len,G.values())),'únicos',len(order),'GB',round(tot/1e9,2),'prioridades',dict(c))
print('tipos',collections.Counter(k[2] for k in order).most_common(12));print('maiores',[(k[0],k[1]//10**6) for k in sorted(order,key=lambda k:-k[1])[:8]],flush=True)
M={};plan=[]
for k in order:
    # mantém o arquivo já baixado, para não duplicar quando a ordem do inventário muda
    p,a=min(G[k],key=lambda t:(not os.path.exists(f'{R}/raw/assets/{t[0]}/{safe(k[0])}'),idx[t[0]]['historico'],int(t[0])));dst=f'assets/{p}/{safe(k[0])}'
    for q,_ in G[k]: M[f'{q}/{k[0]}']=dst
    plan.append((dst,a,k[1]))
json.dump(M,open(R+'/raw/meta/asset_map.json','w'),ensure_ascii=False)
if '--plan' in sys.argv or tot>10e9: sys.exit()
last=0;fail=[];n=0
for dst,a,size in plan:
    o=R+'/raw/'+dst
    if os.path.exists(o) and (os.path.getsize(o)==size or (not size and os.path.getsize(o))): continue
    os.makedirs(os.path.dirname(o),exist_ok=True)
    for i in range(5):
        time.sleep(max(0,1-(time.time()-last)));last=time.time()
        try:
            r=urllib.request.urlopen(urllib.request.Request('https://openfinancebrasil.atlassian.net/wiki'+a['downloadLink'],headers={'User-Agent':'docs-mirror/1.0'}),timeout=120)
            b=r.read();open(o+'.part','wb').write(b);os.replace(o+'.part',o)
            if len(b)!=size: fail.append((dst,f'tamanho {len(b)} != {size}'))
            break
        except urllib.error.HTTPError as e:
            if e.code in(429,500,502,503,504): time.sleep(int(e.headers.get('Retry-After') or 0) or 5*2**i);continue
            fail.append((dst,e.code));break
        except Exception as e: time.sleep(5*2**i)
    else: fail.append((dst,'esgotou tentativas'))
    n+=1
    if n%100==0: print(n,'baixados; falhas',len(fail),flush=True)
json.dump(fail,open(R+'/raw/meta/asset_fail.json','w'),ensure_ascii=False);print('DONE',n,'falhas',len(fail),flush=True)
