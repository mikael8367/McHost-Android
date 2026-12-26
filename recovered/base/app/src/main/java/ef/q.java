package ef;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.ii;
import cf.j5;
import cf.n5;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import l0.i2;
import lf.g2;
import lf.g6;
import lf.t5;
import lf.v5;
import lf.x6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q implements kg.f {
    public final /* synthetic */ Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f21077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f21078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f21079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f21080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f21081f;

    public /* synthetic */ q(kg.a aVar, s.c0 c0Var, s.d0 d0Var, t0.a aVar2, boolean z2, boolean z8) {
        this.f21076a = 3;
        this.f21077b = z2;
        this.f21078c = z8;
        this.f21079d = aVar;
        this.f21080e = c0Var;
        this.f21081f = d0Var;
        this.C = aVar2;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x042b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0471  */
    /* JADX WARN: Code duplicated, block: B:134:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:139:0x0522  */
    /* JADX WARN: Code duplicated, block: B:142:0x057b  */
    /* JADX WARN: Code duplicated, block: B:143:0x057f  */
    /* JADX WARN: Code duplicated, block: B:150:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:153:0x05be  */
    /* JADX WARN: Code duplicated, block: B:155:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:161:0x0631  */
    /* JADX WARN: Code duplicated, block: B:164:0x065c  */
    /* JADX WARN: Code duplicated, block: B:166:0x066e  */
    /* JADX WARN: Code duplicated, block: B:200:0x0783  */
    /* JADX WARN: Code duplicated, block: B:59:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:85:0x026f  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String str;
        boolean z2;
        Object objI;
        s1.h hVar;
        boolean zG;
        Object objM;
        boolean z8;
        boolean zG2;
        Object objM2;
        i2 i2Var;
        long j;
        x0.l lVar;
        boolean z10;
        boolean zG3;
        boolean z11;
        Object objM3;
        l0.t0 t0Var;
        int i4;
        String strConcat;
        boolean zG4;
        Object objM4;
        boolean z12;
        String str2;
        String str3;
        Object objI2;
        Object objI3;
        switch (this.f21076a) {
            case 0:
                boolean z13 = this.f21077b;
                q1 q1Var = (q1) this.f21079d;
                l lVar2 = (l) this.f21080e;
                kg.c cVar = (kg.c) this.f21081f;
                boolean z14 = this.f21078c;
                kg.c cVar2 = (kg.c) this.C;
                x.t PurchaseSurface = (x.t) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(PurchaseSurface, "$this$PurchaseSurface");
                if ((iIntValue & 17) != 16 || !oVar.E()) {
                    x0.f fVar = x0.b.F;
                    x.d dVar = x.i.f35174a;
                    x.f fVar2 = new x.f(10);
                    oVar.W(693286680);
                    x0.l lVar3 = x0.l.f35300a;
                    q1.h0 h0VarA = x.a1.a(fVar2, fVar, oVar);
                    oVar.W(-1323940314);
                    int i10 = oVar.P;
                    l0.e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(lVar3);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar);
                    s1.h hVar2 = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar, i10, hVar2);
                    }
                    aVarH.invoke(new l0.r1(oVar), oVar, 0);
                    oVar.W(2058660585);
                    h1.f fVarR = j5.r();
                    long j10 = of.k.A;
                    of.f0.g(fVarR, null, androidx.compose.foundation.layout.c.l(lVar3, 24), j10, oVar, 3504, 0);
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.t_4ab07e2e05);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        str = (String) (objI instanceof vf.h ? null : objI);
                        if (str == null) {
                            str = "McHost Premium";
                        }
                    } else {
                        str = "McHost Premium";
                    }
                    a7.b(str, null, j10, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24014h, oVar, 196992, 0, 65498);
                    l.c.w(oVar, false, true, false, false);
                    if (z13) {
                        oVar.W(-525844384);
                    } else {
                        oVar.W(121583401);
                        p1.n(q1Var.f21097k, oVar, 0);
                    }
                    oVar.s(false);
                    if (lVar2.f21016a.isEmpty()) {
                        if (z14) {
                            oVar.W(121592736);
                            p1.p(q1Var, cVar2, true, oVar, 384);
                        } else {
                            oVar.W(-525532896);
                        }
                        oVar.s(false);
                    } else {
                        oVar.W(-525803681);
                        p1.e(q1Var, lVar2.f21016a, cVar, true, oVar, 3072, 0);
                        if (z14) {
                            oVar.W(121589567);
                            p1.v(q1Var, cVar2, true, oVar, 384, 0);
                            z2 = false;
                        } else {
                            z2 = false;
                            oVar.W(-525632096);
                        }
                        oVar.s(z2);
                        oVar.s(z2);
                    }
                    break;
                } else {
                    oVar.Q();
                }
                return vf.r.f34459a;
            case 1:
                l0.t0 t0Var2 = (l0.t0) this.f21079d;
                boolean z15 = this.f21077b;
                l0.t0 t0Var3 = (l0.t0) this.f21080e;
                boolean z16 = this.f21078c;
                xe.g gVar = (xe.g) this.f21081f;
                String serverId = gVar.f35954a;
                Context c10 = (Context) this.C;
                x.t SettingsSection = (x.t) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                l0.o0 o0Var = l0.k.f26310a;
                kotlin.jvm.internal.m.f(SettingsSection, "$this$SettingsSection");
                if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    x0.l lVar4 = x0.l.f35300a;
                    float f10 = 8;
                    x0.o oVarK = androidx.compose.foundation.layout.a.k(lVar4, 16, f10);
                    x.d dVar2 = x.i.f35174a;
                    x.f fVar3 = new x.f(10);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA2 = x.s.a(fVar3, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    int i11 = oVar2.P;
                    l0.e1 e1VarO2 = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH2 = q1.v0.h(oVarK);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar2);
                    } else {
                        oVar2.l0();
                    }
                    s1.h hVar3 = s1.j.f31847f;
                    l0.p.V(h0VarA2, hVar3, oVar2);
                    s1.h hVar4 = s1.j.f31846e;
                    l0.p.V(e1VarO2, hVar4, oVar2);
                    s1.h hVar5 = s1.j.f31848g;
                    if (oVar2.O) {
                        hVar = hVar4;
                    } else {
                        hVar = hVar4;
                        if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                        }
                        l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
                        String str4 = (String) t0Var2.getValue();
                        oVar2.W(5004770);
                        zG = oVar2.g(t0Var2);
                        objM = oVar2.M();
                        if (zG || objM == o0Var) {
                            objM = new g2(t0Var2, 9);
                            oVar2.i0(objM);
                        }
                        oVar2.s(false);
                        z8 = !z15;
                        g6.d(0, str4, qf.c.f(R.string.t_563c2f661f, "Server Name"), (kg.c) objM, oVar2, z8);
                        String str5 = (String) t0Var3.getValue();
                        oVar2.W(-1633490746);
                        zG2 = oVar2.g(t0Var3) | oVar2.h(z16);
                        objM2 = oVar2.M();
                        if (zG2 || objM2 == o0Var) {
                            objM2 = new bf.d0(2, t0Var3, z16);
                            oVar2.i0(objM2);
                        }
                        oVar2.s(false);
                        g6.d(0, str5, qf.c.f(R.string.t_adee3d188b, "Server Message").concat(" ↻"), (kg.c) objM2, oVar2, z8);
                        String strF = qf.c.f(R.string.c109p_motd_help, "Friends see this in their Minecraft server list. If you leave it empty, they see “A Minecraft Server”.");
                        i2Var = d7.f24060a;
                        a2.b0 b0Var = ((c7) oVar2.l(i2Var)).f24017l;
                        j = of.k.f28743u;
                        a7.b(strF, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar2, 384, 0, 65530);
                        if (z16) {
                            oVar2.W(1955244695);
                            a7.b(qf.c.f(R.string.c109p_motd_colors, "Colors: &a green, &c red, &e yellow, &l bold."), null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var)).f24017l, oVar2, 384, 0, 65530);
                            oVar2.W(5004770);
                            zG3 = oVar2.g(serverId);
                            Object objM5 = oVar2.M();
                            if (!zG3 || objM5 == o0Var) {
                                kotlin.jvm.internal.m.f(c10, "c");
                                kotlin.jvm.internal.m.f(serverId, "serverId");
                                z11 = false;
                                objM3 = l0.p.M(Boolean.valueOf(c10.getSharedPreferences("premium_motd_badge", 0).getBoolean(serverId, true)), l0.o0.f26392e);
                                oVar2.i0(objM3);
                            } else {
                                objM3 = objM5;
                                z11 = false;
                            }
                            t0Var = (l0.t0) objM3;
                            oVar2.s(z11);
                            x0.o oVarI = androidx.compose.foundation.layout.c.i(androidx.compose.foundation.layout.c.f1153a, 48, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
                            x0.f fVar4 = x0.b.F;
                            oVar2.W(693286680);
                            q1.h0 h0VarA3 = x.a1.a(x.i.f35174a, fVar4, oVar2);
                            oVar2.W(-1323940314);
                            i4 = oVar2.P;
                            l0.e1 e1VarO3 = oVar2.o();
                            t0.a aVarH3 = q1.v0.h(oVarI);
                            oVar2.Z();
                            if (oVar2.O) {
                                oVar2.n(iVar2);
                            } else {
                                oVar2.l0();
                            }
                            l0.p.V(h0VarA3, hVar3, oVar2);
                            l0.p.V(e1VarO3, hVar, oVar2);
                            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i4))) {
                                l.c.r(i4, oVar2, i4, hVar5);
                            }
                            l.c.v(oVar2, aVarH3, oVar2, 0, 2058660585);
                            strConcat = qf.c.f(R.string.c109p_motd_badge, "Show the ★ Premium line in the server list").concat(" ↻");
                            if (1.0f > 0.0d) {
                                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                            }
                            a7.b(strConcat, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var)).f24016k, oVar2, 384, 0, 65528);
                            lVar = lVar4;
                            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, 12));
                            boolean zBooleanValue = ((Boolean) t0Var.getValue()).booleanValue();
                            oVar2.W(-1746271574);
                            zG4 = oVar2.g(t0Var) | oVar2.i(c10) | oVar2.g(gVar);
                            objM4 = oVar2.M();
                            if (!zG4 || objM4 == o0Var) {
                                z12 = false;
                                objM4 = new t5(0, c10, t0Var, gVar);
                                oVar2.i0(objM4);
                            } else {
                                z12 = false;
                            }
                            oVar2.s(z12);
                            g6.c(zBooleanValue, (kg.c) objM4, z8, t1.f0.A(lVar, "motd_badge_switch"), oVar2, 3072, 0);
                            l.c.w(oVar2, z12, true, z12, z12);
                            oVar2.s(z12);
                            z10 = z12;
                        } else {
                            lVar = lVar4;
                            oVar2.W(1725679953);
                            z10 = false;
                            g6.f(qf.c.f(R.string.c109p_motd_premium_note, "Premium: colors and no McHost line"), oVar2, 0);
                            oVar2.s(false);
                        }
                        l.c.w(oVar2, z10, true, z10, z10);
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.g(lVar, f10));
                    }
                    l.c.r(i11, oVar2, i11, hVar5);
                    l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
                    String str6 = (String) t0Var2.getValue();
                    oVar2.W(5004770);
                    zG = oVar2.g(t0Var2);
                    objM = oVar2.M();
                    if (zG) {
                        objM = new g2(t0Var2, 9);
                        oVar2.i0(objM);
                    } else {
                        objM = new g2(t0Var2, 9);
                        oVar2.i0(objM);
                    }
                    oVar2.s(false);
                    z8 = !z15;
                    g6.d(0, str6, qf.c.f(R.string.t_563c2f661f, "Server Name"), (kg.c) objM, oVar2, z8);
                    String str7 = (String) t0Var3.getValue();
                    oVar2.W(-1633490746);
                    zG2 = oVar2.g(t0Var3) | oVar2.h(z16);
                    objM2 = oVar2.M();
                    if (zG2) {
                        objM2 = new bf.d0(2, t0Var3, z16);
                        oVar2.i0(objM2);
                    } else {
                        objM2 = new bf.d0(2, t0Var3, z16);
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    g6.d(0, str7, qf.c.f(R.string.t_adee3d188b, "Server Message").concat(" ↻"), (kg.c) objM2, oVar2, z8);
                    String strF2 = qf.c.f(R.string.c109p_motd_help, "Friends see this in their Minecraft server list. If you leave it empty, they see “A Minecraft Server”.");
                    i2Var = d7.f24060a;
                    a2.b0 b0Var2 = ((c7) oVar2.l(i2Var)).f24017l;
                    j = of.k.f28743u;
                    a7.b(strF2, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var2, oVar2, 384, 0, 65530);
                    if (z16) {
                        oVar2.W(1955244695);
                        a7.b(qf.c.f(R.string.c109p_motd_colors, "Colors: &a green, &c red, &e yellow, &l bold."), null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var)).f24017l, oVar2, 384, 0, 65530);
                        oVar2.W(5004770);
                        zG3 = oVar2.g(serverId);
                        Object objM6 = oVar2.M();
                        if (zG3) {
                            kotlin.jvm.internal.m.f(c10, "c");
                            kotlin.jvm.internal.m.f(serverId, "serverId");
                            z11 = false;
                            objM3 = l0.p.M(Boolean.valueOf(c10.getSharedPreferences("premium_motd_badge", 0).getBoolean(serverId, true)), l0.o0.f26392e);
                            oVar2.i0(objM3);
                        } else {
                            kotlin.jvm.internal.m.f(c10, "c");
                            kotlin.jvm.internal.m.f(serverId, "serverId");
                            z11 = false;
                            objM3 = l0.p.M(Boolean.valueOf(c10.getSharedPreferences("premium_motd_badge", 0).getBoolean(serverId, true)), l0.o0.f26392e);
                            oVar2.i0(objM3);
                        }
                        t0Var = (l0.t0) objM3;
                        oVar2.s(z11);
                        x0.o oVarI2 = androidx.compose.foundation.layout.c.i(androidx.compose.foundation.layout.c.f1153a, 48, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
                        x0.f fVar5 = x0.b.F;
                        oVar2.W(693286680);
                        q1.h0 h0VarA4 = x.a1.a(x.i.f35174a, fVar5, oVar2);
                        oVar2.W(-1323940314);
                        i4 = oVar2.P;
                        l0.e1 e1VarO4 = oVar2.o();
                        t0.a aVarH4 = q1.v0.h(oVarI2);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar2);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarA4, hVar3, oVar2);
                        l0.p.V(e1VarO4, hVar, oVar2);
                        if (oVar2.O) {
                            l.c.r(i4, oVar2, i4, hVar5);
                        } else {
                            l.c.r(i4, oVar2, i4, hVar5);
                        }
                        l.c.v(oVar2, aVarH4, oVar2, 0, 2058660585);
                        strConcat = qf.c.f(R.string.c109p_motd_badge, "Show the ★ Premium line in the server list").concat(" ↻");
                        if (1.0f > 0.0d) {
                            throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                        }
                        a7.b(strConcat, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var)).f24016k, oVar2, 384, 0, 65528);
                        lVar = lVar4;
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, 12));
                        boolean zBooleanValue2 = ((Boolean) t0Var.getValue()).booleanValue();
                        oVar2.W(-1746271574);
                        zG4 = oVar2.g(t0Var) | oVar2.i(c10) | oVar2.g(gVar);
                        objM4 = oVar2.M();
                        if (zG4) {
                            z12 = false;
                            objM4 = new t5(0, c10, t0Var, gVar);
                            oVar2.i0(objM4);
                        } else {
                            z12 = false;
                            objM4 = new t5(0, c10, t0Var, gVar);
                            oVar2.i0(objM4);
                        }
                        oVar2.s(z12);
                        g6.c(zBooleanValue2, (kg.c) objM4, z8, t1.f0.A(lVar, "motd_badge_switch"), oVar2, 3072, 0);
                        l.c.w(oVar2, z12, true, z12, z12);
                        oVar2.s(z12);
                        z10 = z12;
                    } else {
                        lVar = lVar4;
                        oVar2.W(1725679953);
                        z10 = false;
                        g6.f(qf.c.f(R.string.c109p_motd_premium_note, "Premium: colors and no McHost line"), oVar2, 0);
                        oVar2.s(false);
                    }
                    l.c.w(oVar2, z10, true, z10, z10);
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.g(lVar, f10));
                }
                return vf.r.f34459a;
            case 2:
                x0.l lVar5 = x0.l.f35300a;
                l0.t0 t0Var4 = (l0.t0) this.f21079d;
                boolean z17 = this.f21077b;
                l0.t0 t0Var5 = (l0.t0) this.f21080e;
                boolean z18 = this.f21078c;
                kg.a aVar = (kg.a) this.f21081f;
                l0.t0 t0Var6 = (l0.t0) this.C;
                x.t SettingsSection2 = (x.t) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                l0.o0 o0Var2 = l0.k.f26310a;
                kotlin.jvm.internal.m.f(SettingsSection2, "$this$SettingsSection");
                if ((iIntValue3 & 17) != 16 || !oVar3.E()) {
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI3 = context2.getString(R.string.rd_difficulty_now);
                        } catch (Throwable th3) {
                            objI3 = n5.i(th3);
                        }
                        if (objI3 instanceof vf.h) {
                            objI3 = null;
                        }
                        str2 = (String) objI3;
                        if (str2 == null) {
                            str2 = "Difficulty · applies right away";
                        }
                    } else {
                        str2 = "Difficulty · applies right away";
                    }
                    g6.i(str2, oVar3, 0);
                    List list = g6.f26972a;
                    ArrayList arrayList = new ArrayList(wf.n.T(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(lf.x.N0((String) it.next()));
                    }
                    int iIndexOf = g6.f26972a.indexOf((String) t0Var4.getValue());
                    int i12 = iIndexOf < 0 ? 0 : iIndexOf;
                    oVar3.W(5004770);
                    boolean zG5 = oVar3.g(t0Var4);
                    Object objM7 = oVar3.M();
                    if (zG5 || objM7 == o0Var2) {
                        objM7 = new g2(t0Var4, 11);
                        oVar3.i0(objM7);
                    }
                    oVar3.s(false);
                    float f11 = 16;
                    boolean z19 = !z17;
                    of.l.d(arrayList, i12, (kg.c) objM7, androidx.compose.foundation.layout.a.l(lVar5, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), z19, oVar3, 3072);
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI2 = context3.getString(R.string.rd_gamemode_restart);
                        } catch (Throwable th4) {
                            objI2 = n5.i(th4);
                        }
                        str3 = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str3 == null) {
                            str3 = "Game mode of new players ↻";
                        }
                    } else {
                        str3 = "Game mode of new players ↻";
                    }
                    g6.i(str3, oVar3, 0);
                    List list2 = g6.f26973b;
                    ArrayList arrayList2 = new ArrayList(wf.n.T(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(lf.x.N0((String) it2.next()));
                    }
                    int iIndexOf2 = g6.f26973b.indexOf((String) t0Var5.getValue());
                    int i13 = iIndexOf2 < 0 ? 0 : iIndexOf2;
                    oVar3.W(5004770);
                    boolean zG6 = oVar3.g(t0Var5);
                    Object objM8 = oVar3.M();
                    if (zG6 || objM8 == o0Var2) {
                        objM8 = new g2(t0Var5, 12);
                        oVar3.i0(objM8);
                    }
                    oVar3.s(false);
                    of.l.d(arrayList2, i13, (kg.c) objM8, androidx.compose.foundation.layout.a.l(lVar5, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), z19, oVar3, 3072);
                    we.c.c(oVar3, androidx.compose.foundation.layout.c.g(lVar5, 8));
                    of.l.i(qf.c.f(R.string.t_af987dca8c, "Hardcore").concat(" ↻"), null, qf.c.f(R.string.rd_hardcore_hint, "One life, hardest difficulty"), null, false, t0.f.b(oVar3, 1460197706, new v5(z18, t0Var6, z17)), oVar3, 196608, 26);
                    if (z18 || aVar == null) {
                        oVar3.W(-397915657);
                        oVar3.s(false);
                    } else {
                        oVar3.W(-12844018);
                        lf.x.n0(qf.c.f(R.string.c109p_lock_hardcore, "A real challenge with friends: the hardest difficulty and only one life."), aVar, androidx.compose.foundation.layout.a.n(lVar5, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f11, 4, 2), oVar3, 384, 0);
                        oVar3.s(false);
                    }
                    break;
                } else {
                    oVar3.Q();
                }
                return vf.r.f34459a;
            case 3:
                boolean z20 = this.f21077b;
                boolean z21 = this.f21078c;
                kg.a aVar2 = (kg.a) this.f21079d;
                s.c0 c0Var = (s.c0) this.f21080e;
                s.d0 d0Var = (s.d0) this.f21081f;
                t0.a aVar3 = (t0.a) this.C;
                x.t WizardEngineCard = (x.t) obj;
                l0.o oVar4 = (l0.o) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(WizardEngineCard, "$this$WizardEngineCard");
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= oVar4.g(WizardEngineCard) ? 4 : 2;
                }
                if ((iIntValue4 & 19) == 18 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    x6.x(qf.c.f(R.string.pur_title, "Purpur server"), qf.c.f(R.string.pur_desc, "Paper with extra settings and gameplay options."), ii.q(), z20, z21, true, false, qf.c.f(R.string.rd_advanced, "Advanced"), "software_purpur", Integer.valueOf(R.drawable.engine_purpur), null, aVar2, oVar4, 100859904, 0, 1088);
                    androidx.compose.animation.a.b(WizardEngineCard, z20, null, c0Var, d0Var, null, t0.f.b(oVar4, 2007921187, new kf.o(aVar3, 6)), oVar4, (iIntValue4 & 14) | 1572864, 18);
                }
                return vf.r.f34459a;
            default:
                boolean z22 = this.f21077b;
                boolean z23 = this.f21078c;
                kg.c cVar3 = (kg.c) this.f21081f;
                s.c0 c0Var2 = (s.c0) this.f21079d;
                s.d0 d0Var2 = (s.d0) this.f21080e;
                t0.a aVar4 = (t0.a) this.C;
                x.t WizardEngineCard2 = (x.t) obj;
                l0.o oVar5 = (l0.o) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(WizardEngineCard2, "$this$WizardEngineCard");
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= oVar5.g(WizardEngineCard2) ? 4 : 2;
                }
                if ((iIntValue5 & 19) == 18 && oVar5.E()) {
                    oVar5.Q();
                } else {
                    String strF3 = qf.c.f(R.string.t_c70f2bb9b3, "Paper server");
                    String strF4 = qf.c.f(R.string.uh_paper_desc, "The best choice for playing with friends. Supports plugins, and Java and Bedrock players can play together.");
                    h1.f fVarI = cf.c1.i();
                    String strF5 = qf.c.f(R.string.uh_tag_recommended, "Recommended");
                    Integer numValueOf = Integer.valueOf(R.drawable.engine_paper);
                    oVar5.W(5004770);
                    boolean zG7 = oVar5.g(cVar3);
                    Object objM9 = oVar5.M();
                    if (zG7 || objM9 == l0.k.f26310a) {
                        objM9 = new bf.b0(cVar3, 15);
                        oVar5.i0(objM9);
                    }
                    oVar5.s(false);
                    x6.x(strF3, strF4, fVarI, z22, z23, true, false, strF5, null, numValueOf, null, (kg.a) objM9, oVar5, 196608, 0, 1344);
                    androidx.compose.animation.a.b(WizardEngineCard2, z22, null, c0Var2, d0Var2, null, t0.f.b(oVar5, 1157905740, new kf.o(aVar4, 5)), oVar5, (iIntValue5 & 14) | 1572864, 18);
                }
                return vf.r.f34459a;
        }
    }

    public /* synthetic */ q(l0.t0 t0Var, boolean z2, l0.t0 t0Var2, boolean z8, Object obj, Object obj2, int i4) {
        this.f21076a = i4;
        this.f21079d = t0Var;
        this.f21077b = z2;
        this.f21080e = t0Var2;
        this.f21078c = z8;
        this.f21081f = obj;
        this.C = obj2;
    }

    public /* synthetic */ q(boolean z2, q1 q1Var, l lVar, kg.c cVar, boolean z8, kg.c cVar2) {
        this.f21076a = 0;
        this.f21077b = z2;
        this.f21079d = q1Var;
        this.f21080e = lVar;
        this.f21081f = cVar;
        this.f21078c = z8;
        this.C = cVar2;
    }

    public /* synthetic */ q(boolean z2, boolean z8, kg.c cVar, s.c0 c0Var, s.d0 d0Var, t0.a aVar) {
        this.f21076a = 4;
        this.f21077b = z2;
        this.f21078c = z8;
        this.f21081f = cVar;
        this.f21079d = c0Var;
        this.f21080e = d0Var;
        this.C = aVar;
    }
}
