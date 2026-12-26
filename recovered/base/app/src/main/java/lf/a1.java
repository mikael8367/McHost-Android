package lf;

import android.content.Context;
import cf.u8;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a1 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26654a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f26655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f26656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f26657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f26658e;

    public /* synthetic */ a1(gf.l lVar, l0.t0 t0Var, boolean z2, l0.t0 t0Var2) {
        this.f26656c = lVar;
        this.f26657d = t0Var;
        this.f26655b = z2;
        this.f26658e = t0Var2;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x013c  */
    /* JADX WARN: Code duplicated, block: B:66:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:82:0x021e  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        l0.o oVar;
        String str;
        String str2;
        Object objI;
        Object objI2;
        String str3;
        Object objI3;
        switch (this.f26654a) {
            case 0:
                gf.l lVar = (gf.l) this.f26656c;
                l0.t0 t0Var = (l0.t0) this.f26657d;
                boolean z2 = this.f26655b;
                l0.t0 t0Var2 = (l0.t0) this.f26658e;
                y.c item = (y.c) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                l0.o0 o0Var = l0.k.f26310a;
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    String str4 = ((gf.j) t0Var.getValue()).f22489a.f3338a;
                    oVar2.W(-1633490746);
                    boolean zI = oVar2.i(lVar) | oVar2.g(t0Var);
                    Object objM = oVar2.M();
                    if (zI || objM == o0Var) {
                        objM = new c1(lVar, t0Var, 5);
                        oVar2.i0(objM);
                    }
                    kg.c cVar = (kg.c) objM;
                    oVar2.s(false);
                    String strF = qf.c.f(R.string.t_4d48efbef1, "Search modpacks");
                    List list = cf.l6.f4209a;
                    cf.c0 query = ((gf.j) t0Var.getValue()).f22489a;
                    u8 u8Var = ((gf.j) t0Var.getValue()).f22490b;
                    boolean z8 = lVar.f22539f;
                    kotlin.jvm.internal.m.f(query, "query");
                    String strB = cf.l6.b(u8Var);
                    String strA = cf.l6.a(query.f3341d, u8Var, query.f3338a);
                    String str5 = query.f3342e;
                    String str6 = query.f3343f;
                    String strS0 = wf.m.s0(wf.l.H(new String[]{strB, strA, str5, str6 != null ? cf.l6.c(str6) : null}), " · ", null, null, null, 62);
                    if (z8 && u8Var != u8.f4992b) {
                        strS0 = qf.c.b(new Object[]{strS0}, R.string.cf_subtitle, "%1$s · Data from CurseForge");
                    }
                    oVar2.W(5004770);
                    boolean zG = oVar2.g(t0Var2);
                    Object objM2 = oVar2.M();
                    if (zG || objM2 == o0Var) {
                        objM2 = new c(t0Var2, 9);
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    x.h(str4, cVar, strF, strS0, z2, (kg.a) objM2, null, oVar2, 0);
                }
                break;
            case 1:
                xe.g gVar = (xe.g) this.f26656c;
                boolean z10 = this.f26655b;
                kg.a aVar = (kg.a) this.f26657d;
                t0.a aVar2 = (t0.a) this.f26658e;
                x.t SettingsSection = (x.t) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(SettingsSection, "$this$SettingsSection");
                if ((iIntValue2 & 17) == 16 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    if (gVar.f35958e == xe.k.f35995a) {
                        oVar3.W(-947783707);
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI2 = context.getString(R.string.t_5ca400fda3);
                            } catch (Throwable th2) {
                                objI2 = cf.n5.i(th2);
                            }
                            boolean z11 = objI2 instanceof vf.h;
                            Object obj4 = objI2;
                            if (z11) {
                                obj4 = null;
                            }
                            str = (String) obj4;
                            if (str == null) {
                                str = "Manage Plugins";
                            }
                        } else {
                            str = "Manage Plugins";
                        }
                        String str7 = str;
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI = context2.getString(R.string.rd_plugins_hint);
                            } catch (Throwable th3) {
                                objI = cf.n5.i(th3);
                            }
                            str2 = (String) (objI instanceof vf.h ? null : objI);
                            if (str2 == null) {
                                str2 = "Install, update or remove plugins";
                            }
                        } else {
                            str2 = "Install, update or remove plugins";
                        }
                        String str8 = str2;
                        oVar3.W(-1633490746);
                        boolean zH = oVar3.h(z10) | oVar3.g(aVar);
                        Object objM3 = oVar3.M();
                        if (zH || objM3 == l0.k.f26310a) {
                            objM3 = new z5(0, aVar, z10);
                            oVar3.i0(objM3);
                        }
                        oVar3.s(false);
                        of.l.i(str7, null, str8, (kg.a) objM3, false, q.f27347a2, oVar3, 221184, 2);
                        oVar = oVar3;
                        oVar.s(false);
                    } else {
                        oVar = oVar3;
                        oVar.W(-947362789);
                        oVar.s(false);
                    }
                    g6.h(t0.f.b(oVar, 1447998649, new kf.o(aVar2, 3)), oVar, 6);
                    we.c.c(oVar, androidx.compose.foundation.layout.c.g(x0.l.f35300a, 4));
                }
                break;
            default:
                boolean z12 = this.f26655b;
                l0.w0 w0Var = (l0.w0) this.f26656c;
                l0.w0 w0Var2 = (l0.w0) this.f26657d;
                xe.g gVar2 = (xe.g) this.f26658e;
                s.p AnimatedVisibility = (s.p) obj;
                l0.o oVar4 = (l0.o) obj2;
                ((Integer) obj3).getClass();
                kotlin.jvm.internal.m.f(AnimatedVisibility, "$this$AnimatedVisibility");
                x0.l lVar2 = x0.l.f35300a;
                x0.o oVarL = androidx.compose.foundation.layout.a.l(lVar2, 16, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
                oVar4.W(-483455358);
                q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar4);
                oVar4.W(-1323940314);
                int i4 = oVar4.P;
                l0.e1 e1VarO = oVar4.o();
                s1.k.f31854y.getClass();
                s1.i iVar = s1.j.f31843b;
                t0.a aVarH = q1.v0.h(oVarL);
                oVar4.Z();
                if (oVar4.O) {
                    oVar4.n(iVar);
                } else {
                    oVar4.l0();
                }
                l0.p.V(h0VarA, s1.j.f31847f, oVar4);
                l0.p.V(e1VarO, s1.j.f31846e, oVar4);
                s1.h hVar = s1.j.f31848g;
                if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i4))) {
                    l.c.r(i4, oVar4, i4, hVar);
                }
                l.c.s(0, aVarH, new l0.r1(oVar4), oVar4, 2058660585);
                String strConcat = qf.c.f(R.string.t_2286faa48a, "Simulation distance").concat(" ↻");
                float fH = w0Var.h();
                String strF2 = qf.c.f(R.string.rd_sim_hint, "How far crops grow and animals move.");
                oVar4.W(-1633490746);
                boolean zG2 = oVar4.g(w0Var) | oVar4.g(w0Var2);
                Object objM4 = oVar4.M();
                if (zG2 || objM4 == l0.k.f26310a) {
                    objM4 = new w5(w0Var2, w0Var, 1);
                    oVar4.i0(objM4);
                }
                oVar4.s(false);
                u2.T(strConcat, fH, 2, 4, 8, null, z12, strF2, null, (kg.c) objM4, oVar4, 224640, 576);
                if (z12) {
                    oVar4.W(1817134667);
                } else {
                    oVar4.W(-218479680);
                    g6.f(qf.c.f(R.string.t_c4994cbba1, "Premium unlocks higher limits"), oVar4, 0);
                }
                oVar4.s(false);
                if (gVar2.f35958e != xe.k.f35999e) {
                    oVar4.W(1817342398);
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI3 = context3.getString(R.string.t_bdd37c9371);
                        } catch (Throwable th4) {
                            objI3 = cf.n5.i(th4);
                        }
                        str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                        if (str3 == null) {
                            str3 = "Want to see farther? On PC, install the Bobby or Distant Horizons mod. Land you have already explored stays visible in the distance.";
                        }
                    } else {
                        str3 = "Want to see farther? On PC, install the Bobby or Distant Horizons mod. Land you have already explored stays visible in the distance.";
                    }
                    j0.a7.b(str3, androidx.compose.foundation.layout.a.n(lVar2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar4.l(j0.d7.f24060a)).f24017l, oVar4, 432, 0, 65528);
                } else {
                    oVar4.W(1817477899);
                }
                oVar4.s(false);
                we.c.c(oVar4, androidx.compose.foundation.layout.c.g(lVar2, 12));
                oVar4.s(false);
                oVar4.s(true);
                oVar4.s(false);
                oVar4.s(false);
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ a1(xe.g gVar, boolean z2, kg.a aVar, t0.a aVar2) {
        this.f26656c = gVar;
        this.f26655b = z2;
        this.f26657d = aVar;
        this.f26658e = aVar2;
    }

    public /* synthetic */ a1(boolean z2, l0.w0 w0Var, l0.w0 w0Var2, xe.g gVar) {
        this.f26655b = z2;
        this.f26656c = w0Var;
        this.f26657d = w0Var2;
        this.f26658e = gVar;
    }
}
