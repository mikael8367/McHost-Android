package ef;

import android.content.Context;
import cf.j5;
import cf.n5;
import com.fatfrog.mchost.R;
import j0.a7;
import j0.c7;
import j0.d7;
import kb.a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a0 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20901a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f20902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f20903c;

    public /* synthetic */ a0(String str, boolean z2) {
        this.f20903c = str;
        this.f20902b = z2;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x01e7 A[PHI: r3
      0x01e7: PHI (r3v7 java.lang.String) = (r3v5 java.lang.String), (r3v9 java.lang.String) binds: [B:87:0x0206, B:70:0x01e4] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        l0.o oVar;
        Object objI;
        String str;
        Object objI2;
        switch (this.f20901a) {
            case 0:
                String str2 = this.f20903c;
                boolean z2 = this.f20902b;
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    x0.f fVar = x0.b.F;
                    x.d dVar = x.i.f35174a;
                    x.f fVar2 = new x.f(12);
                    oVar2.W(693286680);
                    x0.l lVar = x0.l.f35300a;
                    q1.h0 h0VarA = x.a1.a(fVar2, fVar, oVar2);
                    oVar2.W(-1323940314);
                    int i4 = oVar2.P;
                    l0.e1 e1VarO = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(lVar);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar2);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar2, i4, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
                    if (str2 != null) {
                        oVar2.W(1906142763);
                        of.l.e(j5.r(), of.k.A, of.k.D, null, 36, oVar2, 25008, 8);
                        oVar = oVar2;
                        oVar.s(false);
                    } else {
                        oVar = oVar2;
                        oVar.W(1906145589);
                        of.l.e(z2 ? a2.f() : v6.a.k(), of.k.f28729f, of.k.f28732i, null, 36, oVar, 25008, 8);
                        oVar.s(false);
                    }
                    if (str2 == null) {
                        if (z2) {
                            Context context = qf.c.f30553c;
                            if (context != null) {
                                try {
                                    objI2 = context.getString(R.string.t_e2eb1375b4);
                                } catch (Throwable th2) {
                                    objI2 = n5.i(th2);
                                }
                                str = (String) (objI2 instanceof vf.h ? null : objI2);
                                if (str != null) {
                                    str2 = str;
                                }
                            }
                            str2 = "Room for another?";
                        } else {
                            Context context2 = qf.c.f30553c;
                            if (context2 != null) {
                                try {
                                    objI = context2.getString(R.string.t_bb76090ac5);
                                } catch (Throwable th3) {
                                    objI = n5.i(th3);
                                }
                                str = (String) (objI instanceof vf.h ? null : objI);
                                if (str != null) {
                                    str2 = str;
                                }
                            }
                            str2 = "Keep playing";
                        }
                    }
                    a7.b(str2, null, of.k.f28742t, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24012f, oVar, 196992, 0, 65498);
                    l.c.w(oVar, false, true, false, false);
                }
                break;
            default:
                boolean z8 = this.f20902b;
                String str3 = this.f20903c;
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    x0.l lVar2 = x0.l.f35300a;
                    float f10 = 12;
                    float f11 = 5;
                    x0.o oVarM = androidx.compose.foundation.layout.a.m(lVar2, f10, f11, z8 ? f10 : 6, f11);
                    x0.f fVar3 = x0.b.F;
                    oVar3.W(693286680);
                    q1.h0 h0VarA2 = x.a1.a(x.i.f35174a, fVar3, oVar3);
                    oVar3.W(-1323940314);
                    int i10 = oVar3.P;
                    l0.e1 e1VarO2 = oVar3.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH2 = q1.v0.h(oVarM);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar2);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(h0VarA2, s1.j.f31847f, oVar3);
                    l0.p.V(e1VarO2, s1.j.f31846e, oVar3);
                    s1.h hVar2 = s1.j.f31848g;
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar3, i10, hVar2);
                    }
                    l.c.s(0, aVarH2, new l0.r1(oVar3), oVar3, 2058660585);
                    a2.b0 b0Var = ((c7) oVar3.l(d7.f24060a)).f24019n;
                    f2.s sVar = f2.s.E;
                    long j = of.k.f28729f;
                    a7.b(str3, null, j, 0L, sVar, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar3, 196992, 0, 65498);
                    if (z8) {
                        oVar3.W(-34216815);
                    } else {
                        oVar3.W(-34323486);
                        of.f0.g(n5.l(), null, androidx.compose.foundation.layout.c.l(lVar2, 16), j, oVar3, 3504, 0);
                    }
                    oVar3.s(false);
                    l.c.w(oVar3, false, true, false, false);
                }
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ a0(boolean z2, String str) {
        this.f20902b = z2;
        this.f20903c = str;
    }
}
