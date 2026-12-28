"""raw/assets (originais) -> conhecimento/assets: só os anexos citados nas páginas; PNG em 256 cores, no máximo 7.900 px de lado."""
import os,re,sys,io,shutil,json,hashlib,urllib.parse as U,multiprocessing as mp
from PIL import Image,ImageChops
Image.MAX_IMAGE_PIXELS=None;LADO=7900
R=os.path.dirname(os.path.dirname(os.path.abspath(__file__)));K=R+'/open-finance-brasil/conhecimento';C=R+'/raw/cache-img2'
def um(rel):
    o=f'{R}/raw/{rel}';d=f'{K}/assets.novo/{rel[7:]}'
    if not os.path.exists(o): return rel,0,0
    os.makedirs(os.path.dirname(d),exist_ok=True);b=open(o,'rb').read();r=b
    if b[:4]==b'\x89PNG':
        cf=f'{C}/{hashlib.sha1(b).hexdigest()}.png'
        if not os.path.exists(cf):
            i=Image.open(io.BytesIO(b))
            if max(i.size)>LADO: i=i.convert("RGBA" if "A" in i.mode or i.mode=="P" else "RGB");i.thumbnail((LADO,LADO),Image.LANCZOS)   # acima disso os assistentes não abrem a imagem
            if 'A' in i.mode or 'transparency' in i.info: i=i.convert('RGBA');f=Image.new('RGBA',i.size,'white');f.alpha_composite(i);i=f
            i=i.convert('RGB');x=io.BytesIO();q=i.quantize(256,method=Image.Quantize.MEDIANCUT,dither=0)
            # trava: se mais de 0,3% dos pixels mudarem de forma perceptível, mantém as cores originais
            h=ImageChops.difference(i,q.convert('RGB')).convert('L').histogram();mudou=sum(h[7:])/(i.size[0]*i.size[1])
            (q if mudou<.003 else i).save(x,'PNG',optimize=True);y=x.getvalue()
            if len(y)>len(b) and max(i.size)<LADO: y=b
            open(cf+f'.{os.getpid()}','wb').write(y);os.replace(cf+f'.{os.getpid()}',cf)
        r=open(cf,"rb").read()
    open(d,'wb').write(r);return rel,len(b),len(r)
if __name__=='__main__':
    alvo=set()
    for x in json.load(open(K+'/docs/index.json',encoding='utf-8')):
        p=K+'/docs/'+x['arquivo']
        for m in re.finditer(r'\]\(<?([^)>\s]*assets/[^)>]*)>?\)',open(p,encoding='utf-8').read()):
            if not m[1].startswith('http'): alvo.add(os.path.relpath(os.path.normpath(os.path.join(os.path.dirname(p),U.unquote(m[1].split('#')[0]))),K))
    os.makedirs(C,exist_ok=True);shutil.rmtree(K+'/assets.novo',ignore_errors=True)
    with mp.Pool(max(1,(os.cpu_count() or 2)-2)) as P: r=P.map(um,sorted(alvo),chunksize=4)
    shutil.rmtree(K+'/assets',ignore_errors=True);os.rename(K+'/assets.novo',K+'/assets')
    print('anexos',len(r),'MB original',round(sum(x[1] for x in r)/1e6),'MB no plugin',round(sum(x[2] for x in r)/1e6),'ausentes',[x[0] for x in r if not x[1]][:10])
