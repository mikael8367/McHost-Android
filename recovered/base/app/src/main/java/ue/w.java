package ue;

import android.content.Context;
import com.mcdroid.MainActivity;
import com.unity3d.services.UnityAdsConstants;
import gf.l2;
import j0.i1;
import j0.k1;
import j0.k6;
import java.util.Set;
import l0.o0;
import l0.t0;
import of.i0;
import qf.q0;
import qf.t1;
import t1.n0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainActivity f33500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t0 f33501c;

    public /* synthetic */ w(MainActivity mainActivity, t0 t0Var, int i4) {
        this.f33499a = i4;
        this.f33500b = mainActivity;
        this.f33501c = t0Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        Context context;
        o0 o0Var;
        ag.c cVar;
        int i4 = this.f33499a;
        vf.r rVar = vf.r.f34459a;
        byte b10 = 0;
        int i10 = 1;
        switch (i4) {
            case 0:
                l0.o oVar = (l0.o) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i11 = MainActivity.F;
                if ((iIntValue & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    i0.a(false, t0.f.b(oVar, 947781987, new w(this.f33500b, this.f33501c, i10)), oVar, 48);
                }
                break;
            default:
                l0.o oVar2 = (l0.o) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i12 = MainActivity.F;
                if ((iIntValue2 & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    t0 t0VarY = l0.p.y(ff.f.f21757f, oVar2);
                    boolean zBooleanValue = ((Boolean) t0VarY.getValue()).booleanValue();
                    MainActivity mainActivity = this.f33500b;
                    t0 t0Var = this.f33501c;
                    o0 o0Var2 = l0.k.f26310a;
                    if (zBooleanValue) {
                        oVar2.W(258318127);
                        ff.g.c(0, oVar2);
                        ze.c.f(0, oVar2);
                        oVar2.s(false);
                    } else {
                        oVar2.W(258485992);
                        t0 t0VarY2 = l0.p.y(mainActivity.j().f22606r1, oVar2);
                        t0 t0VarY3 = l0.p.y(mainActivity.j().f22569e0, oVar2);
                        xe.i iVar = (xe.i) t0Var.getValue();
                        boolean z2 = !((Set) t0VarY2.getValue()).isEmpty();
                        boolean zBooleanValue2 = ((Boolean) t0VarY3.getValue()).booleanValue();
                        oVar2.W(5004770);
                        boolean zI = oVar2.i(mainActivity);
                        Object objM = oVar2.M();
                        if (zI || objM == o0Var2) {
                            objM = new t1(mainActivity, 4);
                            oVar2.i0(objM);
                        }
                        oVar2.s(false);
                        hf.a.f(iVar, z2, zBooleanValue2, (kg.a) objM, oVar2, 0);
                        oVar2.W(5004770);
                        boolean zI2 = oVar2.i(mainActivity);
                        Object objM2 = oVar2.M();
                        if (zI2 || objM2 == o0Var2) {
                            objM2 = new s(mainActivity, 1);
                            oVar2.i0(objM2);
                        }
                        kg.c cVar2 = (kg.c) objM2;
                        oVar2.s(false);
                        oVar2.W(5004770);
                        boolean zI3 = oVar2.i(mainActivity);
                        Object objM3 = oVar2.M();
                        if (zI3 || objM3 == o0Var2) {
                            objM3 = new s(mainActivity, 2);
                            oVar2.i0(objM3);
                        }
                        oVar2.s(false);
                        ze.c.h(cVar2, (kg.c) objM3, oVar2, 0);
                        ze.c.b((xe.i) t0Var.getValue(), oVar2, 0);
                        oVar2.s(false);
                    }
                    Boolean bool = (Boolean) t0VarY.getValue();
                    bool.getClass();
                    oVar2.W(-1633490746);
                    boolean zG = oVar2.g(t0VarY) | oVar2.i(mainActivity);
                    Object objM4 = oVar2.M();
                    if (zG || objM4 == o0Var2) {
                        objM4 = new af.w(mainActivity, t0VarY, (ag.c) null, 22);
                        oVar2.i0(objM4);
                    }
                    oVar2.s(false);
                    l0.p.h(bool, (kg.e) objM4, oVar2);
                    Context context2 = (Context) oVar2.l(n0.f32617b);
                    xe.i iVar2 = (xe.i) t0Var.getValue();
                    oVar2.W(-1746271574);
                    boolean zI4 = oVar2.i(context2) | oVar2.g(t0Var) | oVar2.i(mainActivity);
                    Object objM5 = oVar2.M();
                    if (zI4 || objM5 == o0Var2) {
                        context = context2;
                        o0Var = o0Var2;
                        af.s sVar = new af.s(context, mainActivity, t0Var, null, 22);
                        cVar = null;
                        oVar2.i0(sVar);
                        objM5 = sVar;
                    } else {
                        context = context2;
                        o0Var = o0Var2;
                        cVar = null;
                    }
                    oVar2.s(false);
                    l0.p.h(iVar2, (kg.e) objM5, oVar2);
                    l2 l2VarJ = mainActivity.j();
                    oVar2.W(-1633490746);
                    boolean zI5 = oVar2.i(mainActivity) | oVar2.i(context);
                    Object objM6 = oVar2.M();
                    if (zI5 || objM6 == o0Var) {
                        objM6 = new q0(mainActivity, context, cVar, 10);
                        oVar2.i0(objM6);
                    }
                    oVar2.s(false);
                    l0.p.h(l2VarJ, (kg.e) objM6, oVar2);
                    k6.a(androidx.compose.foundation.layout.c.d(1.0f), null, ((i1) oVar2.l(k1.f24278a)).f24213n, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, t0.f.b(oVar2, -2057531800, new t(mainActivity, 3, b10)), oVar2, 12582918, 122);
                }
                break;
        }
        return rVar;
    }
}
