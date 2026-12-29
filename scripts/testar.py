"""Testes de compatibilidade (Windows, macOS, Linux). python scripts/testar.py [--clis] [--sem-login] [--remoto dono/repo]"""
import json,os,re,shutil,subprocess,sys,tempfile
from pathlib import Path
for s in(sys.stdout,sys.stderr): s.reconfigure(encoding='utf-8',errors='replace')
R=Path(__file__).resolve().parent.parent;P=R/'open-finance-brasil';T=Path(tempfile.mkdtemp());falhas=[]
def ok(nome,cond,det=''):
    print(('ok    ' if cond else 'FALHA ')+nome+(f'  {det}' if det else ''),flush=True)
    if not cond: falhas.append(nome)
def roda(cmd,env=None,t=600):
    exe=shutil.which(cmd[0]) or cmd[0]
    r=subprocess.run([exe,*map(str,cmd[1:])],capture_output=True,text=True,encoding='utf-8',errors='replace',env={**os.environ,**(env or {})},timeout=t,stdin=subprocess.DEVNULL)
    return r.returncode,r.stdout+r.stderr
arq=[f.relative_to(P).as_posix() for f in P.rglob('*') if f.is_file()]
ok('caminhos curtos',max(map(len,arq))<=140,f'{len(arq)} arquivos, maior com {max(map(len,arq))}')
ruim=[a for a in arq if re.search(r'[<>:"|?*\\]',a) or not a.isascii() or any(p!=p.rstrip(' .') or re.match(r'(?i)(con|prn|aux|nul|com\d|lpt\d)(\.|$)',p) for p in a.split('/'))]
ok('nomes válidos no Windows',not ruim,str(ruim[:3]) if ruim else '')
ok('sem nomes que só diferem em maiúsculas',len({a.lower() for a in arq})==len(arq))
ok('índice bate com os arquivos',all((P/'conhecimento/docs'/x['arquivo']).is_file() for x in json.loads((P/'conhecimento/docs/index.json').read_text(encoding='utf-8'))))
c,s=roda([sys.executable,P/'scripts/buscar.py','SALDO_INSUFICIENTE extradia','-n','2'],{'XDG_CACHE_HOME':str(T/'cache')});ok('busca',c==0 and s.startswith('## Tentativas'),s[:90].replace('\n',' '))
c,s=roda([sys.executable,P/'scripts/buscar.py','pagination-key','--em','requisitos-nao-funcionais'],{'XDG_CACHE_HOME':str(T/'cache')});ok('busca por seção',c==0 and s.startswith('## '))
c,s=roda([sys.executable,P/'scripts/buscar.py','--motor','APDN DETALHE_PAGAMENTO_INVALIDO','-n','2'],{'XDG_CACHE_HOME':str(T/'cache')});ok('busca no motor de conformidade',c==0 and s.startswith('## Motor de conformidade'),s[:90].replace('\n',' '))
c,s=roda([sys.executable,P/'scripts/plano.py','loans_test-plan_v2-7']);ok('plano do motor traz testes e resumos',c==0 and 'loans_api_core_test-module_v2-7' in s and 'Calls GET Loans Contracts API' in s)
c,s=roda([sys.executable,P/'scripts/plano.py','LoansApiTestModuleV2n7']);ok('teste do motor traz passos herdados e OpenAPI',c==0 and 'callAndContinueOnFailure(GetLoansListV2n7OASValidator.class' in s and 'GET /contracts em motor/swagger/' in s)
mi=json.loads((P/'conhecimento/motor/index.json').read_text(encoding='utf-8'))['itens'];ok('índice do motor bate com os arquivos',all((P/'conhecimento/motor'/x['arquivo']).is_file() for x in mi) and sum(x['tipo']=='openapi' for x in mi)>30,str(len(mi)))
c,s=roda([sys.executable,P/'scripts/ocorrencias.py','ofb-consentimento','ORIENTACOES','authorised','--doc','Orientações - [DC] Consentimento; Ficha consents']);ok('ocorrências exatas',c==0 and s.startswith('2 documentos pesquisados, 2 com') and 'https://' in s and 'conhecimento/specs/consents-' in s,s[:60].replace('\n',' '))
c,s=roda([sys.executable,P/'scripts/ocorrencias.py','ofb-nao-existe','x']);ok('ocorrências: skill errada avisa',c==1 and 'ofb-consentimento' in s)
m=json.loads((P/'.github/plugin/plugin.json').read_text(encoding='utf-8'));ag=list((P/m['agents']).glob('*.agent.md'))
ok('agentes do Copilot no lugar declarado',len(ag)==6 and all(re.match(r'---\nname: ofb-[\w-]+\ndescription: ',a.read_text(encoding='utf-8')) for a in ag),str(len(ag)))
c,s=roda([sys.executable,P/'scripts/informes.py','consents 3.4.0','--local']);ok('informes (cópia da base)',c==0 and '2026-11-26' in s and 'http' in s)
c,s=roda([sys.executable,P/'scripts/informes.py','-n','1']);ok('informes (com rede)',c==0 and 'http' in s,s.split('\n')[0])
casa=T/'casa';amb={'COPILOT_HOME':'','CODEX_HOME':''}
c,s=roda([sys.executable,R/'instalar.py','--casa',casa],amb);sk=list((casa/'.agents/skills').glob('ofb-*/SKILL.md'))
ok('instalador',c==0 and len(sk)==15 and len(list((casa/'.copilot/agents').iterdir()))==6 and len(list((casa/'.codex/agents').iterdir()))==6 and P.as_posix() in sk[0].read_text(encoding='utf-8'),s[-120:] if c else '')
c,s=roda([sys.executable,R/'instalar.py','--casa',casa,'--remover'],amb);ok('desinstalador',c==0 and not [f for f in casa.rglob('*') if f.is_file()])
def agentes_copilot(env):
    """Pergunta ao servidor do Copilot CLI o que ele carregou. Sem login ele devolve lista vazia."""
    import threading,time
    p=subprocess.Popen([shutil.which('copilot'),'--headless','--stdio','--no-auto-update'],stdin=subprocess.PIPE,stdout=subprocess.PIPE,stderr=subprocess.DEVNULL,env={**os.environ,**env});buf=[]
    th=threading.Thread(target=lambda:[buf.append(b) for b in iter(lambda:p.stdout.read1(65536),b'')],daemon=True);th.start()
    def pede(i,metodo,par):
        b=json.dumps({'jsonrpc':'2.0','id':i,'method':metodo,'params':par}).encode();p.stdin.write(b'Content-Length: %d\r\n\r\n'%len(b)+b);p.stdin.flush()
    def espera(padrao,t=40):
        fim=time.time()+t
        while time.time()<fim:
            m=re.search(padrao,b''.join(buf))
            if m: return m
            time.sleep(.3)
    try:
        pede(1,'session.create',{'workingDirectory':str(T),'enableConfigDiscovery':True});m=espera(rb'"sessionId":"([0-9a-f-]+)"')
        if not m: return 0
        fim=time.time()+60;i=1;nomes=set()   # os plugins podem terminar de carregar depois de a sessão abrir
        while time.time()<fim and len(nomes)<6:
            i+=1;pede(i,'session.agent.list',{'sessionId':m[1].decode()});espera(rb'"id":%d,"(result|error)"'%i,10);time.sleep(1.5)
            nomes=set(re.findall(rb'"open-finance-brasil:(ofb-[\w-]+)"',b''.join(buf)))
        if len(nomes)<6: print('resposta do Copilot:',b''.join(buf)[-1500:].decode(errors='replace'))
        return len(nomes)
    finally: p.kill();p.wait()
if '--clis' in sys.argv:
    fonte=sys.argv[sys.argv.index('--remoto')+1] if '--remoto' in sys.argv else str(R)
    print('origem:','GitHub' if '--remoto' in sys.argv else 'pasta local')
    H={k:str(T/k) for k in('CLAUDE_CONFIG_DIR','COPILOT_HOME','CODEX_HOME')};[Path(v).mkdir() for v in H.values()];N='open-finance-brasil@ofb-local'
    for cli,inst in(('claude','install'),('copilot','install'),('codex','add')):
        c,s=roda([cli,'plugin','marketplace','add',fonte,*(['--sparse','.claude-plugin','--sparse','open-finance-brasil'] if cli=='codex' and '--remoto' in sys.argv else [])],H);ok(f'{cli}: registrar',c==0,s[-300:] if c else '')
        c,s=roda([cli,'plugin',inst,N],H);ok(f'{cli}: instalar',c==0,s[-300:] if c else '')
        c,s=roda([cli,'plugin','list'],H);ok(f'{cli}: aparece na lista','open-finance-brasil' in s and 'not installed' not in s.split('open-finance-brasil@ofb-local')[-1][:40])
    c,s=roda(['copilot','skill','list'],H);ok('copilot: 15 skills',len(set(re.findall(r'\bofb-[a-z-]+',s)))==15,str(len(set(re.findall(r'\bofb-[a-z-]+',s)))))
    if '--sem-login' in sys.argv: print('pulado copilot: carga dos agentes (o Copilot só os lista com login)')
    else: n=agentes_copilot(H);ok('copilot: 6 agentes (exige login no Copilot)',n==6,str(n))
    k=[f for f in Path(H['CODEX_HOME']).rglob('SKILL.md') if 'open-finance-brasil' in f.as_posix() and f.parent.name.startswith('ofb-') and 'cache' in f.parts];ok('codex: 15 skills com a base junto',len(k)==15 and (k[0].parent/'../../conhecimento/docs/index.json').resolve().is_file(),str(len(k)))
shutil.rmtree(T,ignore_errors=True);print('\nFALHAS: '+', '.join(falhas) if falhas else '\nTudo certo.');sys.exit(bool(falhas))
