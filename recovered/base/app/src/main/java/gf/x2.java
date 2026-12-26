package gf;

import android.content.Context;
import cf.n5;
import cf.pj;
import cf.th;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.k6;
import lf.p4;
import lf.q6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x2 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f22842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f22843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f22844d;

    public /* synthetic */ x2(l0.t0 t0Var, l0.t0 t0Var2, boolean z2) {
        this.f22841a = 1;
        this.f22842b = t0Var;
        this.f22843c = t0Var2;
        this.f22844d = z2;
    }

    /* JADX WARN: Code duplicated, block: B:83:0x027e  */
    /* JADX WARN: Code duplicated, block: B:97:0x029c  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String str;
        Object objI;
        Object objI2;
        int i4 = -1746271574;
        int i10 = 1;
        switch (this.f22841a) {
            case 0:
                boolean z2 = this.f22844d;
                l0.t0 t0Var = this.f22842b;
                l0.t0 t0Var2 = this.f22843c;
                x.b1 Button = (x.b1) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Button, "$this$Button");
                if ((iIntValue & 17) == 16 && oVar.E()) {
                    oVar.Q();
                } else {
                    boolean z8 = z2 && kotlin.jvm.internal.m.a((String) t0Var.getValue(), "email");
                    long j = d1.u.f19344b;
                    c3.a(z8, j, oVar, 48);
                    if (((Boolean) t0Var2.getValue()).booleanValue()) {
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI2 = context.getString(R.string.si_create);
                            } catch (Throwable th2) {
                                objI2 = n5.i(th2);
                            }
                            str = (String) (objI2 instanceof vf.h ? null : objI2);
                            if (str == null) {
                                str = "Create account";
                            }
                        } else {
                            str = "Create account";
                        }
                    } else {
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI = context2.getString(R.string.si_sign_in);
                            } catch (Throwable th3) {
                                objI = n5.i(th3);
                            }
                            str = (String) (objI instanceof vf.h ? null : objI);
                            if (str == null) {
                                str = "Sign in";
                            }
                        } else {
                            str = "Sign in";
                        }
                    }
                    a7.b(str, null, j, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 196992, 0, 131034);
                }
                break;
            case 1:
                l0.t0 t0Var3 = this.f22842b;
                l0.t0 t0Var4 = this.f22843c;
                boolean z10 = this.f22844d;
                x.t ServerWizardSection = (x.t) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                l0.o0 o0Var = l0.k.f26310a;
                kotlin.jvm.internal.m.f(ServerWizardSection, "$this$ServerWizardSection");
                if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    String str2 = (String) t0Var3.getValue();
                    oVar2.W(-1633490746);
                    boolean zG = oVar2.g(t0Var3) | oVar2.g(t0Var4);
                    Object objM = oVar2.M();
                    if (zG || objM == o0Var) {
                        objM = new hf.d(t0Var3, t0Var4, 2);
                        oVar2.i0(objM);
                    }
                    oVar2.s(false);
                    l0.o0 o0Var2 = o0Var;
                    lf.u2.U(str2, (kg.c) objM, qf.c.f(R.string.t_738825fc2b, "Server name"), kb.a2.f(), androidx.datastore.preferences.protobuf.l1.g(), false, false, oVar2, 0, 96);
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(8);
                    x.f fVarE = x8.b.e(6, oVar2, 1098475987);
                    x0.l lVar = x0.l.f35300a;
                    x.e0 e0VarC = x.c0.c(fVar, fVarE, oVar2);
                    oVar2.W(-1323940314);
                    int i11 = oVar2.P;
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
                    l0.p.V(e0VarC, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar2);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                        l.c.r(i11, oVar2, i11, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
                    oVar2.W(1564449040);
                    for (String str3 : th.F(qf.c.f(R.string.name_sug1, "Survival with friends"), qf.c.f(R.string.name_sug2, "Our world"), qf.c.f(R.string.name_sug3, "Building together"))) {
                        oVar2.W(i4);
                        boolean zG2 = oVar2.g(t0Var3) | oVar2.g(str3) | oVar2.g(t0Var4);
                        Object objM2 = oVar2.M();
                        if (zG2 || objM2 == o0Var2) {
                            objM2 = new lf.q1(str3, t0Var3, t0Var4, 0);
                            oVar2.i0(objM2);
                        }
                        kg.a aVar = (kg.a) objM2;
                        oVar2.s(false);
                        l0.o0 o0Var3 = o0Var2;
                        k6.b(aVar, null, !z10, of.h0.a(10), kotlin.jvm.internal.m.a((String) t0Var3.getValue(), str3) ? d1.u.c(0.14f, q6.f27456a) : of.k.f28724a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(i10, kotlin.jvm.internal.m.a((String) t0Var3.getValue(), str3) ? q6.f27456a : of.k.f28727d), null, t0.f.b(oVar2, 497835823, new af.a1(23, str3, t0Var3)), oVar2, 0, 738);
                        o0Var2 = o0Var3;
                        i4 = -1746271574;
                        i10 = 1;
                    }
                    l.c.w(oVar2, false, false, i10, false);
                    oVar2.s(false);
                }
                break;
            default:
                boolean z11 = this.f22844d;
                l0.t0 t0Var5 = this.f22842b;
                l0.t0 t0Var6 = this.f22843c;
                y.c item = (y.c) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    oVar3.W(-1746271574);
                    boolean zH = oVar3.h(z11);
                    Object objM3 = oVar3.M();
                    if (zH || objM3 == l0.k.f26310a) {
                        objM3 = new p4(1, t0Var5, t0Var6, z11);
                        oVar3.i0(objM3);
                    }
                    oVar3.s(false);
                    lf.x.n((kg.a) objM3, oVar3, 0);
                }
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ x2(boolean z2, l0.t0 t0Var, l0.t0 t0Var2, int i4) {
        this.f22841a = i4;
        this.f22844d = z2;
        this.f22842b = t0Var;
        this.f22843c = t0Var2;
    }
}
