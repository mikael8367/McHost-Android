package u0;

import java.util.LinkedHashMap;
import java.util.Map;
import l0.i1;
import l0.o;
import l0.p;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f33214d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f33215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f33216b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f33217c;

    static {
        d dVar = d.f33205b;
        e eVar = e.f33208b;
        m mVar = n.f33227a;
        f33214d = new m(dVar, eVar);
    }

    public g(Map map) {
        this.f33215a = map;
    }

    @Override // u0.c
    public final void d(Object obj) {
        f fVar = (f) this.f33216b.get(obj);
        if (fVar != null) {
            fVar.f33212b = false;
        } else {
            this.f33215a.remove(obj);
        }
    }

    @Override // u0.c
    public final void e(Object obj, t0.a aVar, o oVar, int i4) throws Throwable {
        oVar.X(-1198538093);
        oVar.W(444418301);
        oVar.Y(obj);
        oVar.W(-492369756);
        Object objM = oVar.M();
        if (objM == l0.k.f26310a) {
            j jVar = this.f33217c;
            if (!(jVar != null ? jVar.a(obj) : true)) {
                throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
            }
            objM = new f(this, obj);
            oVar.i0(objM);
        }
        oVar.s(false);
        f fVar = (f) objM;
        p.a(l.f33224a.a(fVar.f33213c), aVar, oVar, i4 & 112);
        p.e(r.f34459a, new b1.e(13, this, obj, fVar), oVar);
        oVar.x();
        oVar.s(false);
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new f0.a(this, obj, aVar, i4, 4);
        }
    }
}
