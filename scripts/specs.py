"""OpenAPI -> specs/<api>.md (ficha legível) + specs/versoes.json. Fontes: repos api-*, openapi/, pcm-specs."""
import yaml,glob,os,re,json,shutil,multiprocessing as mp
R=os.path.dirname(os.path.dirname(os.path.abspath(__file__)));RP=R+'/raw/repos/'
L=getattr(yaml,'CSafeLoader',yaml.SafeLoader)
def key(v):
    m=re.match(r'v?(\d+)\.(\d+)\.(\d+)(?:-(.*))?',str(v),re.I)
    if not m:return(0,0,0,0,'')
    return(int(m[1]),int(m[2]),int(m[3]),0 if m[4] else 1,(m[4] or '').lower())
def esc(t): return re.sub(r'\s*\n\s*','<br>',str(t or '').strip()).replace('|','\\|')
def render(a):
    f,name,ver=a
    try:d=yaml.load(open(f,encoding='utf-8-sig'),Loader=L)
    except Exception as e:return name,ver,f,None,'ERRO '+str(e)[:200]
    def ref(x,n=0):
        while isinstance(x,dict) and '$ref' in x and n<20:
            q=x['$ref']
            if not q.startswith('#/'):return {'description':'ref externa '+q}
            y=d
            for k in q[2:].split('/'):
                y=y.get(k.replace('~1','/').replace('~0','~'),{}) if isinstance(y,dict) else {}
            x=y;n+=1
        return x or {}
    rows=[]
    def walk(s,p,req,dep,seen):
        r=s.get('$ref') if isinstance(s,dict) else None
        if r in seen or dep>14: rows.append((p,'(recursivo)','','','',''));return
        if r: seen=seen|{r}
        s=ref(s)
        if not isinstance(s,dict):return
        t=s.get('type') or ('object' if 'properties' in s else '')
        con=[f'{k}={s[k]}' for k in('format','minLength','maxLength','minimum','maximum','minItems','maxItems','pattern','default') if k in s]
        en=s.get('enum');it=ref(s.get('items',{})) if t=='array' else {}
        if t=='array':
            t='array<'+str(it.get('type') or 'object')+'>'
            if 'enum' in it:en=it['enum']
            con+=[f'item.{k}={it[k]}' for k in('format','maxLength','pattern') if k in it]
        if p: rows.append((p,t,'sim' if req else 'não',' '.join(con),', '.join(map(str,en)) if en else '',s.get('description') or it.get('description') or ''))
        def props(o,pp):
            rq=set(o.get('required') or [])
            for k,v in (o.get('properties') or {}).items(): walk(v,(pp+'.' if pp else '')+k,k in rq,dep+1,seen)
            for c in('allOf','oneOf','anyOf'):
                for i,v in enumerate(o.get(c) or []):
                    vv=ref(v)
                    if c!='allOf': rows.append((f'{pp or "(raiz)"} «{c} {i+1}»',vv.get('title') or (v.get('$ref','').split('/')[-1] if isinstance(v,dict) else ''),'','',', '.join(map(str,vv.get('enum',[]))),vv.get('description','')))
                    rr=v.get('$ref') if isinstance(v,dict) else None
                    if rr in seen:continue
                    if isinstance(vv.get('properties'),dict) or any(q in vv for q in('allOf','oneOf','anyOf')):props(vv,pp)
            if isinstance(o.get('additionalProperties'),dict) and o['additionalProperties']: walk(o['additionalProperties'],(pp+'.' if pp else '')+'{chave}',False,dep+1,seen)
        props(s,p)
        if it and ('properties' in it or any(q in it for q in('allOf','oneOf','anyOf'))): props(it,p+'[]')
    def table(sc):
        rows.clear();walk(sc,'',False,0,frozenset())
        if not rows:
            z=ref(sc);return '`'+esc(z.get('type','sem esquema'))+'` '+esc(z.get('description',''))+'\n'
        return '| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |\n|---|---|---|---|---|---|\n'+''.join(f'| `{a}` | {esc(b)} | {c} | {("`"+esc(e)+"`") if e else ""} | {esc(g)} | {esc(h)} |\n' for a,b,c,e,g,h in rows)
    i=d.get('info',{});o=[f'# {i.get("title",name)} — {i.get("version",ver)}','',f'Fonte: `conhecimento/openapi/{name}/{ver}.yaml`','','## Descrição geral','',str(i.get('description','')).strip(),'','Servidores: '+', '.join(s.get('url','') for s in d.get('servers') or []),'','## Endpoints','','| Método | Caminho | Resumo |','|---|---|---|']
    M=('get','post','put','patch','delete');ops=[(m,p,x[m],x) for p,x in (d.get('paths') or {}).items() for m in M if m in (x or {})]
    o+=[f'| {m.upper()} | `{p}` | {esc(q.get("summary"))} |' for m,p,q,_ in ops]
    shared={}
    for m,p,q,x in ops:
        o+=['',f'## {m.upper()} {p}','',str(q.get('description') or q.get('summary') or '').strip(),'']
        if q.get('security') is not None:
            o+=['Segurança: '+'; '.join(k+' ['+', '.join(map(str,v or []))+']' for s in q['security'] for k,v in s.items()),'']
        ps=[ref(z) for z in (x.get('parameters') or [])+(q.get('parameters') or [])]
        if ps:
            o+=['### Parâmetros','','| Nome | Em | Obrig. | Restrições | Descrição |','|---|---|---|---|---|']
            for z in ps:
                s=ref(z.get('schema',{}));c=' '.join(f'{k}={s[k]}' for k in('type','format','enum','minimum','maximum','maxLength','pattern','default') if k in s)
                o.append(f'| `{z.get("name")}` | {z.get("in")} | {"sim" if z.get("required") else "não"} | `{esc(c)}` | {esc(z.get("description"))} |')
            o.append('')
        rb=ref(q.get('requestBody',{}))
        for ct,z in (rb.get('content') or {}).items(): o+=[f'### Corpo da requisição ({ct})','',table(z.get('schema',{}))]
        for code,z in (q.get('responses') or {}).items():
            r0=z.get('$ref') if isinstance(z,dict) else None;z=ref(z);k=json.dumps(z,sort_keys=True,default=str)
            if k in shared: o+=[f'### Resposta {code}: igual à de `{shared[k]}`',''];continue
            shared[k]=f'{m.upper()} {p} {code}'
            o+=[f'### Resposta {code}','',str(z.get('description','')).strip(),'']
            done=set()
            for ct,y in (z.get('content') or {}).items():
                kk=json.dumps(y.get('schema',{}),sort_keys=True,default=str)
                if kk in done:continue
                done.add(kk);o+=[f'_{ct}_','',table(y.get('schema',{}))]
    return name,(ver if name=='pcm' else str(i.get('version',ver))),f,'\n'.join(o)+'\n',len(ops)
ALIAS={'creditcard':'credit-cards','opendata-creditcard':'opendata-creditcards','opendata-acquiring':'acquiring-services','opendata-capitalization':'capitalization-bonds','opendata-channels':'channels','opendata-exchange':'exchange','opendata-insurance':'insurances','opendata-investments':'investments','opendata-pension':'pension','payroll-credit-portabilities':'payroll-credit-portability'}
AS={'accounts':'accounts','acquiring_services':'acquiring-services','automatic_payments':'automatic-payments','capitalization-bonds':'capitalization-bonds','consents':'consents','contas_de_dados_abertos_do_open_finance_brasil':'opendata-accounts','credit-cards-accounts':'credit-cards','credit_portability':'credit-portability','customers':'customers','enrollments_for_payment_initiation':'enrollments','exchange':'exchange','exchanges':'exchanges','investments':'investments','loans':'loans','opendata_channels_do_open_finance_brasil':'channels','opendata_credit_cards_do_open_finance_brasil':'opendata-creditcards','opendata_financings_do_open_finance_brasil':'opendata-financings','opendata_invoice_financings_do_open_finance_brasil':'opendata-invoicefinancings','opendata_loans_do_open_finance_brasil':'opendata-loans','opendata_unarranged_account_overdraft_do_open_finance_brasil':'opendata-unarranged','payment_initiation':'payments','payroll_credit_portability':'payroll-credit-portability','pension':'pension','seguros':'insurances','webhook':'webhook'}
K=R+'/open-finance-brasil/conhecimento'
FICHAS_EXTRA={'pcm':{'3.9.0'}}  # versões antigas que as skills comparam com a atual
WIKI={'channels':'2.1.0'}  # wiki prevalece sobre o repo antigo
if __name__=='__main__':
    J=[]
    for f in glob.glob(RP+'openapi/swagger-apis/*/*.yml'): J.append((f,f.split('/')[-2],os.path.basename(f)[:-4]))
    for f in glob.glob(RP+'api-*/swagger.yaml'):
        n=f.split('/')[-2][4:];v=re.search(r'''^  version:\s*['"]?([^'"\s]+)''',open(f,encoding='utf-8-sig').read(),re.M)
        J.append((f,ALIAS.get(n,n),v[1] if v else '0'))
    for f in glob.glob(RP+'pcm-specs/*.yaml'): J.append((f,'pcm',re.sub(r'.*v(\d)(\d)(\d).*',r'\1.\2.\3',f)))
    for f in glob.glob(RP+'all-services-repo/api_*/*.yaml'):
        n=f.split('/')[-2].strip('\u200b')[4:].replace('_-_open_finance_brasil','')
        if n in AS: J.append((f,AS[n],os.path.basename(f)[:-5]))
        else: print('SEM MAPA',n)
    for f in glob.glob(R+'/raw/extra/*.yaml'):
        m=re.match(r'(.+?)-(\d+\.\d+\.\d+.*)\.yaml$',os.path.basename(f));J.append((f,m[1],m[2]))
    G={}
    for j in J:G.setdefault(j[1],{})[j[2]]=j
    todo=[];V={}
    for n,vs in sorted(G.items()):
        o=sorted(vs,key=key);st=[v for v in o if key(v)[3]==1]
        V[n]={'todas':o,'estavel':WIKI.get(n) or (st[-1] if st else None),'pre':o[-1] if key(o[-1])[3]==0 else None,'arquivos':{v:f'openapi/{n}/{v}.yaml' for v in o}}
        os.makedirs(f'{K}/openapi/{n}',exist_ok=True)
        for v in o: shutil.copyfile(vs[v][0],f'{K}/openapi/{n}/{v}.yaml')
        for v in ({V[n]['estavel'],V[n]['pre']}|FICHAS_EXTRA.get(n,set()))&set(vs): todo.append(vs[v])
    shutil.rmtree(K+'/specs',ignore_errors=True);os.makedirs(K+'/specs')
    with mp.get_context('fork').Pool(8) as p:
        for n,v,f,md,k in p.imap_unordered(render,todo):
            if md is None: print(n,v,k);continue
            fn=f'{n}-{v}.md';open(f'{K}/specs/{fn}','w').write(md);print(f'{n:32}{v:16}{k:3} ops {len(md)//1024:5} KB')
    json.dump(V,open(K+'/specs/versoes.json','w'),indent=1,ensure_ascii=False)
