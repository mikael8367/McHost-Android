package dd;

import com.google.android.gms.internal.ads.ba0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a0 implements jh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f19525a;
    private static final hh.d descriptor;

    static {
        a0 a0Var = new a0();
        f19525a = a0Var;
        jh.m mVar = new jh.m("com.google.firebase.sessions.ProcessData", a0Var, 2);
        mVar.j("pid", false);
        mVar.j("uuid", false);
        descriptor = mVar;
    }

    @Override // fh.a
    public final Object a(ba0 decoder) {
        kotlin.jvm.internal.m.f(decoder, "decoder");
        hh.d dVar = descriptor;
        ba0 ba0VarB = decoder.b(dVar);
        String strM = null;
        boolean z2 = true;
        int i4 = 0;
        int iE = 0;
        while (z2) {
            int iC = ba0VarB.c(dVar);
            if (iC == -1) {
                z2 = false;
            } else if (iC == 0) {
                iE = ba0VarB.e(dVar, 0);
                i4 |= 1;
            } else {
                if (iC != 1) {
                    throw new fh.d(iC);
                }
                strM = ba0VarB.m(dVar, 1);
                i4 |= 2;
            }
        }
        ba0VarB.n(dVar);
        return new c0(i4, iE, strM);
    }

    @Override // jh.e
    public final fh.a[] b() {
        return new fh.a[]{jh.f.f25087a, jh.p.f25115a};
    }

    @Override // fh.a
    public final void c(d0.g1 g1Var, Object obj) {
        c0 value = (c0) obj;
        kotlin.jvm.internal.m.f(value, "value");
        hh.d dVar = descriptor;
        d0.g1 g1VarA = g1Var.a(dVar);
        int i4 = value.f19540a;
        g1VarA.b(dVar, 0);
        g1VarA.c(i4);
        g1VarA.k(dVar, 1, value.f19541b);
        g1VarA.l(dVar);
    }

    @Override // fh.a
    public final hh.d i() {
        return descriptor;
    }
}
