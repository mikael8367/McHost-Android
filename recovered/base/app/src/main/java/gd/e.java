package gd;

import com.google.android.gms.internal.ads.ba0;
import d0.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements jh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f22247a;
    private static final hh.d descriptor;

    static {
        e eVar = new e();
        f22247a = eVar;
        jh.m mVar = new jh.m("com.google.firebase.sessions.settings.SessionConfigs", eVar, 5);
        mVar.j("sessionsEnabled", false);
        mVar.j("sessionSamplingRate", false);
        mVar.j("sessionTimeoutSeconds", false);
        mVar.j("cacheDurationSeconds", false);
        mVar.j("cacheUpdatedTimeSeconds", false);
        descriptor = mVar;
    }

    @Override // fh.a
    public final Object a(ba0 decoder) {
        kotlin.jvm.internal.m.f(decoder, "decoder");
        hh.d dVar = descriptor;
        ba0 ba0VarB = decoder.b(dVar);
        int i4 = 0;
        Boolean bool = null;
        Double d10 = null;
        Integer num = null;
        Integer num2 = null;
        Long l10 = null;
        boolean z2 = true;
        while (z2) {
            int iC = ba0VarB.c(dVar);
            if (iC == -1) {
                z2 = false;
            } else if (iC == 0) {
                bool = (Boolean) ba0VarB.i(dVar, 0, jh.a.f25078a, bool);
                i4 |= 1;
            } else if (iC == 1) {
                d10 = (Double) ba0VarB.i(dVar, 1, jh.c.f25080a, d10);
                i4 |= 2;
            } else if (iC == 2) {
                num = (Integer) ba0VarB.i(dVar, 2, jh.f.f25087a, num);
                i4 |= 4;
            } else if (iC == 3) {
                num2 = (Integer) ba0VarB.i(dVar, 3, jh.f.f25087a, num2);
                i4 |= 8;
            } else {
                if (iC != 4) {
                    throw new fh.d(iC);
                }
                l10 = (Long) ba0VarB.i(dVar, 4, jh.i.f25093a, l10);
                i4 |= 16;
            }
        }
        ba0VarB.n(dVar);
        return new g(i4, bool, d10, num, num2, l10);
    }

    @Override // jh.e
    public final fh.a[] b() {
        fh.a aVarK = f9.f.k(jh.a.f25078a);
        fh.a aVarK2 = f9.f.k(jh.c.f25080a);
        jh.f fVar = jh.f.f25087a;
        return new fh.a[]{aVarK, aVarK2, f9.f.k(fVar), f9.f.k(fVar), f9.f.k(jh.i.f25093a)};
    }

    @Override // fh.a
    public final void c(g1 g1Var, Object obj) {
        g value = (g) obj;
        kotlin.jvm.internal.m.f(value, "value");
        hh.d dVar = descriptor;
        g1 g1VarA = g1Var.a(dVar);
        g1VarA.g(dVar, 0, jh.a.f25078a, value.f22248a);
        g1VarA.g(dVar, 1, jh.c.f25080a, value.f22249b);
        jh.f fVar = jh.f.f25087a;
        g1VarA.g(dVar, 2, fVar, value.f22250c);
        g1VarA.g(dVar, 3, fVar, value.f22251d);
        g1VarA.g(dVar, 4, jh.i.f25093a, value.f22252e);
        g1VarA.l(dVar);
    }

    @Override // fh.a
    public final hh.d i() {
        return descriptor;
    }
}
