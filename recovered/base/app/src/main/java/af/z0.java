package af;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import androidx.compose.foundation.layout.FillElement;
import cf.ae;
import cf.n5;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;
import j0.i4;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import lf.x6;
import lf.z4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z0 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f953e;

    public /* synthetic */ z0(Double d10, l0.t0 t0Var, Double d11, l0.t0 t0Var2) {
        this.f949a = 0;
        this.f952d = d10;
        this.f950b = t0Var;
        this.f953e = d11;
        this.f951c = t0Var2;
    }

    private final Object b(Object obj, Object obj2) throws Throwable {
        Integer num;
        x0.l lVar;
        s1.h hVar;
        s1.h hVar2;
        boolean z2;
        s1.h hVar3;
        s1.i iVar;
        l0.t0 t0Var;
        boolean z8;
        ze.l lVar2 = (ze.l) this.f952d;
        l0.t0 t0Var2 = (l0.t0) this.f950b;
        l0.t0 t0Var3 = (l0.t0) this.f951c;
        l0.t0 t0Var4 = (l0.t0) this.f953e;
        l0.o oVar = (l0.o) obj;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            x0.l lVar3 = x0.l.f35300a;
            x0.o oVarO = kb.a2.o(androidx.compose.foundation.layout.c.i(lVar3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 430, 1), kb.a2.l(oVar));
            x.d dVar = x.i.f35174a;
            x.f fVar = new x.f(12);
            oVar.W(-483455358);
            q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar);
            oVar.W(-1323940314);
            int i4 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar2 = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarO);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar2);
            } else {
                oVar.l0();
            }
            s1.h hVar4 = s1.j.f31847f;
            l0.p.V(h0VarA, hVar4, oVar);
            s1.h hVar5 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar5, oVar);
            s1.h hVar6 = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                l.c.r(i4, oVar, i4, hVar6);
            }
            l.c.v(oVar, aVarH, oVar, 0, 2058660585);
            ze.c.c(lVar2.f37352f, oVar, 0);
            if (((String) t0Var3.getValue()).length() > 0) {
                oVar.W(-1698775345);
                lVar = lVar3;
                hVar3 = hVar6;
                num = 0;
                z2 = false;
                hVar = hVar5;
                iVar = iVar2;
                hVar2 = hVar4;
                a7.b((String) t0Var3.getValue(), null, of.k.j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
                oVar = oVar;
            } else {
                num = 0;
                lVar = lVar3;
                hVar = hVar5;
                hVar2 = hVar4;
                z2 = false;
                hVar3 = hVar6;
                iVar = iVar2;
                oVar.W(-1122390662);
            }
            oVar.s(z2);
            l0.o oVar2 = oVar;
            a7.b(qf.c.f(R.string.t_3b3de89fcb, "Technical details are sent to McHost, linked to your account, and kept for 30 days."), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 0, 0, 131070);
            a7.b(qf.c.f(R.string.t_b80358e454, "No world files or chat are attached."), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 384, 0, 131066);
            l0.o oVar3 = oVar2;
            int length = lVar2.f37354h.length();
            l0.o0 o0Var = l0.k.f26310a;
            if (length > 0 && lVar2.j == 0 && wf.l.W(new String[]{"LOCAL", "FAILED"}).contains(lVar2.f37355i)) {
                oVar3.W(-1698761354);
                x0.f fVar2 = x0.b.F;
                oVar3.W(693286680);
                q1.h0 h0VarA2 = x.a1.a(x.i.f35174a, fVar2, oVar3);
                oVar3.W(-1323940314);
                int i10 = oVar3.P;
                l0.e1 e1VarO2 = oVar3.o();
                t0.a aVarH2 = q1.v0.h(lVar);
                oVar3.Z();
                if (oVar3.O) {
                    oVar3.n(iVar);
                } else {
                    oVar3.l0();
                }
                l0.p.V(h0VarA2, hVar2, oVar3);
                l0.p.V(e1VarO2, hVar, oVar3);
                if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i10))) {
                    l.c.r(i10, oVar3, i10, hVar3);
                }
                l.c.v(oVar3, aVarH2, oVar3, num, 2058660585);
                boolean zBooleanValue = ((Boolean) t0Var4.getValue()).booleanValue();
                oVar3.W(5004770);
                t0Var = t0Var4;
                boolean zG = oVar3.g(t0Var);
                Object objM = oVar3.M();
                if (zG || objM == o0Var) {
                    objM = new lf.g2(t0Var, 24);
                    oVar3.i0(objM);
                }
                oVar3.s(z2);
                of.f0.b(zBooleanValue, (kg.c) objM, null, false, null, null, oVar3, 0, 60);
                a7.b(qf.c.f(R.string.t_5a691a617a, "Attach filtered stack frames (7 days)"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 0, 0, 131070);
                oVar3 = oVar3;
                z8 = true;
                l.c.w(oVar3, z2, true, z2, z2);
                oVar3.s(z2);
            } else {
                t0Var = t0Var4;
                z8 = true;
                oVar3.W(-1121765702);
                oVar3.s(z2);
            }
            oVar3.W(5004770);
            boolean zG2 = oVar3.g(t0Var2);
            Object objM2 = oVar3.M();
            if (zG2 || objM2 == o0Var) {
                objM2 = new z4(t0Var2, 29);
                oVar3.i0(objM2);
            }
            oVar3.s(z2);
            boolean z10 = z8;
            of.f0.o((kg.a) objM2, null, false, null, null, null, null, t0.f.b(oVar3, 223428645, new ef.b1(t0Var2, 13)), oVar3, 805306368, 510);
            boolean zBooleanValue2 = ((Boolean) t0Var2.getValue()).booleanValue();
            f2.t tVar = f2.i.f21543c;
            if (zBooleanValue2) {
                oVar3.W(-1698746097);
                l0.o oVar4 = oVar3;
                a7.b(ze.u.j(lVar2, ((Boolean) t0Var.getValue()).booleanValue()), null, 0L, 0L, null, tVar, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar4, 0, 0, 65470);
                oVar3 = oVar4;
            } else {
                oVar3.W(-1121422470);
            }
            oVar3.s(z2);
            if (((Boolean) t0Var.getValue()).booleanValue()) {
                oVar3.W(-1698742078);
                l0.o oVar5 = oVar3;
                a7.b(lVar2.f37354h, null, 0L, 0L, null, tVar, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar5, 0, 0, 65470);
                oVar3 = oVar5;
            } else {
                oVar3.W(-1121310374);
            }
            oVar3.s(z2);
            l.c.w(oVar3, z2, z10, z2, z2);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:163:0x0580  */
    /* JADX WARN: Code duplicated, block: B:177:0x059f  */
    /* JADX WARN: Code duplicated, block: B:204:0x0659  */
    /* JADX WARN: Code duplicated, block: B:282:0x08bc  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        String str;
        Object objI;
        String str2;
        Object objI2;
        String str3;
        Object objI3;
        Object objI4;
        boolean z2;
        int i4 = 26;
        final int i10 = 1;
        final int i11 = 0;
        int i12 = 2;
        int i13 = 3;
        switch (this.f949a) {
            case 0:
                Double d10 = (Double) this.f952d;
                l0.t0 t0Var = (l0.t0) this.f950b;
                Double d11 = (Double) this.f953e;
                l0.t0 t0Var2 = (l0.t0) this.f951c;
                l0.o oVar = (l0.o) obj;
                int iIntValue = ((Integer) obj2).intValue();
                l0.o0 o0Var = l0.k.f26310a;
                if ((iIntValue & 3) != 2 || !oVar.E()) {
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(12);
                    oVar.W(-483455358);
                    x0.l lVar = x0.l.f35300a;
                    q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar);
                    oVar.W(-1323940314);
                    int i14 = oVar.P;
                    l0.e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(lVar);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i14))) {
                        l.c.r(i14, oVar, i14, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.t_e04d12d194);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        str = (String) (objI instanceof vf.h ? null : objI);
                        if (str == null) {
                            str = "Move the map to an Overworld location.";
                        }
                    } else {
                        str = "Move the map to an Overworld location.";
                    }
                    a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
                    String str4 = (String) t0Var.getValue();
                    boolean z8 = !sg.k.s0((String) t0Var.getValue()) && d10 == null;
                    FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                    oVar.W(5004770);
                    boolean zG = oVar.g(t0Var);
                    Object objM = oVar.M();
                    if (zG || objM == o0Var) {
                        objM = new z(t0Var, 2);
                        oVar.i0(objM);
                    }
                    oVar.s(false);
                    i4.a(str4, (kg.c) objM, fillElement, false, null, c.f464r, null, null, null, null, null, z8, null, null, null, true, 0, 0, null, null, null, oVar, 1573248, 12582912, 8249272);
                    String str5 = (String) t0Var2.getValue();
                    boolean z10 = !sg.k.s0((String) t0Var2.getValue()) && d11 == null;
                    oVar.W(5004770);
                    boolean zG2 = oVar.g(t0Var2);
                    Object objM2 = oVar.M();
                    if (zG2 || objM2 == o0Var) {
                        objM2 = new z(t0Var2, 3);
                        oVar.i0(objM2);
                    }
                    oVar.s(false);
                    i4.a(str5, (kg.c) objM2, fillElement, false, null, c.f465s, null, null, null, null, null, z10, null, null, null, true, 0, 0, null, null, null, oVar, 1573248, 12582912, 8249272);
                    l.c.w(oVar, false, true, false, false);
                    break;
                } else {
                    oVar.Q();
                }
                return vf.r.f34459a;
            case 1:
                bf.l0 l0Var = (bf.l0) this.f952d;
                l0.t0 t0Var3 = (l0.t0) this.f950b;
                l0.t0 t0Var4 = (l0.t0) this.f951c;
                l0.h2 h2Var = (l0.h2) this.f953e;
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    oVar2.W(-1746271574);
                    boolean zI = oVar2.i(l0Var);
                    Object objM3 = oVar2.M();
                    if (zI || objM3 == l0.k.f26310a) {
                        objM3 = new bf.w(l0Var, t0Var3, t0Var4, 1);
                        oVar2.i0(objM3);
                    }
                    oVar2.s(false);
                    of.f0.o((kg.a) objM3, null, !((Boolean) h2Var.getValue()).booleanValue(), null, null, null, null, bf.a.f2301a, oVar2, 805306368, 506);
                }
                return vf.r.f34459a;
            case 2:
                bf.g3 g3Var = (bf.g3) this.f952d;
                bf.p3 p3Var = (bf.p3) this.f953e;
                l0.t0 t0Var5 = (l0.t0) this.f950b;
                l0.t0 t0Var6 = (l0.t0) this.f951c;
                Set permissions = (Set) obj;
                Integer num = (Integer) obj2;
                kotlin.jvm.internal.m.f(permissions, "permissions");
                if (g3Var != null) {
                    String str6 = g3Var.f2455a;
                    bf.c1 c1Var = (bf.c1) t0Var5.getValue();
                    if (c1Var == null) {
                        p3Var.b(new l3(permissions, p3Var, str6, num, null, 2));
                    } else {
                        p3Var.b(new l3(p3Var, str6, c1Var.f2363a, permissions, null, 3));
                    }
                }
                t0Var6.setValue(Boolean.FALSE);
                t0Var5.setValue(null);
                break;
            case 3:
                ((Integer) obj2).getClass();
                kf.h0.z((xe.l) this.f952d, (xe.l) this.f953e, (List) this.f950b, (kg.c) this.f951c, (l0.o) obj, l0.p.X(1));
                break;
            case 4:
                r4.a0 a0Var = (r4.a0) this.f952d;
                final jf.i iVar2 = (jf.i) this.f953e;
                gf.l2 l2Var = (gf.l2) this.f951c;
                l0.t0 t0Var7 = (l0.t0) this.f950b;
                l0.o oVar3 = (l0.o) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                l0.o0 o0Var2 = l0.k.f26310a;
                if ((iIntValue2 & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    String str7 = kf.q0.f26040d.f26048a;
                    oVar3.W(5004770);
                    boolean zG3 = oVar3.g(iVar2);
                    Object objM4 = oVar3.M();
                    if (zG3 || objM4 == o0Var2) {
                        objM4 = new kg.c() { // from class: kf.c0
                            @Override // kg.c
                            public final Object invoke(Object obj3) {
                                s.l NavHost = (s.l) obj3;
                                switch (i11) {
                                    case 0:
                                        kotlin.jvm.internal.m.f(NavHost, "$this$NavHost");
                                        return s.x.b(t.c.p(iVar2.a(280), 0, null, 6), 2);
                                    default:
                                        kotlin.jvm.internal.m.f(NavHost, "$this$NavHost");
                                        return s.x.c(t.c.p(iVar2.a(140), 0, null, 6), 2);
                                }
                            }
                        };
                        oVar3.i0(objM4);
                    }
                    kg.c cVar = (kg.c) objM4;
                    oVar3.s(false);
                    oVar3.W(5004770);
                    boolean zG4 = oVar3.g(iVar2);
                    Object objM5 = oVar3.M();
                    if (zG4 || objM5 == o0Var2) {
                        objM5 = new kg.c() { // from class: kf.c0
                            @Override // kg.c
                            public final Object invoke(Object obj3) {
                                s.l NavHost = (s.l) obj3;
                                switch (i10) {
                                    case 0:
                                        kotlin.jvm.internal.m.f(NavHost, "$this$NavHost");
                                        return s.x.b(t.c.p(iVar2.a(280), 0, null, 6), 2);
                                    default:
                                        kotlin.jvm.internal.m.f(NavHost, "$this$NavHost");
                                        return s.x.c(t.c.p(iVar2.a(140), 0, null, 6), 2);
                                }
                            }
                        };
                        oVar3.i0(objM5);
                    }
                    kg.c cVar2 = (kg.c) objM5;
                    oVar3.s(false);
                    oVar3.W(-1746271574);
                    boolean zI2 = oVar3.i(a0Var) | oVar3.i(l2Var);
                    Object objM6 = oVar3.M();
                    if (zI2 || objM6 == o0Var2) {
                        objM6 = new h0(5, (Object) a0Var, (Object) l2Var, (Object) t0Var7);
                        oVar3.i0(objM6);
                    }
                    oVar3.s(false);
                    cf.v.c(a0Var, str7, cVar, cVar2, (kg.c) objM6, oVar3, 0);
                }
                return vf.r.f34459a;
            case 5:
                Context context2 = (Context) this.f952d;
                l0.t0 t0Var8 = (l0.t0) this.f950b;
                l0.t0 t0Var9 = (l0.t0) this.f951c;
                l0.t0 t0Var10 = (l0.t0) this.f953e;
                l0.o oVar4 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar4.E()) {
                    x.d dVar2 = x.i.f35174a;
                    x.f fVar2 = new x.f(12);
                    oVar4.W(-483455358);
                    x0.l lVar2 = x0.l.f35300a;
                    q1.h0 h0VarA2 = x.s.a(fVar2, x0.b.H, oVar4);
                    oVar4.W(-1323940314);
                    int i15 = oVar4.P;
                    l0.e1 e1VarO2 = oVar4.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar3 = s1.j.f31843b;
                    t0.a aVarH2 = q1.v0.h(lVar2);
                    oVar4.Z();
                    if (oVar4.O) {
                        oVar4.n(iVar3);
                    } else {
                        oVar4.l0();
                    }
                    l0.p.V(h0VarA2, s1.j.f31847f, oVar4);
                    l0.p.V(e1VarO2, s1.j.f31846e, oVar4);
                    s1.h hVar2 = s1.j.f31848g;
                    if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i15))) {
                        l.c.r(i15, oVar4, i15, hVar2);
                    }
                    l.c.s(0, aVarH2, new l0.r1(oVar4), oVar4, 2058660585);
                    if (((Boolean) t0Var8.getValue()).booleanValue()) {
                        Context context3 = qf.c.f30553c;
                        if (context3 != null) {
                            try {
                                objI4 = context3.getString(R.string.eula_dialog_accepted);
                            } catch (Throwable th3) {
                                objI4 = n5.i(th3);
                            }
                            if (objI4 instanceof vf.h) {
                                objI4 = null;
                            }
                            str2 = (String) objI4;
                            if (str2 == null) {
                                str2 = "You accepted the Minecraft EULA in McHost. New servers get it confirmed automatically, so you won't be asked again.";
                            }
                        } else {
                            str2 = "You accepted the Minecraft EULA in McHost. New servers get it confirmed automatically, so you won't be asked again.";
                        }
                    } else {
                        Context context4 = qf.c.f30553c;
                        if (context4 != null) {
                            try {
                                objI2 = context4.getString(R.string.eula_info_not_accepted);
                            } catch (Throwable th4) {
                                objI2 = n5.i(th4);
                            }
                            if (objI2 instanceof vf.h) {
                                objI2 = null;
                            }
                            str2 = (String) objI2;
                            if (str2 == null) {
                                str2 = "You haven't accepted the Minecraft EULA in McHost yet. McHost asks for it when you create or start a server.";
                            }
                        } else {
                            str2 = "You haven't accepted the Minecraft EULA in McHost yet. McHost asks for it when you create or start a server.";
                        }
                    }
                    String str8 = str2;
                    long j = of.k.f28743u;
                    a7.b(str8, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 384, 0, 131066);
                    if (((Boolean) t0Var8.getValue()).booleanValue()) {
                        oVar4.W(-1260857183);
                        oVar4.W(-1224400529);
                        boolean zI3 = oVar4.i(context2);
                        Object objM7 = oVar4.M();
                        if (zI3 || objM7 == l0.k.f26310a) {
                            objM7 = new j0((Object) context2, t0Var8, t0Var9, t0Var10, 8);
                            oVar4.i0(objM7);
                        }
                        oVar4.s(false);
                        of.f0.o((kg.a) objM7, null, false, null, null, null, null, kf.i0.C, oVar4, 805306368, 510);
                        oVar4.s(false);
                    } else {
                        oVar4.W(-431635406);
                        oVar4.s(false);
                    }
                    if (((Boolean) t0Var8.getValue()).booleanValue()) {
                        oVar4.W(-1260848540);
                        Context context5 = qf.c.f30553c;
                        if (context5 != null) {
                            try {
                                objI3 = context5.getString(R.string.eula_info_withdrawn);
                            } catch (Throwable th5) {
                                objI3 = n5.i(th5);
                            }
                            str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                            if (str3 == null) {
                                str3 = "After you withdraw it, servers won't start until you accept the Minecraft EULA again. Worlds and files stay untouched.";
                            }
                        } else {
                            str3 = "After you withdraw it, servers won't start until you accept the Minecraft EULA again. Worlds and files stay untouched.";
                        }
                        a7.b(str3, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 384, 0, 131066);
                    } else {
                        oVar4.W(-431426094);
                    }
                    oVar4.s(false);
                    l.c.w(oVar4, false, true, false, false);
                    break;
                } else {
                    oVar4.Q();
                }
                return vf.r.f34459a;
            case 6:
                ((Integer) obj2).getClass();
                lf.x.e((String) this.f952d, (File) this.f953e, (File) this.f950b, (kg.c) this.f951c, (l0.o) obj, l0.p.X(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                lf.u2.S((String) this.f952d, (String) this.f953e, (List) this.f950b, (kg.c) this.f951c, (l0.o) obj, l0.p.X(385));
                break;
            case 8:
                String str9 = (String) this.f952d;
                l0.t0 t0Var11 = (l0.t0) this.f950b;
                l0.t0 t0Var12 = (l0.t0) this.f951c;
                l0.t0 t0Var13 = (l0.t0) this.f953e;
                l0.o oVar5 = (l0.o) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                l0.o0 o0Var3 = l0.k.f26310a;
                if ((iIntValue3 & 3) == 2 && oVar5.E()) {
                    oVar5.Q();
                } else if (str9 != null) {
                    oVar5.W(-477494693);
                    x0.o oVarI = androidx.compose.foundation.layout.c.i(androidx.compose.foundation.layout.c.f1153a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 440, 1);
                    oVar5.W(5004770);
                    Object objM8 = oVar5.M();
                    if (objM8 == o0Var3) {
                        objM8 = new lf.g2(t0Var11, i13);
                        oVar5.i0(objM8);
                    }
                    oVar5.s(false);
                    n5.a(oVarI, null, null, false, null, null, null, false, (kg.c) objM8, oVar5, 100663302, 254);
                    oVar5.s(false);
                } else {
                    oVar5.W(-477485233);
                    x0.o oVarA = t1.f0.A(androidx.compose.foundation.layout.c.i(androidx.compose.foundation.layout.c.f1153a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 440, 1), "oss_list");
                    x.d dVar3 = x.i.f35174a;
                    x.f fVarE = x8.b.e(2, oVar5, -1633490746);
                    Object objM9 = oVar5.M();
                    if (objM9 == o0Var3) {
                        objM9 = new hf.d(t0Var12, t0Var13, i13);
                        oVar5.i0(objM9);
                    }
                    oVar5.s(false);
                    n5.a(oVarA, null, null, false, fVarE, null, null, false, (kg.c) objM9, oVar5, 100687878, 238);
                    oVar5.s(false);
                }
                return vf.r.f34459a;
            case 9:
                a2.g gVar = (a2.g) this.f952d;
                String str10 = (String) this.f953e;
                a2.b0 b0Var = (a2.b0) this.f950b;
                Context context6 = (Context) this.f951c;
                l0.o oVar6 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar6.E()) {
                    oVar6.Q();
                } else if (gVar.a(0, gVar.f79a.length(), "URL").isEmpty()) {
                    oVar6.W(-993348863);
                    a7.b(str10, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar6, 0, 0, 65534);
                    oVar6.s(false);
                } else {
                    oVar6.W(-993347311);
                    oVar6.W(-1633490746);
                    boolean zG5 = oVar6.g(gVar) | oVar6.i(context6);
                    Object objM10 = oVar6.M();
                    if (zG5 || objM10 == l0.k.f26310a) {
                        objM10 = new t2(i4, gVar, context6);
                        oVar6.i0(objM10);
                    }
                    oVar6.s(false);
                    d0.z0.d(gVar, null, b0Var, false, 0, 0, null, (kg.c) objM10, oVar6, 0);
                    oVar6.s(false);
                }
                return vf.r.f34459a;
            case 10:
                ae aeVar = (ae) this.f952d;
                kg.a aVar = (kg.a) this.f953e;
                gf.u uVar = (gf.u) this.f951c;
                l0.t0 t0Var14 = (l0.t0) this.f950b;
                l0.o oVar7 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar7.E()) {
                    oVar7.Q();
                } else {
                    List list = ((gf.m) t0Var14.getValue()).f22641m;
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z2 = false;
                            } else if (kotlin.jvm.internal.m.a(((we.b) it.next()).f34972b, aeVar.f3231a.f3799a)) {
                                z2 = true;
                            }
                        }
                    } else {
                        z2 = false;
                    }
                    boolean z11 = (aeVar.f3235e == null || ((gf.m) t0Var14.getValue()).f22639k || z2) ? false : true;
                    oVar7.W(-1746271574);
                    boolean zG6 = oVar7.g(aVar) | oVar7.i(uVar) | oVar7.i(aeVar);
                    Object objM11 = oVar7.M();
                    if (zG6 || objM11 == l0.k.f26310a) {
                        objM11 = new r0(i4, aVar, uVar, aeVar);
                        oVar7.i0(objM11);
                    }
                    oVar7.s(false);
                    of.f0.a((kg.a) objM11, null, z11, null, null, null, null, t0.f.b(oVar7, 852685565, new bf.u2(i12, z2)), oVar7, 805306368, 506);
                }
                return vf.r.f34459a;
            case 11:
                kg.a aVar2 = (kg.a) this.f952d;
                gf.u uVar2 = (gf.u) this.f953e;
                cf.i0 i0Var = (cf.i0) this.f951c;
                l0.t0 t0Var15 = (l0.t0) this.f950b;
                l0.o oVar8 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar8.E()) {
                    oVar8.Q();
                } else {
                    oVar8.W(-1224400529);
                    boolean zG7 = oVar8.g(aVar2) | oVar8.i(uVar2) | oVar8.g(i0Var);
                    Object objM12 = oVar8.M();
                    if (zG7 || objM12 == l0.k.f26310a) {
                        j0 j0Var = new j0(aVar2, uVar2, (Object) i0Var, t0Var15, 11);
                        oVar8.i0(j0Var);
                        objM12 = j0Var;
                    }
                    oVar8.s(false);
                    of.f0.o((kg.a) objM12, null, false, null, null, null, null, lf.q.J0, oVar8, 805306368, 510);
                }
                return vf.r.f34459a;
            case 12:
                kg.a aVar3 = (kg.a) this.f952d;
                gf.u uVar3 = (gf.u) this.f953e;
                we.b bVar = (we.b) this.f951c;
                l0.t0 t0Var16 = (l0.t0) this.f950b;
                l0.o oVar9 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar9.E()) {
                    oVar9.Q();
                } else {
                    oVar9.W(-1224400529);
                    boolean zG8 = oVar9.g(aVar3) | oVar9.i(uVar3) | oVar9.g(bVar);
                    Object objM13 = oVar9.M();
                    if (zG8 || objM13 == l0.k.f26310a) {
                        j0 j0Var2 = new j0(aVar3, uVar3, (Object) bVar, t0Var16, 12);
                        oVar9.i0(j0Var2);
                        objM13 = j0Var2;
                    }
                    oVar9.s(false);
                    of.f0.o((kg.a) objM13, null, false, null, null, null, null, lf.q.M0, oVar9, 805306368, 510);
                }
                return vf.r.f34459a;
            case 13:
                gf.l2 l2Var2 = (gf.l2) this.f952d;
                xe.g gVar2 = (xe.g) this.f953e;
                l0.t0 t0Var17 = (l0.t0) this.f950b;
                l0.t0 t0Var18 = (l0.t0) this.f951c;
                l0.o oVar10 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar10.E()) {
                    oVar10.Q();
                } else {
                    boolean zA = kotlin.jvm.internal.m.a(sg.k.V0((String) t0Var17.getValue()).toString(), "DELETE");
                    x.u0 u0Var = j0.n0.f24398a;
                    j0.m0 m0VarA = j0.n0.a(of.k.f28748z, 0L, 0L, 0L, oVar10, 14);
                    d1.m0 m0VarA2 = of.h0.a(10);
                    oVar10.W(-1224400529);
                    boolean zI4 = oVar10.i(l2Var2) | oVar10.g(gVar2);
                    Object objM14 = oVar10.M();
                    if (zI4 || objM14 == l0.k.f26310a) {
                        j0 j0Var3 = new j0((Object) l2Var2, (Object) gVar2, t0Var18, t0Var17, 13);
                        oVar10.i0(j0Var3);
                        objM14 = j0Var3;
                    }
                    oVar10.s(false);
                    of.f0.a((kg.a) objM14, null, zA, m0VarA2, m0VarA, null, null, lf.q.f27421w1, oVar10, 805306368, 482);
                }
                return vf.r.f34459a;
            case 14:
                ((Integer) obj2).getClass();
                x6.h((String) this.f952d, (Uri) this.f953e, (gf.z) this.f950b, (kg.c) this.f951c, (l0.o) obj, l0.p.X(3073));
                break;
            case 15:
                return b(obj, obj2);
            default:
                ze.l lVar3 = (ze.l) this.f952d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.f953e;
                l0.t0 t0Var19 = (l0.t0) this.f950b;
                l0.t0 t0Var20 = (l0.t0) this.f951c;
                l0.o oVar11 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar11.E()) {
                    oVar11.Q();
                } else {
                    oVar11.W(-1224400529);
                    boolean zG9 = oVar11.g(lVar3) | oVar11.i(sharedPreferences);
                    Object objM15 = oVar11.M();
                    if (zG9 || objM15 == l0.k.f26310a) {
                        ze.d0 d0Var = new ze.d0(lVar3, sharedPreferences, t0Var19, t0Var20, 0);
                        oVar11.i0(d0Var);
                        objM15 = d0Var;
                    }
                    oVar11.s(false);
                    of.f0.o((kg.a) objM15, null, false, null, null, null, null, ze.c.f37254b, oVar11, 805306368, 510);
                }
                return vf.r.f34459a;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ z0(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        this.f949a = i4;
        this.f952d = obj;
        this.f953e = obj2;
        this.f950b = obj3;
        this.f951c = obj4;
    }

    public /* synthetic */ z0(Object obj, Object obj2, Object obj3, kg.c cVar, int i4, int i10) {
        this.f949a = i10;
        this.f952d = obj;
        this.f953e = obj2;
        this.f950b = obj3;
        this.f951c = cVar;
    }

    public /* synthetic */ z0(Object obj, Object obj2, Object obj3, l0.t0 t0Var, int i4) {
        this.f949a = i4;
        this.f952d = obj;
        this.f953e = obj2;
        this.f951c = obj3;
        this.f950b = t0Var;
    }

    public /* synthetic */ z0(Object obj, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, int i4) {
        this.f949a = i4;
        this.f952d = obj;
        this.f950b = t0Var;
        this.f951c = t0Var2;
        this.f953e = t0Var3;
    }

    public /* synthetic */ z0(ze.l lVar, l0.t0 t0Var, ze.u uVar, l0.t0 t0Var2, l0.t0 t0Var3) {
        this.f949a = 15;
        this.f952d = lVar;
        this.f950b = t0Var;
        this.f951c = t0Var2;
        this.f953e = t0Var3;
    }
}
