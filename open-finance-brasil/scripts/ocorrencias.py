#!/usr/bin/env python3
"""Mostra as ocorrências exatas de termos nos documentos de uma skill, já com título, data, link, seção e linha.
Uso: ocorrencias.py <skill> "termo" ["outro termo"] [--doc "parte do título"] [--max 9000]
  Termos: cada um é procurado como texto, sem diferenciar maiúsculas nem acentos. Mais de um: traz as linhas que têm qualquer um deles.
  --doc   só nos documentos cujo título (ou seção do mapa) contém o texto. Aceita vários separados por ";", como na tabela da skill.
          "Ficha" ou "Ficha <api>" é a especificação da API. Sem --doc, pesquisa todos os documentos da skill.
  --max   caracteres de trechos por consulta. O que não couber é listado pelo número da linha."""
import argparse,os,re,sys,unicodedata
from collections import Counter
for s in(sys.stdout,sys.stderr):
    if hasattr(s,'reconfigure'):s.reconfigure(encoding='utf-8',errors='replace')
P=os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
class Acentos(dict):
    """Tabela para str.translate: tira o acento de cada caractere, um por um, sem mudar o comprimento da linha."""
    def __missing__(self,k):
        b=unicodedata.normalize('NFKD',chr(k))[0].lower();self[k]=b if len(b)==1 else chr(k);return self[k]
AC=Acentos()
def plano(s):
    """Sem acento e em minúsculas, com o mesmo comprimento do original."""
    return s.lower() if s.isascii() else s.translate(AC)
def documentos(skill):
    m=f'{P}/conhecimento/mapas/{skill}.md'
    if not os.path.exists(m):sys.exit('Skill sem mapa. Existem: '+', '.join(sorted(f[:-3] for f in os.listdir(P+'/conhecimento/mapas'))))
    out=[];api=sec=''
    for l in open(m,encoding='utf-8'):
        if l.startswith('## '):sec=l[3:].strip()
        x=re.match(r'- \*\*(.+?)\*\* \((.+?)\): YAML',l)
        if x:api=f'{x[1]}, {x[2]}'
        x=re.match(r'  - Ficha: `(.+?)`',l)
        if x:out.append(('Ficha '+api,x[1],'',sec))
        x=re.match(r'- `(.+?/([^/]+)\.md)`',l)
        if x:out.append((x[2],x[1],'',sec))
        x=re.match(r'- \*\*(.+?)\*\* \((\d{4}-\d\d-\d\d)\): `(.+?)` · (\S+)',l)
        if x:out.append((f'{x[1]} ({x[2]})',x[3],x[4],sec))
    return out
def janela(l,ps,n=230):
    """Trechos em volta de cada ocorrência, juntando os que se encostam."""
    js=[]
    for a,b in ps:
        a,b=max(0,a-n),min(len(l),b+n)
        if js and a<=js[-1][1]:js[-1][1]=b
        else:js.append([a,b])
    return ' … '.join(('…' if a else '')+l[a:b].strip()+('…' if b<len(l) else '') for a,b in js[:3])
def main():
    a=argparse.ArgumentParser(description=__doc__,formatter_class=argparse.RawDescriptionHelpFormatter)
    a.add_argument('skill');a.add_argument('termos',nargs='+');a.add_argument('--doc',action='append',default=[]);a.add_argument('--max',type=int,default=9000)
    o=a.parse_args();rx=re.compile('|'.join(re.escape(plano(t.strip('`'))) for t in sorted(o.termos,key=len,reverse=True)))
    o.doc=[re.sub(r'^\(seção "(.+)" do mapa\)$',r'\1',q.strip().strip('`')) for d in o.doc for q in d.split(';') if q.strip()]
    bate=lambda q,d:plano(q) in plano(d[0]) or plano(q)==plano(d[3])
    ds=documentos(o.skill);sel=[d for d in ds if not o.doc or any(bate(q,d) for q in o.doc)]
    fora=[q for q in o.doc if not any(bate(q,d) for d in ds)]
    if any('<api>' in q for q in fora):print('Troque <api> pelo nome da API. Fichas do mapa: '+', '.join(sorted({d[0].split(',')[0][6:] for d in ds if d[0].startswith('Ficha ')})));fora=[q for q in fora if '<api>' not in q]
    if fora:print('Sem documento com este título no mapa: '+'; '.join(fora))
    achados=[]
    for t,arq,url,_ in sel:
        sec=('',0);cerca=False;cab=ant='';g={};dist=set()
        for i,l in enumerate(open(f'{P}/{arq}',encoding='utf-8'),1):
            if l.startswith('```'):cerca=not cerca
            h=None if cerca else re.match(r'#{1,6} +(.+)',l)
            if h:sec=(re.sub(r'\[([^\]]*)\]\([^)]*\)|[*`]',r'\1',h[1]).strip()[:80],i)
            if re.match(r'\|[\s:|-]+\|\s*$',l):cab=re.sub(r'\s+',' ',ant.strip())[:260]
            elif not l.startswith('|'):cab=''
            ant=l if l.startswith('|') else ''
            if i<14 and re.match(r'(titulo|title|url|caminho|id)\b',l):continue
            l=re.sub(r'\]\(https?://[^)]*\)',']',l.rstrip('\n'));pl=plano(l);ps=[m.span() for m in rx.finditer(pl)]
            if ps:
                ts={pl[x:y] for x,y in ps};dist|=ts
                g.setdefault(janela(l,ps),[]).append((i,sec,'' if arq.startswith('conhecimento/specs/') else cab,ts))
        if g:achados.append((len(dist),t,arq,url,g))
    achados.sort(key=lambda x:-x[0])
    print(f'{len(sel)} documentos pesquisados, {len(achados)} com ocorrência.'+('' if achados else ' Tente um sinônimo, ou scripts/buscar.py na base toda.'))
    # Todo documento tem direito a uma parte igual do espaço; a sobra de um passa ao seguinte.
    resta=o.max;visto={}
    for k,(_,t,arq,url,g) in enumerate(achados):
        cota=resta/(len(achados)-k);print(f'\n## {t}\n{arq}'+(f' · {url}' if url else ''))
        qt=Counter(x for ls in g.values() for l in ls for x in l[3]);mostra=[];falta=[];igual={}
        # O termo mais raro no documento entra primeiro, para o frequente não tomar o espaço dele.
        for tr,ls in sorted(g.items(),key=lambda x:(min(qt[y] for y in x[1][0][3]),x[1][0][0])):
            if len(tr)>60 and tr in visto:igual.setdefault(visto[tr],[]).extend(x[0] for x in ls);continue
            if len(tr)>cota:falta+=ls;continue
            mostra.append((ls,tr));visto[tr]=t;cota-=len(tr);resta-=len(tr)
        us=uc=''
        for ls,tr in sorted(mostra,key=lambda x:x[0][0][0]):
            i,(sc,_),cb,_=ls[0]
            if sc and sc!=us:print(f'[{sc}]');us=sc;uc=''
            if cb and cb!=uc:print(f'colunas: {cb}');uc=cb;resta-=len(cb)
            print(f'{i}: {tr}'+(f'  (igual nas linhas {", ".join(str(x[0]) for x in ls[1:13])}{" e outras" if len(ls)>13 else ""})' if len(ls)>1 else ''))
        for d,ls in igual.items():print(f'Mesmo texto já mostrado em "{d}": linhas {", ".join(map(str,sorted(ls)[:25]))}{"…" if len(ls)>25 else ""}')
        if falta:
            q=Counter(x for l in falta for x in l[3]);ns=sorted(x[0] for x in falta)
            print(f'NÃO MOSTRADAS: {len(ns)} linhas, com {", ".join(f"{a} ({b})" for a,b in q.most_common())}: {", ".join(map(str,ns[:25]))}{"…" if len(ns)>25 else ""}. Se importarem, repita só com esse termo e --doc deste título.')
if __name__=='__main__':main()
