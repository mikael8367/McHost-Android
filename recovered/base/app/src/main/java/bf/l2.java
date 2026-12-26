package bf;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.m7;
import cf.n5;
import cf.th;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import lf.h6;
import qf.g6;
import qf.p5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l2 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2549b;

    public /* synthetic */ l2(dh.b bVar, dh.a aVar) {
        this.f2548a = 1;
        this.f2549b = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:184:0x0643  */
    /* JADX WARN: Code duplicated, block: B:200:0x068c  */
    /* JADX WARN: Code duplicated, block: B:241:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:255:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:275:0x0881 A[PHI: r12
      0x0881: PHI (r12v4 java.lang.String) = (r12v2 java.lang.String), (r12v7 java.lang.String) binds: [B:293:0x08bf, B:273:0x087e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x0222  */
    /* JADX WARN: Code duplicated, block: B:74:0x02e7  */
    /* JADX WARN: Type inference failed for: r3v22, types: [java.lang.Iterable, java.lang.Object] */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String str;
        Object objI;
        String strB;
        Object objI2;
        String str2;
        Object objI3;
        Object objI4;
        boolean z2;
        String str3;
        String str4;
        Object objI5;
        Object objI6;
        String str5;
        boolean z8;
        Object objI7;
        String str6;
        Object objI8;
        switch (this.f2548a) {
            case 0:
                g3 g3Var = (g3) this.f2549b;
                x.t BlockCard = (x.t) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(BlockCard, "$this$BlockCard");
                if ((iIntValue & 17) != 16 || !oVar.E()) {
                    if (g3Var.f2459e) {
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI4 = context.getString(R.string.hr_my_shared);
                            } catch (Throwable th2) {
                                objI4 = n5.i(th2);
                            }
                            Object obj4 = objI4;
                            if (obj4 instanceof vf.h) {
                                obj4 = null;
                            }
                            str = (String) obj4;
                            if (str == null) {
                                str = "Your shared server";
                            }
                        } else {
                            str = "Your shared server";
                        }
                    } else {
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI = context2.getString(R.string.hr_friend_badge);
                            } catch (Throwable th3) {
                                objI = n5.i(th3);
                            }
                            Object obj5 = objI;
                            if (obj5 instanceof vf.h) {
                                obj5 = null;
                            }
                            str = (String) obj5;
                            if (str == null) {
                                str = "Friend's server";
                            }
                        } else {
                            str = "Friend's server";
                        }
                    }
                    a7.b(str, null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24019n, oVar, 384, 0, 65530);
                    x0.l lVar = x0.l.f35300a;
                    we.c.c(oVar, androidx.compose.foundation.layout.c.g(lVar, 8));
                    a.l(g3Var.f2457c, a.p(g3Var.f2458d), g3Var.f2460f, oVar, 0);
                    we.c.c(oVar, androidx.compose.foundation.layout.c.g(lVar, 10));
                    if (!g3Var.f2459e) {
                        String str7 = g3Var.f2462h;
                        String str8 = g3Var.f2461g;
                        if (str7.equals("ONLINE")) {
                            Set set = i.f2480a;
                            strB = qf.c.b(new Object[]{i.d(str8)}, R.string.t_60726013e7, "Host connected · %1$s");
                        } else {
                            Context context3 = qf.c.f30553c;
                            if (context3 != null) {
                                try {
                                    objI3 = context3.getString(R.string.t_2a6a02416d);
                                } catch (Throwable th4) {
                                    objI3 = n5.i(th4);
                                }
                                str2 = (String) (objI3 instanceof vf.h ? null : objI3);
                                if (str2 != null) {
                                    strB = str2;
                                }
                            }
                            strB = "Host not connected · a wake-up request may be attempted";
                        }
                    } else if (g3Var.f2462h.equals("ONLINE")) {
                        Set set2 = i.f2480a;
                        strB = qf.c.b(new Object[]{i.d(g3Var.f2461g)}, R.string.hr_phone_online, "Your phone is connected · server: %1$s");
                    } else {
                        Context context4 = qf.c.f30553c;
                        if (context4 != null) {
                            try {
                                objI2 = context4.getString(R.string.hr_phone_offline);
                            } catch (Throwable th5) {
                                objI2 = n5.i(th5);
                            }
                            str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                            if (str2 != null) {
                                strB = str2;
                            }
                        }
                        strB = "Your phone is not connected right now. Friends see the server as unknown.";
                    }
                    a7.b(strB, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                    break;
                } else {
                    oVar.Q();
                }
                return vf.r.f34459a;
            case 1:
                dh.b bVar = (dh.b) this.f2549b;
                dh.b.D.set(bVar, null);
                bVar.Q(null);
                break;
            case 2:
                ((dh.g) this.f2549b).c();
                break;
            case 3:
                ef.q1 q1Var = (ef.q1) this.f2549b;
                y.c item = (y.c) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    ef.a.d(q1Var.f21100n, oVar2, 0);
                }
                return vf.r.f34459a;
            case 4:
                Context context5 = (Context) this.f2549b;
                x.t ProfileSection = (x.t) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(ProfileSection, "$this$ProfileSection");
                if ((iIntValue3 & 17) != 16 || !oVar3.E()) {
                    oVar3.W(1849434622);
                    Object objM = oVar3.M();
                    l0.o0 o0Var = l0.k.f26310a;
                    if (objM == o0Var) {
                        kotlin.jvm.internal.m.f(context5, "context");
                        z2 = false;
                        objM = l0.p.M(Boolean.valueOf(context5.getApplicationContext().getSharedPreferences("friend_notices", 0).getBoolean("enabled", true)), l0.o0.f26392e);
                        oVar3.i0(objM);
                    } else {
                        z2 = false;
                    }
                    l0.t0 t0Var = (l0.t0) objM;
                    oVar3.s(z2);
                    x0.f fVar = x0.b.F;
                    oVar3.W(693286680);
                    x0.l lVar2 = x0.l.f35300a;
                    q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar, oVar3);
                    oVar3.W(-1323940314);
                    int i4 = oVar3.P;
                    l0.e1 e1VarO = oVar3.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(lVar2);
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
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar3, i4, hVar3);
                    }
                    l.c.v(oVar3, aVarH, oVar3, 0, 2058660585);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
                    oVar3.W(-483455358);
                    q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar3);
                    oVar3.W(-1323940314);
                    int i10 = oVar3.P;
                    l0.e1 e1VarO2 = oVar3.o();
                    t0.a aVarH2 = q1.v0.h(layoutWeightElement);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(h0VarA2, hVar, oVar3);
                    l0.p.V(e1VarO2, hVar2, oVar3);
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar3, i10, hVar3);
                    }
                    l.c.v(oVar3, aVarH2, oVar3, 0, 2058660585);
                    Context context6 = qf.c.f30553c;
                    if (context6 != null) {
                        try {
                            objI6 = context6.getString(R.string.hr_profile_row);
                        } catch (Throwable th6) {
                            objI6 = n5.i(th6);
                        }
                        if (objI6 instanceof vf.h) {
                            objI6 = null;
                        }
                        str3 = (String) objI6;
                        if (str3 == null) {
                            str3 = "Friends' servers switched on";
                        }
                    } else {
                        str3 = "Friends' servers switched on";
                    }
                    a7.b(str3, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 384, 0, 131066);
                    Context context7 = qf.c.f30553c;
                    if (context7 != null) {
                        try {
                            objI5 = context7.getString(R.string.hr_profile_hint);
                        } catch (Throwable th7) {
                            objI5 = n5.i(th7);
                        }
                        str4 = (String) (objI5 instanceof vf.h ? null : objI5);
                        if (str4 == null) {
                            str4 = "A notice when a server you were invited to starts. At most once in 30 minutes per server.";
                        }
                    } else {
                        str4 = "A notice when a server you were invited to starts. At most once in 30 minutes per server.";
                    }
                    a7.b(str4, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                    l.c.w(oVar3, false, true, false, false);
                    boolean zBooleanValue = ((Boolean) t0Var.getValue()).booleanValue();
                    oVar3.W(-1633490746);
                    boolean zI = oVar3.i(context5);
                    Object objM2 = oVar3.M();
                    if (zI || objM2 == o0Var) {
                        objM2 = new af.t2(18, context5, t0Var);
                        oVar3.i0(objM2);
                    }
                    oVar3.s(false);
                    of.f0.n(zBooleanValue, (kg.c) objM2, t1.f0.A(lVar2, "friend_notices_switch"), false, null, null, oVar3, 384, 120);
                    l.c.w(oVar3, false, true, false, false);
                    break;
                } else {
                    oVar3.Q();
                }
                return vf.r.f34459a;
            case 5:
                gf.i iVar2 = (gf.i) this.f2549b;
                x.b1 McPageHeader = (x.b1) obj;
                l0.o oVar4 = (l0.o) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(McPageHeader, "$this$McPageHeader");
                if ((iIntValue4 & 17) == 16 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    oVar4.W(5004770);
                    boolean zI2 = oVar4.i(iVar2);
                    Object objM3 = oVar4.M();
                    if (zI2 || objM3 == l0.k.f26310a) {
                        objM3 = new lf.g0(iVar2, 1);
                        oVar4.i0(objM3);
                    }
                    oVar4.s(false);
                    j0.t1.i((kg.a) objM3, null, false, null, null, lf.q.f27408s, oVar4, 196608, 30);
                }
                return vf.r.f34459a;
            case 6:
                m7 m7Var = (m7) this.f2549b;
                y.c item2 = (y.c) obj;
                l0.o oVar5 = (l0.o) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item2, "$this$item");
                if ((iIntValue5 & 17) == 16 && oVar5.E()) {
                    oVar5.Q();
                } else {
                    lf.x.Z(m7Var, null, oVar5, 0);
                }
                return vf.r.f34459a;
            case 7:
                cf.h0 h0Var = (cf.h0) this.f2549b;
                y.c item3 = (y.c) obj;
                l0.o oVar6 = (l0.o) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item3, "$this$item");
                if ((iIntValue6 & 17) == 16 && oVar6.E()) {
                    oVar6.Q();
                } else {
                    String str9 = h0Var.f3833c;
                    if (sg.k.s0(str9)) {
                        str9 = h0Var.f3834d;
                    }
                    a7.b(qf.c.b(new Object[]{str9}, R.string.cf_release, "Release: %1$s"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar6, 0, 0, 131070);
                    a7.b(qf.c.b(new Object[]{wf.m.s0(h0Var.f3839i, null, null, null, null, 63)}, R.string.t_16bc5baa20, "Supported versions: %1$s"), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar6.l(d7.f24060a)).f24017l, oVar6, 384, 0, 65530);
                }
                return vf.r.f34459a;
            case 8:
                kg.e eVar = (kg.e) this.f2549b;
                x.t SlotBox = (x.t) obj;
                l0.o oVar7 = (l0.o) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(SlotBox, "$this$SlotBox");
                if ((iIntValue7 & 17) == 16 && oVar7.E()) {
                    oVar7.Q();
                } else {
                    eVar.invoke(oVar7, 0);
                }
                return vf.r.f34459a;
            case 9:
                h6 h6Var = (h6) this.f2549b;
                x.t BlockCard2 = (x.t) obj;
                l0.o oVar8 = (l0.o) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(BlockCard2, "$this$BlockCard");
                if ((iIntValue8 & 17) != 16 || !oVar8.E()) {
                    Context context8 = qf.c.f30553c;
                    if (context8 != null) {
                        try {
                            objI7 = context8.getString(R.string.sst_ranking);
                        } catch (Throwable th8) {
                            objI7 = n5.i(th8);
                        }
                        if (objI7 instanceof vf.h) {
                            objI7 = null;
                        }
                        str5 = (String) objI7;
                        if (str5 == null) {
                            str5 = "Player ranking";
                        }
                    } else {
                        str5 = "Player ranking";
                    }
                    a7.b(str5, null, of.k.f28742t, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar8.l(d7.f24060a)).f24014h, oVar8, 196992, 0, 65498);
                    we.c.c(oVar8, androidx.compose.foundation.layout.c.g(x0.l.f35300a, 8));
                    int i11 = 0;
                    for (Object obj6 : wf.m.I0(h6Var.f27008a.f30976f, 50)) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            th.N();
                            throw null;
                        }
                        p5 p5Var = (p5) obj6;
                        if (i11 > 0) {
                            oVar8.W(874762428);
                            x.n.a(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.g(androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.c.f1153a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 10, 1), 1), of.k.f28727d, d1.h0.f19312a), oVar8, 6);
                            z8 = false;
                        } else {
                            z8 = false;
                            oVar8.W(1347917984);
                        }
                        oVar8.s(z8);
                        Map map = h6Var.f27009b;
                        String lowerCase = p5Var.f30937a.toLowerCase(Locale.ROOT);
                        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                        lf.x.k0(i12, p5Var, (g6) map.get(lowerCase), h6Var.f27010c, oVar8, 0);
                        i11 = i12;
                    }
                    break;
                } else {
                    oVar8.Q();
                }
                return vf.r.f34459a;
            case 10:
                ((af.i) this.f2549b).invoke((Throwable) obj);
                break;
            default:
                ze.d dVar = (ze.d) this.f2549b;
                x.t Card = (x.t) obj;
                l0.o oVar9 = (l0.o) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Card, "$this$Card");
                if ((iIntValue9 & 17) != 16 || !oVar9.E()) {
                    x0.l lVar3 = x0.l.f35300a;
                    x0.o oVarJ = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.c.f1153a, 16);
                    x.d dVar2 = x.i.f35174a;
                    x.f fVar2 = new x.f(10);
                    oVar9.W(-483455358);
                    q1.h0 h0VarA3 = x.s.a(fVar2, x0.b.H, oVar9);
                    oVar9.W(-1323940314);
                    int i13 = oVar9.P;
                    l0.e1 e1VarO3 = oVar9.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar3 = s1.j.f31843b;
                    t0.a aVarH3 = q1.v0.h(oVarJ);
                    oVar9.Z();
                    if (oVar9.O) {
                        oVar9.n(iVar3);
                    } else {
                        oVar9.l0();
                    }
                    s1.h hVar4 = s1.j.f31847f;
                    l0.p.V(h0VarA3, hVar4, oVar9);
                    s1.h hVar5 = s1.j.f31846e;
                    l0.p.V(e1VarO3, hVar5, oVar9);
                    s1.h hVar6 = s1.j.f31848g;
                    if (oVar9.O || !kotlin.jvm.internal.m.a(oVar9.M(), Integer.valueOf(i13))) {
                        l.c.r(i13, oVar9, i13, hVar6);
                    }
                    l.c.v(oVar9, aVarH3, oVar9, 0, 2058660585);
                    x0.f fVar3 = x0.b.F;
                    x.f fVar4 = new x.f(8);
                    oVar9.W(693286680);
                    q1.h0 h0VarA4 = x.a1.a(fVar4, fVar3, oVar9);
                    oVar9.W(-1323940314);
                    int i14 = oVar9.P;
                    l0.e1 e1VarO4 = oVar9.o();
                    t0.a aVarH4 = q1.v0.h(lVar3);
                    oVar9.Z();
                    if (oVar9.O) {
                        oVar9.n(iVar3);
                    } else {
                        oVar9.l0();
                    }
                    l0.p.V(h0VarA4, hVar4, oVar9);
                    l0.p.V(e1VarO4, hVar5, oVar9);
                    if (oVar9.O || !kotlin.jvm.internal.m.a(oVar9.M(), Integer.valueOf(i14))) {
                        l.c.r(i14, oVar9, i14, hVar6);
                    }
                    l.c.v(oVar9, aVarH4, oVar9, 0, 2058660585);
                    h1.f fVarB = kb.a2.f25544c;
                    if (fVarB == null) {
                        h1.e eVar2 = new h1.e("Filled.Lightbulb", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i15 = h1.i0.f23008a;
                        d1.o0 o0Var2 = new d1.o0(d1.u.f19344b);
                        h1.g gVarG = com.google.android.recaptcha.internal.a.g(9.0f, 21.0f);
                        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.5f, 0.4f, 1.0f, 1.0f, 1.0f);
                        gVarG.g(4.0f);
                        gVarG.e(0.6f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, -0.5f, 1.0f, -1.0f);
                        gVarG.o(-1.0f);
                        gVarG.h(9.0f, 20.0f);
                        gVarG.o(1.0f);
                        gVarG.c();
                        gVarG.j(12.0f, 2.0f);
                        gVarG.d(8.1f, 2.0f, 5.0f, 5.1f, 5.0f, 9.0f);
                        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.4f, 1.2f, 4.5f, 3.0f, 5.7f);
                        gVarG.h(8.0f, 17.0f);
                        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.5f, 0.4f, 1.0f, 1.0f, 1.0f);
                        gVarG.g(6.0f);
                        gVarG.e(0.6f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, -0.5f, 1.0f, -1.0f);
                        gVarG.o(-2.3f);
                        gVarG.e(1.8f, -1.3f, 3.0f, -3.4f, 3.0f, -5.7f);
                        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -3.9f, -3.1f, -7.0f, -7.0f, -7.0f);
                        gVarG.c();
                        h1.e.a(eVar2, gVarG.f22978a, o0Var2);
                        fVarB = eVar2.b();
                        kb.a2.f25544c = fVarB;
                    }
                    h1.f fVar5 = fVarB;
                    long j = of.k.f28729f;
                    of.f0.g(fVar5, null, androidx.compose.foundation.layout.c.l(lVar3, 22), j, oVar9, 3504, 0);
                    Context context9 = qf.c.f30553c;
                    if (context9 != null) {
                        try {
                            objI8 = context9.getString(R.string.t_a0f3069c50);
                        } catch (Throwable th9) {
                            objI8 = n5.i(th9);
                        }
                        str6 = (String) (objI8 instanceof vf.h ? null : objI8);
                        if (str6 == null) {
                            str6 = "What to try";
                        }
                    } else {
                        str6 = "What to try";
                    }
                    String str10 = str6;
                    l0.i2 i2Var = d7.f24060a;
                    a7.b(str10, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar9.l(i2Var)).f24015i, oVar9, 384, 0, 65530);
                    l.c.w(oVar9, false, true, false, false);
                    a7.b(dVar.f37282a, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar9.l(i2Var)).f24016k, oVar9, 0, 0, 65534);
                    a7.b(dVar.f37283b, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar9.l(i2Var)).f24016k, oVar9, 384, 0, 65530);
                    l.c.w(oVar9, false, true, false, false);
                    break;
                } else {
                    oVar9.Q();
                }
                return vf.r.f34459a;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ l2(Object obj, int i4) {
        this.f2548a = i4;
        this.f2549b = obj;
    }
}
