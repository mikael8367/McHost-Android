package z;

import java.util.LinkedHashSet;
import java.util.Map;
import l0.a1;
import l0.i1;
import l0.i2;
import l0.o0;
import v.a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 implements u0.j, u0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u0.k f36821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a1 f36822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f36823c;

    public f0(u0.j jVar, Map map) {
        d0 d0Var = new d0(jVar, 0);
        i2 i2Var = u0.l.f33224a;
        this.f36821a = new u0.k(map, d0Var);
        this.f36822b = l0.p.M(null, o0.f26392e);
        this.f36823c = new LinkedHashSet();
    }

    @Override // u0.j
    public final boolean a(Object obj) {
        return this.f36821a.a(obj);
    }

    @Override // u0.j
    public final Object b(String str) {
        return this.f36821a.b(str);
    }

    @Override // u0.j
    public final u0.i c(String str, kg.a aVar) {
        return this.f36821a.c(str, aVar);
    }

    @Override // u0.c
    public final void d(Object obj) {
        u0.c cVar = (u0.c) this.f36822b.getValue();
        if (cVar == null) {
            throw new IllegalArgumentException("null wrappedHolder");
        }
        cVar.d(obj);
    }

    @Override // u0.c
    public final void e(Object obj, t0.a aVar, l0.o oVar, int i4) {
        oVar.X(-697180401);
        u0.c cVar = (u0.c) this.f36822b.getValue();
        if (cVar == null) {
            throw new IllegalArgumentException("null wrappedHolder");
        }
        cVar.e(obj, aVar, oVar, (i4 & 112) | 520);
        l0.p.e(obj, new a2(5, this, obj), oVar);
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new f0.a(this, obj, aVar, i4, 5);
        }
    }
}
