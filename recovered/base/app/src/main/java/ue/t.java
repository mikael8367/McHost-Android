package ue;

import com.mcdroid.MainActivity;
import com.unity3d.services.UnityAdsConstants;
import j0.t1;
import java.util.WeakHashMap;
import kf.h0;
import l0.e1;
import l0.r1;
import l0.t0;
import q1.v0;
import qf.a1;
import x.i1;
import x.k1;
import x.l1;
import x.p0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainActivity f33495b;

    public /* synthetic */ t(MainActivity mainActivity, int i4) {
        this.f33494a = 1;
        this.f33495b = mainActivity;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        boolean z2;
        boolean z8;
        int i4 = this.f33494a;
        vf.r rVar = vf.r.f34459a;
        MainActivity mainActivity = this.f33495b;
        switch (i4) {
            case 0:
                l0.o oVar = (l0.o) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i10 = MainActivity.F;
                if ((iIntValue & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    h0.a(mainActivity.j(), oVar, 0);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                int i11 = MainActivity.F;
                mainActivity.h(l0.p.X(1), (l0.o) obj);
                break;
            case 2:
                l0.o oVar2 = (l0.o) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i12 = MainActivity.F;
                if ((iIntValue2 & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    t0 t0VarY = l0.p.y(mainActivity.j().D, oVar2);
                    jf.o.a(((xe.i) t0VarY.getValue()) == xe.i.f35982c || ((xe.i) t0VarY.getValue()) == xe.i.f35981b, ((xe.j) l0.p.y(mainActivity.j().F, oVar2).getValue()).f35991g, t0.f.b(oVar2, -767216748, new w(mainActivity, t0VarY, 0)), oVar2, 384);
                }
                break;
            default:
                l0.o oVar3 = (l0.o) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int i13 = MainActivity.F;
                if ((iIntValue3 & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    x0.o oVarD = androidx.compose.foundation.layout.c.d(1.0f);
                    oVar3.W(1596175702);
                    WeakHashMap weakHashMap = i1.f35183v;
                    x.a aVar = x.b.e(oVar3).f35188e;
                    oVar3.s(false);
                    x0.o oVarA = l1.a(oVarD, new p0(aVar, 15));
                    oVar3.W(-483455358);
                    x.b bVar = x.i.f35176c;
                    x0.e eVar = x0.b.H;
                    q1.h0 h0VarA = x.s.a(bVar, eVar, oVar3);
                    oVar3.W(-1323940314);
                    int i14 = oVar3.P;
                    e1 e1VarO = oVar3.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = v0.h(oVarA);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar);
                    } else {
                        oVar3.l0();
                    }
                    s1.h hVar = s1.j.f31847f;
                    l0.p.V(h0VarA, hVar, oVar3);
                    s1.h hVar2 = s1.j.f31846e;
                    l0.p.V(e1VarO, hVar2, oVar3);
                    s1.h hVar3 = s1.j.f31848g;
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i14))) {
                        l.c.r(i14, oVar3, i14, hVar3);
                    }
                    l.c.v(oVar3, aVarH, oVar3, 0, 2058660585);
                    boolean z10 = kotlin.jvm.internal.m.a((Boolean) l0.p.y(mainActivity.j().M, oVar3).getValue(), Boolean.TRUE) && ((Boolean) l0.p.y(qf.e.f30597b, oVar3).getValue()).booleanValue();
                    t0 t0VarY2 = l0.p.y(qf.v0.f31050a, oVar3);
                    t0 t0VarY3 = l0.p.y(qf.v0.f31051b, oVar3);
                    Boolean boolValueOf = Boolean.valueOf(z10);
                    oVar3.W(-1633490746);
                    boolean zH = oVar3.h(z10) | oVar3.i(mainActivity);
                    Object objM = oVar3.M();
                    if (zH || objM == l0.k.f26310a) {
                        objM = new gf.h(z10, mainActivity, null, 3);
                        oVar3.i0(objM);
                    }
                    oVar3.s(false);
                    l0.p.h(boolValueOf, (kg.e) objM, oVar3);
                    x0.l lVar = x0.l.f35300a;
                    x0.o oVarA2 = x.t.a(lVar, 1.0f);
                    oVar3.W(1596175702);
                    x.a aVar2 = x.b.e(oVar3).f35188e;
                    oVar3.s(false);
                    boolean z11 = z10;
                    x0.o oVarB = x0.a.b(oVarA2, new k1(aVar2, 0));
                    oVar3.W(733328855);
                    q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar3);
                    oVar3.W(-1323940314);
                    int i15 = oVar3.P;
                    e1 e1VarO2 = oVar3.o();
                    t0.a aVarH2 = v0.h(oVarB);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(h0VarC, hVar, oVar3);
                    l0.p.V(e1VarO2, hVar2, oVar3);
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i15))) {
                        l.c.r(i15, oVar3, i15, hVar3);
                    }
                    aVarH2.invoke(new r1(oVar3), oVar3, 0);
                    oVar3.W(2058660585);
                    byte b10 = 0;
                    a1.d(t0.f.b(oVar3, 1123644098, new t(mainActivity, b10, b10)), oVar3, 6);
                    l.c.w(oVar3, false, true, false, false);
                    zb.d dVar = d1.h0.f19312a;
                    if (z11 && ((Number) t0VarY2.getValue()).intValue() == 0) {
                        oVar3.W(-1175915194);
                        x0.o oVarB2 = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.f1153a, of.k.f28728e, dVar);
                        oVar3.W(-483455358);
                        q1.h0 h0VarA2 = x.s.a(bVar, eVar, oVar3);
                        oVar3.W(-1323940314);
                        int i16 = oVar3.P;
                        e1 e1VarO3 = oVar3.o();
                        t0.a aVarH3 = v0.h(oVarB2);
                        oVar3.Z();
                        if (oVar3.O) {
                            oVar3.n(iVar);
                        } else {
                            oVar3.l0();
                        }
                        l0.p.V(h0VarA2, hVar, oVar3);
                        l0.p.V(e1VarO3, hVar2, oVar3);
                        if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i16))) {
                            l.c.r(i16, oVar3, i16, hVar3);
                        }
                        l.c.v(oVar3, aVarH3, oVar3, 0, 2058660585);
                        if (((Number) t0VarY3.getValue()).intValue() > 0) {
                            oVar3.W(1154680472);
                            we.c.c(oVar3, androidx.compose.foundation.layout.c.g(lVar, 24));
                            z8 = false;
                        } else {
                            z8 = false;
                            oVar3.W(1435395667);
                        }
                        oVar3.s(z8);
                        t1.h(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, of.k.f28727d, oVar3, 384, 3);
                        we.c.c(oVar3, androidx.compose.foundation.layout.c.g(lVar, ((Number) t0VarY3.getValue()).intValue() > 0 ? 32 : 8));
                        z2 = false;
                        mainActivity.h(0, oVar3);
                        oVar3.s(false);
                        oVar3.s(true);
                        com.google.android.recaptcha.internal.a.t(oVar3, false, false, false);
                    } else {
                        z2 = false;
                        oVar3.W(-1175209820);
                        oVar3.s(false);
                    }
                    x0.o oVarB3 = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.f1153a, of.k.f28728e, dVar);
                    oVar3.W(1596175702);
                    x.a aVar3 = x.b.e(oVar3).f35188e;
                    oVar3.s(z2);
                    we.c.c(oVar3, oVarB3.j(new x.x(aVar3, x.h.O)));
                    oVar3.s(z2);
                    oVar3.s(true);
                    oVar3.s(z2);
                    oVar3.s(z2);
                }
                break;
        }
        return rVar;
    }

    public /* synthetic */ t(MainActivity mainActivity, int i4, byte b10) {
        this.f33494a = i4;
        this.f33495b = mainActivity;
    }
}
