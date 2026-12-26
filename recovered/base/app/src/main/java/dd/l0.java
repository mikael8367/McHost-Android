package dd;

import com.google.android.gms.internal.ads.ba0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l0 implements jh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0 f19647a;
    private static final hh.d descriptor;

    static {
        l0 l0Var = new l0();
        f19647a = l0Var;
        jh.m mVar = new jh.m("com.google.firebase.sessions.SessionDetails", l0Var, 4);
        mVar.j("sessionId", false);
        mVar.j("firstSessionId", false);
        mVar.j("sessionIndex", false);
        mVar.j("sessionStartTimestampUs", false);
        descriptor = mVar;
    }

    @Override // fh.a
    public final Object a(ba0 decoder) {
        kotlin.jvm.internal.m.f(decoder, "decoder");
        hh.d dVar = descriptor;
        ba0 ba0VarB = decoder.b(dVar);
        int i4 = 0;
        int iE = 0;
        String strM = null;
        String strM2 = null;
        long jG = 0;
        boolean z2 = true;
        while (z2) {
            int iC = ba0VarB.c(dVar);
            if (iC == -1) {
                z2 = false;
            } else if (iC == 0) {
                strM = ba0VarB.m(dVar, 0);
                i4 |= 1;
            } else if (iC == 1) {
                strM2 = ba0VarB.m(dVar, 1);
                i4 |= 2;
            } else if (iC == 2) {
                iE = ba0VarB.e(dVar, 2);
                i4 |= 4;
            } else {
                if (iC != 3) {
                    throw new fh.d(iC);
                }
                jG = ba0VarB.g(dVar, 3);
                i4 |= 8;
            }
        }
        ba0VarB.n(dVar);
        return new n0(i4, strM, strM2, iE, jG);
    }

    @Override // jh.e
    public final fh.a[] b() {
        jh.p pVar = jh.p.f25115a;
        return new fh.a[]{pVar, pVar, jh.f.f25087a, jh.i.f25093a};
    }

    @Override // fh.a
    public final void c(d0.g1 g1Var, Object obj) {
        n0 value = (n0) obj;
        kotlin.jvm.internal.m.f(value, "value");
        hh.d dVar = descriptor;
        d0.g1 g1VarA = g1Var.a(dVar);
        g1VarA.k(dVar, 0, value.f19654a);
        g1VarA.k(dVar, 1, value.f19655b);
        int i4 = value.f19656c;
        g1VarA.b(dVar, 2);
        g1VarA.c(i4);
        g1VarA.e(dVar, 3, value.f19657d);
        g1VarA.l(dVar);
    }

    @Override // fh.a
    public final hh.d i() {
        return descriptor;
    }
}
