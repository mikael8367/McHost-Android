package af;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.ae;
import cf.al;
import cf.cc;
import cf.ge;
import cf.ke;
import cf.le;
import cf.m7;
import cf.n5;
import cf.t5;
import cf.th;
import cf.wd;
import cf.xd;
import cf.yd;
import cf.zk;
import com.fatfrog.mchost.R;
import com.mcdroid.MainActivity;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lf.c6;
import lf.q6;
import lf.x3;
import xg.h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t0 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f839c;

    public /* synthetic */ t0(int i4, Object obj, Object obj2) {
        this.f837a = i4;
        this.f838b = obj;
        this.f839c = obj2;
    }

    private final Object b(Object obj, Object obj2, Object obj3) throws Throwable {
        kg.a aVar = (kg.a) this.f838b;
        kg.c cVar = (kg.c) this.f839c;
        x.r BoxWithConstraints = (x.r) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        kotlin.jvm.internal.m.f(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((iIntValue & 6) == 0) {
            iIntValue |= oVar.g(BoxWithConstraints) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            m2.b bVar = BoxWithConstraints.f35246a;
            long j = BoxWithConstraints.f35247b;
            float fN = (m2.a.c(j) ? bVar.N(m2.a.g(j)) : Float.POSITIVE_INFINITY) - 60;
            x0.o oVarN = androidx.compose.foundation.layout.a.n(kb.a2.o(x0.l.f35300a, kb.a2.l(oVar)), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8, 5);
            oVar.W(-483455358);
            q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar);
            oVar.W(-1323940314);
            int i4 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarN);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar);
            l0.p.V(e1VarO, s1.j.f31846e, oVar);
            s1.h hVar = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                l.c.r(i4, oVar, i4, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
            j0.t1.i(aVar, null, false, null, null, lf.q.W1, oVar, 196608, 30);
            lf.x.s(cVar, fN, oVar, 0);
            l.c.w(oVar, false, true, false, false);
        }
        return vf.r.f34459a;
    }

    private final Object c(Object obj, Object obj2, Object obj3) throws Throwable {
        kg.c cVar = (kg.c) this.f838b;
        l0.t0 t0Var = (l0.t0) this.f839c;
        x.t DropdownMenu = (x.t) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        kotlin.jvm.internal.m.f(DropdownMenu, "$this$DropdownMenu");
        if ((iIntValue & 17) == 16 && oVar.E()) {
            oVar.Q();
        } else {
            for (String str : th.F("0", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION, CommonGetHeaderBiddingToken.HB_TOKEN_VERSION, "6", "12", "24")) {
                t0.a aVarB = t0.f.b(oVar, -1709276935, new c6(str, 0));
                oVar.W(-1746271574);
                boolean zG = oVar.g(cVar) | oVar.g(str);
                Object objM = oVar.M();
                if (zG || objM == l0.k.f26310a) {
                    objM = new lf.x1(cVar, str, t0Var, 1);
                    oVar.i0(objM);
                }
                oVar.s(false);
                j0.t1.e(aVarB, (kg.a) objM, null, null, null, false, null, null, null, oVar, 6, 508);
            }
        }
        return vf.r.f34459a;
    }

    private final Object d(Object obj, Object obj2, Object obj3) throws Throwable {
        h1.f fVar = (h1.f) this.f838b;
        String str = (String) this.f839c;
        x.b1 OutlinedButton = (x.b1) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        kotlin.jvm.internal.m.f(OutlinedButton, "$this$OutlinedButton");
        if ((iIntValue & 6) == 0) {
            iIntValue |= oVar.g(OutlinedButton) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            x0.l lVar = x0.l.f35300a;
            of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 20), 0L, oVar, 432, 8);
            we.c.c(oVar, androidx.compose.foundation.layout.c.o(lVar, 10));
            a7.b(str, OutlinedButton.b(1.0f, true), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131068);
        }
        return vf.r.f34459a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) throws Throwable {
        int iRound;
        p7.g gVar;
        MainActivity mainActivity = (MainActivity) this.f838b;
        Context context = (Context) this.f839c;
        x.r BoxWithConstraints = (x.r) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        int i4 = MainActivity.F;
        kotlin.jvm.internal.m.f(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((iIntValue & 6) == 0) {
            iIntValue |= oVar.g(BoxWithConstraints) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            int iA = (int) BoxWithConstraints.a();
            if (iA >= 320) {
                oVar.W(5004770);
                boolean zE = oVar.e(iA);
                Object objM = oVar.M();
                l0.o0 o0Var = l0.k.f26310a;
                final int i10 = 1;
                if (zE || objM == o0Var) {
                    if (iA >= 600) {
                        p7.g gVar2 = p7.g.j;
                        int iP = a8.f.p(context);
                        if (iP == -1) {
                            gVar = p7.g.f29741m;
                        } else {
                            gVar = new p7.g(iA, Math.max(Math.min(Math.max(100, Math.round((iA / 320.0f) * 100.0f)), Math.min(150, Math.round(iP * 0.2f))), 50));
                        }
                        gVar.f29746e = true;
                    } else {
                        p7.g gVar3 = p7.g.j;
                        int iP2 = a8.f.p(context);
                        if (iP2 == -1) {
                            gVar = p7.g.f29741m;
                        } else {
                            int iMin = Math.min(90, Math.round(iP2 * 0.15f));
                            if (iA > 655) {
                                iRound = Math.round((iA / 728.0f) * 90.0f);
                            } else if (iA > 632) {
                                iRound = 81;
                            } else if (iA > 526) {
                                iRound = Math.round((iA / 468.0f) * 60.0f);
                            } else {
                                iRound = iA > 432 ? 68 : Math.round((iA / 320.0f) * 50.0f);
                            }
                            gVar = new p7.g(iA, Math.max(Math.min(iRound, iMin), 50));
                        }
                        gVar.f29745d = true;
                    }
                    objM = gVar;
                    oVar.i0(objM);
                }
                p7.g gVar4 = (p7.g) objM;
                final int i11 = 0;
                oVar.s(false);
                int i12 = gVar4.f29742a;
                int i13 = gVar4.f29743b;
                oVar.W(-1633490746);
                boolean zE2 = oVar.e(i12) | oVar.e(i13);
                Object objM2 = oVar.M();
                if (zE2 || objM2 == o0Var) {
                    ue.c0 c0Var = mainActivity.C;
                    if (c0Var == null || c0Var.f33428a != gVar4.f29742a || c0Var.f33429b != i13) {
                        if (c0Var != null) {
                            c0Var.a();
                        }
                        c0Var = new ue.c0(mainActivity, gVar4);
                        mainActivity.C = c0Var;
                    }
                    objM2 = c0Var;
                    oVar.i0(objM2);
                }
                final ue.c0 c0Var2 = (ue.c0) objM2;
                oVar.s(false);
                float fN = ((m2.b) oVar.l(t1.c1.f32534e)).N(gVar4.a(context));
                oVar.U(-1117728555, c0Var2);
                FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                x0.o oVarB = androidx.compose.foundation.a.b(androidx.room.p0.e(androidx.compose.foundation.layout.c.g(fillElement, fN)), of.k.f28728e, d1.h0.f19312a);
                oVar.W(733328855);
                q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar);
                oVar.W(-1323940314);
                int i14 = oVar.P;
                l0.e1 e1VarO = oVar.o();
                s1.k.f31854y.getClass();
                s1.i iVar = s1.j.f31843b;
                t0.a aVarH = q1.v0.h(oVarB);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarC, s1.j.f31847f, oVar);
                l0.p.V(e1VarO, s1.j.f31846e, oVar);
                s1.h hVar = s1.j.f31848g;
                if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i14))) {
                    l.c.r(i14, oVar, i14, hVar);
                }
                l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
                x0.o oVarJ = androidx.compose.foundation.layout.c.j(fillElement, fN);
                oVar.W(1849434622);
                Object objM3 = oVar.M();
                if (objM3 == o0Var) {
                    objM3 = new ue.u(i11);
                    oVar.i0(objM3);
                }
                kg.c cVar = (kg.c) objM3;
                oVar.s(false);
                oVar.W(5004770);
                boolean zI = oVar.i(c0Var2);
                Object objM4 = oVar.M();
                if (zI || objM4 == o0Var) {
                    objM4 = new kg.c() { // from class: ue.v
                        @Override // kg.c
                        public final Object invoke(Object obj4) {
                            int i15 = i11;
                            vf.r rVar = vf.r.f34459a;
                            c0 c0Var3 = c0Var2;
                            FrameLayout host = (FrameLayout) obj4;
                            switch (i15) {
                                case 0:
                                    int i16 = MainActivity.F;
                                    kotlin.jvm.internal.m.f(host, "host");
                                    c0Var3.getClass();
                                    p7.h hVar2 = c0Var3.f33430c;
                                    if (hVar2.getParent() == host) {
                                        host.removeView(hVar2);
                                        h1 h1Var = c0Var3.f33434g;
                                        Boolean bool = Boolean.FALSE;
                                        h1Var.getClass();
                                        h1Var.k(null, bool);
                                        hVar2.c();
                                    }
                                    break;
                                default:
                                    int i17 = MainActivity.F;
                                    kotlin.jvm.internal.m.f(host, "host");
                                    p7.h hVar3 = c0Var3.f33430c;
                                    if (!c0Var3.f33431d && hVar3.getParent() != host) {
                                        ViewParent parent = hVar3.getParent();
                                        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                                        if (viewGroup != null) {
                                            viewGroup.removeView(hVar3);
                                        }
                                        host.addView(hVar3, new FrameLayout.LayoutParams(-1, -1));
                                        h1 h1Var2 = c0Var3.f33434g;
                                        Boolean bool2 = Boolean.TRUE;
                                        h1Var2.getClass();
                                        h1Var2.k(null, bool2);
                                        if (c0Var3.j.getLifecycle().b().compareTo(androidx.lifecycle.o.f1482e) >= 0) {
                                            hVar3.d();
                                        }
                                    }
                                    break;
                            }
                            return rVar;
                        }
                    };
                    oVar.i0(objM4);
                }
                kg.c cVar2 = (kg.c) objM4;
                oVar.s(false);
                oVar.W(5004770);
                boolean zI2 = oVar.i(c0Var2);
                Object objM5 = oVar.M();
                if (zI2 || objM5 == o0Var) {
                    objM5 = new kg.c() { // from class: ue.v
                        @Override // kg.c
                        public final Object invoke(Object obj4) {
                            int i15 = i10;
                            vf.r rVar = vf.r.f34459a;
                            c0 c0Var3 = c0Var2;
                            FrameLayout host = (FrameLayout) obj4;
                            switch (i15) {
                                case 0:
                                    int i16 = MainActivity.F;
                                    kotlin.jvm.internal.m.f(host, "host");
                                    c0Var3.getClass();
                                    p7.h hVar2 = c0Var3.f33430c;
                                    if (hVar2.getParent() == host) {
                                        host.removeView(hVar2);
                                        h1 h1Var = c0Var3.f33434g;
                                        Boolean bool = Boolean.FALSE;
                                        h1Var.getClass();
                                        h1Var.k(null, bool);
                                        hVar2.c();
                                    }
                                    break;
                                default:
                                    int i17 = MainActivity.F;
                                    kotlin.jvm.internal.m.f(host, "host");
                                    p7.h hVar3 = c0Var3.f33430c;
                                    if (!c0Var3.f33431d && hVar3.getParent() != host) {
                                        ViewParent parent = hVar3.getParent();
                                        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                                        if (viewGroup != null) {
                                            viewGroup.removeView(hVar3);
                                        }
                                        host.addView(hVar3, new FrameLayout.LayoutParams(-1, -1));
                                        h1 h1Var2 = c0Var3.f33434g;
                                        Boolean bool2 = Boolean.TRUE;
                                        h1Var2.getClass();
                                        h1Var2.k(null, bool2);
                                        if (c0Var3.j.getLifecycle().b().compareTo(androidx.lifecycle.o.f1482e) >= 0) {
                                            hVar3.d();
                                        }
                                    }
                                    break;
                            }
                            return rVar;
                        }
                    };
                    oVar.i0(objM5);
                }
                oVar.s(false);
                p2.j.a(cVar, oVarJ, cVar2, (kg.c) objM5, oVar, 6);
                l.c.w(oVar, false, true, false, false);
                oVar.s(false);
            }
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:141:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:218:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:279:0x08b4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:358:0x0bb8  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        boolean z2;
        String str;
        Object objI;
        l0.o oVar;
        boolean z8;
        boolean z10;
        String str2;
        Object objI2;
        String str3;
        Object objI3;
        boolean z11;
        String str4;
        Object objI4;
        int i4 = 6;
        int i10 = 17;
        int i11 = 16;
        switch (this.f837a) {
            case 0:
                List list = (List) this.f838b;
                b3 b3Var = (b3) this.f839c;
                x.b1 TextButton = (x.b1) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton, "$this$TextButton");
                if ((iIntValue & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    if (list.isEmpty()) {
                        z2 = false;
                        oVar2.W(1983786765);
                    } else {
                        oVar2.W(-351650332);
                        z2 = false;
                        j.b(androidx.compose.foundation.layout.a.n(x0.l.f35300a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 6, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 11), 1, oVar2, 54, 0);
                    }
                    oVar2.s(z2);
                    a7.b(qf.c.b(new Object[]{Integer.valueOf(b3Var.f441b.size())}, R.string.t_d3abaef704, "Players (%1$s)"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 0, 0, 131070);
                }
                return vf.r.f34459a;
            case 1:
                bf.g3 g3Var = (bf.g3) this.f838b;
                l0.t0 t0Var = (l0.t0) this.f839c;
                y.c item = (y.c) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue2 & 17) != 16 || !oVar3.E()) {
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.t_24e9d02a76);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        str = (String) (objI instanceof vf.h ? null : objI);
                        if (str == null) {
                            str = "Share access";
                        }
                    } else {
                        str = "Share access";
                    }
                    String str5 = str;
                    oVar3.W(5004770);
                    Object objM = oVar3.M();
                    if (objM == l0.k.f26310a) {
                        objM = new i0(t0Var, 21);
                        oVar3.i0(objM);
                    }
                    oVar3.s(false);
                    of.l.b(str5, (kg.a) objM, androidx.compose.foundation.layout.c.f1153a, null, t5.k(), g3Var.f2460f, 52, false, false, oVar3, 1573296, 392);
                    break;
                } else {
                    oVar3.Q();
                }
                return vf.r.f34459a;
            case 2:
                l0.t0 t0Var2 = (l0.t0) this.f838b;
                l0.t0 t0Var3 = (l0.t0) this.f839c;
                x.t0 padding = (x.t0) obj;
                l0.o oVar4 = (l0.o) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(padding, "padding");
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= oVar4.g(padding) ? 4 : 2;
                }
                if ((iIntValue3 & 19) == 18 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    x0.l lVar = x0.l.f35300a;
                    x0.o oVarB = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.a.i(androidx.compose.foundation.layout.c.d(1.0f), padding), of.k.f28724a, d1.h0.f19312a);
                    oVar4.W(733328855);
                    q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar4);
                    oVar4.W(-1323940314);
                    int i12 = oVar4.P;
                    l0.e1 e1VarO = oVar4.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarB);
                    oVar4.Z();
                    if (oVar4.O) {
                        oVar4.n(iVar);
                    } else {
                        oVar4.l0();
                    }
                    l0.p.V(h0VarC, s1.j.f31847f, oVar4);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar4);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i12))) {
                        l.c.r(i12, oVar4, i12, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar4), oVar4, 2058660585);
                    androidx.compose.foundation.layout.b bVar = androidx.compose.foundation.layout.b.f1152a;
                    if (((Boolean) t0Var2.getValue()).booleanValue()) {
                        oVar4.W(1889579344);
                        qf.a1.c(0, oVar4);
                        of.f0.d(bVar.a(lVar, x0.b.f35287d), of.k.f28729f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0L, 0, oVar4, 48, 28);
                        oVar = oVar4;
                        oVar.s(false);
                        z8 = false;
                    } else {
                        oVar = oVar4;
                        oVar.W(1889776938);
                        String str6 = (String) t0Var3.getValue();
                        oVar.W(5004770);
                        Object objM2 = oVar.M();
                        if (objM2 == l0.k.f26310a) {
                            objM2 = new z(t0Var3, i10);
                            oVar.i0(objM2);
                        }
                        oVar.s(false);
                        d0.z0.c(str6, (kg.c) objM2, androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.c.d(1.0f), 16), false, new a2.b0(d1.u.f19345c, cf.g1.j(14), null, f2.i.f21543c, 0L, cf.g1.j(20), 16646108), null, null, false, 0, 0, null, null, null, new d1.o0(of.k.f28729f), t0.f.b(oVar, 1872129545, new ef.b1(t0Var3, i4)), oVar, 432, 221184, 16344);
                        z8 = false;
                        oVar.s(false);
                    }
                    l.c.w(oVar, z8, true, z8, z8);
                }
                return vf.r.f34459a;
            case 3:
                String str7 = (String) this.f838b;
                String str8 = (String) this.f839c;
                s.p AnimatedVisibility = (s.p) obj;
                l0.o oVar5 = (l0.o) obj2;
                ((Integer) obj3).getClass();
                kotlin.jvm.internal.m.f(AnimatedVisibility, "$this$AnimatedVisibility");
                a2.b0 b0Var = ((c7) oVar5.l(d7.f24060a)).f24017l;
                long j = of.k.f28742t;
                float f10 = 8;
                x0.o oVarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.c.f1153a, f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, f10, 2), d1.u.c(0.3f, d1.u.f19344b), of.h0.a(10)), 12, 9);
                oVar5.W(5004770);
                boolean zG = oVar5.g(str7);
                Object objM3 = oVar5.M();
                if (zG || objM3 == l0.k.f26310a) {
                    objM3 = new p2(str7, i11);
                    oVar5.i0(objM3);
                }
                oVar5.s(false);
                a7.b(str8, y1.l.a(oVarK, false, (kg.c) objM3), j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar5, 384, 0, 65528);
                return vf.r.f34459a;
            case 4:
                cc ccVar = (cc) this.f838b;
                String str9 = (String) this.f839c;
                y.c item2 = (y.c) obj;
                l0.o oVar6 = (l0.o) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item2, "$this$item");
                if ((iIntValue4 & 17) == 16 && oVar6.E()) {
                    oVar6.Q();
                } else {
                    lf.x.l(ccVar.f3398b, ccVar.f3401e, str9, ccVar.f3408m, false, false, oVar6, 0, 48);
                }
                return vf.r.f34459a;
            case 5:
                cc ccVar2 = (cc) this.f838b;
                m7 m7Var = (m7) this.f839c;
                x.t Card = (x.t) obj;
                l0.o oVar7 = (l0.o) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Card, "$this$Card");
                if ((iIntValue5 & 17) != 16 || !oVar7.E()) {
                    x0.l lVar2 = x0.l.f35300a;
                    x0.o oVarJ = androidx.compose.foundation.layout.a.j(lVar2, 16);
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(6);
                    oVar7.W(-483455358);
                    q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar7);
                    oVar7.W(-1323940314);
                    int i13 = oVar7.P;
                    l0.e1 e1VarO2 = oVar7.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH2 = q1.v0.h(oVarJ);
                    oVar7.Z();
                    if (oVar7.O) {
                        oVar7.n(iVar2);
                    } else {
                        oVar7.l0();
                    }
                    s1.h hVar2 = s1.j.f31847f;
                    l0.p.V(h0VarA, hVar2, oVar7);
                    s1.h hVar3 = s1.j.f31846e;
                    l0.p.V(e1VarO2, hVar3, oVar7);
                    s1.h hVar4 = s1.j.f31848g;
                    if (oVar7.O || !kotlin.jvm.internal.m.a(oVar7.M(), Integer.valueOf(i13))) {
                        l.c.r(i13, oVar7, i13, hVar4);
                    }
                    l.c.v(oVar7, aVarH2, oVar7, 0, 2058660585);
                    q1.h0 h0VarA2 = x.a1.a(x8.b.e(12, oVar7, 693286680), x0.b.E, oVar7);
                    oVar7.W(-1323940314);
                    int i14 = oVar7.P;
                    l0.e1 e1VarO3 = oVar7.o();
                    t0.a aVarH3 = q1.v0.h(lVar2);
                    oVar7.Z();
                    if (oVar7.O) {
                        oVar7.n(iVar2);
                    } else {
                        oVar7.l0();
                    }
                    l0.p.V(h0VarA2, hVar2, oVar7);
                    l0.p.V(e1VarO3, hVar3, oVar7);
                    if (oVar7.O || !kotlin.jvm.internal.m.a(oVar7.M(), Integer.valueOf(i14))) {
                        l.c.r(i14, oVar7, i14, hVar4);
                    }
                    l.c.v(oVar7, aVarH3, oVar7, 0, 2058660585);
                    jf.a.a(ccVar2.f3400d, androidx.compose.foundation.layout.c.l(lVar2, 48), oVar7, 48);
                    String str10 = ccVar2.f3398b;
                    l0.i2 i2Var = d7.f24060a;
                    a2.b0 b0Var2 = ((c7) oVar7.l(i2Var)).f24014h;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    a7.b(str10, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var2, oVar7, 0, 0, 65532);
                    l.c.w(oVar7, false, true, false, false);
                    a7.b(ccVar2.f3399c, null, 0L, 0L, null, null, 0L, null, 0L, 2, false, 3, 0, ((c7) oVar7.l(i2Var)).f24016k, oVar7, 0, 3120, 55294);
                    if (m7Var == null) {
                        oVar7.W(-1243056032);
                        wd wdVar = ccVar2.j ? wd.f5199b : wd.f5201d;
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI2 = context2.getString(R.string.mp_untested);
                            } catch (Throwable th3) {
                                objI2 = n5.i(th3);
                            }
                            str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                            if (str2 == null) {
                                str2 = "McHost has not tested it yet. It may not work.";
                            }
                        } else {
                            str2 = "McHost has not tested it yet. It may not work.";
                        }
                        lf.t3.b(wdVar, null, null, str2, oVar7, 0, 6);
                        z10 = false;
                        oVar7.s(false);
                    } else {
                        z10 = false;
                        oVar7.W(120258400);
                        lf.x.Z(m7Var, null, oVar7, 0);
                        lf.x.l(ccVar2.f3398b, ccVar2.f3401e, null, null, false, false, oVar7, 224640, 0);
                        oVar7.s(false);
                    }
                    l.c.w(oVar7, z10, true, z10, z10);
                    break;
                } else {
                    oVar7.Q();
                }
                return vf.r.f34459a;
            case 6:
                l0.t0 t0Var4 = (l0.t0) this.f838b;
                zk zkVar = (zk) this.f839c;
                x.t ServerWizardSection = (x.t) obj;
                l0.o oVar8 = (l0.o) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(ServerWizardSection, "$this$ServerWizardSection");
                if ((iIntValue6 & 17) != 16 || !oVar8.E()) {
                    al alVar = (al) t0Var4.getValue();
                    a7.b("Paper ".concat(alVar != null ? alVar.f3262b : "…"), null, q6.f27456a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar8.l(d7.f24060a)).f24014h, oVar8, 384, 0, 65530);
                    al alVar2 = (al) t0Var4.getValue();
                    if (alVar2 == null) {
                        oVar8.W(-106737009);
                    } else {
                        oVar8.W(-106737008);
                        a7.b(qf.c.b(new Object[]{zkVar.f5462a, alVar2.f3264d.f4436c, alVar2.f3263c.f4436c}, R.string.t_365a68cfeb, "%1$s %2$s · BentoBox %3$s"), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar8, 384, 0, 131066);
                    }
                    oVar8.s(false);
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI3 = context3.getString(R.string.t_5856e7dd5c);
                        } catch (Throwable th4) {
                            objI3 = n5.i(th4);
                        }
                        str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                        if (str3 == null) {
                            str3 = "Version selected for this world";
                        }
                    } else {
                        str3 = "Version selected for this world";
                    }
                    a7.b(str3, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar8.l(d7.f24060a)).f24017l, oVar8, 384, 0, 65530);
                    break;
                } else {
                    oVar8.Q();
                }
                return vf.r.f34459a;
            case 7:
                gf.m mVar = (gf.m) this.f838b;
                gf.u uVar = (gf.u) this.f839c;
                x.t CatalogFilterSheet = (x.t) obj;
                l0.o oVar9 = (l0.o) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(CatalogFilterSheet, "$this$CatalogFilterSheet");
                if ((iIntValue7 & 17) == 16 && oVar9.E()) {
                    oVar9.Q();
                } else {
                    String strF = qf.c.f(R.string.fl_sort_by, "Sort by");
                    List listR = v6.a.r(mVar.e(), mVar.f22631b);
                    ke keVarC = mVar.c();
                    oVar9.W(1849434622);
                    Object objM4 = oVar9.M();
                    l0.o0 o0Var = l0.k.f26310a;
                    if (objM4 == o0Var) {
                        objM4 = new kf.e0(24);
                        oVar9.i0(objM4);
                    }
                    kg.c cVar = (kg.c) objM4;
                    oVar9.s(false);
                    oVar9.W(5004770);
                    boolean zI = oVar9.i(uVar);
                    Object objM5 = oVar9.M();
                    if (zI || objM5 == o0Var) {
                        df.y1 y1Var = new df.y1(1, uVar, gf.u.class, "sort", "sort(Lcom/mcdroid/repository/PluginSort;)V", 0, 13);
                        oVar9.i0(y1Var);
                        objM5 = y1Var;
                    }
                    oVar9.s(false);
                    kg.c cVar2 = (kg.c) ((qg.e) objM5);
                    le leVarE = mVar.e();
                    le leVar = le.f4260c;
                    lf.x.y(strF, listR, keVarC, cVar, cVar2, qf.c.b(new Object[]{leVarE == leVar ? "CurseForge" : "Modrinth"}, R.string.fl_data, "Popularity and downloads: %1$s"), oVar9, 3072, 0);
                    String strF2 = qf.c.f(R.string.fl_show, "Show");
                    le leVar2 = le.f4258a;
                    le leVar3 = le.f4259b;
                    uVar.f22772b.getClass();
                    cf.h1 h1Var = cf.w1.f5136d;
                    ArrayList arrayListH = wf.l.H(new le[]{leVar2, leVar3, sg.r.Y("https://api.mchostapp.com/curseforge", "https://", false) ? leVar : null});
                    le leVarE2 = mVar.e();
                    oVar9.W(1849434622);
                    Object objM6 = oVar9.M();
                    if (objM6 == o0Var) {
                        objM6 = new kf.e0(25);
                        oVar9.i0(objM6);
                    }
                    kg.c cVar3 = (kg.c) objM6;
                    oVar9.s(false);
                    oVar9.W(5004770);
                    boolean zI2 = oVar9.i(uVar);
                    Object objM7 = oVar9.M();
                    if (zI2 || objM7 == o0Var) {
                        df.y1 y1Var2 = new df.y1(1, uVar, gf.u.class, "source", "source(Lcom/mcdroid/repository/PluginSource;)V", 0, 14);
                        oVar9.i0(y1Var2);
                        objM7 = y1Var2;
                    }
                    oVar9.s(false);
                    lf.x.y(strF2, arrayListH, leVarE2, cVar3, (kg.c) ((qg.e) objM7), qf.c.f(R.string.fl_verified_note, "Verified: McHost has run it on a real phone."), oVar9, 3072, 0);
                    String strF3 = qf.c.f(R.string.fl_category, "Category");
                    ArrayList arrayListC = v6.a.c(mVar.e());
                    xd xdVar = mVar.f22654z;
                    oVar9.W(1849434622);
                    Object objM8 = oVar9.M();
                    if (objM8 == o0Var) {
                        objM8 = new kf.e0(26);
                        oVar9.i0(objM8);
                    }
                    kg.c cVar4 = (kg.c) objM8;
                    oVar9.s(false);
                    oVar9.W(5004770);
                    boolean zI3 = oVar9.i(uVar);
                    Object objM9 = oVar9.M();
                    if (zI3 || objM9 == o0Var) {
                        objM9 = new df.y1(1, uVar, gf.u.class, "category", "category(Lcom/mcdroid/repository/PluginCategory;)V", 0, 15);
                        oVar9.i0(objM9);
                    }
                    oVar9.s(false);
                    lf.x.y(strF3, arrayListC, xdVar, cVar4, (kg.c) ((qg.e) objM9), null, oVar9, 3072, 32);
                }
                return vf.r.f34459a;
            case 8:
                xe.g gVar = (xe.g) this.f838b;
                ae aeVar = (ae) this.f839c;
                y.c item3 = (y.c) obj;
                l0.o oVar10 = (l0.o) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item3, "$this$item");
                if ((iIntValue8 & 17) == 16 && oVar10.E()) {
                    oVar10.Q();
                } else {
                    if (gVar.f35958e == xe.k.f35995a && gVar.E == null) {
                        String str11 = gVar.L;
                        if (kotlin.jvm.internal.m.a((str11 == null || !str11.equals("purpur")) ? null : str11, "purpur")) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                    } else {
                        z11 = false;
                    }
                    String str12 = gVar.f35973u;
                    a7.b(z11 ? qf.c.b(new Object[]{str12}, R.string.pur_target, "Target: Purpur %1$s") : qf.c.b(new Object[]{str12}, R.string.t_3bbcd6783d, "Target: Paper %1$s"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar10, 0, 0, 131070);
                    a7.b(qf.c.b(new Object[]{wf.m.s0(aeVar.f3233c, null, null, null, null, 63)}, R.string.t_16bc5baa20, "Supported versions: %1$s"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar10, 0, 0, 131070);
                }
                return vf.r.f34459a;
            case 9:
                ae aeVar2 = (ae) this.f838b;
                String str13 = (String) this.f839c;
                y.c item4 = (y.c) obj;
                l0.o oVar11 = (l0.o) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item4, "$this$item");
                if ((iIntValue9 & 17) == 16 && oVar11.E()) {
                    oVar11.Q();
                } else {
                    x.d dVar2 = x.i.f35174a;
                    x.f fVar2 = new x.f(4);
                    oVar11.W(-483455358);
                    x0.l lVar3 = x0.l.f35300a;
                    q1.h0 h0VarA3 = x.s.a(fVar2, x0.b.H, oVar11);
                    oVar11.W(-1323940314);
                    int i15 = oVar11.P;
                    l0.e1 e1VarO4 = oVar11.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar3 = s1.j.f31843b;
                    t0.a aVarH4 = q1.v0.h(lVar3);
                    oVar11.Z();
                    if (oVar11.O) {
                        oVar11.n(iVar3);
                    } else {
                        oVar11.l0();
                    }
                    l0.p.V(h0VarA3, s1.j.f31847f, oVar11);
                    l0.p.V(e1VarO4, s1.j.f31846e, oVar11);
                    s1.h hVar5 = s1.j.f31848g;
                    if (oVar11.O || !kotlin.jvm.internal.m.a(oVar11.M(), Integer.valueOf(i15))) {
                        l.c.r(i15, oVar11, i15, hVar5);
                    }
                    l.c.s(0, aVarH4, new l0.r1(oVar11), oVar11, 2058660585);
                    Map map = yd.f5360a;
                    ge geVar = aeVar2.f3231a;
                    if (yd.a(geVar.f3799a, geVar.f3806h)) {
                        oVar11.W(1018134596);
                        lf.t3.a(null, oVar11, 0);
                    } else {
                        oVar11.W(1497421587);
                    }
                    oVar11.s(false);
                    a7.b(str13, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar11.l(d7.f24060a)).f24017l, oVar11, 384, 0, 65530);
                    l.c.w(oVar11, false, true, false, false);
                }
                return vf.r.f34459a;
            case 10:
                List list2 = (List) this.f838b;
                l0.t0 t0Var5 = (l0.t0) this.f839c;
                y.c item5 = (y.c) obj;
                l0.o oVar12 = (l0.o) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item5, "$this$item");
                if ((iIntValue10 & 17) == 16 && oVar12.E()) {
                    oVar12.Q();
                } else {
                    int size = list2.size();
                    boolean zBooleanValue = ((Boolean) t0Var5.getValue()).booleanValue();
                    oVar12.W(5004770);
                    Object objM10 = oVar12.M();
                    if (objM10 == l0.k.f26310a) {
                        objM10 = new x3(t0Var5, 22);
                        oVar12.i0(objM10);
                    }
                    oVar12.s(false);
                    lf.x.F(size, 384, (kg.a) objM10, oVar12, zBooleanValue);
                }
                return vf.r.f34459a;
            case 11:
                kg.c cVar5 = (kg.c) this.f838b;
                t0.a aVar = (t0.a) this.f839c;
                x.r BoxWithConstraints = (x.r) obj;
                l0.o oVar13 = (l0.o) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(BoxWithConstraints, "$this$BoxWithConstraints");
                if ((iIntValue11 & 6) == 0) {
                    iIntValue11 |= oVar13.g(BoxWithConstraints) ? 4 : 2;
                }
                if ((iIntValue11 & 19) == 18 && oVar13.E()) {
                    oVar13.Q();
                } else {
                    m2.b bVar2 = BoxWithConstraints.f35246a;
                    long j10 = BoxWithConstraints.f35247b;
                    float fN = (m2.a.c(j10) ? bVar2.N(m2.a.g(j10)) : Float.POSITIVE_INFINITY) - 72;
                    x0.o oVarN = androidx.compose.foundation.layout.a.n(kb.a2.o(x0.l.f35300a, kb.a2.l(oVar13)), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 6, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8, 5);
                    x.d dVar3 = x.i.f35174a;
                    x.f fVar3 = new x.f(10);
                    oVar13.W(-483455358);
                    q1.h0 h0VarA4 = x.s.a(fVar3, x0.b.H, oVar13);
                    oVar13.W(-1323940314);
                    int i16 = oVar13.P;
                    l0.e1 e1VarO5 = oVar13.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar4 = s1.j.f31843b;
                    t0.a aVarH5 = q1.v0.h(oVarN);
                    oVar13.Z();
                    if (oVar13.O) {
                        oVar13.n(iVar4);
                    } else {
                        oVar13.l0();
                    }
                    l0.p.V(h0VarA4, s1.j.f31847f, oVar13);
                    l0.p.V(e1VarO5, s1.j.f31846e, oVar13);
                    s1.h hVar6 = s1.j.f31848g;
                    if (oVar13.O || !kotlin.jvm.internal.m.a(oVar13.M(), Integer.valueOf(i16))) {
                        l.c.r(i16, oVar13, i16, hVar6);
                    }
                    l.c.v(oVar13, aVarH5, oVar13, 0, 2058660585);
                    lf.x.s(cVar5, fN, oVar13, 0);
                    aVar.invoke(oVar13, 0);
                    oVar13.s(false);
                    oVar13.s(true);
                    oVar13.s(false);
                    oVar13.s(false);
                }
                return vf.r.f34459a;
            case 12:
                return b(obj, obj2, obj3);
            case 13:
                return c(obj, obj2, obj3);
            case 14:
                return d(obj, obj2, obj3);
            case 15:
                return e(obj, obj2, obj3);
            default:
                zg.d dVar4 = (zg.d) this.f838b;
                ze.u uVar2 = (ze.u) this.f839c;
                y.c item6 = (y.c) obj;
                l0.o oVar14 = (l0.o) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item6, "$this$item");
                if ((iIntValue12 & 17) != 16 || !oVar14.E()) {
                    FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                    x0.f fVar4 = x0.b.F;
                    oVar14.W(693286680);
                    q1.h0 h0VarA5 = x.a1.a(x.i.f35174a, fVar4, oVar14);
                    oVar14.W(-1323940314);
                    int i17 = oVar14.P;
                    l0.e1 e1VarO6 = oVar14.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar5 = s1.j.f31843b;
                    t0.a aVarH6 = q1.v0.h(fillElement);
                    oVar14.Z();
                    if (oVar14.O) {
                        oVar14.n(iVar5);
                    } else {
                        oVar14.l0();
                    }
                    l0.p.V(h0VarA5, s1.j.f31847f, oVar14);
                    l0.p.V(e1VarO6, s1.j.f31846e, oVar14);
                    s1.h hVar7 = s1.j.f31848g;
                    if (oVar14.O || !kotlin.jvm.internal.m.a(oVar14.M(), Integer.valueOf(i17))) {
                        l.c.r(i17, oVar14, i17, hVar7);
                    }
                    l.c.s(0, aVarH6, new l0.r1(oVar14), oVar14, 2058660585);
                    Context context4 = qf.c.f30553c;
                    if (context4 != null) {
                        try {
                            objI4 = context4.getString(R.string.diag_recent_reports);
                        } catch (Throwable th5) {
                            objI4 = n5.i(th5);
                        }
                        if (objI4 instanceof vf.h) {
                            objI4 = null;
                        }
                        str4 = (String) objI4;
                        if (str4 == null) {
                            str4 = "RECENT REPORTS";
                        }
                    } else {
                        str4 = "RECENT REPORTS";
                    }
                    String str14 = str4;
                    a2.b0 b0Var3 = ((c7) oVar14.l(d7.f24060a)).f24018m;
                    long j11 = of.k.f28743u;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    a7.b(str14, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var3, oVar14, 384, 0, 65528);
                    oVar14.W(-1633490746);
                    boolean zI4 = oVar14.i(dVar4) | oVar14.i(uVar2);
                    Object objM11 = oVar14.M();
                    if (zI4 || objM11 == l0.k.f26310a) {
                        objM11 = new qf.h(3, dVar4, uVar2);
                        oVar14.i0(objM11);
                    }
                    oVar14.s(false);
                    of.f0.o((kg.a) objM11, null, false, null, null, null, null, ze.c.f37264m, oVar14, 805306368, 510);
                    l.c.w(oVar14, false, true, false, false);
                    break;
                } else {
                    oVar14.Q();
                }
                return vf.r.f34459a;
        }
    }
}
