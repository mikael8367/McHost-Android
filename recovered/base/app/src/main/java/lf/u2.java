package lf;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.al;
import cf.bd;
import cf.cd;
import cf.nj;
import cf.pd;
import cf.pj;
import cf.sj;
import cf.th;
import cf.yj;
import cf.zk;
import com.fatfrog.mchost.R;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u0.m f27580a = androidx.datastore.preferences.protobuf.l1.p(new v(24), new kf.e0(12));

    public static final boolean A(l0.t0 t0Var) {
        return ((Boolean) t0Var.getValue()).booleanValue();
    }

    public static final void B(l0.t0 t0Var, boolean z2) {
        t0Var.setValue(Boolean.valueOf(z2));
    }

    public static final boolean C(l0.t0 t0Var) {
        return ((Boolean) t0Var.getValue()).booleanValue();
    }

    public static final void D(l0.t0 t0Var, boolean z2) {
        t0Var.setValue(Boolean.valueOf(z2));
    }

    public static final boolean E(l0.t0 t0Var) {
        return ((Boolean) t0Var.getValue()).booleanValue();
    }

    public static final void F(l0.t0 t0Var, boolean z2) {
        t0Var.setValue(Boolean.valueOf(z2));
    }

    public static final vf.g G(l0.t0 t0Var) {
        return (vf.g) t0Var.getValue();
    }

    public static final boolean H(l0.t0 t0Var) {
        return ((Boolean) t0Var.getValue()).booleanValue();
    }

    public static final boolean I(l0.t0 t0Var) {
        return ((Boolean) t0Var.getValue()).booleanValue();
    }

    public static final String J(l0.t0 t0Var) {
        return (String) t0Var.getValue();
    }

    public static final int K(l0.x0 x0Var) {
        return x0Var.h();
    }

    public static final void L(l0.x0 x0Var, int i4) {
        x0Var.i(i4);
    }

    public static final al M(l0.t0 t0Var) {
        return (al) t0Var.getValue();
    }

    public static final boolean N(l0.t0 t0Var) {
        return ((Boolean) t0Var.getValue()).booleanValue();
    }

    public static final String O(l0.t0 t0Var) {
        return (String) t0Var.getValue();
    }

    public static final void P(kg.a aVar, l0.t0 t0Var, l0.x0 x0Var, l0.t0 t0Var2, l0.t0 t0Var3, boolean z2) {
        if (((Boolean) t0Var.getValue()).booleanValue()) {
            return;
        }
        t0Var.setValue(Boolean.TRUE);
        Q(x0Var, t0Var2, t0Var3, z2 ? "created" : "left", "none");
        aVar.invoke();
    }

    public static final void Q(l0.x0 x0Var, l0.t0 t0Var, l0.t0 t0Var2, String str, String str2) {
        String str3;
        String str4;
        a8.g gVar = ff.f.f21752a;
        int iH = x0Var.h();
        if (A(t0Var)) {
            str3 = "modpack";
        } else {
            str3 = x(t0Var2) ? "paper" : "files";
        }
        Set set = ff.i.f21770a;
        switch (iH) {
            case 0:
                str4 = MediationMetaData.KEY_NAME;
                break;
            case 1:
                str4 = "software";
                break;
            case 2:
                str4 = "world";
                break;
            case 3:
                str4 = "speed";
                break;
            case 4:
                str4 = "players";
                break;
            case 5:
                str4 = "review";
                break;
            case 6:
                str4 = "plugins";
                break;
            default:
                str4 = null;
                break;
        }
        if (str4 == null) {
            return;
        }
        ff.f.j("wizard", new vf.g(HandleInvocationsFromAdViewer.KEY_ACTION, str), new vf.g("step", str4), new vf.g("kind", str3), new vf.g("reason", str2));
    }

    /* JADX WARN: Code duplicated, block: B:91:0x02fe  */
    public static final void R(Uri uri, kg.a aVar, l0.o oVar, int i4) {
        float f10;
        boolean z2;
        s1.h hVar;
        s1.h hVar2;
        x0.l lVar;
        s1.i iVar;
        l0.o oVar2;
        boolean z8;
        String str;
        Object objI;
        l0.o oVar3 = oVar;
        oVar3.X(1664400375);
        int i10 = i4 | (oVar3.i(uri) ? 4 : 2) | (oVar3.i(aVar) ? 32 : 16);
        if ((i10 & 19) == 18 && oVar3.E()) {
            oVar3.Q();
            i4 = i4;
        } else {
            x0.l lVar2 = x0.l.f35300a;
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            oVar3.W(5004770);
            boolean z10 = (i10 & 112) == 32;
            Object objM = oVar3.M();
            if (z10 || objM == l0.k.f26310a) {
                objM = new kf.t(4, aVar);
                oVar3.i0(objM);
            }
            oVar3.s(false);
            x0.o oVarL = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.a.f(fillElement, false, null, null, (kg.a) objM, 7), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 10, 1);
            x0.f fVar = x0.b.F;
            oVar3.W(693286680);
            q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar, oVar3);
            oVar3.W(-1323940314);
            int i11 = oVar3.P;
            l0.e1 e1VarO = oVar3.o();
            s1.k.f31854y.getClass();
            s1.i iVar2 = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarL);
            oVar3.Z();
            if (oVar3.O) {
                oVar3.n(iVar2);
            } else {
                oVar3.l0();
            }
            s1.h hVar3 = s1.j.f31847f;
            l0.p.V(h0VarA, hVar3, oVar3);
            s1.h hVar4 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar4, oVar3);
            s1.h hVar5 = s1.j.f31848g;
            if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar3, i11, hVar5);
            }
            l.c.v(oVar3, aVarH, oVar3, 0, 2058660585);
            x0.o oVarL2 = androidx.compose.foundation.layout.c.l(lVar2, 64);
            x0.g gVar = x0.b.f35287d;
            oVar3.W(733328855);
            q1.h0 h0VarC = x.n.c(gVar, false, oVar3);
            oVar3.W(-1323940314);
            int i12 = oVar3.P;
            l0.e1 e1VarO2 = oVar3.o();
            t0.a aVarH2 = q1.v0.h(oVarL2);
            oVar3.Z();
            if (oVar3.O) {
                oVar3.n(iVar2);
            } else {
                oVar3.l0();
            }
            l0.p.V(h0VarC, hVar3, oVar3);
            l0.p.V(e1VarO2, hVar4, oVar3);
            if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i12))) {
                l.c.r(i12, oVar3, i12, hVar5);
            }
            l.c.v(oVar3, aVarH2, oVar3, 0, 2058660585);
            androidx.compose.foundation.layout.b bVar = androidx.compose.foundation.layout.b.f1152a;
            float f11 = 12;
            x0.o oVarD = androidx.room.p0.d(androidx.compose.foundation.layout.c.d(1.0f), of.h0.a(f11));
            long j = of.k.f28729f;
            x0.o oVarB = androidx.compose.foundation.a.b(oVarD, d1.u.c(0.14f, j), d1.h0.f19312a);
            float f12 = 1;
            x0.o oVarD2 = nj.d(oVarB, f12, d1.u.c(0.35f, j), of.h0.a(f11));
            oVar3.W(733328855);
            q1.h0 h0VarC2 = x.n.c(gVar, false, oVar3);
            oVar3.W(-1323940314);
            int i13 = oVar3.P;
            l0.e1 e1VarO3 = oVar3.o();
            t0.a aVarH3 = q1.v0.h(oVarD2);
            oVar3.Z();
            if (oVar3.O) {
                oVar3.n(iVar2);
            } else {
                oVar3.l0();
            }
            l0.p.V(h0VarC2, hVar3, oVar3);
            l0.p.V(e1VarO3, hVar4, oVar3);
            if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i13))) {
                l.c.r(i13, oVar3, i13, hVar5);
            }
            l.c.v(oVar3, aVarH3, oVar3, 0, 2058660585);
            if (uri != null) {
                oVar3.W(-1391761224);
                f10 = f12;
                f6.n.b(uri, null, androidx.compose.foundation.layout.c.d(1.0f), oVar3, 1573296 | (i10 & 14), 4024);
                oVar3.s(false);
                z2 = false;
                iVar = iVar2;
                hVar = hVar5;
                hVar2 = hVar3;
                z8 = true;
                oVar2 = oVar3;
                lVar = lVar2;
            } else {
                f10 = f12;
                oVar3.W(-1391434422);
                z2 = false;
                hVar = hVar5;
                hVar2 = hVar3;
                lVar = lVar2;
                iVar = iVar2;
                f9.f.b(a.a.j(R.drawable.mchost_logo, oVar3), null, androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.c.d(1.0f), 9), null, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar3, 432, 120);
                oVar2 = oVar3;
                oVar2.s(false);
                z8 = true;
            }
            l.c.w(oVar2, z2, z8, z2, z2);
            j0.k6.a(bVar.a(androidx.compose.foundation.layout.c.l(lVar, 22), x0.b.D), of.h0.a(7), j, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(f10, of.k.f28724a), q.f27406r0, oVar, 14156160, 56);
            l.c.w(oVar, z2, true, z2, z2);
            we.c.c(oVar, androidx.compose.foundation.layout.c.o(lVar, 14));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
            oVar.W(-483455358);
            q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar);
            oVar.W(-1323940314);
            int i14 = oVar.P;
            l0.e1 e1VarO4 = oVar.o();
            t0.a aVarH4 = q1.v0.h(layoutWeightElement);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA2, hVar2, oVar);
            l0.p.V(e1VarO4, hVar4, oVar);
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i14))) {
                l.c.r(i14, oVar, i14, hVar);
            }
            l.c.v(oVar, aVarH4, oVar, 0, 2058660585);
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.t_8bf2f95acf);
                } catch (Throwable th2) {
                    objI = cf.n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Server icon";
                }
            } else {
                str = "Server icon";
            }
            j0.a7.b(str, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24016k, oVar, 384, 0, 65530);
            oVar3 = oVar;
            oVar3.s(z2);
            oVar3.s(true);
            oVar3.s(z2);
            oVar3.s(z2);
            of.f0.g(cf.n5.l(), null, androidx.compose.foundation.layout.c.l(lVar, 20), of.k.f28743u, oVar3, 3504, 0);
            l.c.w(oVar3, z2, true, z2, z2);
        }
        l0.i1 i1VarW = oVar3.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.a1(uri, aVar, i4, 24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:41:0x0102  */
    /* JADX WARN: Code duplicated, block: B:44:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:45:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:48:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:52:0x01db  */
    /* JADX WARN: Code duplicated, block: B:55:0x026e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0272  */
    /* JADX WARN: Code duplicated, block: B:59:0x027f  */
    /* JADX WARN: Code duplicated, block: B:61:0x028d  */
    /* JADX WARN: Code duplicated, block: B:66:0x02af  */
    /* JADX WARN: Code duplicated, block: B:67:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:70:0x02fc  */
    public static final void S(String str, String value, List list, kg.c cVar, l0.o oVar, int i4) {
        l0.t0 t0Var;
        h1.f fVarO;
        int i10;
        kg.a aVar;
        kg.a aVar2;
        l0.t0 t0Var2;
        int i11;
        Object objM;
        l0.t0 t0Var3;
        l0.t0 t0Var4;
        Object objM2;
        List list2;
        kg.c onSelect = cVar;
        kotlin.jvm.internal.m.f(value, "value");
        kotlin.jvm.internal.m.f(onSelect, "onSelect");
        oVar.X(828765794);
        int i12 = i4 | (oVar.g(str) ? 4 : 2) | (oVar.g(value) ? 32 : 16) | (oVar.i(onSelect) ? 2048 : 1024);
        if ((i12 & 1171) == 1170 && oVar.E()) {
            oVar.Q();
            list2 = list;
        } else {
            oVar.W(1849434622);
            Object objM3 = oVar.M();
            Object obj = l0.k.f26310a;
            if (objM3 == obj) {
                objM3 = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
                oVar.i0(objM3);
            }
            l0.t0 t0Var5 = (l0.t0) objM3;
            oVar.s(false);
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            x0.o oVarL = androidx.compose.foundation.layout.a.l(fillElement, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8, 1);
            x0.f fVar = x0.b.F;
            x.d dVar = x.i.f35174a;
            float f10 = 12;
            x.f fVar2 = new x.f(f10);
            oVar.W(693286680);
            q1.h0 h0VarA = x.a1.a(fVar2, fVar, oVar);
            oVar.W(-1323940314);
            int i13 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarL);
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
            if (oVar.O) {
                t0Var = t0Var5;
            } else {
                t0Var = t0Var5;
                if (!kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i13))) {
                }
                l.c.v(oVar, aVarH, oVar, 0, 2058660585);
                x.f0 f0Var = x.f0.f35158c;
                if (list.contains("Survival")) {
                    fVarO = cf.a5.o();
                } else {
                    fVarO = cf.j3.f4026d;
                    if (fVarO != null) {
                        h1.e eVar = new h1.e("Filled.SignalCellularAlt", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i14 = h1.i0.f23008a;
                        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
                        h1.g gVar = new h1.g(0);
                        gVar.j(17.0f, 4.0f);
                        gVar.g(3.0f);
                        gVar.o(16.0f);
                        gVar.g(-3.0f);
                        gVar.c();
                        gVar.j(5.0f, 14.0f);
                        gVar.g(3.0f);
                        gVar.o(6.0f);
                        gVar.h(5.0f, 20.0f);
                        gVar.c();
                        gVar.j(11.0f, 9.0f);
                        gVar.g(3.0f);
                        gVar.o(11.0f);
                        gVar.g(-3.0f);
                        gVar.c();
                        h1.e.a(eVar, gVar.f22978a, o0Var);
                        h1.f fVarB = eVar.b();
                        cf.j3.f4026d = fVarB;
                        fVarO = fVarB;
                    }
                    q6.d(fVarO, true, oVar, 48, 0);
                    x0.o oVarB = f0Var.b(1.0f, true);
                    oVar.W(-483455358);
                    q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar);
                    oVar.W(-1323940314);
                    i10 = oVar.P;
                    l0.e1 e1VarO2 = oVar.o();
                    t0.a aVarH2 = q1.v0.h(oVarB);
                    oVar.Z();
                    if (oVar.O) {
                        aVar = iVar;
                        oVar.n(aVar);
                    } else {
                        aVar = iVar;
                        oVar.l0();
                    }
                    l0.p.V(h0VarA2, hVar, oVar);
                    l0.p.V(e1VarO2, hVar2, oVar);
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar, i10, hVar3);
                    }
                    l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
                    aVar2 = aVar;
                    t0Var2 = t0Var;
                    j0.a7.b(str, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24016k, oVar, (i12 & 14) | 384, 0, 65530);
                    l.c.w(oVar, false, true, false, false);
                    x0.o oVarB2 = f0Var.b(1.0f, true);
                    oVar.W(733328855);
                    q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar);
                    oVar.W(-1323940314);
                    i11 = oVar.P;
                    l0.e1 e1VarO3 = oVar.o();
                    t0.a aVarH3 = q1.v0.h(oVarB2);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(aVar2);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarC, hVar, oVar);
                    l0.p.V(e1VarO3, hVar2, oVar);
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                        l.c.r(i11, oVar, i11, hVar3);
                    }
                    l.c.v(oVar, aVarH3, oVar, 0, 2058660585);
                    d1.m0 m0VarA = of.h0.a(f10);
                    oVar.W(5004770);
                    objM = oVar.M();
                    if (objM == obj) {
                        t0Var3 = t0Var2;
                        objM = new c(t0Var3, 15);
                        oVar.i0(objM);
                    } else {
                        t0Var3 = t0Var2;
                    }
                    oVar.s(false);
                    t0Var4 = t0Var3;
                    of.f0.j((kg.a) objM, fillElement, false, m0VarA, null, null, null, null, t0.f.b(oVar, 1186224262, new ef.k0(value, 9)), oVar, 805306422, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
                    boolean zBooleanValue = ((Boolean) t0Var4.getValue()).booleanValue();
                    oVar.W(5004770);
                    objM2 = oVar.M();
                    if (objM2 == obj) {
                        objM2 = new c(t0Var4, 16);
                        oVar.i0(objM2);
                    }
                    oVar.s(false);
                    list2 = list;
                    onSelect = cVar;
                    j0.t1.d(zBooleanValue, (kg.a) objM2, null, 0L, null, null, t0.f.b(oVar, 1723362853, new bf.r2(8, (Object) list2, (Object) onSelect, (Object) t0Var4)), oVar, 1572912, 60);
                    l.c.w(oVar, false, true, false, false);
                    l.c.w(oVar, false, true, false, false);
                    j0.t1.h(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, d1.u.c(0.5f, of.k.f28727d), oVar, 384, 3);
                }
                q6.d(fVarO, true, oVar, 48, 0);
                x0.o oVarB3 = f0Var.b(1.0f, true);
                oVar.W(-483455358);
                q1.h0 h0VarA3 = x.s.a(x.i.f35176c, x0.b.H, oVar);
                oVar.W(-1323940314);
                i10 = oVar.P;
                l0.e1 e1VarO4 = oVar.o();
                t0.a aVarH4 = q1.v0.h(oVarB3);
                oVar.Z();
                if (oVar.O) {
                    aVar = iVar;
                    oVar.n(aVar);
                } else {
                    aVar = iVar;
                    oVar.l0();
                }
                l0.p.V(h0VarA3, hVar, oVar);
                l0.p.V(e1VarO4, hVar2, oVar);
                if (oVar.O) {
                    l.c.r(i10, oVar, i10, hVar3);
                } else {
                    l.c.r(i10, oVar, i10, hVar3);
                }
                l.c.v(oVar, aVarH4, oVar, 0, 2058660585);
                aVar2 = aVar;
                t0Var2 = t0Var;
                j0.a7.b(str, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24016k, oVar, (i12 & 14) | 384, 0, 65530);
                l.c.w(oVar, false, true, false, false);
                x0.o oVarB4 = f0Var.b(1.0f, true);
                oVar.W(733328855);
                q1.h0 h0VarC2 = x.n.c(x0.b.f35284a, false, oVar);
                oVar.W(-1323940314);
                i11 = oVar.P;
                l0.e1 e1VarO5 = oVar.o();
                t0.a aVarH5 = q1.v0.h(oVarB4);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(aVar2);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarC2, hVar, oVar);
                l0.p.V(e1VarO5, hVar2, oVar);
                if (oVar.O) {
                    l.c.r(i11, oVar, i11, hVar3);
                } else {
                    l.c.r(i11, oVar, i11, hVar3);
                }
                l.c.v(oVar, aVarH5, oVar, 0, 2058660585);
                d1.m0 m0VarA2 = of.h0.a(f10);
                oVar.W(5004770);
                objM = oVar.M();
                if (objM == obj) {
                    t0Var3 = t0Var2;
                    objM = new c(t0Var3, 15);
                    oVar.i0(objM);
                } else {
                    t0Var3 = t0Var2;
                }
                oVar.s(false);
                t0Var4 = t0Var3;
                of.f0.j((kg.a) objM, fillElement, false, m0VarA2, null, null, null, null, t0.f.b(oVar, 1186224262, new ef.k0(value, 9)), oVar, 805306422, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
                boolean zBooleanValue2 = ((Boolean) t0Var4.getValue()).booleanValue();
                oVar.W(5004770);
                objM2 = oVar.M();
                if (objM2 == obj) {
                    objM2 = new c(t0Var4, 16);
                    oVar.i0(objM2);
                }
                oVar.s(false);
                list2 = list;
                onSelect = cVar;
                j0.t1.d(zBooleanValue2, (kg.a) objM2, null, 0L, null, null, t0.f.b(oVar, 1723362853, new bf.r2(8, (Object) list2, (Object) onSelect, (Object) t0Var4)), oVar, 1572912, 60);
                l.c.w(oVar, false, true, false, false);
                l.c.w(oVar, false, true, false, false);
                j0.t1.h(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, d1.u.c(0.5f, of.k.f28727d), oVar, 384, 3);
            }
            l.c.r(i13, oVar, i13, hVar3);
            l.c.v(oVar, aVarH, oVar, 0, 2058660585);
            x.f0 f0Var2 = x.f0.f35158c;
            if (list.contains("Survival")) {
                fVarO = cf.a5.o();
            } else {
                fVarO = cf.j3.f4026d;
                if (fVarO != null) {
                    h1.e eVar2 = new h1.e("Filled.SignalCellularAlt", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i15 = h1.i0.f23008a;
                    d1.o0 o0Var2 = new d1.o0(d1.u.f19344b);
                    h1.g gVar2 = new h1.g(0);
                    gVar2.j(17.0f, 4.0f);
                    gVar2.g(3.0f);
                    gVar2.o(16.0f);
                    gVar2.g(-3.0f);
                    gVar2.c();
                    gVar2.j(5.0f, 14.0f);
                    gVar2.g(3.0f);
                    gVar2.o(6.0f);
                    gVar2.h(5.0f, 20.0f);
                    gVar2.c();
                    gVar2.j(11.0f, 9.0f);
                    gVar2.g(3.0f);
                    gVar2.o(11.0f);
                    gVar2.g(-3.0f);
                    gVar2.c();
                    h1.e.a(eVar2, gVar2.f22978a, o0Var2);
                    h1.f fVarB2 = eVar2.b();
                    cf.j3.f4026d = fVarB2;
                    fVarO = fVarB2;
                }
                q6.d(fVarO, true, oVar, 48, 0);
                x0.o oVarB5 = f0Var2.b(1.0f, true);
                oVar.W(-483455358);
                q1.h0 h0VarA4 = x.s.a(x.i.f35176c, x0.b.H, oVar);
                oVar.W(-1323940314);
                i10 = oVar.P;
                l0.e1 e1VarO6 = oVar.o();
                t0.a aVarH6 = q1.v0.h(oVarB5);
                oVar.Z();
                if (oVar.O) {
                    aVar = iVar;
                    oVar.n(aVar);
                } else {
                    aVar = iVar;
                    oVar.l0();
                }
                l0.p.V(h0VarA4, hVar, oVar);
                l0.p.V(e1VarO6, hVar2, oVar);
                if (oVar.O) {
                    l.c.r(i10, oVar, i10, hVar3);
                } else {
                    l.c.r(i10, oVar, i10, hVar3);
                }
                l.c.v(oVar, aVarH6, oVar, 0, 2058660585);
                aVar2 = aVar;
                t0Var2 = t0Var;
                j0.a7.b(str, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24016k, oVar, (i12 & 14) | 384, 0, 65530);
                l.c.w(oVar, false, true, false, false);
                x0.o oVarB6 = f0Var2.b(1.0f, true);
                oVar.W(733328855);
                q1.h0 h0VarC3 = x.n.c(x0.b.f35284a, false, oVar);
                oVar.W(-1323940314);
                i11 = oVar.P;
                l0.e1 e1VarO7 = oVar.o();
                t0.a aVarH7 = q1.v0.h(oVarB6);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(aVar2);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarC3, hVar, oVar);
                l0.p.V(e1VarO7, hVar2, oVar);
                if (oVar.O) {
                    l.c.r(i11, oVar, i11, hVar3);
                } else {
                    l.c.r(i11, oVar, i11, hVar3);
                }
                l.c.v(oVar, aVarH7, oVar, 0, 2058660585);
                d1.m0 m0VarA3 = of.h0.a(f10);
                oVar.W(5004770);
                objM = oVar.M();
                if (objM == obj) {
                    t0Var3 = t0Var2;
                    objM = new c(t0Var3, 15);
                    oVar.i0(objM);
                } else {
                    t0Var3 = t0Var2;
                }
                oVar.s(false);
                t0Var4 = t0Var3;
                of.f0.j((kg.a) objM, fillElement, false, m0VarA3, null, null, null, null, t0.f.b(oVar, 1186224262, new ef.k0(value, 9)), oVar, 805306422, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
                boolean zBooleanValue3 = ((Boolean) t0Var4.getValue()).booleanValue();
                oVar.W(5004770);
                objM2 = oVar.M();
                if (objM2 == obj) {
                    objM2 = new c(t0Var4, 16);
                    oVar.i0(objM2);
                }
                oVar.s(false);
                list2 = list;
                onSelect = cVar;
                j0.t1.d(zBooleanValue3, (kg.a) objM2, null, 0L, null, null, t0.f.b(oVar, 1723362853, new bf.r2(8, (Object) list2, (Object) onSelect, (Object) t0Var4)), oVar, 1572912, 60);
                l.c.w(oVar, false, true, false, false);
                l.c.w(oVar, false, true, false, false);
                j0.t1.h(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, d1.u.c(0.5f, of.k.f28727d), oVar, 384, 3);
            }
            q6.d(fVarO, true, oVar, 48, 0);
            x0.o oVarB7 = f0Var2.b(1.0f, true);
            oVar.W(-483455358);
            q1.h0 h0VarA5 = x.s.a(x.i.f35176c, x0.b.H, oVar);
            oVar.W(-1323940314);
            i10 = oVar.P;
            l0.e1 e1VarO8 = oVar.o();
            t0.a aVarH8 = q1.v0.h(oVarB7);
            oVar.Z();
            if (oVar.O) {
                aVar = iVar;
                oVar.n(aVar);
            } else {
                aVar = iVar;
                oVar.l0();
            }
            l0.p.V(h0VarA5, hVar, oVar);
            l0.p.V(e1VarO8, hVar2, oVar);
            if (oVar.O) {
                l.c.r(i10, oVar, i10, hVar3);
            } else {
                l.c.r(i10, oVar, i10, hVar3);
            }
            l.c.v(oVar, aVarH8, oVar, 0, 2058660585);
            aVar2 = aVar;
            t0Var2 = t0Var;
            j0.a7.b(str, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24016k, oVar, (i12 & 14) | 384, 0, 65530);
            l.c.w(oVar, false, true, false, false);
            x0.o oVarB8 = f0Var2.b(1.0f, true);
            oVar.W(733328855);
            q1.h0 h0VarC4 = x.n.c(x0.b.f35284a, false, oVar);
            oVar.W(-1323940314);
            i11 = oVar.P;
            l0.e1 e1VarO9 = oVar.o();
            t0.a aVarH9 = q1.v0.h(oVarB8);
            oVar.Z();
            if (oVar.O) {
                oVar.n(aVar2);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarC4, hVar, oVar);
            l0.p.V(e1VarO9, hVar2, oVar);
            if (oVar.O) {
                l.c.r(i11, oVar, i11, hVar3);
            } else {
                l.c.r(i11, oVar, i11, hVar3);
            }
            l.c.v(oVar, aVarH9, oVar, 0, 2058660585);
            d1.m0 m0VarA4 = of.h0.a(f10);
            oVar.W(5004770);
            objM = oVar.M();
            if (objM == obj) {
                t0Var3 = t0Var2;
                objM = new c(t0Var3, 15);
                oVar.i0(objM);
            } else {
                t0Var3 = t0Var2;
            }
            oVar.s(false);
            t0Var4 = t0Var3;
            of.f0.j((kg.a) objM, fillElement, false, m0VarA4, null, null, null, null, t0.f.b(oVar, 1186224262, new ef.k0(value, 9)), oVar, 805306422, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
            boolean zBooleanValue4 = ((Boolean) t0Var4.getValue()).booleanValue();
            oVar.W(5004770);
            objM2 = oVar.M();
            if (objM2 == obj) {
                objM2 = new c(t0Var4, 16);
                oVar.i0(objM2);
            }
            oVar.s(false);
            list2 = list;
            onSelect = cVar;
            j0.t1.d(zBooleanValue4, (kg.a) objM2, null, 0L, null, null, t0.f.b(oVar, 1723362853, new bf.r2(8, (Object) list2, (Object) onSelect, (Object) t0Var4)), oVar, 1572912, 60);
            l.c.w(oVar, false, true, false, false);
            l.c.w(oVar, false, true, false, false);
            j0.t1.h(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, d1.u.c(0.5f, of.k.f28727d), oVar, 384, 3);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.z0(str, value, list2, onSelect, i4, 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:164:0x0437  */
    /* JADX WARN: Code duplicated, block: B:165:0x0439  */
    /* JADX WARN: Code duplicated, block: B:167:0x043c  */
    /* JADX WARN: Code duplicated, block: B:168:0x043e  */
    /* JADX WARN: Code duplicated, block: B:172:0x0456  */
    /* JADX WARN: Code duplicated, block: B:175:0x048c  */
    /* JADX WARN: Code duplicated, block: B:176:0x048f  */
    /* JADX WARN: Code duplicated, block: B:179:0x0497  */
    /* JADX WARN: Code duplicated, block: B:180:0x049a  */
    /* JADX WARN: Code duplicated, block: B:183:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:184:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:187:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:189:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:190:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:192:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:193:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:195:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:196:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:198:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:199:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:201:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:202:0x04da  */
    /* JADX WARN: Code duplicated, block: B:205:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:208:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:209:0x050c  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void T(final String label, final float f10, final int i4, final int i10, final int i11, kg.c cVar, final boolean z2, final String str, vf.g gVar, final kg.c onValueChange, l0.o oVar, final int i12, final int i13) {
        kg.c cVar2;
        vf.g gVar2;
        int i14;
        kg.c cVar3;
        Object obj;
        boolean z8;
        boolean z10;
        boolean z11;
        boolean zI;
        Object objM;
        long j;
        long j10;
        j0.h5 h5VarC;
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        long j16;
        long j17;
        long j18;
        l0.g1 g1Var;
        int i15;
        l0.o oVar2;
        vf.g gVar3;
        boolean z12;
        l0.o oVar3;
        final vf.g gVar4;
        final kg.c cVar4;
        l0.o oVar4;
        kotlin.jvm.internal.m.f(label, "label");
        kotlin.jvm.internal.m.f(onValueChange, "onValueChange");
        oVar.X(469760339);
        int i16 = (oVar.g(label) ? 4 : 2) | i12 | (oVar.d(f10) ? 32 : 16);
        if ((i12 & 3072) == 0) {
            i16 |= oVar.e(i10) ? 2048 : 1024;
        }
        if ((i12 & 24576) == 0) {
            i16 |= oVar.e(i11) ? 16384 : 8192;
        }
        int i17 = i13 & 64;
        if (i17 != 0) {
            i16 |= 1572864;
            cVar2 = cVar;
        } else {
            cVar2 = cVar;
            if ((i12 & 1572864) == 0) {
                i16 |= oVar.i(cVar2) ? 1048576 : 524288;
            }
        }
        int i18 = i16 | (oVar.h(z2) ? 8388608 : 4194304) | (oVar.g(str) ? 67108864 : 33554432);
        int i19 = i13 & 512;
        if (i19 != 0) {
            i18 |= 805306368;
            gVar2 = gVar;
        } else {
            gVar2 = gVar;
            if ((i12 & 805306368) == 0) {
                i18 |= oVar.g(gVar2) ? 536870912 : 268435456;
            }
        }
        int i20 = i18;
        char c10 = oVar.i(onValueChange) ? (char) 4 : (char) 2;
        if ((i20 & 306783379) == 306783378 && (c10 & 3) == 2 && oVar.E()) {
            oVar.Q();
            oVar4 = oVar;
            gVar4 = gVar2;
            cVar4 = cVar2;
        } else {
            Object obj2 = l0.k.f26310a;
            if (i17 != 0) {
                oVar.W(1849434622);
                Object objM2 = oVar.M();
                if (objM2 == obj2) {
                    objM2 = new kf.e0(11);
                    oVar.i0(objM2);
                }
                cVar3 = (kg.c) objM2;
                oVar.s(false);
                i14 = 0;
            } else {
                i14 = 0;
                cVar3 = cVar2;
            }
            if (i19 != 0) {
                gVar2 = null;
            }
            int i21 = i10 < i4 ? i4 : i10;
            int i22 = i11 < i21 ? i21 : i11;
            float fM = cf.l3.m(f10, i4, i22);
            List listN0 = wf.m.N0(cf.l3.I(new pg.g(i4, i21, 1), 1));
            List listN1 = wf.m.N0(cf.l3.I(new pg.g(i21 + 1, i22, 1), 1));
            xf.e eVar = new xf.e();
            if (listN0.size() <= 1) {
                Integer num = (Integer) wf.m.m0(listN0);
                if (num != null) {
                }
            } else {
                int i23 = i14;
                for (Object obj3 : listN0) {
                    int i24 = i23 + 1;
                    if (i23 < 0) {
                        th.N();
                        throw null;
                    }
                    eVar.put(Integer.valueOf(((Number) obj3).intValue()), Float.valueOf((i23 / th.B(listN0)) * 0.5f));
                    i23 = i24;
                }
            }
            if (!listN1.isEmpty()) {
                int i25 = i14;
                for (Iterator it = listN1.iterator(); it.hasNext(); it = it) {
                    Object next = it.next();
                    int i26 = i25 + 1;
                    if (i25 < 0) {
                        th.N();
                        throw null;
                    }
                    eVar.put(Integer.valueOf(((Number) next).intValue()), Float.valueOf(((i26 / listN1.size()) * 0.5f) + 0.5f));
                    i25 = i26;
                }
            }
            xf.e eVarC = eVar.c();
            if (z2) {
                listN0 = wf.m.f0(wf.m.A0(listN1, listN0));
            }
            int i27 = (int) fM;
            Float f11 = (Float) eVarC.get(Integer.valueOf(i27));
            float fFloatValue = f11 != null ? f11.floatValue() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            float f12 = 8;
            x0.o oVarL = androidx.compose.foundation.layout.a.l(fillElement, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f12, 1);
            oVar.W(-483455358);
            q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar);
            oVar.W(-1323940314);
            int i28 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            kg.a aVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarL);
            oVar.Z();
            if (oVar.O) {
                oVar.n(aVar);
            } else {
                oVar.l0();
            }
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0VarA, hVar, oVar);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i28))) {
                l.c.r(i28, oVar, i28, hVar3);
            }
            l.c.v(oVar, aVarH, oVar, 0, 2058660585);
            x0.f fVar = x0.b.F;
            oVar.W(693286680);
            q1.h0 h0VarA2 = x.a1.a(x.i.f35174a, fVar, oVar);
            oVar.W(-1323940314);
            int i29 = oVar.P;
            l0.e1 e1VarO2 = oVar.o();
            x0.l lVar = x0.l.f35300a;
            t0.a aVarH2 = q1.v0.h(lVar);
            oVar.Z();
            if (oVar.O) {
                oVar.n(aVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA2, hVar, oVar);
            l0.p.V(e1VarO2, hVar2, oVar);
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i29))) {
                l.c.r(i29, oVar, i29, hVar3);
            }
            l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
            l0.g1 g1Var2 = j0.d7.f24060a;
            a2.b0 b0Var = ((j0.c7) oVar.l(g1Var2)).f24016k;
            long j19 = d1.u.f19345c;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            vf.g gVar5 = gVar2;
            kg.c cVar5 = cVar3;
            List list = listN0;
            j0.a7.b(label, new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), j19, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, b0Var, oVar, (i20 & 14) | 384, 3120, 55288);
            we.c.c(oVar, androidx.compose.foundation.layout.c.o(lVar, f12));
            j0.a7.b((String) cVar5.invoke(Integer.valueOf(i27)), null, of.k.f28729f, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar.l(g1Var2)).f24016k, oVar, 196992, 3120, 55258);
            l0.o oVar5 = oVar;
            l.c.w(oVar5, false, true, false, false);
            x0.o oVarG = androidx.compose.foundation.layout.c.g(fillElement, 32);
            x0.g gVar6 = x0.b.f35287d;
            oVar5.W(733328855);
            q1.h0 h0VarC = x.n.c(gVar6, false, oVar5);
            oVar5.W(-1323940314);
            int i30 = oVar5.P;
            l0.e1 e1VarO3 = oVar5.o();
            t0.a aVarH3 = q1.v0.h(oVarG);
            oVar5.Z();
            if (oVar5.O) {
                oVar5.n(aVar);
            } else {
                oVar5.l0();
            }
            l0.p.V(h0VarC, hVar, oVar5);
            l0.p.V(e1VarO3, hVar2, oVar5);
            if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i30))) {
                l.c.r(i30, oVar5, i30, hVar3);
            }
            l.c.v(oVar5, aVarH3, oVar5, 0, 2058660585);
            x0.o oVarG2 = androidx.compose.foundation.layout.c.g(fillElement, 6);
            oVar5.W(5004770);
            int i31 = i20 & 29360128;
            boolean z13 = i31 == 8388608;
            Object objM3 = oVar5.M();
            if (z13) {
                obj = obj2;
            } else {
                obj = obj2;
                if (objM3 != obj) {
                    z8 = z2;
                }
                oVar5.s(false);
                sj.a(oVarG2, (kg.c) objM3, oVar5, 6);
                oVar5.W(-1224400529);
                if ((c10 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (i31 == 8388608) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zI = z10 | z11 | oVar5.i(list) | oVar5.i(eVarC);
                objM = oVar5.M();
                if (zI || objM == obj) {
                    Object l0Var = new df.l0(onValueChange, z8, list, i4, eVarC);
                    oVar5.i0(l0Var);
                    objM = l0Var;
                }
                kg.c cVar6 = (kg.c) objM;
                oVar5.s(false);
                pg.d dVar = new pg.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
                j = d1.u.f19348f;
                oVar5.W(885588574);
                j10 = d1.u.f19349g;
                h5VarC = j0.j5.c((j0.i1) oVar5.l(j0.k1.f24278a));
                if (j19 != j10) {
                    j11 = j19;
                } else {
                    j11 = h5VarC.f24184a;
                }
                if (j != j10) {
                    j12 = j;
                } else {
                    j12 = h5VarC.f24185b;
                }
                if (j10 != j10) {
                    j13 = j10;
                } else {
                    j13 = h5VarC.f24186c;
                }
                if (j == j10) {
                    j = h5VarC.f24187d;
                }
                long j20 = j;
                if (j10 != j10) {
                    j14 = j10;
                } else {
                    j14 = h5VarC.f24188e;
                }
                if (j10 != j10) {
                    j15 = j10;
                } else {
                    j15 = h5VarC.f24189f;
                }
                if (j10 != j10) {
                    j16 = j10;
                } else {
                    j16 = h5VarC.f24190g;
                }
                if (j10 != j10) {
                    j17 = j10;
                } else {
                    j17 = h5VarC.f24191h;
                }
                if (j10 != j10) {
                    j18 = j10;
                } else {
                    j18 = h5VarC.f24192i;
                }
                if (j10 == j10) {
                    j10 = h5VarC.j;
                }
                j0.h5 h5Var = new j0.h5(j11, j12, j13, j20, j14, j15, j16, j17, j18, j10);
                oVar5.s(false);
                of.f0.l(fFloatValue, cVar6, null, false, dVar, h5Var, null, oVar5, 196608);
                l.c.w(oVar5, false, true, false, false);
                if (str == null) {
                    oVar5.W(1120136573);
                    oVar5.s(false);
                    i15 = 0;
                    g1Var = g1Var2;
                    oVar2 = oVar5;
                } else {
                    oVar5.W(1120136574);
                    g1Var = g1Var2;
                    j0.a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar5.l(g1Var2)).f24020o, oVar, 384, 0, 65530);
                    l0.o oVar6 = oVar;
                    i15 = 0;
                    oVar6.s(false);
                    oVar2 = oVar6;
                }
                if (!z2 || gVar5 == null) {
                    boolean z14 = i15;
                    oVar2.W(1121199781);
                    oVar2.s(z14);
                    oVar3 = oVar2;
                    z12 = z14;
                } else {
                    oVar2.W(1120566482);
                    String strB = qf.c.b(new Object[]{gVar5.f34445a, gVar5.f34446b}, R.string.c109p_slider_limits, "Free: up to %1$d · ★ Premium: up to %2$d");
                    int iP0 = sg.k.p0(strB, (char) 9733, i15, 6);
                    a2.d dVar2 = new a2.d();
                    dVar2.f68a.append(strB);
                    if (iP0 >= 0) {
                        dVar2.a(new a2.v(of.k.A, 0L, (f2.s) null, (f2.o) null, (f2.p) null, (f2.i) null, (String) null, 0L, (l2.a) null, (l2.p) null, (h2.b) null, 0L, (l2.j) null, (d1.l0) null, 65534), iP0, strB.length());
                    }
                    gVar3 = gVar5;
                    j0.a7.c(dVar2.c(), androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), of.k.f28743u, 0L, 0L, 0L, 0, false, 0, 0, null, null, ((j0.c7) oVar2.l(g1Var)).f24020o, oVar, 432);
                    l0.o oVar7 = oVar;
                    z12 = false;
                    oVar7.s(false);
                    oVar3 = oVar7;
                }
                l.c.w(oVar3, z12, true, z12, z12);
                gVar4 = gVar3;
                cVar4 = cVar5;
                oVar4 = oVar3;
            }
            z8 = z2;
            objM3 = new ef.j1(1, z8);
            oVar5.i0(objM3);
            oVar5.s(false);
            sj.a(oVarG2, (kg.c) objM3, oVar5, 6);
            oVar5.W(-1224400529);
            if ((c10 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (i31 == 8388608) {
                z11 = true;
            } else {
                z11 = false;
            }
            zI = z10 | z11 | oVar5.i(list) | oVar5.i(eVarC);
            objM = oVar5.M();
            if (zI) {
                Object l0Var2 = new df.l0(onValueChange, z8, list, i4, eVarC);
                oVar5.i0(l0Var2);
                objM = l0Var2;
            } else {
                Object l0Var3 = new df.l0(onValueChange, z8, list, i4, eVarC);
                oVar5.i0(l0Var3);
                objM = l0Var3;
            }
            kg.c cVar7 = (kg.c) objM;
            oVar5.s(false);
            pg.d dVar3 = new pg.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
            j = d1.u.f19348f;
            oVar5.W(885588574);
            j10 = d1.u.f19349g;
            h5VarC = j0.j5.c((j0.i1) oVar5.l(j0.k1.f24278a));
            if (j19 != j10) {
                j11 = j19;
            } else {
                j11 = h5VarC.f24184a;
            }
            if (j != j10) {
                j12 = j;
            } else {
                j12 = h5VarC.f24185b;
            }
            if (j10 != j10) {
                j13 = j10;
            } else {
                j13 = h5VarC.f24186c;
            }
            if (j == j10) {
                j = h5VarC.f24187d;
            }
            long j21 = j;
            if (j10 != j10) {
                j14 = j10;
            } else {
                j14 = h5VarC.f24188e;
            }
            if (j10 != j10) {
                j15 = j10;
            } else {
                j15 = h5VarC.f24189f;
            }
            if (j10 != j10) {
                j16 = j10;
            } else {
                j16 = h5VarC.f24190g;
            }
            if (j10 != j10) {
                j17 = j10;
            } else {
                j17 = h5VarC.f24191h;
            }
            if (j10 != j10) {
                j18 = j10;
            } else {
                j18 = h5VarC.f24192i;
            }
            if (j10 == j10) {
                j10 = h5VarC.j;
            }
            j0.h5 h5Var2 = new j0.h5(j11, j12, j13, j21, j14, j15, j16, j17, j18, j10);
            oVar5.s(false);
            of.f0.l(fFloatValue, cVar7, null, false, dVar3, h5Var2, null, oVar5, 196608);
            l.c.w(oVar5, false, true, false, false);
            if (str == null) {
                oVar5.W(1120136573);
                oVar5.s(false);
                i15 = 0;
                g1Var = g1Var2;
                oVar2 = oVar5;
            } else {
                oVar5.W(1120136574);
                g1Var = g1Var2;
                j0.a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar5.l(g1Var2)).f24020o, oVar, 384, 0, 65530);
                l0.o oVar8 = oVar;
                i15 = 0;
                oVar8.s(false);
                oVar2 = oVar8;
            }
            gVar3 = z2 ? gVar5 : gVar5;
            boolean z15 = i15;
            oVar2.W(1121199781);
            oVar2.s(z15);
            oVar3 = oVar2;
            z12 = z15;
            l.c.w(oVar3, z12, true, z12, z12);
            gVar4 = gVar3;
            cVar4 = cVar5;
            oVar4 = oVar3;
        }
        l0.i1 i1VarW = oVar4.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: lf.u1
                @Override // kg.e
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    u2.T(label, f10, i4, i10, i11, cVar4, z2, str, gVar4, onValueChange, (l0.o) obj4, l0.p.X(i12 | 1), i13);
                    return vf.r.f34459a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0094  */
    /* JADX WARN: Code duplicated, block: B:42:0x0097  */
    /* JADX WARN: Code duplicated, block: B:43:0x009a  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:52:0x0135  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    public static final void U(final String value, final kg.c onValueChange, final String str, final h1.f fVar, final h1.f fVar2, boolean z2, boolean z8, l0.o oVar, final int i4, final int i10) throws Throwable {
        boolean z10;
        int i11;
        final int i12;
        boolean z11;
        t0.a aVarB;
        final boolean z12;
        final boolean z13;
        l0.i1 i1VarW;
        kotlin.jvm.internal.m.f(value, "value");
        kotlin.jvm.internal.m.f(onValueChange, "onValueChange");
        oVar.X(-510859360);
        int i13 = i4 | (oVar.g(value) ? 4 : 2) | (oVar.i(onValueChange) ? 32 : 16) | (oVar.g(str) ? 256 : 128) | (oVar.g(fVar) ? 2048 : 1024) | (oVar.g(fVar2) ? 16384 : 8192);
        int i14 = 196608 | i13;
        int i15 = i10 & 64;
        if (i15 == 0) {
            if ((i4 & 1572864) == 0) {
                z10 = z8;
                i14 |= oVar.h(z10) ? 1048576 : 524288;
            }
            i11 = i14;
            if ((i11 & 599187) == 599186 || !oVar.E()) {
                i12 = 0;
                if (i15 != 0) {
                    z11 = false;
                } else {
                    z11 = z10;
                }
                d1.m0 m0VarA = of.h0.a(12);
                FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                j0.c4 c4Var = j0.c4.f23995a;
                long j = d1.u.f19348f;
                long j10 = d1.u.f19345c;
                long j11 = q6.f27456a;
                long j12 = of.k.f28727d;
                j0.m6 m6VarC = j0.c4.c(j10, j10, j10, j, j, j, j11, j12, j12, 0L, 0L, oVar, 2147469192);
                if (fVar2 != null) {
                    aVarB = t0.f.b(oVar, 738403300, new kg.e() { // from class: lf.v1
                        @Override // kg.e
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i12) {
                                case 0:
                                    l0.o oVar2 = (l0.o) obj;
                                    if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                                        oVar2.Q();
                                    } else {
                                        of.f0.g(fVar2, null, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 16), of.k.f28743u, oVar2, 3504, 0);
                                    }
                                    break;
                                default:
                                    l0.o oVar3 = (l0.o) obj;
                                    if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                                        oVar3.Q();
                                    } else {
                                        of.f0.g(fVar2, null, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 20), of.k.f28729f, oVar3, 3504, 0);
                                    }
                                    break;
                            }
                            return vf.r.f34459a;
                        }
                    });
                } else {
                    aVarB = null;
                }
                final int i16 = 1;
                boolean z14 = z11;
                j0.i4.a(value, onValueChange, fillElement, true, null, t0.f.b(oVar, 1818152134, new af.g0(str, 19)), null, t0.f.b(oVar, -1978258360, new kg.e() { // from class: lf.v1
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i16) {
                            case 0:
                                l0.o oVar2 = (l0.o) obj;
                                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                                    oVar2.Q();
                                } else {
                                    of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 16), of.k.f28743u, oVar2, 3504, 0);
                                }
                                break;
                            default:
                                l0.o oVar3 = (l0.o) obj;
                                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                                    oVar3.Q();
                                } else {
                                    of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 20), of.k.f28729f, oVar3, 3504, 0);
                                }
                                break;
                        }
                        return vf.r.f34459a;
                    }
                }), aVarB, null, null, false, null, null, null, z14, 0, 0, null, m0VarA, m6VarC, oVar, (i11 & 14) | 102236544 | (i11 & 112) | 3072, (i11 << 3) & 29360128, 1965232);
                z12 = true;
                z13 = z14;
            } else {
                oVar.Q();
                z13 = z10;
                z12 = z2;
            }
            i1VarW = oVar.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: lf.w1
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        ((Integer) obj2).getClass();
                        u2.U(value, onValueChange, str, fVar, fVar2, z12, z13, (l0.o) obj, l0.p.X(i4 | 1), i10);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i14 = 1769472 | i13;
        z10 = z8;
        i11 = i14;
        if ((i11 & 599187) == 599186) {
            i12 = 0;
            if (i15 != 0) {
                z11 = false;
            } else {
                z11 = z10;
            }
            d1.m0 m0VarA2 = of.h0.a(12);
            FillElement fillElement2 = androidx.compose.foundation.layout.c.f1153a;
            j0.c4 c4Var2 = j0.c4.f23995a;
            long j13 = d1.u.f19348f;
            long j14 = d1.u.f19345c;
            long j15 = q6.f27456a;
            long j16 = of.k.f28727d;
            j0.m6 m6VarC2 = j0.c4.c(j14, j14, j14, j13, j13, j13, j15, j16, j16, 0L, 0L, oVar, 2147469192);
            if (fVar2 != null) {
                aVarB = t0.f.b(oVar, 738403300, new kg.e() { // from class: lf.v1
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i12) {
                            case 0:
                                l0.o oVar2 = (l0.o) obj;
                                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                                    oVar2.Q();
                                } else {
                                    of.f0.g(fVar2, null, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 16), of.k.f28743u, oVar2, 3504, 0);
                                }
                                break;
                            default:
                                l0.o oVar3 = (l0.o) obj;
                                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                                    oVar3.Q();
                                } else {
                                    of.f0.g(fVar2, null, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 20), of.k.f28729f, oVar3, 3504, 0);
                                }
                                break;
                        }
                        return vf.r.f34459a;
                    }
                });
            } else {
                aVarB = null;
            }
            final int i17 = 1;
            boolean z15 = z11;
            j0.i4.a(value, onValueChange, fillElement2, true, null, t0.f.b(oVar, 1818152134, new af.g0(str, 19)), null, t0.f.b(oVar, -1978258360, new kg.e() { // from class: lf.v1
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) {
                    switch (i17) {
                        case 0:
                            l0.o oVar2 = (l0.o) obj;
                            if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                                oVar2.Q();
                            } else {
                                of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 16), of.k.f28743u, oVar2, 3504, 0);
                            }
                            break;
                        default:
                            l0.o oVar3 = (l0.o) obj;
                            if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                                oVar3.Q();
                            } else {
                                of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 20), of.k.f28729f, oVar3, 3504, 0);
                            }
                            break;
                    }
                    return vf.r.f34459a;
                }
            }), aVarB, null, null, false, null, null, null, z15, 0, 0, null, m0VarA2, m6VarC2, oVar, (i11 & 14) | 102236544 | (i11 & 112) | 3072, (i11 << 3) & 29360128, 1965232);
            z12 = true;
            z13 = z15;
        } else {
            i12 = 0;
            if (i15 != 0) {
                z11 = false;
            } else {
                z11 = z10;
            }
            d1.m0 m0VarA3 = of.h0.a(12);
            FillElement fillElement3 = androidx.compose.foundation.layout.c.f1153a;
            j0.c4 c4Var3 = j0.c4.f23995a;
            long j17 = d1.u.f19348f;
            long j18 = d1.u.f19345c;
            long j19 = q6.f27456a;
            long j110 = of.k.f28727d;
            j0.m6 m6VarC3 = j0.c4.c(j18, j18, j18, j17, j17, j17, j19, j110, j110, 0L, 0L, oVar, 2147469192);
            if (fVar2 != null) {
                aVarB = t0.f.b(oVar, 738403300, new kg.e() { // from class: lf.v1
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i12) {
                            case 0:
                                l0.o oVar2 = (l0.o) obj;
                                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                                    oVar2.Q();
                                } else {
                                    of.f0.g(fVar2, null, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 16), of.k.f28743u, oVar2, 3504, 0);
                                }
                                break;
                            default:
                                l0.o oVar3 = (l0.o) obj;
                                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                                    oVar3.Q();
                                } else {
                                    of.f0.g(fVar2, null, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 20), of.k.f28729f, oVar3, 3504, 0);
                                }
                                break;
                        }
                        return vf.r.f34459a;
                    }
                });
            } else {
                aVarB = null;
            }
            final int i18 = 1;
            boolean z16 = z11;
            j0.i4.a(value, onValueChange, fillElement3, true, null, t0.f.b(oVar, 1818152134, new af.g0(str, 19)), null, t0.f.b(oVar, -1978258360, new kg.e() { // from class: lf.v1
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) {
                    switch (i18) {
                        case 0:
                            l0.o oVar2 = (l0.o) obj;
                            if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                                oVar2.Q();
                            } else {
                                of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 16), of.k.f28743u, oVar2, 3504, 0);
                            }
                            break;
                        default:
                            l0.o oVar3 = (l0.o) obj;
                            if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                                oVar3.Q();
                            } else {
                                of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 20), of.k.f28729f, oVar3, 3504, 0);
                            }
                            break;
                    }
                    return vf.r.f34459a;
                }
            }), aVarB, null, null, false, null, null, null, z16, 0, 0, null, m0VarA3, m6VarC3, oVar, (i11 & 14) | 102236544 | (i11 & 112) | 3072, (i11 << 3) & 29360128, 1965232);
            z12 = true;
            z13 = z16;
        }
        i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: lf.w1
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    u2.U(value, onValueChange, str, fVar, fVar2, z12, z13, (l0.o) obj, l0.p.X(i4 | 1), i10);
                    return vf.r.f34459a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x027b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0291  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:69:0x0108  */
    /* JADX WARN: Code duplicated, block: B:72:0x0113  */
    /* JADX WARN: Code duplicated, block: B:73:0x0116  */
    /* JADX WARN: Code duplicated, block: B:75:0x011a  */
    /* JADX WARN: Code duplicated, block: B:76:0x011d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0157  */
    /* JADX WARN: Code duplicated, block: B:81:0x0160  */
    /* JADX WARN: Code duplicated, block: B:84:0x0189  */
    /* JADX WARN: Code duplicated, block: B:85:0x018d  */
    /* JADX WARN: Code duplicated, block: B:88:0x019a  */
    /* JADX WARN: Code duplicated, block: B:92:0x01af  */
    /* JADX WARN: Code duplicated, block: B:95:0x0206  */
    /* JADX WARN: Code duplicated, block: B:97:0x0244  */
    public static final void V(String str, String str2, boolean z2, kg.c onCheckedChange, h1.f fVar, boolean z8, l0.o oVar, int i4, int i10) {
        int i11;
        boolean z10;
        int i12;
        boolean z11;
        float f10;
        int i13;
        s1.i iVar;
        s1.h hVar;
        s1.h hVar2;
        s1.h hVar3;
        long j;
        long j10;
        x0.l lVar;
        int i14;
        l0.i2 i2Var;
        l0.i1 i1VarW;
        l0.o oVar2 = oVar;
        kotlin.jvm.internal.m.f(onCheckedChange, "onCheckedChange");
        oVar2.X(-692453075);
        if ((i4 & 6) == 0) {
            i11 = (oVar2.g(str) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        if ((i4 & 48) == 0) {
            i11 |= oVar2.g(str2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i11 |= oVar2.h(z2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i11 |= oVar2.i(onCheckedChange) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i11 |= oVar2.g(fVar) ? 16384 : 8192;
        }
        int i15 = i10 & 32;
        if (i15 == 0) {
            if ((196608 & i4) == 0) {
                z10 = z8;
                i11 |= oVar2.h(z10) ? 131072 : 65536;
            }
            i12 = i11;
            if ((i12 & 74899) == 74898 || !oVar2.E()) {
                if (i15 != 0) {
                    z11 = true;
                } else {
                    z11 = z10;
                }
                f10 = 10;
                x0.o oVarL = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.c.f1153a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, 1);
                x0.f fVar2 = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar2, oVar2);
                oVar2.W(-1323940314);
                i13 = oVar2.P;
                l0.e1 e1VarO = oVar2.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH = q1.v0.h(oVarL);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                hVar = s1.j.f31847f;
                l0.p.V(h0VarA, hVar, oVar2);
                hVar2 = s1.j.f31846e;
                l0.p.V(e1VarO, hVar2, oVar2);
                hVar3 = s1.j.f31848g;
                if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i13))) {
                    l.c.r(i13, oVar2, i13, hVar3);
                }
                l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
                if (z2) {
                    j = of.k.f28729f;
                } else {
                    j = of.k.f28743u;
                }
                if (z2) {
                    j10 = of.k.f28732i;
                } else {
                    j10 = of.k.f28726c;
                }
                of.l.e(fVar, j, j10, null, 40, oVar2, ((i12 >> 12) & 14) | 24576, 8);
                lVar = x0.l.f35300a;
                we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, 14));
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                oVar2.W(-483455358);
                q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                oVar2.W(-1323940314);
                i14 = oVar2.P;
                l0.e1 e1VarO2 = oVar2.o();
                t0.a aVarH2 = q1.v0.h(layoutWeightElement);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA2, hVar, oVar2);
                l0.p.V(e1VarO2, hVar2, oVar2);
                if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i14))) {
                    l.c.r(i14, oVar2, i14, hVar3);
                }
                l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
                i2Var = j0.d7.f24060a;
                j0.a7.b(str, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24015i, oVar, (i12 & 14) | 384, 0, 65530);
                oVar2 = oVar;
                if (sg.k.s0(str2)) {
                    oVar2.W(-1295260901);
                } else {
                    oVar2.W(-1295336820);
                    j0.a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24017l, oVar, ((i12 >> 3) & 14) | 384, 0, 65530);
                    oVar2 = oVar;
                }
                oVar2.s(false);
                l.c.w(oVar2, false, true, false, false);
                we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f10));
                boolean z12 = z11;
                g6.c(z2, onCheckedChange, z12, null, oVar2, ((i12 >> 6) & 126) | ((i12 >> 9) & 896), 8);
                l.c.w(oVar2, false, true, false, false);
                z10 = z12;
            } else {
                oVar2.Q();
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new ef.o0(str, str2, z2, onCheckedChange, fVar, z10, i4, i10);
            }
        }
        i11 |= 196608;
        z10 = z8;
        i12 = i11;
        if ((i12 & 74899) == 74898) {
            if (i15 != 0) {
                z11 = true;
            } else {
                z11 = z10;
            }
            f10 = 10;
            x0.o oVarL2 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.c.f1153a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, 1);
            x0.f fVar3 = x0.b.F;
            oVar2.W(693286680);
            q1.h0 h0VarA3 = x.a1.a(x.i.f35174a, fVar3, oVar2);
            oVar2.W(-1323940314);
            i13 = oVar2.P;
            l0.e1 e1VarO3 = oVar2.o();
            s1.k.f31854y.getClass();
            iVar = s1.j.f31843b;
            t0.a aVarH3 = q1.v0.h(oVarL2);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            hVar = s1.j.f31847f;
            l0.p.V(h0VarA3, hVar, oVar2);
            hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO3, hVar2, oVar2);
            hVar3 = s1.j.f31848g;
            if (oVar2.O) {
                l.c.r(i13, oVar2, i13, hVar3);
            } else {
                l.c.r(i13, oVar2, i13, hVar3);
            }
            l.c.v(oVar2, aVarH3, oVar2, 0, 2058660585);
            if (z2) {
                j = of.k.f28729f;
            } else {
                j = of.k.f28743u;
            }
            if (z2) {
                j10 = of.k.f28732i;
            } else {
                j10 = of.k.f28726c;
            }
            of.l.e(fVar, j, j10, null, 40, oVar2, ((i12 >> 12) & 14) | 24576, 8);
            lVar = x0.l.f35300a;
            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, 14));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            oVar2.W(-483455358);
            q1.h0 h0VarA4 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
            oVar2.W(-1323940314);
            i14 = oVar2.P;
            l0.e1 e1VarO4 = oVar2.o();
            t0.a aVarH4 = q1.v0.h(layoutWeightElement2);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA4, hVar, oVar2);
            l0.p.V(e1VarO4, hVar2, oVar2);
            if (oVar2.O) {
                l.c.r(i14, oVar2, i14, hVar3);
            } else {
                l.c.r(i14, oVar2, i14, hVar3);
            }
            l.c.v(oVar2, aVarH4, oVar2, 0, 2058660585);
            i2Var = j0.d7.f24060a;
            j0.a7.b(str, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24015i, oVar, (i12 & 14) | 384, 0, 65530);
            oVar2 = oVar;
            if (sg.k.s0(str2)) {
                oVar2.W(-1295336820);
                j0.a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24017l, oVar, ((i12 >> 3) & 14) | 384, 0, 65530);
                oVar2 = oVar;
            } else {
                oVar2.W(-1295260901);
            }
            oVar2.s(false);
            l.c.w(oVar2, false, true, false, false);
            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f10));
            boolean z13 = z11;
            g6.c(z2, onCheckedChange, z13, null, oVar2, ((i12 >> 6) & 126) | ((i12 >> 9) & 896), 8);
            l.c.w(oVar2, false, true, false, false);
            z10 = z13;
        } else {
            if (i15 != 0) {
                z11 = true;
            } else {
                z11 = z10;
            }
            f10 = 10;
            x0.o oVarL3 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.c.f1153a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, 1);
            x0.f fVar4 = x0.b.F;
            oVar2.W(693286680);
            q1.h0 h0VarA5 = x.a1.a(x.i.f35174a, fVar4, oVar2);
            oVar2.W(-1323940314);
            i13 = oVar2.P;
            l0.e1 e1VarO5 = oVar2.o();
            s1.k.f31854y.getClass();
            iVar = s1.j.f31843b;
            t0.a aVarH5 = q1.v0.h(oVarL3);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            hVar = s1.j.f31847f;
            l0.p.V(h0VarA5, hVar, oVar2);
            hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO5, hVar2, oVar2);
            hVar3 = s1.j.f31848g;
            if (oVar2.O) {
                l.c.r(i13, oVar2, i13, hVar3);
            } else {
                l.c.r(i13, oVar2, i13, hVar3);
            }
            l.c.v(oVar2, aVarH5, oVar2, 0, 2058660585);
            if (z2) {
                j = of.k.f28729f;
            } else {
                j = of.k.f28743u;
            }
            if (z2) {
                j10 = of.k.f28732i;
            } else {
                j10 = of.k.f28726c;
            }
            of.l.e(fVar, j, j10, null, 40, oVar2, ((i12 >> 12) & 14) | 24576, 8);
            lVar = x0.l.f35300a;
            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, 14));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement3 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            oVar2.W(-483455358);
            q1.h0 h0VarA6 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
            oVar2.W(-1323940314);
            i14 = oVar2.P;
            l0.e1 e1VarO6 = oVar2.o();
            t0.a aVarH6 = q1.v0.h(layoutWeightElement3);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA6, hVar, oVar2);
            l0.p.V(e1VarO6, hVar2, oVar2);
            if (oVar2.O) {
                l.c.r(i14, oVar2, i14, hVar3);
            } else {
                l.c.r(i14, oVar2, i14, hVar3);
            }
            l.c.v(oVar2, aVarH6, oVar2, 0, 2058660585);
            i2Var = j0.d7.f24060a;
            j0.a7.b(str, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24015i, oVar, (i12 & 14) | 384, 0, 65530);
            oVar2 = oVar;
            if (sg.k.s0(str2)) {
                oVar2.W(-1295336820);
                j0.a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24017l, oVar, ((i12 >> 3) & 14) | 384, 0, 65530);
                oVar2 = oVar;
            } else {
                oVar2.W(-1295260901);
            }
            oVar2.s(false);
            l.c.w(oVar2, false, true, false, false);
            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f10));
            boolean z14 = z11;
            g6.c(z2, onCheckedChange, z14, null, oVar2, ((i12 >> 6) & 126) | ((i12 >> 9) & 896), 8);
            l.c.w(oVar2, false, true, false, false);
            z10 = z14;
        }
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new ef.o0(str, str2, z2, onCheckedChange, fVar, z10, i4, i10);
        }
    }

    public static final void W(l0.t0 t0Var, l0.t0 t0Var2, l0.h2 h2Var, String str) {
        if (!((Boolean) t0Var.getValue()).booleanValue() || sg.k.s0((String) t0Var2.getValue())) {
            t0Var2.setValue(x.T0(str, (List) h2Var.getValue()));
            t0Var.setValue(Boolean.FALSE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0042  */
    /* JADX WARN: Code duplicated, block: B:31:0x0047  */
    /* JADX WARN: Code duplicated, block: B:33:0x004d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0054  */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    public static final String X(Context context, Uri uri) {
        Uri uri2;
        Object objI;
        String str;
        String lastPathSegment;
        try {
            uri2 = uri;
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri2, new String[]{"_display_name"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        objI = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_display_name")) : null;
                        cursorQuery.close();
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            v6.a.e(cursorQuery, th2);
                            throw th3;
                        }
                    }
                } else {
                    objI = null;
                }
            } catch (Throwable th4) {
                th = th4;
                objI = cf.n5.i(th);
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    return str;
                }
                lastPathSegment = uri2.getLastPathSegment();
                if (lastPathSegment != null) {
                    return sg.k.M0('/', lastPathSegment, lastPathSegment);
                }
                return null;
            }
        } catch (Throwable th5) {
            th = th5;
            uri2 = uri;
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        str = (String) objI;
        if (str == null) {
            return str;
        }
        lastPathSegment = uri2.getLastPathSegment();
        if (lastPathSegment != null) {
            return sg.k.M0('/', lastPathSegment, lastPathSegment);
        }
        return null;
    }

    public static final List Y(String str, boolean z2, boolean z8, boolean z10) {
        Set set = m7.f27213a;
        if (wf.m.e0(m7.f27214b, str) && z2) {
            return th.F(0, 5);
        }
        if (kotlin.jvm.internal.m.a(str, "MODPACK")) {
            return th.F(1, 3, 4, 5);
        }
        if (kotlin.jvm.internal.m.a(str, "BEDROCK") && z10) {
            return th.F(0, 5);
        }
        if (kotlin.jvm.internal.m.a(str, "LIGHT") && z8) {
            return th.F(0, 2, 3, 4, 5);
        }
        if (wf.m.e0(m7.f27213a, str) && z2) {
            return th.F(0, 1, 2, 6, 3, 4, 5);
        }
        if (kotlin.jvm.internal.m.a(str, "CUSTOM")) {
            return z2 ? th.F(1, 0, 2, 6, 3, 4, 5) : th.F(1, 0, 2, 3, 4, 5);
        }
        return z2 ? th.F(0, 2, 1, 6, 3, 4, 5) : th.F(0, 2, 1, 3, 4, 5);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x013a  */
    public static final void a(String str, String str2, l0.o oVar, int i4) {
        String str3;
        String str4;
        Object objI;
        l0.o oVar2 = oVar;
        oVar2.X(7495717);
        int i10 = i4 | (oVar2.g(str) ? 4 : 2) | (oVar2.g(str2) ? 32 : 16);
        if ((i10 & 19) == 18 && oVar2.E()) {
            oVar2.Q();
        } else {
            x0.l lVar = x0.l.f35300a;
            x0.o oVarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.c.f1153a, 16, 8);
            x0.f fVar = x0.b.F;
            oVar2.W(693286680);
            q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar, oVar2);
            oVar2.W(-1323940314);
            int i11 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarK);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar2, i11, hVar);
            }
            aVarH.invoke(new l0.r1(oVar2), oVar2, 0);
            oVar2.W(2058660585);
            h1.f fVarM = cf.t5.m();
            long j = of.k.f28743u;
            of.f0.g(fVarM, null, androidx.compose.foundation.layout.c.l(lVar, 18), j, oVar2, 3504, 0);
            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, 12));
            a2.b0 b0Var = ((j0.c7) oVar2.l(j0.d7.f24060a)).f24016k;
            long j10 = d1.u.f19345c;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            j0.a7.b(str, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j10, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, b0Var, oVar, (i10 & 14) | 384, 3120, 55288);
            if (str2 == null) {
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.t_a5cb42ba3a);
                    } catch (Throwable th2) {
                        objI = cf.n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    str4 = (String) objI;
                    if (str4 == null) {
                        str4 = "Not detected";
                    }
                } else {
                    str4 = "Not detected";
                }
                str3 = str4;
            } else {
                str3 = str2;
            }
            j0.a7.b(str3, null, str2 == null ? j : of.k.f28729f, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24016k, oVar, 196608, 3120, 55258);
            oVar2 = oVar;
            l.c.w(oVar2, false, true, false, false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new ef.f1(str, i4, 1, str2);
        }
    }

    public static final void b(int i4, h1.f fVar, String str, String str2, kg.a aVar, l0.o oVar) {
        boolean z2;
        boolean z8;
        l0.o oVar2 = oVar;
        oVar2.X(1444772878);
        int i10 = i4 | (oVar2.g(str) ? 4 : 2) | (oVar2.g(str2) ? 32 : 16) | (oVar2.g(fVar) ? 256 : 128) | (oVar2.i(aVar) ? 2048 : 1024);
        if ((i10 & 1171) == 1170 && oVar2.E()) {
            oVar2.Q();
        } else {
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            float f10 = 8;
            x0.o oVarL = androidx.compose.foundation.layout.a.l(fillElement, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, 1);
            oVar2.W(-483455358);
            x.b bVar = x.i.f35176c;
            x0.e eVar = x0.b.H;
            q1.h0 h0VarA = x.s.a(bVar, eVar, oVar2);
            oVar2.W(-1323940314);
            int i11 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarL);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0VarA, hVar, oVar2);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar2);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar2, i11, hVar3);
            }
            l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
            x0.f fVar2 = x0.b.F;
            oVar2.W(693286680);
            q1.h0 h0VarA2 = x.a1.a(x.i.f35174a, fVar2, oVar2);
            oVar2.W(-1323940314);
            int i12 = oVar2.P;
            l0.e1 e1VarO2 = oVar2.o();
            t0.a aVarH2 = q1.v0.h(fillElement);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA2, hVar, oVar2);
            l0.p.V(e1VarO2, hVar2, oVar2);
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i12))) {
                l.c.r(i12, oVar2, i12, hVar3);
            }
            l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
            q6.d(fVar, true, oVar2, ((i10 >> 6) & 14) | 48, 0);
            x0.l lVar = x0.l.f35300a;
            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, 12));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            oVar2.W(-483455358);
            q1.h0 h0VarA3 = x.s.a(bVar, eVar, oVar2);
            oVar2.W(-1323940314);
            int i13 = oVar2.P;
            l0.e1 e1VarO3 = oVar2.o();
            t0.a aVarH3 = q1.v0.h(layoutWeightElement);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA3, hVar, oVar2);
            l0.p.V(e1VarO3, hVar2, oVar2);
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i13))) {
                l.c.r(i13, oVar2, i13, hVar3);
            }
            l.c.v(oVar2, aVarH3, oVar2, 0, 2058660585);
            l0.i2 i2Var = j0.d7.f24060a;
            j0.a7.b(str, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var)).f24016k, oVar, (i10 & 14) | 384, 3120, 55290);
            oVar2 = oVar;
            if (sg.k.s0(str2)) {
                z2 = false;
                oVar2.W(1238719332);
                oVar2.s(false);
            } else {
                oVar2.W(1238500224);
                j0.a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 2, false, 4, 0, ((j0.c7) oVar2.l(i2Var)).f24020o, oVar, ((i10 >> 3) & 14) | 384, 3120, 55290);
                oVar2 = oVar;
                z2 = false;
                oVar2.s(false);
            }
            l.c.w(oVar2, z2, true, z2, z2);
            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f10));
            of.g0 g0Var = of.h0.f28704a;
            float f11 = 50;
            float f12 = f11 / 100.0f;
            if (f12 > 0.3f) {
                f12 = 0.3f;
            }
            j0.k6.a(null, new of.g0(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f12, 2, 1), d1.u.f19348f, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, of.k.A), q.f27409s0, oVar2, 14156160, 57);
            l.c.w(oVar2, false, true, false, false);
            if (aVar != null) {
                oVar2.W(1521578307);
                z8 = false;
                x.p0(aVar, androidx.compose.foundation.layout.a.n(lVar, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14), oVar2, ((i10 >> 9) & 14) | 48, 0);
            } else {
                z8 = false;
                oVar2.W(-75652194);
            }
            oVar2.s(z8);
            l.c.w(oVar2, z8, true, z8, z8);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new t1(str, str2, fVar, aVar, i4);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 96381. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void c(kg.a r241, gf.z r242, kg.a r243, l0.o r244, int r245) {
        /*
            Method dump skipped, instruction units count: 9638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lf.u2.c(kg.a, gf.z, kg.a, l0.o, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01be  */
    /* JADX WARN: Code duplicated, block: B:137:0x023d  */
    /* JADX WARN: Code duplicated, block: B:139:0x0249  */
    /* JADX WARN: Code duplicated, block: B:142:0x0252  */
    /* JADX WARN: Code duplicated, block: B:143:0x0254  */
    /* JADX WARN: Code duplicated, block: B:149:0x029c  */
    /* JADX WARN: Code duplicated, block: B:155:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:158:0x02ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x02af  */
    /* JADX WARN: Code duplicated, block: B:161:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:171:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:178:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:179:0x02df  */
    /* JADX WARN: Code duplicated, block: B:182:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:185:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:193:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:195:0x0306  */
    /* JADX WARN: Code duplicated, block: B:196:0x032b  */
    /* JADX WARN: Code duplicated, block: B:199:0x0380  */
    /* JADX WARN: Code duplicated, block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x003f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [ag.h, ug.d0] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public static final void d(String str, gf.z zVar, String str2, zk zkVar, pd pdVar, boolean z2, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, l0.h2 h2Var, l0.t0 t0Var5, l0.t0 t0Var6, l0.t0 t0Var7, l0.t0 t0Var8, l0.t0 t0Var9, l0.h2 h2Var2, l0.t0 t0Var10, l0.t0 t0Var11, l0.t0 t0Var12, l0.w0 w0Var, l0.w0 w0Var2, l0.w0 w0Var3, l0.t0 t0Var13, l0.t0 t0Var14, l0.t0 t0Var15, l0.t0 t0Var16, l0.t0 t0Var17, l0.t0 t0Var18, l0.t0 t0Var19, l0.t0 t0Var20, l0.t0 t0Var21, l0.t0 t0Var22, l0.t0 t0Var23, kg.a aVar, l0.t0 t0Var24, kg.a aVar2, l0.t0 t0Var25, l0.x0 x0Var, l0.t0 t0Var26, l0.t0 t0Var27, boolean z8) throws NoSuchAlgorithmException, IOException {
        String strT0;
        xe.k kVar;
        String str3;
        String str4;
        String string;
        String string2;
        String str5;
        String str6;
        al alVar;
        Boolean bool;
        String str7;
        af.e1 e1Var;
        zk zkVar2;
        ug.b2 b2Var;
        ?? r7;
        Object obj;
        ug.b2 b2VarD;
        zk zkVar3;
        Context context;
        String str8;
        Object objI;
        Object obj2;
        String str9;
        Object objI2;
        Object objI3;
        Object objI4;
        String string3 = sg.k.V0((String) t0Var.getValue()).toString();
        String str10 = sg.k.s0(string3) ? null : string3;
        if (sg.k.s0(str)) {
            if (C(t0Var2)) {
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI4 = context2.getString(R.string.uh_light_title);
                    } catch (Throwable th2) {
                        objI4 = cf.n5.i(th2);
                    }
                    if (objI4 instanceof vf.h) {
                        objI4 = null;
                    }
                    str9 = (String) objI4;
                    if (str9 == null) {
                        str9 = "Light server";
                    }
                } else {
                    str9 = "Light server";
                }
            } else if (E(t0Var3)) {
                Context context3 = qf.c.f30553c;
                if (context3 != null) {
                    try {
                        objI2 = context3.getString(R.string.uh_bedrock_title);
                    } catch (Throwable th3) {
                        objI2 = cf.n5.i(th3);
                    }
                    if (objI2 instanceof vf.h) {
                        objI2 = null;
                    }
                    str9 = (String) objI2;
                    if (str9 == null) {
                        str9 = "Bedrock server";
                    }
                } else {
                    str9 = "Bedrock server";
                }
            } else {
                str9 = (String) t0Var4.getValue();
            }
            if (str9 == null) {
                Context context4 = qf.c.f30553c;
                if (context4 != null) {
                    try {
                        objI3 = context4.getString(R.string.t_3de01f995d);
                    } catch (Throwable th4) {
                        objI3 = cf.n5.i(th4);
                    }
                    if (objI3 instanceof vf.h) {
                        objI3 = null;
                    }
                    str9 = (String) objI3;
                    if (str9 == null) {
                        str9 = "Minecraft Server";
                    }
                } else {
                    str9 = "Minecraft Server";
                }
            }
            strT0 = x.T0(str9, (List) h2Var.getValue());
        } else {
            strT0 = str;
        }
        if (C(t0Var2)) {
            kVar = xe.k.f36000f;
        } else {
            kVar = x(t0Var5) ? xe.k.f35995a : xe.k.f35996b;
        }
        if (((Boolean) t0Var2.getValue()).booleanValue()) {
            str3 = null;
        } else {
            str3 = "server.jar";
            if (!E(t0Var3) && (str4 = (String) t0Var6.getValue()) != null) {
                str3 = str4;
            }
        }
        if (((Boolean) t0Var2.getValue()).booleanValue()) {
            str10 = "26.3";
        }
        boolean zBooleanValue = ((Boolean) t0Var7.getValue()).booleanValue();
        boolean zG = g(t0Var8);
        List whitelistNames = (List) t0Var9.getValue();
        boolean z10 = f(h2Var2) && ((Boolean) t0Var10.getValue()).booleanValue();
        String str11 = (String) t0Var11.getValue();
        Locale locale = Locale.ROOT;
        String lowerCase = str11.toLowerCase(locale);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        String lowerCase2 = ((String) t0Var12.getValue()).toLowerCase(locale);
        kotlin.jvm.internal.m.e(lowerCase2, "toLowerCase(...)");
        int iH = (int) w0Var.h();
        int iH2 = (int) w0Var2.h();
        int iH3 = (int) w0Var3.h();
        String motd = sg.k.V0(str2).toString();
        Uri uri = (Uri) t0Var13.getValue();
        String string4 = uri != null ? uri.toString() : null;
        if (E(t0Var3)) {
            string = (String) t0Var14.getValue();
        } else {
            Uri uri2 = (Uri) t0Var15.getValue();
            if (uri2 == null || (string = uri2.toString()) == null || ((Boolean) t0Var2.getValue()).booleanValue()) {
                string = null;
            }
        }
        Uri uri3 = (Uri) t0Var16.getValue();
        if (uri3 == null || (string2 = uri3.toString()) == null || ((Boolean) t0Var2.getValue()).booleanValue() || ((Boolean) t0Var3.getValue()).booleanValue()) {
            string2 = null;
        }
        yj yjVar = (yj) t0Var17.getValue();
        if (yjVar != null) {
            str5 = yjVar.f5386a;
            if (((Boolean) t0Var2.getValue()).booleanValue() || ((Boolean) t0Var3.getValue()).booleanValue()) {
                str5 = null;
            }
        } else {
            str5 = null;
        }
        boolean zBooleanValue2 = ((Boolean) t0Var18.getValue()).booleanValue();
        boolean z11 = ((Boolean) t0Var19.getValue()).booleanValue() && z8;
        String str12 = x(t0Var5) ? (String) t0Var20.getValue() : null;
        String str13 = str10;
        List selectedPluginProjects = ((Boolean) t0Var5.getValue()).booleanValue() ? (List) t0Var21.getValue() : wf.t.f35060a;
        if (!zkVar.a()) {
            str6 = str3;
            boolean z12 = pdVar.f4604d.contains((String) t0Var20.getValue());
            alVar = (al) t0Var22.getValue();
            if (((Boolean) t0Var5.getValue()).booleanValue()) {
                bool = (Boolean) t0Var23.getValue();
                bool.getClass();
            } else {
                bool = null;
            }
            boolean z13 = z12;
            if (z2) {
                str7 = "purpur";
            } else {
                str7 = null;
            }
            af.e0 e0Var = new af.e0(aVar, t0Var24, aVar2, t0Var25, x0Var, t0Var26, t0Var5);
            e1Var = new af.e1(x0Var, t0Var26, t0Var5, t0Var24, t0Var27);
            boolean z14 = z10;
            zVar.getClass();
            kotlin.jvm.internal.m.f(whitelistNames, "whitelistNames");
            kotlin.jvm.internal.m.f(motd, "motd");
            kotlin.jvm.internal.m.f(selectedPluginProjects, "selectedPluginProjects");
            if (str7 != null || !str7.equals("purpur")) {
                str7 = null;
            }
            if (str7 != null || kVar != xe.k.f35995a || str12 == null) {
                str7 = null;
            }
            if (zkVar.a()) {
                if (alVar != null) {
                    zkVar3 = alVar.f3261a;
                } else {
                    zkVar3 = null;
                }
                zkVar2 = zkVar;
                if (zkVar3 == zkVar2 || !alVar.f3262b.equals(str12) || kVar != xe.k.f35995a || z13 || str7 != null) {
                    context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.t_9c54b3eebe);
                        } catch (Throwable th5) {
                            objI = cf.n5.i(th5);
                        }
                        if (objI instanceof vf.h) {
                            obj2 = null;
                        } else {
                            obj2 = objI;
                        }
                        str8 = (String) obj2;
                        if (str8 == null) {
                            str8 = "Resolve the world preset before creating this server.";
                        }
                    } else {
                        str8 = "Resolve the world preset before creating this server.";
                    }
                    e1Var.invoke(str8);
                    return;
                }
            } else {
                zkVar2 = zkVar;
            }
            b2Var = zVar.f22889z;
            if (b2Var != null && b2Var.isActive()) {
                return;
            }
            if (zBooleanValue2) {
                qf.t.p(zVar.f22874k);
            }
            if (str12 != 0) {
                xg.h1 h1Var = zVar.D;
                cd cdVar = new cd(bd.f3306b, 0L, null, null, 14);
                h1Var.getClass();
                r7 = 0;
                h1Var.k(null, cdVar);
            } else {
                r7 = 0;
            }
            Boolean bool2 = bool;
            obj = str12;
            b2VarD = ug.e0.D(androidx.lifecycle.t0.j(zVar), r7, r7, new gf.b0(kVar, e1Var, zVar, zkVar2, iH, strT0, alVar, z14, iH2, iH3, motd, lowerCase, lowerCase2, zBooleanValue, zG, str6, str13, str7, str12, whitelistNames, string4, zBooleanValue2, selectedPluginProjects, z13, bool2, e0Var, string2, str5, string, z11, null), 3);
            zVar.f22889z = b2VarD;
            if (obj != null) {
                b2VarD.invokeOnCompletion(new gf.x(zVar, 0));
            }
        }
        str6 = str3;
        alVar = (al) t0Var22.getValue();
        if (((Boolean) t0Var5.getValue()).booleanValue()) {
            bool = (Boolean) t0Var23.getValue();
            bool.getClass();
        } else {
            bool = null;
        }
        boolean z15 = z12;
        if (z2) {
            str7 = "purpur";
        } else {
            str7 = null;
        }
        af.e0 e0Var2 = new af.e0(aVar, t0Var24, aVar2, t0Var25, x0Var, t0Var26, t0Var5);
        e1Var = new af.e1(x0Var, t0Var26, t0Var5, t0Var24, t0Var27);
        boolean z16 = z10;
        zVar.getClass();
        kotlin.jvm.internal.m.f(whitelistNames, "whitelistNames");
        kotlin.jvm.internal.m.f(motd, "motd");
        kotlin.jvm.internal.m.f(selectedPluginProjects, "selectedPluginProjects");
        if (str7 != null) {
            str7 = null;
        } else {
            str7 = null;
        }
        if (str7 != null) {
            str7 = null;
        } else {
            str7 = null;
        }
        if (zkVar.a()) {
            if (alVar != null) {
                zkVar3 = alVar.f3261a;
            } else {
                zkVar3 = null;
            }
            zkVar2 = zkVar;
            if (zkVar3 == zkVar2) {
            }
            context = qf.c.f30553c;
            if (context != null) {
                objI = context.getString(R.string.t_9c54b3eebe);
                if (objI instanceof vf.h) {
                    obj2 = null;
                } else {
                    obj2 = objI;
                }
                str8 = (String) obj2;
                if (str8 == null) {
                    str8 = "Resolve the world preset before creating this server.";
                }
            } else {
                str8 = "Resolve the world preset before creating this server.";
            }
            e1Var.invoke(str8);
            return;
        }
        zkVar2 = zkVar;
        b2Var = zVar.f22889z;
        if (b2Var != null) {
            return;
        }
        if (zBooleanValue2) {
            qf.t.p(zVar.f22874k);
        }
        if (str12 != 0) {
            xg.h1 h1Var2 = zVar.D;
            cd cdVar2 = new cd(bd.f3306b, 0L, null, null, 14);
            h1Var2.getClass();
            r7 = 0;
            h1Var2.k(null, cdVar2);
        } else {
            r7 = 0;
        }
        Boolean bool3 = bool;
        obj = str12;
        b2VarD = ug.e0.D(androidx.lifecycle.t0.j(zVar), r7, r7, new gf.b0(kVar, e1Var, zVar, zkVar2, iH, strT0, alVar, z16, iH2, iH3, motd, lowerCase, lowerCase2, zBooleanValue, zG, str6, str13, str7, str12, whitelistNames, string4, zBooleanValue2, selectedPluginProjects, z15, bool3, e0Var2, string2, str5, string, z11, null), 3);
        zVar.f22889z = b2VarD;
        if (obj != null) {
            b2VarD.invokeOnCompletion(new gf.x(zVar, 0));
        }
    }

    public static final void e(boolean z2, List list, l0.t0 t0Var, l0.x0 x0Var, kg.a aVar, l0.t0 t0Var2, l0.t0 t0Var3) {
        if (z2 || ((Boolean) t0Var.getValue()).booleanValue()) {
            return;
        }
        int iIndexOf = list.indexOf(Integer.valueOf(x0Var.h()));
        if (iIndexOf > 0) {
            L(x0Var, ((Number) list.get(iIndexOf - 1)).intValue());
        } else {
            P(aVar, t0Var, x0Var, t0Var2, t0Var3, false);
        }
    }

    public static final boolean f(l0.h2 h2Var) {
        return ((Boolean) h2Var.getValue()).booleanValue();
    }

    public static final boolean g(l0.t0 t0Var) {
        return ((Boolean) t0Var.getValue()).booleanValue();
    }

    public static final void h(l0.t0 t0Var) {
        t0Var.setValue(Boolean.TRUE);
    }

    public static final String i(l0.t0 t0Var) {
        return (String) t0Var.getValue();
    }

    public static final boolean j(l0.t0 t0Var) {
        return ((Boolean) t0Var.getValue()).booleanValue();
    }

    public static final float k(l0.w0 w0Var) {
        return w0Var.h();
    }

    public static final Uri l(l0.t0 t0Var) {
        return (Uri) t0Var.getValue();
    }

    public static final Uri m(l0.t0 t0Var) {
        return (Uri) t0Var.getValue();
    }

    public static final yj n(l0.t0 t0Var) {
        return (yj) t0Var.getValue();
    }

    public static final void o(l0.t0 t0Var, boolean z2) {
        t0Var.setValue(Boolean.valueOf(z2));
    }

    public static final int p(l0.x0 x0Var) {
        return x0Var.h();
    }

    public static final void q(l0.t0 t0Var, boolean z2) {
        t0Var.setValue(Boolean.valueOf(z2));
    }

    public static final boolean r(l0.t0 t0Var) {
        return ((Boolean) t0Var.getValue()).booleanValue();
    }

    public static final void s(l0.t0 t0Var, boolean z2) {
        t0Var.setValue(Boolean.valueOf(z2));
    }

    public static final void t(l0.t0 t0Var, boolean z2) {
        t0Var.setValue(Boolean.valueOf(z2));
    }

    public static final void u(l0.t0 t0Var, boolean z2) {
        t0Var.setValue(Boolean.valueOf(z2));
    }

    public static final boolean v(l0.t0 t0Var) {
        return ((Boolean) t0Var.getValue()).booleanValue();
    }

    public static final void w(l0.t0 t0Var, boolean z2) {
        t0Var.setValue(Boolean.valueOf(z2));
    }

    public static final boolean x(l0.t0 t0Var) {
        return ((Boolean) t0Var.getValue()).booleanValue();
    }

    public static final void y(l0.t0 t0Var, boolean z2) {
        t0Var.setValue(Boolean.valueOf(z2));
    }

    public static final boolean z(l0.t0 t0Var) {
        return ((Boolean) t0Var.getValue()).booleanValue();
    }
}
