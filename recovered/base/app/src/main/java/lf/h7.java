package lf;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import cf.pj;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h7 implements kg.e {
    public final /* synthetic */ Object C;
    public final /* synthetic */ boolean D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f27013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f27014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kg.c f27015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f27016f;

    public /* synthetic */ h7(l0.t0 t0Var, boolean z2, List list, kg.c cVar, String str, kg.c cVar2, boolean z8, int i4) {
        this.f27011a = i4;
        this.f27012b = t0Var;
        this.f27013c = z2;
        this.f27014d = list;
        this.f27015e = cVar;
        this.f27016f = str;
        this.C = cVar2;
        this.D = z8;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0359  */
    /* JADX WARN: Code duplicated, block: B:74:0x036a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0373  */
    /* JADX WARN: Code duplicated, block: B:82:0x03df  */
    /* JADX WARN: Code duplicated, block: B:83:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:90:0x0403  */
    /* JADX WARN: Code duplicated, block: B:95:0x0432  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        boolean z2;
        Context context;
        String str;
        int i4;
        boolean zG;
        Object objM;
        Object objI;
        l0.o oVar;
        switch (this.f27011a) {
            case 0:
                l0.t0 t0Var = (l0.t0) this.f27012b;
                boolean z8 = this.f27013c;
                List list = (List) this.f27014d;
                kg.c cVar = this.f27015e;
                String str2 = this.f27016f;
                kg.c cVar2 = (kg.c) this.C;
                boolean z10 = this.D;
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    x0.l lVar = x0.l.f35300a;
                    x0.o oVarJ = androidx.compose.foundation.layout.a.j(z7.e0.k(x0.a.b(z7.e0.p(androidx.compose.foundation.layout.c.d(1.0f)), new x.d0(3, 12))), 20);
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(16);
                    oVar2.W(-483455358);
                    x0.e eVar = x0.b.H;
                    q1.h0 h0VarA = x.s.a(fVar, eVar, oVar2);
                    oVar2.W(-1323940314);
                    int i10 = oVar2.P;
                    l0.e1 e1VarO = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarJ);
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
                    if (oVar2.O) {
                        z2 = z8;
                    } else {
                        z2 = z8;
                        if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                        }
                        l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
                        context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI = context.getString(R.string.t_4711bc0367);
                            } catch (Throwable th2) {
                                objI = cf.n5.i(th2);
                            }
                            if (objI instanceof vf.h) {
                                objI = null;
                            }
                            str = (String) objI;
                            if (str == null) {
                                str = "Manage Players";
                            }
                        } else {
                            str = "Manage Players";
                        }
                        j0.a7.b(str, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24012f, oVar2, 384, 0, 65530);
                        x0.o oVarO = kb.a2.o(x.t.a(lVar, 1.0f), kb.a2.l(oVar2));
                        x.f fVar2 = new x.f(8);
                        oVar2.W(-483455358);
                        q1.h0 h0VarA2 = x.s.a(fVar2, eVar, oVar2);
                        oVar2.W(-1323940314);
                        i4 = oVar2.P;
                        l0.e1 e1VarO2 = oVar2.o();
                        t0.a aVarH2 = q1.v0.h(oVarO);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarA2, hVar, oVar2);
                        l0.p.V(e1VarO2, hVar2, oVar2);
                        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i4))) {
                            l.c.r(i4, oVar2, i4, hVar3);
                        }
                        l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
                        x6.u(z2, list, cVar, str2, cVar2, z10, oVar2, 0);
                        l.c.w(oVar2, false, true, false, false);
                        oVar2.W(5004770);
                        zG = oVar2.g(t0Var);
                        objM = oVar2.M();
                        if (zG || objM == l0.k.f26310a) {
                            objM = new z4(t0Var, 5);
                            oVar2.i0(objM);
                        }
                        oVar2.s(false);
                        of.f0.a((kg.a) objM, androidx.compose.foundation.layout.c.f1153a, false, null, null, null, null, x.f27715b, oVar2, 805306416, 508);
                        l.c.w(oVar2, false, true, false, false);
                    }
                    l.c.r(i10, oVar2, i10, hVar3);
                    l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
                    context = qf.c.f30553c;
                    if (context != null) {
                        objI = context.getString(R.string.t_4711bc0367);
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        str = (String) objI;
                        if (str == null) {
                            str = "Manage Players";
                        }
                    } else {
                        str = "Manage Players";
                    }
                    j0.a7.b(str, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24012f, oVar2, 384, 0, 65530);
                    x0.o oVarO2 = kb.a2.o(x.t.a(lVar, 1.0f), kb.a2.l(oVar2));
                    x.f fVar3 = new x.f(8);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA3 = x.s.a(fVar3, eVar, oVar2);
                    oVar2.W(-1323940314);
                    i4 = oVar2.P;
                    l0.e1 e1VarO3 = oVar2.o();
                    t0.a aVarH3 = q1.v0.h(oVarO2);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA3, hVar, oVar2);
                    l0.p.V(e1VarO3, hVar2, oVar2);
                    if (oVar2.O) {
                        l.c.r(i4, oVar2, i4, hVar3);
                    } else {
                        l.c.r(i4, oVar2, i4, hVar3);
                    }
                    l.c.v(oVar2, aVarH3, oVar2, 0, 2058660585);
                    x6.u(z2, list, cVar, str2, cVar2, z10, oVar2, 0);
                    l.c.w(oVar2, false, true, false, false);
                    oVar2.W(5004770);
                    zG = oVar2.g(t0Var);
                    objM = oVar2.M();
                    if (zG) {
                        objM = new z4(t0Var, 5);
                        oVar2.i0(objM);
                    } else {
                        objM = new z4(t0Var, 5);
                        oVar2.i0(objM);
                    }
                    oVar2.s(false);
                    of.f0.a((kg.a) objM, androidx.compose.foundation.layout.c.f1153a, false, null, null, null, null, x.f27715b, oVar2, 805306416, 508);
                    l.c.w(oVar2, false, true, false, false);
                }
                break;
            case 1:
                l0.t0 t0Var2 = (l0.t0) this.f27012b;
                boolean z11 = this.f27013c;
                List list2 = (List) this.f27014d;
                kg.c cVar3 = this.f27015e;
                String str3 = this.f27016f;
                kg.c cVar4 = (kg.c) this.C;
                boolean z12 = this.D;
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    j0.k6.a(androidx.compose.foundation.layout.c.c(androidx.compose.foundation.layout.c.f1153a, 0.9f), ((j0.a5) oVar3.l(j0.b5.f23960a)).f23927e, of.k.f28724a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, t0.f.b(oVar3, -2056459361, new h7(t0Var2, z11, list2, cVar3, str3, cVar4, z12, 0)), oVar3, 12583302, 120);
                }
                break;
            default:
                boolean z13 = this.f27013c;
                boolean z14 = this.D;
                kg.a aVar = (kg.a) this.f27012b;
                String str4 = this.f27016f;
                kg.c cVar5 = this.f27015e;
                e.h hVar4 = (e.h) this.f27014d;
                String str5 = (String) this.C;
                l0.o oVar4 = (l0.o) obj;
                int iIntValue = ((Integer) obj2).intValue();
                l0.o0 o0Var = l0.k.f26310a;
                if ((iIntValue & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    x0.o oVarO3 = kb.a2.o(x0.l.f35300a, kb.a2.l(oVar4));
                    x.d dVar2 = x.i.f35174a;
                    x.f fVar4 = new x.f(10);
                    oVar4.W(-483455358);
                    q1.h0 h0VarA4 = x.s.a(fVar4, x0.b.H, oVar4);
                    oVar4.W(-1323940314);
                    int i11 = oVar4.P;
                    l0.e1 e1VarO4 = oVar4.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH4 = q1.v0.h(oVarO3);
                    oVar4.Z();
                    if (oVar4.O) {
                        oVar4.n(iVar2);
                    } else {
                        oVar4.l0();
                    }
                    l0.p.V(h0VarA4, s1.j.f31847f, oVar4);
                    l0.p.V(e1VarO4, s1.j.f31846e, oVar4);
                    s1.h hVar5 = s1.j.f31848g;
                    if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i11))) {
                        l.c.r(i11, oVar4, i11, hVar5);
                    }
                    l.c.s(0, aVarH4, new l0.r1(oVar4), oVar4, 2058660585);
                    j0.a7.b(qf.c.f(R.string.hr_join_text, "Enter the code from the server owner or scan their QR code. You do not need a server of your own."), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 384, 0, 131066);
                    if (z13) {
                        oVar4.W(1373584964);
                        FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                        x0.o oVarA = t1.f0.A(fillElement, "friend_invite_code");
                        oVar4.W(5004770);
                        boolean zG2 = oVar4.g(cVar5);
                        Object objM2 = oVar4.M();
                        if (zG2 || objM2 == o0Var) {
                            objM2 = new bf.p(cVar5, 1);
                            oVar4.i0(objM2);
                        }
                        oVar4.s(false);
                        j0.i4.a(str4, (kg.c) objM2, oVarA, false, null, bf.a.f2310k, null, null, null, null, null, false, null, null, null, true, 0, 0, null, null, null, oVar4, 1573248, 12582912, 8257464);
                        String strF = qf.c.f(R.string.hr_scan, "Scan QR code");
                        oVar4.W(5004770);
                        boolean zI = oVar4.i(hVar4);
                        Object objM3 = oVar4.M();
                        if (zI || objM3 == o0Var) {
                            objM3 = new bf.a0(hVar4, 0);
                            oVar4.i0(objM3);
                        }
                        oVar4.s(false);
                        of.l.b(strF, (kg.a) objM3, fillElement, of.a.Stone, pj.o(), false, 48, false, false, oVar4, 1576320, 416);
                        oVar = oVar4;
                        oVar.s(false);
                    } else {
                        oVar4.W(1373225829);
                        of.l.f(qf.c.f(R.string.si_join_sign_in, "To add a server, sign in first. It is free; it keeps invitations private."), z7.e0.h(), of.k.f28737o, of.k.f28738p, null, null, oVar4, 3456, 48);
                        of.l.b(gf.c3.o(z14), aVar, androidx.compose.foundation.layout.c.f1153a, null, null, false, 48, false, z14, oVar4, 1573248, 184);
                        oVar = oVar4;
                        oVar.s(false);
                    }
                    if (str5 == null) {
                        oVar.W(1374252145);
                    } else {
                        oVar.W(1374252146);
                        j0.a7.b(str5, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                    }
                    oVar.s(false);
                    l.c.w(oVar, false, true, false, false);
                }
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ h7(boolean z2, boolean z8, kg.a aVar, String str, kg.c cVar, e.h hVar, String str2) {
        this.f27011a = 2;
        this.f27013c = z2;
        this.D = z8;
        this.f27012b = aVar;
        this.f27016f = str;
        this.f27015e = cVar;
        this.f27014d = hVar;
        this.C = str2;
    }
}
