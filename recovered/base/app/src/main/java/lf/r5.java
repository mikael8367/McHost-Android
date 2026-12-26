package lf;

import android.app.Activity;
import android.content.Context;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r5 extends kotlin.jvm.internal.n implements kg.g {
    public final /* synthetic */ gf.z C;
    public final /* synthetic */ gf.l2 D;
    public final /* synthetic */ kg.c E;
    public final /* synthetic */ l0.h2 F;
    public final /* synthetic */ t1.y0 G;
    public final /* synthetic */ Context H;
    public final /* synthetic */ kg.c I;
    public final /* synthetic */ Activity J;
    public final /* synthetic */ l0.t0 K;
    public final /* synthetic */ l0.h2 L;
    public final /* synthetic */ l0.h2 M;
    public final /* synthetic */ l0.h2 N;
    public final /* synthetic */ l0.h2 O;
    public final /* synthetic */ l0.h2 P;
    public final /* synthetic */ l0.h2 Q;
    public final /* synthetic */ l0.h2 R;
    public final /* synthetic */ l0.h2 S;
    public final /* synthetic */ l0.h2 T;
    public final /* synthetic */ l0.h2 U;
    public final /* synthetic */ l0.h2 V;
    public final /* synthetic */ l0.h2 W;
    public final /* synthetic */ l0.h2 X;
    public final /* synthetic */ l0.h2 Y;
    public final /* synthetic */ l0.h2 Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f27486a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27487a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f27488b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27489b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f27490c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27491c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27492d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27493d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27494e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27495e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27496f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27497f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(List list, List list2, List list3, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, gf.z zVar, gf.l2 l2Var, kg.c cVar, l0.h2 h2Var, t1.y0 y0Var, Context context, kg.c cVar2, Activity activity, l0.t0 t0Var4, l0.h2 h2Var2, l0.h2 h2Var3, l0.h2 h2Var4, l0.h2 h2Var5, l0.h2 h2Var6, l0.h2 h2Var7, l0.h2 h2Var8, l0.h2 h2Var9, l0.h2 h2Var10, l0.h2 h2Var11, l0.h2 h2Var12, l0.h2 h2Var13, l0.h2 h2Var14, l0.h2 h2Var15, l0.h2 h2Var16, l0.t0 t0Var5, l0.t0 t0Var6, l0.t0 t0Var7, l0.t0 t0Var8, l0.t0 t0Var9, l0.t0 t0Var10) {
        super(4);
        this.f27486a = list;
        this.f27488b = list2;
        this.f27490c = list3;
        this.f27492d = t0Var;
        this.f27494e = t0Var2;
        this.f27496f = t0Var3;
        this.C = zVar;
        this.D = l2Var;
        this.E = cVar;
        this.F = h2Var;
        this.G = y0Var;
        this.H = context;
        this.I = cVar2;
        this.J = activity;
        this.K = t0Var4;
        this.L = h2Var2;
        this.M = h2Var3;
        this.N = h2Var4;
        this.O = h2Var5;
        this.P = h2Var6;
        this.Q = h2Var7;
        this.R = h2Var8;
        this.S = h2Var9;
        this.T = h2Var10;
        this.U = h2Var11;
        this.V = h2Var12;
        this.W = h2Var13;
        this.X = h2Var14;
        this.Y = h2Var15;
        this.Z = h2Var16;
        this.f27487a0 = t0Var5;
        this.f27489b0 = t0Var6;
        this.f27491c0 = t0Var7;
        this.f27493d0 = t0Var8;
        this.f27495e0 = t0Var9;
        this.f27497f0 = t0Var10;
    }

    @Override // kg.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        int i4;
        y.c cVar = (y.c) obj;
        int iIntValue = ((Number) obj2).intValue();
        l0.o oVar = (l0.o) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 14) == 0) {
            i4 = (oVar.g(cVar) ? 4 : 2) | iIntValue2;
        } else {
            i4 = iIntValue2;
        }
        if ((iIntValue2 & 112) == 0) {
            i4 |= oVar.e(iIntValue) ? 32 : 16;
        }
        if ((i4 & 731) == 146 && oVar.E()) {
            oVar.Q();
        } else {
            xe.g gVar = (xe.g) this.f27486a.get(iIntValue);
            oVar.W(340379982);
            int iIntValue3 = ((Number) this.f27492d.getValue()).intValue();
            List list = this.f27488b;
            Set setB = xe.h.b(iIntValue3, list);
            String str = gVar.f35954a;
            boolean z2 = !setB.contains(str);
            boolean zA = kotlin.jvm.internal.m.a(str, (String) this.f27494e.getValue());
            t0.a aVarB = t0.f.b(oVar, -544511551, new o5(gVar, this.C, list, zA, zA ? (xe.i) this.f27496f.getValue() : xe.i.f35980a, this.D, z2, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.f27487a0, this.f27489b0, this.f27491c0, this.f27493d0, this.f27495e0, this.f27497f0));
            xe.g gVar2 = (xe.g) wf.m.m0(this.f27490c);
            if (kotlin.jvm.internal.m.a(str, gVar2 != null ? gVar2.f35954a : null)) {
                oVar.W(1812248662);
                jf.c.a(null, q.u1, aVarB, oVar, 432);
            } else {
                oVar.W(1812250193);
                aVarB.invoke(oVar, 6);
            }
            oVar.s(false);
            oVar.s(false);
        }
        return vf.r.f34459a;
    }
}
