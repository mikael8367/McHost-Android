package lf;

import androidx.compose.foundation.layout.FillElement;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q4 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27454c;

    public /* synthetic */ q4(Object obj, int i4, int i10, Object obj2) {
        this.f27452a = i10;
        this.f27453b = obj;
        this.f27454c = obj2;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f27452a;
        vf.r rVar = vf.r.f34459a;
        Object obj3 = this.f27454c;
        Object obj4 = this.f27453b;
        switch (i4) {
            case 0:
                ((Integer) obj2).getClass();
                x.B((kg.c) obj4, (t0.a) obj3, (l0.o) obj, l0.p.X(49));
                break;
            case 1:
                ((Integer) obj2).getClass();
                x.B0((xe.g) obj4, (kg.a) obj3, (l0.o) obj, l0.p.X(49));
                break;
            case 2:
                kg.a aVar = (kg.a) obj4;
                t0.a aVar2 = (t0.a) obj3;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    cf.a5.a(0, 1, aVar, oVar, false);
                    aVar2.invoke(oVar, 0);
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                qf.t.a((qf.h5) obj4, (String) obj3, (l0.o) obj, l0.p.X(49));
                break;
            default:
                kg.a aVar3 = (kg.a) obj4;
                kg.a aVar4 = (kg.a) obj3;
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(12);
                    oVar2.W(693286680);
                    q1.h0 h0VarA = x.a1.a(fVar, x0.b.E, oVar2);
                    oVar2.W(-1323940314);
                    int i10 = oVar2.P;
                    l0.e1 e1VarO = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(fillElement);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar2);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar2, i10, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
                    x.f0 f0Var = x.f0.f35158c;
                    float f10 = 48;
                    of.f0.j(aVar3, t1.f0.A(androidx.compose.foundation.layout.c.i(f0Var.b(1.0f, true), f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), "consent_decline"), false, null, null, null, null, null, ze.c.f37258f, oVar2, 805306368, 508);
                    of.f0.j(aVar4, t1.f0.A(androidx.compose.foundation.layout.c.i(f0Var.b(1.0f, true), f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), "consent_accept"), false, null, null, null, null, null, ze.c.f37259g, oVar2, 805306368, 508);
                    l.c.w(oVar2, false, true, false, false);
                }
                break;
        }
        return rVar;
    }

    public /* synthetic */ q4(kg.a aVar, vf.a aVar2, int i4) {
        this.f27452a = i4;
        this.f27453b = aVar;
        this.f27454c = aVar2;
    }
}
