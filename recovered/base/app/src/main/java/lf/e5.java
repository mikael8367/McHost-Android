package lf;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e5 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26885a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Float f26886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f26887c;

    public /* synthetic */ e5(Float f10, String str) {
        this.f26886b = f10;
        this.f26887c = str;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x016d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0251  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        String strN;
        String str;
        Object objI;
        switch (this.f26885a) {
            case 0:
                Float f10 = this.f26886b;
                String str2 = this.f26887c;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar.E()) {
                    x0.l lVar = x0.l.f35300a;
                    float f11 = 12;
                    x0.o oVarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.c.f1153a, f11, 10);
                    x0.f fVar = x0.b.F;
                    oVar.W(693286680);
                    q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar, oVar);
                    oVar.W(-1323940314);
                    int i4 = oVar.P;
                    l0.e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarK);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    s1.h hVar = s1.j.f31847f;
                    l0.p.V(h0VarA, hVar, oVar);
                    s1.h hVar2 = s1.j.f31846e;
                    l0.p.V(e1VarO, hVar2, oVar);
                    s1.h hVar3 = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar, i4, hVar3);
                    }
                    l.c.v(oVar, aVarH, oVar, 0, 2058660585);
                    x0.o oVarL = androidx.compose.foundation.layout.c.l(lVar, 38);
                    x0.g gVar = x0.b.f35287d;
                    oVar.W(733328855);
                    q1.h0 h0VarC = x.n.c(gVar, false, oVar);
                    oVar.W(-1323940314);
                    int i10 = oVar.P;
                    l0.e1 e1VarO2 = oVar.o();
                    t0.a aVarH2 = q1.v0.h(oVarL);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarC, hVar, oVar);
                    l0.p.V(e1VarO2, hVar2, oVar);
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar, i10, hVar3);
                    }
                    l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
                    x0.o oVarD = androidx.compose.foundation.layout.c.d(1.0f);
                    long j = of.k.f28729f;
                    long j10 = of.k.f28727d;
                    float f12 = 3;
                    oVar.W(5004770);
                    boolean zG = oVar.g(f10);
                    Object objM = oVar.M();
                    if (zG || objM == l0.k.f26310a) {
                        objM = new af.y(f10, 29);
                        oVar.i0(objM);
                    }
                    oVar.s(false);
                    of.f0.c((kg.a) objM, oVarD, j, f12, j10, 0, oVar, 28080);
                    if (f10 != null) {
                        strN = com.google.android.recaptcha.internal.a.n(new StringBuilder(), (int) (f10.floatValue() * 100), '%');
                        if (strN == null) {
                            strN = "--";
                        }
                    } else {
                        strN = "--";
                    }
                    String str3 = strN;
                    long j11 = d1.u.f19345c;
                    long j12 = cf.g1.j(11);
                    f2.s sVar = f2.s.D;
                    j0.a7.b(str3, null, j11, j12, sVar, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 200064, 0, 131026);
                    l.c.w(oVar, false, true, false, false);
                    we.c.c(oVar, androidx.compose.foundation.layout.c.o(lVar, f11));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
                    oVar.W(-483455358);
                    q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar);
                    oVar.W(-1323940314);
                    int i11 = oVar.P;
                    l0.e1 e1VarO3 = oVar.o();
                    t0.a aVarH3 = q1.v0.h(layoutWeightElement);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA2, hVar, oVar);
                    l0.p.V(e1VarO3, hVar2, oVar);
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                        l.c.r(i11, oVar, i11, hVar3);
                    }
                    l.c.v(oVar, aVarH3, oVar, 0, 2058660585);
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.t_89d95a7dbd);
                        } catch (Throwable th2) {
                            objI = cf.n5.i(th2);
                        }
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        str = (String) objI;
                        if (str == null) {
                            str = "Checking uploaded files";
                        }
                    } else {
                        str = "Checking uploaded files";
                    }
                    l0.i2 i2Var = j0.d7.f24060a;
                    j0.a7.b(str, null, j11, 0L, sVar, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar.l(i2Var)).f24018m, oVar, 196992, 3120, 55258);
                    j0.a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, ((j0.c7) oVar.l(i2Var)).f24017l, oVar, 384, 3120, 55290);
                    l.c.w(oVar, false, true, false, false);
                    l.c.w(oVar, false, true, false, false);
                    break;
                } else {
                    oVar.Q();
                }
                return vf.r.f34459a;
            default:
                ((Integer) obj2).getClass();
                x.o(this.f26886b, this.f26887c, (l0.o) obj, l0.p.X(1));
                return vf.r.f34459a;
        }
    }

    public /* synthetic */ e5(Float f10, String str, int i4) {
        this.f26886b = f10;
        this.f26887c = str;
    }
}
