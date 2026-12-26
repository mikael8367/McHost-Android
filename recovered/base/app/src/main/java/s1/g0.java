package s1;

import af.x2;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q1.q0 f31819a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f31822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f31823e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f31824f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f31825g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f31826h;
    public final /* synthetic */ int j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f31820b = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f31827i = new HashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public g0(a aVar, int i4) {
        this.j = i4;
        this.f31819a = (q1.q0) aVar;
    }

    /* JADX WARN: Type inference failed for: r10v4, types: [kg.e, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r9v3, types: [q1.q0, s1.a] */
    public static final void a(g0 g0Var, q1.n nVar, int i4, w0 w0Var) {
        HashMap map = g0Var.f31827i;
        float f10 = i4;
        long jA = d9.a.a(f10, f10);
        while (true) {
            switch (g0Var.j) {
                case 0:
                    jA = w0Var.U0(jA);
                    break;
                default:
                    p0 p0VarC0 = w0Var.C0();
                    kotlin.jvm.internal.m.c(p0VarC0);
                    long j = p0VarC0.F;
                    int i10 = m2.i.f28111c;
                    jA = c1.c.g(d9.a.a((int) (j >> 32), (int) (j & 4294967295L)), jA);
                    break;
            }
            w0Var = w0Var.G;
            kotlin.jvm.internal.m.c(w0Var);
            if (w0Var.equals(((a) g0Var.f31819a).g())) {
                int iQ = nVar instanceof q1.n ? x2.q(c1.c.e(jA)) : x2.q(c1.c.d(jA));
                if (map.containsKey(nVar)) {
                    int iIntValue = ((Number) wf.z.m0(nVar, map)).intValue();
                    q1.n nVar2 = q1.c.f30167a;
                    iQ = ((Number) nVar.f30199a.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iQ))).intValue();
                }
                map.put(nVar, Integer.valueOf(iQ));
                return;
            }
            if (g0Var.b(w0Var).containsKey(nVar)) {
                float fC = g0Var.c(w0Var, nVar);
                jA = d9.a.a(fC, fC);
            }
        }
    }

    public final Map b(w0 w0Var) {
        switch (this.j) {
            case 0:
                return w0Var.o0().a();
            default:
                p0 p0VarC0 = w0Var.C0();
                kotlin.jvm.internal.m.c(p0VarC0);
                return p0VarC0.o0().a();
        }
    }

    public final int c(w0 w0Var, q1.n nVar) {
        switch (this.j) {
            case 0:
                return w0Var.T(nVar);
            default:
                p0 p0VarC0 = w0Var.C0();
                kotlin.jvm.internal.m.c(p0VarC0);
                return p0VarC0.T(nVar);
        }
    }

    public final boolean d() {
        return this.f31821c || this.f31823e || this.f31824f || this.f31825g;
    }

    public final boolean e() {
        h();
        return this.f31826h != null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [q1.q0, s1.a] */
    public final void f() {
        this.f31820b = true;
        a r7 = (a) this.f31819a;
        a aVarH = r7.h();
        if (aVarH == null) {
            return;
        }
        if (this.f31821c) {
            aVarH.R();
        } else if (this.f31823e || this.f31822d) {
            aVarH.requestLayout();
        }
        if (this.f31824f) {
            r7.R();
        }
        if (this.f31825g) {
            r7.requestLayout();
        }
        aVarH.a().f();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [q1.q0, s1.a] */
    public final void g() {
        HashMap map = this.f31827i;
        map.clear();
        b0.d dVar = new b0.d(this, 24);
        a r7 = (a) this.f31819a;
        r7.e(dVar);
        map.putAll(b(r7.g()));
        this.f31820b = false;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [q1.q0, s1.a] */
    /* JADX WARN: Type inference failed for: r1v1, types: [s1.a] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public final void h() {
        a aVar;
        g0 g0VarA;
        g0 g0VarA2;
        boolean zD = d();
        a r7 = (a) this.f31819a;
        a r10 = r7;
        if (!zD) {
            a aVarH = r7.h();
            if (aVarH == null) {
                return;
            }
            a aVar2 = aVarH.a().f31826h;
            if (aVar2 == null) {
                aVar = this.f31826h;
                if (aVar != null) {
                    return;
                } else {
                    return;
                }
            }
            boolean zD2 = aVar2.a().d();
            r10 = aVar2;
            if (!zD2) {
                aVar = this.f31826h;
                if (aVar != null || aVar.a().d()) {
                    return;
                }
                a aVarH2 = aVar.h();
                if (aVarH2 != null && (g0VarA2 = aVarH2.a()) != null) {
                    g0VarA2.h();
                }
                a aVarH3 = aVar.h();
                r10 = (aVarH3 == null || (g0VarA = aVarH3.a()) == null) ? null : g0VarA.f31826h;
            }
        }
        this.f31826h = r10;
    }
}
