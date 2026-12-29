#!/usr/bin/env python3
"""Abre um plano, um teste ou uma classe do motor de conformidade, seguindo as classes que ele usa.
Uso: plano.py <nome> [--max 14000]
  nome de plano   (loans_test-plan_v2-7 ou LoansApiTestPlanV2n7): os testes do plano, com o resumo de cada um
  nome de teste   (loans_api_core_test-module_v2-7 ou a classe): o resumo, a sequência que ele executa, com o que herda, e os OpenAPI que validam as respostas
  outra classe    (EnsureResourceResponseCodeWas200): o código dela
  parte do nome   lista os planos e testes que combinam
O motor serve de base para testes e desenvolvimento; a especificação oficial está acima dele. Os OpenAPI em motor/swagger são a cópia do motor."""
import argparse,functools,json,os,re,sys
for s in(sys.stdout,sys.stderr):
    if hasattr(s,'reconfigure'):s.reconfigure(encoding='utf-8',errors='replace')
M=os.path.join(os.path.dirname(os.path.dirname(os.path.abspath(__file__))),'conhecimento','motor');JV='src/main/java/'
I=json.load(open(M+'/index.json',encoding='utf-8'));C={};SIMPLES={};TXT={}
for x in I['itens']:
    if x['arquivo'].endswith('.java'):
        q=x['url'].split(JV)[1][:-5];C[q]=x;SIMPLES.setdefault(q.split('/')[-1],[]).append(q)
def fonte(q):
    if q not in TXT:TXT[q]=open(f"{M}/{C[q]['arquivo']}",encoding='utf-8').read()
    return TXT[q]
def acha(nome,de):
    """Classe com este nome simples, vista de dentro da classe `de`: import, mesma pasta ou nome único."""
    ts=SIMPLES.get(nome,[])
    m=re.search(r'^import ([\w.]+\.'+nome+r');',fonte(de),re.M)
    if m and m[1].replace('.','/') in C:return m[1].replace('.','/')
    p=de.rsplit('/',1)[0]+'/'+nome
    return p if p in C else ts[0] if len(ts)==1 else None
@functools.lru_cache(None)
def mascara(t):
    """Mesmo comprimento, com textos e comentários em branco, para casar chaves e parênteses."""
    return re.sub(r'"""(?:\\.|[^\\])*?"""|"(?:\\.|[^"\\\n])*"|\'(?:\\.|[^\'\\])\'|//[^\n]*|/\*.*?\*/',lambda m:re.sub(r'[^\n]',' ',m[0]),t,flags=re.S)
def fecha(m,i,a='{',b='}'):
    n=0
    for k in range(i,len(m)):
        if m[k]==a:n+=1
        elif m[k]==b:
            n-=1
            if not n:return k
    return len(m)-1
@functools.lru_cache(None)
def pai(q):
    m=re.search(r'\bclass\s+\w+(?:<[^{]*?>)?\s+extends\s+(\w+)',mascara(fonte(q)));return m and (acha(m[1],q) or m[1])
def cadeia(q):
    o=[]
    while q and q not in o:
        o.append(q)
        if q not in C:break
        q=pai(q)
    return o
@functools.lru_cache(None)
def metodos(q):
    """[(nome, nº de parâmetros, corpo, linha)] dos métodos com corpo, no nível da classe."""
    t=fonte(q);m=mascara(t);c=re.search(r'\bclass\s+\w+',m);o=[]
    if not c:return o
    i=m.index('{',c.end())+1;fim=fecha(m,i-1)
    while i<fim:
        x=re.compile(r'(\w+)\s*\(').search(m,i,fim);a=m.find('{',i,fim)
        if a<0:break
        if not x or x.start()>a or '=' in m[i:x.start()].split(';')[-1]:
            pv=m.find(';',i,fim)
            i=(pv if 0<=pv<a else fecha(m,a))+1;continue
        f=fecha(m,x.end()-1,'(',')');r=re.compile(r'\s*(?:throws [\w., ]+)?\s*([{;])').match(m,f+1)
        if not r:i=f+1;continue   # anotação com parênteses
        if r[1]==';':i=r.end();continue
        e=fecha(m,r.end()-1);par=m[x.end():f].strip();o.append((x[1],par.count(',')+1 if par else 0,t[r.end():e],t[:x.start()].count('\n')+1));i=e+1
    return o
def limpa(b):
    ls=[l.rstrip() for l in b.replace('\t','  ').split('\n') if l.strip()];r=min((len(l)-len(l.lstrip()) for l in ls),default=0)
    return re.sub(r'Condition\.ConditionResult\.|ConditionResult\.','','\n'.join(l[r:] for l in ls))
@functools.lru_cache(None)
def anot(q):
    """Atributos de @PublishTestPlan ou @PublishTestModule."""
    t=fonte(q);m=mascara(t);k=re.search(r'@PublishTest(Plan|Module)\s*\(',m)
    if not k:return None,{}
    e=fecha(m,k.end()-1,'(',')');o={}
    for a in re.finditer(r'(\w+)\s*=(?!=)',m[k.end():e]):
        v=t[k.end()+a.end():e];mv=m[k.end()+a.end():e];f=re.search(r',\s*\w+\s*=',mv);v=v[:f.start()] if f else v
        p=[x[0] or x[1] for x in re.findall(r'"""(.*?)"""|"((?:\\.|[^"\\\n])*)"',v,re.S)]
        o.setdefault(a[1],'\n'.join(l.strip() for l in ''.join(p).replace('\\n','\n').split('\n') if l.strip()) if p else v.strip())
    return k[1],o
def constante(v,q):
    m=re.fullmatch(r'(\w+)\.(\w+)',v)
    if m and (d:=acha(m[1],q)):
        x=re.search(r'\b'+m[2]+r'\s*=\s*"([^"]*)"',fonte(d))
        if x:return x[1]
    return v
def encurta(t):
    """Lista longa de permissions vira a primeira e a contagem."""
    return re.sub(r'\((\s*"[A-Z_]+"\s*(?:,\s*"[A-Z_]+"\s*){3,})\)',lambda m:f"({m[1].split(',')[0].strip()} e mais {m[1].count(',')} permissions)",t)
def cab(q):return f"motor/{C[q]['arquivo']}\n{C[q]['url']}"
def valor(e,v,n=0):
    """Resolve o texto que uma expressão simples devolve: "a", "a"+metodo(), String.format("a%s",metodo()). O que não der para resolver fica como está no código."""
    e=re.sub(r'(?<![\w.])(\w+)\(\)',lambda m:valor(v(m[1]),v,n+1) if n<6 and v(m[1])!='?' else m[0],e)
    m=re.fullmatch(r'\s*String\.format\(\s*("[^"]*")\s*,(.*)\)\s*',e,re.S)
    if m:
        a=[x.strip().strip('"') for x in m[2].split(',')]
        if m[1].count('%s')==len(a):e=re.sub('%s',lambda _:a.pop(0),m[1])
    ps=[x.strip() for x in e.split('+')]
    return '"'+''.join(x.strip('"') for x in ps)+'"' if n and all(re.fullmatch(r'"[^"]*"',x) for x in ps) else ''.join(x.strip('"') for x in ps) if all(re.fullmatch(r'"[^"]*"',x) for x in ps) else e.strip()
@functools.lru_cache(None)
def openapi(q):
    """Se a classe valida por OpenAPI: arquivo, método e caminho."""
    g={}
    for c in cadeia(q):
        if c not in C:break
        for n,k,b,_ in metodos(c):g.setdefault(n,b)
        if c.endswith('/OpenApiValidator'):
            v=lambda n:(re.search(r'return\s+(.+?);',g.get(n,''),re.S) or ['','?'])[1]
            y,p=valor(v('getPathToOpenApiSpec'),v),valor(v('getEndpointPath'),v);h=v('getEndpointMethod').split('.')[-1];ln=''
            if os.path.isfile(f'{M}/{y}'):
                L=open(f'{M}/{y}',encoding='utf-8').read().split('\n');ln=next((f':{i}' for i,l in enumerate(L,1) if re.match(r'\s+["\']?'+re.escape(p)+r'["\']?\s*:',l)),'')
            ex=[n for n in g if 'AdditionalConstraints' in n and n in {m[0] for m in metodos(q)}]
            return f'{h} {p} em motor/{y}{ln}'+(f'; e regras próprias em {", ".join(ex)}' if ex else '')
@functools.lru_cache(None)
def oficial(y):
    """OpenAPI oficial da mesma API e versão que a cópia do motor, se a base tiver."""
    t=open(f'{M}/{y}',encoding='utf-8').read();O=os.path.join(os.path.dirname(M),'openapi');ds=os.listdir(O)
    v=re.search(r'(\d+\.\d+\.\d+(?:-[\w.]+?)?)\.ya?ml$',y) or re.search(r"(?m)^\s+version:\s*['\"]?([\w.-]+)",t)
    a=next((m[1] for u in re.findall(r"(?m)url:\s*['\"]?(\S+?)['\"]?\s*$",t) if (m:=re.search(r'/([\w-]+)/v\d+',u))),'')
    for n in(a,a.removeprefix('opendata-')):
        c=[n] if n in ds else [d for d in ds if n and (d.startswith(n) or n.startswith(d+'-'))]
        if len(c)==1 and v:
            fi=f'specs/{c[0]}-{v[1]}.md';fi=f'conhecimento/{fi} (ficha, com as restrições reunidas) e ' if os.path.isfile(os.path.join(os.path.dirname(M),fi)) else ''
            y=next((f'openapi/{c[0]}/{z}' for z in os.listdir(f'{O}/{c[0]}') if os.path.splitext(z)[0].lower()==v[1].lower()),None);return c[0],v[1],y and f'{fi}conhecimento/{y}'
def validadores(usados):
    oa={}
    for x,c in sorted(usados):
        d=acha(x,c)
        if d and '/oasValidators/' in d and (r:=openapi(d)):oa[x]=r
    if oa:print('\n## OpenAPI que valida as respostas (cópia do motor)\n'+'\n'.join(f'{k}: {v}' for k,v in oa.items()))
    ys=dict.fromkeys(m[1] for v in oa.values() if (m:=re.search(r' em motor/(\S+?\.ya?ml)',v)))
    if ys:print('\n## Especificação oficial da mesma versão, para comparar')
    for y in ys:
        z=oficial(y) if os.path.isfile(f'{M}/{y}') else None
        print(f"{y.split('/')[-1]}: "+(z[2] if z and z[2] else f'a base não tem {z[0]} {z[1]}' if z else 'não identificada'))
def ver_plano(q,o,mx):
    print(f"# Plano {o.get('testPlanName')}\n{constante(o.get('displayName',''),q)}\n{cab(q)}")
    ns=[];orig=q
    for c in cadeia(q):
        if c not in C:break
        ns=[n for n in dict.fromkeys(re.findall(r'(\w+)\.class',fonte(c))) if (d:=acha(n,c)) and anot(d)[0]=='Module'];orig=c
        if ns:break
    vs=re.findall(r'new Variant\((\w+)\.class,\s*([^)]+?(?:\(\))?)\)',fonte(orig))
    if vs:print('Variantes: '+'; '.join(dict.fromkeys(f'{a} = {b.strip().replace(".toString()","").strip(chr(34))}' for a,b in vs)))
    if not ns and '@PublishTestModule' in fonte(q):
        t=fonte(q);t=limpa(t[t.index('@PublishTestModule'):t.rindex('}')]);print('\nO teste está escrito dentro da própria classe do plano:\n'+t[:mx]+('\n… cortado; aumente --max' if len(t)>mx else ''));validadores({(x,q) for x in re.findall(r'\b[A-Z]\w+',t)});return
    print(f'\n{len(ns)} testes');fora=[]
    for n in ns:
        d=acha(n,orig);a=anot(d)[1];t=f"\n## {a.get('testName')}\n{n} · motor/{C[d]['arquivo']}\n{encurta(a.get('summary',''))}"
        if len(t)>mx:fora.append(a.get('testName'));continue
        mx-=len(t);print(t)
    if fora:print('\nSEM ESPAÇO PARA O RESUMO (abra cada um pelo nome): '+', '.join(fora))
def ver_teste(q,o,mx):
    print(f"# Teste {o.get('testName')}\n{o.get('displayName')}\n{cab(q)}\n\n## Resumo\n{encurta(o.get('summary',''))}")
    cd=cadeia(q);pr=[c for c in cd if c in C and '/openbanking_brasil/' in c];ge={};tr=[];ja=set()
    for c in pr:
        for n,k,b,l in metodos(c):
            if (n,k) in ja:continue
            m=re.fullmatch(r'\s*return\s+((?:new\s+)?[\w.]+(?:\(\))?|"[^"]*");\s*',b)
            if not re.search(r'\bsuper\.'+n+r'\s*\(',b):ja.add((n,k))   # quem chama super soma ao pai em vez de trocá-lo
            if m and not k:ge[n]=m[1]
            elif b.strip() and not re.fullmatch(r'\s*(?:return\s+)?super\.\w+\([^;]*\);\s*',b):tr.append((c,n,l,limpa(b)))
    def troca(b):return re.sub(r'(?<![\w.])(\w+)\(\)',lambda m:ge.get(m[1],m[0]),b)
    print('\n## Herança\n'+' > '.join(c.split('/')[-1] for c in cd)+('\nAs que ficam fora do pacote openbanking_brasil não são abertas aqui: '+', '.join(c.split('/')[-1] for c in cd if c not in pr) if len(pr)<len(cd) else ''))
    usados=set();us=None;fora=[];gen={}
    print('\n## Código dos passos\nDa classe do teste para as herdadas; não é a ordem de execução. Métodos que só devolvem um valor já aparecem trocados por ele.')
    for c,n,l,b in tr:
        t=troca(b)
        if c.endswith('/AbstractOBBrasilFunctionalTestModule'):gen.setdefault(c,[]).append(n);continue   # base comum a quase todos os testes
        usados|={(x,c) for x in re.findall(r'\b[A-Z]\w+',t)}
        if len(t)>mx:fora.append(f"{n} ({c.split('/')[-1]}:{l})");continue
        if c!=us:print(f"\n### {c.split('/')[-1]} · motor/{C[c]['arquivo']}");us=c
        mx-=len(t);print(f'{n}: linha {l}\n'+'\n'.join('  '+x for x in t.split('\n')))
    for c,ms in gen.items():print(f"\n### {c.split('/')[-1]} · motor/{C[c]['arquivo']}\nBase comum dos testes, só os nomes dos métodos: "+', '.join(dict.fromkeys(ms)))
    if fora:print('\nNÃO MOSTRADOS, por espaço (aumente --max ou abra a classe): '+', '.join(fora))
    validadores(usados|{(x,q) for v in ge.values() for x in re.findall(r'\b[A-Z]\w+',v)})
    print('\nPara o código de qualquer classe citada: plano.py <Classe>')
def main():
    a=argparse.ArgumentParser(description=__doc__,formatter_class=argparse.RawDescriptionHelpFormatter);a.add_argument('nome');a.add_argument('--max',type=int,default=14000);o=a.parse_args()
    nome=o.nome.strip().removesuffix('.java').removesuffix('.class');qs=SIMPLES.get(nome) or [q for q,x in C.items() if x['tipo']=='teste' and x['titulo'].split(': ')[0]==nome]
    print(f"Motor de conformidade, coleta de {I['data']}, commit {I['commit'][:8]}\n")
    if not qs:qs=[q for q,x in C.items() if '/plans/' in q and fonte(q).count('@PublishTest')>1 and f'"{nome}"' in fonte(q)]
    if len(qs)!=1:
        ts=[p for p in re.split(r'[\s_-]+',nome.lower()) if p]
        ls=[(q,C[q]) for q in qs] or [(q,x) for q,x in C.items() if x['tipo']=='teste' and all(p in (x['titulo']+q).lower() for p in ts)]
        if not ls:sys.exit(f'Nada com o nome {nome}. Pesquise por assunto: scripts/buscar.py --motor "termos"')
        ls.sort(key=lambda z:(anot(z[0])[0]!='Plan',z[1]['titulo']));print(f'{len(ls)} com esse nome. Rode de novo com um deles:')
        for q,x in ls[:40]:print(f"- {x['titulo']} · {q.split('/')[-1]} · motor/{x['arquivo']}")
        if len(ls)>40:print(f'… e mais {len(ls)-40}');
        return
    q=qs[0];k,at=anot(q)
    if k=='Plan':ver_plano(q,at,o.max)
    elif k=='Module':ver_teste(q,at,o.max)
    else:
        t=re.sub(r'(?m)^(?:package|import) .*\n','',fonte(q)).strip();print(f"# {q.split('/')[-1]}\n{cab(q)}\n");r=openapi(q)
        if r:print(f'Valida por OpenAPI (cópia do motor): {r}')
        if r:
            for c in cadeia(q)[1:]:
                if c in C and '/oasValidators/' in c and not c.endswith('/OpenApiValidator'):print(f"Herda de {c.split('/')[-1]}: motor/{C[c]['arquivo']}")
        if r and (m:=re.search(r' em motor/(\S+?\.ya?ml)',r)) and (z:=oficial(m[1])):print('Especificação oficial da mesma versão, para comparar: '+(z[2] if z[2] else f'a base não tem {z[0]} {z[1]}'))
        print()
        print(t[:o.max]+(f'\n… cortado em {o.max} de {len(t)} caracteres' if len(t)>o.max else ''))
if __name__=='__main__':main()
