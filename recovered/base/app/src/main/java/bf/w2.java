package bf;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import cf.jg;
import cf.n5;
import cf.pc;
import cf.x5;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w2 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2782a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p3 f2783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f2784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f2785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2787f;

    public w2(c1 c1Var, p3 p3Var, g3 g3Var, l0.t0 t0Var, l0.t0 t0Var2) {
        this.f2786e = c1Var;
        this.f2783b = p3Var;
        this.f2787f = g3Var;
        this.f2784c = t0Var;
        this.f2785d = t0Var2;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:164:0x051f  */
    /* JADX WARN: Code duplicated, block: B:45:0x018d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0291  */
    /* JADX WARN: Code duplicated, block: B:96:0x02ff  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String str;
        boolean z2;
        Object objI;
        String str2;
        Object objI2;
        s1.h hVar;
        String strS0;
        String str3;
        boolean z8;
        String str4;
        Object objI3;
        Object objI4;
        Object objI5;
        switch (this.f2782a) {
            case 0:
                x.t BlockCard = (x.t) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Number) obj3).intValue();
                l0.o0 o0Var = l0.k.f26310a;
                kotlin.jvm.internal.m.f(BlockCard, "$this$BlockCard");
                if ((iIntValue & 17) == 16 && oVar.E()) {
                    oVar.Q();
                } else {
                    String str5 = ((xe.g) this.f2786e).f35955b;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(xe.d.c((xe.g) this.f2786e));
                    sb2.append(' ');
                    String str6 = ((xe.g) this.f2786e).f35973u;
                    if (str6 == null) {
                        str6 = "";
                    }
                    sb2.append(str6);
                    String strP = a.p(sb2.toString());
                    r0 r0Var = (r0) this.f2787f;
                    a.l(str5, strP, r0Var != null && r0Var.f2690d, oVar, 0);
                    we.c.c(oVar, androidx.compose.foundation.layout.c.g(x0.l.f35300a, 10));
                    r0 r0Var2 = (r0) this.f2787f;
                    if (r0Var2 == null || !r0Var2.f2690d) {
                        oVar.W(1473012710);
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI = context.getString(R.string.t_11d88d53de);
                            } catch (Throwable th2) {
                                objI = n5.i(th2);
                            }
                            str = (String) (objI instanceof vf.h ? null : objI);
                            if (str == null) {
                                str = "Enable remote access";
                            }
                        } else {
                            str = "Enable remote access";
                        }
                        oVar.W(-1633490746);
                        boolean zI = oVar.i(this.f2783b) | oVar.g((xe.g) this.f2786e);
                        p3 p3Var = this.f2783b;
                        xe.g gVar = (xe.g) this.f2786e;
                        Object objM = oVar.M();
                        if (zI || objM == o0Var) {
                            z2 = false;
                            objM = new v2(0, p3Var, gVar);
                            oVar.i0(objM);
                        } else {
                            z2 = false;
                        }
                        oVar.s(z2);
                        of.l.b(str, (kg.a) objM, androidx.compose.foundation.layout.c.f1153a, null, jg.n(), !((Boolean) this.f2785d.getValue()).booleanValue(), 44, false, false, oVar, 1573248, 392);
                        oVar.s(false);
                    } else {
                        oVar.W(1473005606);
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI2 = context2.getString(R.string.hr_manage);
                            } catch (Throwable th3) {
                                objI2 = n5.i(th3);
                            }
                            str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                            if (str2 == null) {
                                str2 = "Manage players";
                            }
                        } else {
                            str2 = "Manage players";
                        }
                        oVar.W(-1746271574);
                        boolean zG = oVar.g((r0) this.f2787f) | oVar.i(this.f2783b);
                        r0 r0Var3 = (r0) this.f2787f;
                        p3 p3Var2 = this.f2783b;
                        l0.t0 t0Var = this.f2784c;
                        Object objM2 = oVar.M();
                        if (zG || objM2 == o0Var) {
                            objM2 = new af.l1(1, (Object) r0Var3, (Object) p3Var2, t0Var);
                            oVar.i0(objM2);
                        }
                        oVar.s(false);
                        of.l.b(str2, (kg.a) objM2, androidx.compose.foundation.layout.c.f1153a, of.a.Stone, n5.m(), false, 44, false, false, oVar, 1576320, 416);
                        oVar.s(false);
                    }
                }
                break;
            default:
                x.t BlockCard2 = (x.t) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                l0.o0 o0Var2 = l0.k.f26310a;
                kotlin.jvm.internal.m.f(BlockCard2, "$this$BlockCard");
                if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    x0.f fVar = x0.b.F;
                    c1 c1Var = (c1) this.f2786e;
                    oVar2.W(693286680);
                    x0.l lVar = x0.l.f35300a;
                    q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar, oVar2);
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
                    s1.h hVar2 = s1.j.f31847f;
                    l0.p.V(h0VarA, hVar2, oVar2);
                    s1.h hVar3 = s1.j.f31846e;
                    l0.p.V(e1VarO, hVar3, oVar2);
                    s1.h hVar4 = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar2, i4, hVar4);
                    }
                    l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
                    x.f0 f0Var = x.f0.f35158c;
                    of.l.e(x5.j(), of.k.f28737o, of.k.f28738p, null, 40, oVar2, 25008, 8);
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, 12));
                    x0.o oVarB = f0Var.b(1.0f, true);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    int i10 = oVar2.P;
                    l0.e1 e1VarO2 = oVar2.o();
                    t0.a aVarH2 = q1.v0.h(oVarB);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA2, hVar2, oVar2);
                    l0.p.V(e1VarO2, hVar3, oVar2);
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                        hVar = hVar4;
                        l.c.r(i10, oVar2, i10, hVar);
                    } else {
                        hVar = hVar4;
                    }
                    l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
                    s1.h hVar5 = hVar;
                    a7.b(c1Var.f2364b, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((c7) oVar2.l(d7.f24060a)).f24015i, oVar2, 384, 3120, 55290);
                    if (c1Var.f2365c.isEmpty()) {
                        oVar2.W(1902601356);
                        oVar2.s(false);
                        Context context3 = qf.c.f30553c;
                        if (context3 != null) {
                            try {
                                objI5 = context3.getString(R.string.hr_member_basic);
                            } catch (Throwable th4) {
                                objI5 = n5.i(th4);
                            }
                            if (objI5 instanceof vf.h) {
                                objI5 = null;
                            }
                            strS0 = (String) objI5;
                            if (strS0 == null) {
                                strS0 = "Sees the status, the address and who is playing";
                            }
                        } else {
                            strS0 = "Sees the status, the address and who is playing";
                        }
                    } else {
                        oVar2.W(1902604445);
                        Set set = c1Var.f2365c;
                        oVar2.W(1849434622);
                        Object objM3 = oVar2.M();
                        if (objM3 == o0Var2) {
                            objM3 = x2.f2805c;
                            oVar2.i0(objM3);
                        }
                        oVar2.s(false);
                        strS0 = wf.m.s0(set, " · ", null, null, (kg.c) objM3, 30);
                        oVar2.s(false);
                    }
                    a7.b(strS0, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                    l.c.w(oVar2, false, true, false, false);
                    l.c.w(oVar2, false, true, false, false);
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.g(lVar, 10));
                    FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                    x.f fVar2 = new x.f(8);
                    c1 c1Var2 = (c1) this.f2786e;
                    p3 p3Var3 = this.f2783b;
                    g3 g3Var = (g3) this.f2787f;
                    l0.t0 t0Var2 = this.f2784c;
                    l0.t0 t0Var3 = this.f2785d;
                    oVar2.W(693286680);
                    q1.h0 h0VarA3 = x.a1.a(fVar2, x0.b.E, oVar2);
                    oVar2.W(-1323940314);
                    int i11 = oVar2.P;
                    l0.e1 e1VarO3 = oVar2.o();
                    t0.a aVarH3 = q1.v0.h(fillElement);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA3, hVar2, oVar2);
                    l0.p.V(e1VarO3, hVar3, oVar2);
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                        l.c.r(i11, oVar2, i11, hVar5);
                    }
                    l.c.v(oVar2, aVarH3, oVar2, 0, 2058660585);
                    Context context4 = qf.c.f30553c;
                    if (context4 != null) {
                        try {
                            objI4 = context4.getString(R.string.t_5301648dcf);
                        } catch (Throwable th5) {
                            objI4 = n5.i(th5);
                        }
                        if (objI4 instanceof vf.h) {
                            objI4 = null;
                        }
                        str3 = (String) objI4;
                        if (str3 == null) {
                            str3 = "Edit";
                        }
                    } else {
                        str3 = "Edit";
                    }
                    oVar2.W(-1633490746);
                    boolean zI2 = oVar2.i(c1Var2);
                    Object objM4 = oVar2.M();
                    if (zI2 || objM4 == o0Var2) {
                        z8 = true;
                        objM4 = new v2(1, c1Var2, t0Var2);
                        oVar2.i0(objM4);
                    } else {
                        z8 = true;
                    }
                    oVar2.s(false);
                    float f10 = 44;
                    of.l.b(str3, (kg.a) objM4, f0Var.b(1.0f, z8), of.a.Stone, androidx.datastore.preferences.protobuf.l1.g(), false, f10, false, false, oVar2, 1575936, 416);
                    Context context5 = qf.c.f30553c;
                    if (context5 != null) {
                        try {
                            objI3 = context5.getString(R.string.t_e963907dac);
                        } catch (Throwable th6) {
                            objI3 = n5.i(th6);
                        }
                        if (objI3 instanceof vf.h) {
                            objI3 = null;
                        }
                        str4 = (String) objI3;
                        if (str4 == null) {
                            str4 = "Remove";
                        }
                    } else {
                        str4 = "Remove";
                    }
                    oVar2.W(-1746271574);
                    boolean zI3 = oVar2.i(p3Var3) | oVar2.i(g3Var) | oVar2.i(c1Var2);
                    Object objM5 = oVar2.M();
                    if (zI3 || objM5 == o0Var2) {
                        objM5 = new af.l1(3, p3Var3, g3Var, c1Var2);
                        oVar2.i0(objM5);
                    }
                    kg.a aVar = (kg.a) objM5;
                    oVar2.s(false);
                    x0.o oVarB2 = f0Var.b(1.0f, true);
                    of.a aVar2 = of.a.Redstone;
                    h1.f fVarB = pc.f4599c;
                    if (fVarB == null) {
                        h1.e eVar = new h1.e("Filled.PersonRemove", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i12 = h1.i0.f23008a;
                        d1.o0 o0Var3 = new d1.o0(d1.u.f19344b);
                        h1.g gVarG = com.google.android.recaptcha.internal.a.g(14.0f, 8.0f);
                        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.21f, -1.79f, -4.0f, -4.0f, -4.0f);
                        gVarG.k(6.0f, 5.79f, 6.0f, 8.0f);
                        gVarG.l(1.79f, 4.0f, 4.0f, 4.0f);
                        gVarG.k(14.0f, 10.21f, 14.0f, 8.0f);
                        gVarG.c();
                        gVarG.j(17.0f, 10.0f);
                        gVarG.o(2.0f);
                        gVarG.g(6.0f);
                        gVarG.o(-2.0f);
                        gVarG.f(17.0f);
                        gVarG.c();
                        gVarG.j(2.0f, 18.0f);
                        gVarG.o(2.0f);
                        gVarG.g(16.0f);
                        gVarG.o(-2.0f);
                        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.66f, -5.33f, -4.0f, -8.0f, -4.0f);
                        gVarG.k(2.0f, 15.34f, 2.0f, 18.0f);
                        gVarG.c();
                        h1.e.a(eVar, gVarG.f22978a, o0Var3);
                        fVarB = eVar.b();
                        pc.f4599c = fVarB;
                    }
                    of.l.b(str4, aVar, oVarB2, aVar2, fVarB, !((Boolean) t0Var3.getValue()).booleanValue(), f10, false, false, oVar2, 1575936, 384);
                    l.c.w(oVar2, false, true, false, false);
                }
                break;
        }
        return vf.r.f34459a;
    }

    public w2(xe.g gVar, r0 r0Var, p3 p3Var, l0.t0 t0Var, l0.t0 t0Var2) {
        this.f2786e = gVar;
        this.f2787f = r0Var;
        this.f2783b = p3Var;
        this.f2784c = t0Var;
        this.f2785d = t0Var2;
    }
}
