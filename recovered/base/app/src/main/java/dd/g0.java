package dd;

import com.google.android.gms.internal.ads.ba0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g0 implements jh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f19595a;
    private static final hh.d descriptor;

    static {
        g0 g0Var = new g0();
        f19595a = g0Var;
        jh.m mVar = new jh.m("com.google.firebase.sessions.SessionData", g0Var, 3);
        mVar.j("sessionDetails", false);
        mVar.j("backgroundTime", true);
        mVar.j("processDataMap", true);
        descriptor = mVar;
    }

    @Override // fh.a
    public final Object a(ba0 decoder) {
        kotlin.jvm.internal.m.f(decoder, "decoder");
        hh.d dVar = descriptor;
        ba0 ba0VarB = decoder.b(dVar);
        vf.d[] dVarArr = i0.f19627d;
        n0 n0Var = null;
        boolean z2 = true;
        int i4 = 0;
        j1 j1Var = null;
        Map map = null;
        while (z2) {
            int iC = ba0VarB.c(dVar);
            if (iC == -1) {
                z2 = false;
            } else if (iC == 0) {
                n0Var = (n0) ba0VarB.j(dVar, 0, l0.f19647a, n0Var);
                i4 |= 1;
            } else if (iC == 1) {
                j1Var = (j1) ba0VarB.i(dVar, 1, h1.f19611a, j1Var);
                i4 |= 2;
            } else {
                if (iC != 2) {
                    throw new fh.d(iC);
                }
                map = (Map) ba0VarB.i(dVar, 2, (fh.a) dVarArr[2].getValue(), map);
                i4 |= 4;
            }
        }
        ba0VarB.n(dVar);
        return new i0(i4, n0Var, j1Var, map);
    }

    @Override // jh.e
    public final fh.a[] b() {
        return new fh.a[]{l0.f19647a, f9.f.k(h1.f19611a), f9.f.k((fh.a) i0.f19627d[2].getValue())};
    }

    @Override // fh.a
    public final void c(d0.g1 g1Var, Object obj) {
        i0 value = (i0) obj;
        kotlin.jvm.internal.m.f(value, "value");
        hh.d dVar = descriptor;
        d0.g1 g1VarA = g1Var.a(dVar);
        vf.d[] dVarArr = i0.f19627d;
        l0 l0Var = l0.f19647a;
        n0 n0Var = value.f19628a;
        Map map = value.f19630c;
        j1 j1Var = value.f19629b;
        g1VarA.h(dVar, 0, l0Var, n0Var);
        if (g1VarA.p(dVar) || j1Var != null) {
            g1VarA.g(dVar, 1, h1.f19611a, j1Var);
        }
        if (g1VarA.p(dVar) || map != null) {
            g1VarA.g(dVar, 2, (fh.a) dVarArr[2].getValue(), map);
        }
        g1VarA.l(dVar);
    }

    @Override // fh.a
    public final hh.d i() {
        return descriptor;
    }
}
