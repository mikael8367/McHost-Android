package f0;

import bf.e3;
import cf.j6;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d1 implements b1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final u0.m f21280k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21281a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicLong f21284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b0 f21285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e3 f21286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public t0 f21287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public z f21288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b0 f21289i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f21282b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f21283c = new LinkedHashMap();
    public final l0.a1 j = l0.p.M(wf.u.f35061a, l0.o0.f26392e);

    static {
        p0 p0Var = p0.f21419d;
        u0.m mVar = u0.n.f33227a;
        f21280k = new u0.m(c1.f21269a, p0Var);
    }

    public d1(long j) {
        this.f21284d = new AtomicLong(j);
    }

    public final Map a() {
        return (Map) this.j.getValue();
    }

    public final boolean b(q1.r rVar, long j, long j10, t tVar, boolean z2) {
        t0 t0Var = this.f21287g;
        if (t0Var != null) {
            return ((Boolean) t0Var.invoke(Boolean.valueOf(z2), rVar, new c1.c(j), new c1.c(j10), Boolean.FALSE, tVar)).booleanValue();
        }
        return true;
    }

    public final ArrayList c(q1.r rVar) {
        boolean z2 = this.f21281a;
        ArrayList arrayList = this.f21282b;
        if (!z2) {
            wf.q.X(arrayList, new j6(new d0.s(rVar, 3), 6));
            this.f21281a = true;
        }
        return arrayList;
    }

    public final void d(o oVar) {
        Long lValueOf = Long.valueOf(oVar.f21408a);
        LinkedHashMap linkedHashMap = this.f21283c;
        if (linkedHashMap.containsKey(lValueOf)) {
            this.f21282b.remove(oVar);
            long j = oVar.f21408a;
            linkedHashMap.remove(Long.valueOf(j));
            b0 b0Var = this.f21289i;
            if (b0Var != null) {
                b0Var.invoke(Long.valueOf(j));
            }
        }
    }
}
