package lf;

import android.content.Context;
import android.content.SharedPreferences;
import cf.cc;
import cf.qj;
import cf.tc;
import cf.u8;
import cf.uc;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z0 implements kg.f {
    public final /* synthetic */ t1.r0 C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ uc f27803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gf.z f27804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gf.l f27806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kg.a f27807f;

    public /* synthetic */ z0(uc ucVar, gf.z zVar, l0.t0 t0Var, gf.l lVar, kg.a aVar, t1.r0 r0Var, int i4) {
        this.f27802a = i4;
        this.f27803b = ucVar;
        this.f27804c = zVar;
        this.f27805d = t0Var;
        this.f27806e = lVar;
        this.f27807f = aVar;
        this.C = r0Var;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:130:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:176:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:191:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:38:0x00da  */
    /* JADX WARN: Code duplicated, block: B:64:0x0193  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d7  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String strU;
        Object objI;
        String str;
        String str2;
        Object objI2;
        l0.o oVar;
        Object obj4;
        String str3;
        Object objI3;
        Object objI4;
        String str4;
        List list;
        String str5;
        Object objI5;
        tc tcVar;
        String strName;
        switch (this.f27802a) {
            case 0:
                uc ucVar = this.f27803b;
                gf.z zVar = this.f27804c;
                l0.t0 t0Var = this.f27805d;
                gf.l lVar = this.f27806e;
                kg.a aVar = this.f27807f;
                t1.r0 r0Var = this.C;
                y.c item = (y.c) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    j0.t1.c(null, null, null, null, null, t0.f.b(oVar2, -1483726250, new z0(ucVar, zVar, t0Var, lVar, aVar, r0Var, 1)), oVar2, 196608, 31);
                }
                break;
            default:
                uc ucVar2 = this.f27803b;
                gf.z zVar2 = this.f27804c;
                l0.t0 t0Var2 = this.f27805d;
                gf.l lVar2 = this.f27806e;
                kg.a aVar2 = this.f27807f;
                t1.r0 r0Var2 = this.C;
                x.t Card = (x.t) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                l0.o0 o0Var = l0.k.f26310a;
                kotlin.jvm.internal.m.f(Card, "$this$Card");
                if ((iIntValue2 & 17) == 16 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    x0.l lVar3 = x0.l.f35300a;
                    x0.o oVarJ = androidx.compose.foundation.layout.a.j(lVar3, 16);
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(10);
                    oVar3.W(-483455358);
                    q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar3);
                    oVar3.W(-1323940314);
                    int i4 = oVar3.P;
                    l0.e1 e1VarO = oVar3.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarJ);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar3);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar3);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar3, i4, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar3), oVar3, 2058660585);
                    if (ucVar2 == null || (tcVar = ucVar2.f5014b) == null || (strName = tcVar.name()) == null) {
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI = context.getString(R.string.t_0b25e5c3df);
                            } catch (Throwable th2) {
                                objI = cf.n5.i(th2);
                            }
                            if (objI instanceof vf.h) {
                                objI = null;
                            }
                            strU = (String) objI;
                            if (strU == null) {
                                strU = "Preparing installation";
                            }
                        } else {
                            strU = "Preparing installation";
                        }
                    } else {
                        strU = sg.r.U(strName, '_', ' ');
                    }
                    j0.a7.b(strU, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar3.l(j0.d7.f24060a)).f24014h, oVar3, 0, 0, 65534);
                    l0.o oVar4 = oVar3;
                    if ((ucVar2 != null ? ucVar2.f5014b : null) == tc.L) {
                        StringBuilder sb2 = new StringBuilder();
                        String str6 = ucVar2.f5017e;
                        if (str6 == null) {
                            str6 = "";
                        }
                        sb2.append(str6);
                        sb2.append(wf.m.s0(ucVar2.f5019g.values(), " ", null, null, null, 62));
                        if (sg.k.e0(sb2.toString(), "INSUFFICIENT_RAM", false)) {
                            oVar4.W(1427092265);
                            Context context2 = qf.c.f30553c;
                            if (context2 != null) {
                                try {
                                    objI5 = context2.getString(R.string.mp_too_weak);
                                } catch (Throwable th3) {
                                    objI5 = cf.n5.i(th3);
                                }
                                if (objI5 instanceof vf.h) {
                                    objI5 = null;
                                }
                                str5 = (String) objI5;
                                if (str5 == null) {
                                    str5 = "Your phone is too weak for this modpack.";
                                }
                            } else {
                                str5 = "Your phone is too weak for this modpack.";
                            }
                            j0.a7.b(str5, t1.f0.A(lVar3, "pack_too_weak"), ((j0.i1) oVar4.l(j0.k1.f24278a)).f24222w, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar4.l(j0.d7.f24060a)).f24015i, oVar4, 48, 0, 65528);
                            oVar4 = oVar4;
                            oVar4.s(false);
                        } else {
                            oVar4.W(1427350774);
                            oVar4.s(false);
                        }
                    } else {
                        oVar4.W(1427350774);
                        oVar4.s(false);
                    }
                    String str7 = ucVar2 != null ? ucVar2.f5017e : null;
                    if (str7 == null) {
                        oVar4.W(1427398885);
                    } else {
                        oVar4.W(1427398886);
                        l0.o oVar5 = oVar4;
                        j0.a7.b(str7, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar5, 0, 0, 131070);
                        oVar4 = oVar5;
                    }
                    oVar4.s(false);
                    cc ccVar = ((gf.j) t0Var2.getValue()).f22496h;
                    if (ccVar == null || ((list = ccVar.f3402f) != null && list.isEmpty())) {
                        ccVar = null;
                    } else {
                        Iterator it = list.iterator();
                        do {
                            if (!it.hasNext()) {
                                ccVar = null;
                            }
                        } while (((qj) it.next()).f4717a != u8.f4991a);
                    }
                    if (ccVar == null) {
                        oVar4.W(1427532650);
                    } else {
                        oVar4.W(1427532651);
                        x.l(ccVar.f3398b, ccVar.f3401e, null, null, false, false, oVar4, 28032, 32);
                    }
                    oVar4.s(false);
                    cc ccVar2 = ((gf.j) t0Var2.getValue()).f22496h;
                    if (ccVar2 == null || (str4 = ccVar2.f3406k) == null) {
                        str = null;
                    } else if (wf.m.e0(wf.l.W(new tc[]{tc.I, tc.L}), ucVar2 != null ? ucVar2.f5014b : null)) {
                        cc ccVar3 = ((gf.j) t0Var2.getValue()).f22496h;
                        kotlin.jvm.internal.m.c(ccVar3);
                        List list2 = ccVar3.f3402f;
                        if (list2 == null || !list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    str = null;
                                } else if (((qj) it2.next()).f4717a == u8.f4991a) {
                                    str = str4;
                                }
                            }
                        } else {
                            str = null;
                        }
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        oVar4.W(1427824174);
                        oVar4.s(false);
                    } else {
                        oVar4.W(1427824175);
                        Context context3 = qf.c.f30553c;
                        if (context3 != null) {
                            try {
                                objI2 = context3.getString(R.string.cf_failed_web);
                            } catch (Throwable th4) {
                                objI2 = cf.n5.i(th4);
                            }
                            if (objI2 instanceof vf.h) {
                                objI2 = null;
                            }
                            str2 = (String) objI2;
                            if (str2 == null) {
                                str2 = "This pack can't be installed automatically on the phone. You can open it on CurseForge.";
                            }
                        } else {
                            str2 = "This pack can't be installed automatically on the phone. You can open it on CurseForge.";
                        }
                        l0.o oVar6 = oVar4;
                        j0.a7.b(str2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar4.l(j0.d7.f24060a)).f24017l, oVar6, 0, 0, 65534);
                        oVar6.W(-1746271574);
                        boolean zI = oVar6.i(r0Var2) | oVar6.g(str);
                        Object objM = oVar6.M();
                        if (zI || objM == o0Var) {
                            objM = new b0(r0Var2, str, 2, false);
                            oVar6.i0(objM);
                        }
                        oVar6.s(false);
                        of.f0.o((kg.a) objM, null, false, null, null, null, null, q.O, oVar6, 805306368, 510);
                        oVar4 = oVar6;
                        oVar4.s(false);
                    }
                    tc tcVar2 = tc.H;
                    boolean z2 = true;
                    if (wf.m.e0(wf.l.W(new tc[]{tcVar2, tc.I, tc.J, tc.L, tc.K}), ucVar2 != null ? ucVar2.f5014b : null)) {
                        z2 = true;
                        oVar4.W(1429070158);
                        if ((ucVar2 != null ? ucVar2.f5014b : null) == tcVar2) {
                            oVar4.W(-1339372188);
                            Context ctx = (Context) oVar4.l(t1.n0.f32617b);
                            kotlin.jvm.internal.m.f(ctx, "ctx");
                            SharedPreferences sharedPreferences = ctx.getApplicationContext().getSharedPreferences("mchost_eula", 0);
                            kotlin.jvm.internal.m.e(sharedPreferences, "getSharedPreferences(...)");
                            if (sharedPreferences.getBoolean("accepted", false)) {
                                obj4 = null;
                                if (kotlin.jvm.internal.m.a(sharedPreferences.getString("version", null), "2026-10")) {
                                    Context context4 = qf.c.f30553c;
                                    if (context4 != null) {
                                        try {
                                            objI4 = context4.getString(R.string.eula_install_ready);
                                        } catch (Throwable th5) {
                                            objI4 = cf.n5.i(th5);
                                        }
                                        if (objI4 instanceof vf.h) {
                                            objI4 = null;
                                        }
                                        str3 = (String) objI4;
                                        if (str3 == null) {
                                            str3 = "Installation verified. Ready to start.";
                                        }
                                    } else {
                                        str3 = "Installation verified. Ready to start.";
                                    }
                                }
                                l0.o oVar7 = oVar4;
                                j0.a7.b(str3, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar7, 0, 0, 131070);
                                oVar4 = oVar7;
                            } else {
                                obj4 = null;
                            }
                            Context context5 = qf.c.f30553c;
                            if (context5 != null) {
                                try {
                                    objI3 = context5.getString(R.string.t_b1c2c76675);
                                } catch (Throwable th6) {
                                    objI3 = cf.n5.i(th6);
                                }
                                if (objI3 instanceof vf.h) {
                                    objI3 = obj4;
                                }
                                str3 = (String) objI3;
                                if (str3 == null) {
                                    str3 = "Installation verified. Accept the Minecraft EULA before the first start.";
                                }
                            } else {
                                str3 = "Installation verified. Accept the Minecraft EULA before the first start.";
                            }
                            l0.o oVar8 = oVar4;
                            j0.a7.b(str3, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar8, 0, 0, 131070);
                            oVar4 = oVar8;
                        } else {
                            oVar4.W(1429465718);
                        }
                        oVar4.s(false);
                        oVar4.W(-1633490746);
                        boolean zI2 = oVar4.i(lVar2) | oVar4.g(aVar2);
                        Object objM2 = oVar4.M();
                        if (zI2 || objM2 == o0Var) {
                            objM2 = new af.c0(18, lVar2, aVar2);
                            oVar4.i0(objM2);
                        }
                        oVar4.s(false);
                        l0.o oVar9 = oVar4;
                        of.f0.a((kg.a) objM2, null, false, null, null, null, null, q.Q, oVar9, 805306368, 510);
                        oVar = oVar9;
                        oVar.s(false);
                    } else {
                        oVar4.W(1428491574);
                        if ((ucVar2 != null ? ucVar2.f5016d : 0L) > 0) {
                            oVar4.W(1428547374);
                            kotlin.jvm.internal.m.c(ucVar2);
                            jf.a.b(null, Float.valueOf(cf.l3.m(ucVar2.f5015c / ucVar2.f5016d, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f)), oVar4, 0, 1);
                            StringBuilder sb3 = new StringBuilder();
                            long j = 1048576;
                            sb3.append(ucVar2.f5015c / j);
                            sb3.append(" / ");
                            l0.o oVar10 = oVar4;
                            j0.a7.b(a4.a.g(ucVar2.f5016d / j, " MB", sb3), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar10, 0, 0, 131070);
                            oVar4 = oVar10;
                            oVar4.s(false);
                        } else {
                            oVar4.W(-1339382760);
                            jf.a.b(null, null, oVar4, 0, 3);
                            oVar4.s(false);
                        }
                        oVar4.W(-1633490746);
                        boolean zI3 = oVar4.i(zVar2) | oVar4.g(t0Var2);
                        Object objM3 = oVar4.M();
                        if (zI3 || objM3 == o0Var) {
                            objM3 = new h1(zVar2, t0Var2, 0);
                            oVar4.i0(objM3);
                        }
                        oVar4.s(false);
                        l0.o oVar11 = oVar4;
                        of.f0.o((kg.a) objM3, null, false, null, null, null, null, q.P, oVar11, 805306368, 510);
                        oVar = oVar11;
                        oVar.s(false);
                    }
                    l.c.w(oVar, false, z2, false, false);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
