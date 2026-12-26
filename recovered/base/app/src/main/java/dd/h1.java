package dd;

import com.google.android.gms.internal.ads.ba0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h1 implements jh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h1 f19611a;
    private static final hh.d descriptor;

    static {
        h1 h1Var = new h1();
        f19611a = h1Var;
        jh.m mVar = new jh.m("com.google.firebase.sessions.Time", h1Var, 3);
        mVar.j("ms", false);
        mVar.j("us", true);
        mVar.j("seconds", true);
        descriptor = mVar;
    }

    @Override // fh.a
    public final Object a(ba0 decoder) {
        kotlin.jvm.internal.m.f(decoder, "decoder");
        hh.d dVar = descriptor;
        ba0 ba0VarB = decoder.b(dVar);
        int i4 = 0;
        long jG = 0;
        long jG2 = 0;
        long jG3 = 0;
        boolean z2 = true;
        while (z2) {
            int iC = ba0VarB.c(dVar);
            if (iC == -1) {
                z2 = false;
            } else if (iC == 0) {
                jG = ba0VarB.g(dVar, 0);
                i4 |= 1;
            } else if (iC == 1) {
                jG2 = ba0VarB.g(dVar, 1);
                i4 |= 2;
            } else {
                if (iC != 2) {
                    throw new fh.d(iC);
                }
                jG3 = ba0VarB.g(dVar, 2);
                i4 |= 4;
            }
        }
        ba0VarB.n(dVar);
        return new j1(i4, jG, jG2, jG3);
    }

    @Override // jh.e
    public final fh.a[] b() {
        jh.i iVar = jh.i.f25093a;
        return new fh.a[]{iVar, iVar, iVar};
    }

    @Override // fh.a
    public final void c(d0.g1 g1Var, Object obj) {
        j1 value = (j1) obj;
        kotlin.jvm.internal.m.f(value, "value");
        hh.d dVar = descriptor;
        d0.g1 g1VarA = g1Var.a(dVar);
        long j = value.f19637a;
        long j10 = value.f19639c;
        long j11 = value.f19638b;
        g1VarA.e(dVar, 0, j);
        if (g1VarA.p(dVar) || j11 != ((long) 1000) * j) {
            g1VarA.e(dVar, 1, j11);
        }
        if (g1VarA.p(dVar) || j10 != j / ((long) 1000)) {
            g1VarA.e(dVar, 2, j10);
        }
        g1VarA.l(dVar);
    }

    @Override // fh.a
    public final hh.d i() {
        return descriptor;
    }
}
