#!/usr/bin/env python3
"""Procura informes (Open Finance Informa) por assunto e data. Só biblioteca padrão.
Uso: informes.py ["termos"] [--desde AAAA-MM[-DD]] [--ate AAAA-MM[-DD]] [-n 10] [--local]
  Sem termos, lista os mais recentes. O índice vem da wiki, ao vivo; sem acesso, usa a cópia da base e avisa.
  O índice só tem título, data e link: o texto está no link.   --local  não acessa a rede"""
import argparse,html,json,os,re,sys,unicodedata,urllib.request
for s in (sys.stdout,sys.stderr):
    if hasattr(s,'reconfigure'): s.reconfigure(encoding='utf-8',errors='replace')   # console do Windows
BASE=os.path.join(os.path.dirname(os.path.dirname(os.path.abspath(__file__))),'conhecimento','docs','geral','comunicados-eventos-tecnicos','repositorio-de-informes.md')
API='https://openfinancebrasil.atlassian.net/wiki/rest/api/content/17367115?expand=body.export_view,version'
MES={m:i for i,m in enumerate('jan fev mar abr mai jun jul ago set out nov dez'.split(),1)}
plano=lambda s:unicodedata.normalize('NFKD',s).encode('ascii','ignore').decode().lower()
def data(s):
    m=re.search(r'(\d{1,2})\W*\s*de\s+([a-z]{3})[a-z]*\.?\s+de\s+(\d{4})',plano(s))
    if m and m[2] in MES: return f'{m[3]}-{MES[m[2]]:02}-{int(m[1]):02}'
    m=re.search(r'(\d{1,2})/(\d{1,2})/(\d{4})',s)
    return f'{m[3]}-{int(m[2]):02}-{int(m[1]):02}' if m else ''
def limpa(s):
    s=re.sub(r'<br\s*/?>|</(li|p)>',' ; ',s);s=html.unescape(re.sub(r'<[^>]+>','',s))
    s=re.sub(r'(^|;)\s*[-•]\s+',r'\1 ',s.replace('**','').replace('*',''))
    return re.sub(r'(\s*;\s*)+','; ',re.sub(r'\s+',' ',s)).strip(' ;')
def local():
    t=open(BASE,encoding='utf-8').read();r=[]
    for l in t.split('\n'):
        c=re.split(r'(?<!\\)\|',l)
        if len(c)<5 or not l.startswith('|'): continue
        u=re.search(r'https?://[^\s)>]+',c[1])
        if u: r.append((data(c[-2]),limpa('|'.join(c[2:-2]).replace('\\|','|')),u[0]))
    return r,re.search(r'atualizado: "([^"]+)',t)[1]
def aovivo():
    d=json.load(urllib.request.urlopen(urllib.request.Request(API,headers={'User-Agent':'docs-mirror/1.0','Accept':'application/json'}),timeout=20));r=[]
    for l in re.split(r'<tr\b',d['body']['export_view']['value'])[1:]:
        c=re.split(r'<td\b[^>]*>',l)[1:];u=c and re.search(r'href="(https?://[^"]+)"',c[0])
        if len(c)>=3 and u: r.append((data(limpa(c[2])),limpa(c[1]),html.unescape(u[1])))
    if len(r)<500: raise ValueError('formato da página mudou')
    return r,d['version']['when'][:10]
def main():
    a=argparse.ArgumentParser(description=__doc__,formatter_class=argparse.RawDescriptionHelpFormatter)
    a.add_argument('q',nargs='*');a.add_argument('--desde',default='');a.add_argument('--ate',default='');a.add_argument('-n',type=int,default=10);a.add_argument('--local',action='store_true')
    o=a.parse_args()
    for d in (o.desde,o.ate):
        if d and not re.fullmatch(r'\d{4}(-\d\d){0,2}',d): a.error('use datas como 2026, 2026-05 ou 2026-05-20')
    base,quando=local();r=base;fonte=f'cópia da base (página de {quando}). Pode haver informe mais novo na wiki.'
    if not o.local:
        try: r,quando=aovivo();fonte=f'wiki, ao vivo (página atualizada em {quando})'
        except Exception as e: fonte=f'cópia da base (página de {quando}); a wiki não respondeu ({type(e).__name__}). Pode haver informe mais novo.'
    velhos={x[2] for x in base};ultimo=max(x[0] for x in base);tk=[w for w in re.findall(r'[a-z0-9]+(?:\.[a-z0-9]+)*',plano(' '.join(o.q))) if len(w)>2 or w.isdigit()]
    r=[x for x in r if (not o.desde or x[0]>=o.desde) and (not o.ate or x[0][:len(o.ate)]<=o.ate)]
    def pontos(x):   # palavra inteira ou começo dela; versões como 3.4.0 casam por inteiro
        t=plano(x[1]);return sum(bool(re.search(r'(?<![a-z0-9])v?'+re.escape(w[:-1] if len(w)>5 and w.isalpha() else w),t)) for w in tk)
    parcial=False
    if tk:
        p=[(pontos(x),x) for x in r];m=max([k for k,_ in p],default=0);parcial=0<m<len(tk);r=[x for k,x in p if k and k==m]
    r.sort(key=lambda x:x[0],reverse=True);print(f'Fonte: {fonte}')
    if parcial: print('Nenhum título tem todos os termos; estes têm a maior parte deles.')
    print(f'{len(r)} informe'+'s'*(len(r)>1)+(f', mostrando {o.n}' if len(r)>o.n else '')+'. Só título, data e link: o texto está no link.\n' if r else 'Nenhum informe encontrado. Tente menos termos ou sinônimos.')
    for d,t,u in r[:o.n]: print(f"{d or 'sem data'}{'  [NOVO: não está na base]' if u not in velhos and d>=ultimo else ''}  {t}\n  {u}")
if __name__=='__main__':main()
