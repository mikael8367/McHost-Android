package bf;

import android.content.Context;
import cf.hj;
import cf.n5;
import cf.th;
import cf.zk;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;
import j0.k6;
import j0.x4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import lf.g6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z0 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2834d;

    public /* synthetic */ z0(int i4, Object obj, l0.t0 t0Var, boolean z2) {
        this.f2831a = i4;
        this.f2832b = z2;
        this.f2833c = obj;
        this.f2834d = t0Var;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x051d  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        boolean z2;
        boolean z8;
        boolean z10;
        String str;
        Object objI;
        int i4;
        a2.b0 b0Var;
        int i10 = 6;
        switch (this.f2831a) {
            case 0:
                ((Integer) obj2).getClass();
                a.l((String) this.f2833c, (String) this.f2834d, this.f2832b, (l0.o) obj, l0.p.X(1));
                break;
            case 1:
                x0.l lVar = x0.l.f35300a;
                boolean z11 = this.f2832b;
                l0.t0 t0Var = (l0.t0) this.f2833c;
                l0.t0 t0Var2 = (l0.t0) this.f2834d;
                l0.o oVar = (l0.o) obj;
                int iIntValue = ((Integer) obj2).intValue();
                l0.o0 o0Var = l0.k.f26310a;
                if ((iIntValue & 3) != 2 || !oVar.E()) {
                    x0.o oVarO = kb.a2.o(lVar, kb.a2.l(oVar));
                    oVar.W(-483455358);
                    q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar);
                    oVar.W(-1323940314);
                    int i11 = oVar.P;
                    l0.e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarO);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                        l.c.r(i11, oVar, i11, hVar);
                    }
                    l.c.v(oVar, aVarH, oVar, 0, 2058660585);
                    oVar.W(1831279288);
                    String strF = qf.c.f(R.string.t_f7d41a22a7, "Start only");
                    g2 g2Var = g2.f2449a;
                    ArrayList arrayListT0 = wf.m.T0(th.F(new vf.g(strF, hj.r(g2Var)), new vf.g(qf.c.f(R.string.t_2a7e51e746, "Play session"), wf.l.W(new g2[]{g2Var, g2.f2450b, g2.f2451c})), new vf.g(qf.c.f(R.string.t_4b97eb4956, "Console viewer"), hj.r(g2.f2452d)), new vf.g(qf.c.f(R.string.t_a06d1daf86, "Full server control"), wf.m.S0(g2.C))), 2, 2);
                    int size = arrayListT0.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj3 = arrayListT0.get(i12);
                        i12++;
                        List<vf.g> list = (List) obj3;
                        x.d dVar = x.i.f35174a;
                        q1.h0 h0VarA2 = x.a1.a(x8.b.e(6, oVar, 693286680), x0.b.E, oVar);
                        oVar.W(-1323940314);
                        int i13 = oVar.P;
                        l0.e1 e1VarO2 = oVar.o();
                        s1.k.f31854y.getClass();
                        s1.i iVar2 = s1.j.f31843b;
                        ArrayList arrayList = arrayListT0;
                        t0.a aVarH2 = q1.v0.h(lVar);
                        oVar.Z();
                        int i14 = size;
                        if (oVar.O) {
                            oVar.n(iVar2);
                        } else {
                            oVar.l0();
                        }
                        l0.p.V(h0VarA2, s1.j.f31847f, oVar);
                        l0.p.V(e1VarO2, s1.j.f31846e, oVar);
                        s1.h hVar2 = s1.j.f31848g;
                        if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i13))) {
                            l.c.r(i13, oVar, i13, hVar2);
                        }
                        l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
                        oVar.W(575266006);
                        for (vf.g gVar : list) {
                            String str2 = (String) gVar.f34445a;
                            Set set = (Set) gVar.f34446b;
                            float f10 = j0.c2.f23989a;
                            long j = of.k.f28729f;
                            l0.o oVar2 = oVar;
                            x4 x4VarA = j0.c2.a(0L, 0L, d1.u.c(0.18f, j), j, 0L, oVar2, 3455);
                            boolean zA = kotlin.jvm.internal.m.a((Set) t0Var.getValue(), set);
                            oVar2.W(-1633490746);
                            boolean zI = oVar2.i(set);
                            Object objM = oVar2.M();
                            if (zI || objM == o0Var) {
                                i4 = 6;
                                objM = new af.c0(i4, set, t0Var);
                                oVar2.i0(objM);
                            } else {
                                i4 = 6;
                            }
                            oVar2.s(false);
                            of.f0.f(zA, (kg.a) objM, t0.f.b(oVar2, -139760646, new af.g0(str2, i4)), null, false, null, null, x4VarA, null, null, oVar2, 384, 3832);
                            oVar = oVar2;
                        }
                        l0.o oVar3 = oVar;
                        l.c.w(oVar3, false, false, true, false);
                        oVar3.s(false);
                        arrayListT0 = arrayList;
                        size = i14;
                    }
                    l0.o oVar4 = oVar;
                    oVar4.s(false);
                    oVar4.W(1831291380);
                    Iterator it = g2.C.iterator();
                    while (it.hasNext()) {
                        k6.a(androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.c.f1153a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3, 1), of.h0.a(12), of.k.f28724a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, t0.f.b(oVar4, 189649949, new af.a1(4, (g2) it.next(), t0Var)), oVar4, 12583302, 120);
                    }
                    oVar4.s(false);
                    if (((Set) t0Var.getValue()).contains(g2.f2453e)) {
                        oVar4.W(1831316342);
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI = context.getString(R.string.t_f818df4fa0);
                            } catch (Throwable th2) {
                                objI = n5.i(th2);
                            }
                            if (objI instanceof vf.h) {
                                objI = null;
                            }
                            str = (String) objI;
                            if (str == null) {
                                str = "Allows powerful Minecraft commands, including op, ban and stop. No files or phone access.";
                            }
                        } else {
                            str = "Allows powerful Minecraft commands, including op, ban and stop. No files or phone access.";
                        }
                        a7.b(str, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 384, 0, 131066);
                        z2 = false;
                    } else {
                        z2 = false;
                        oVar4.W(936394165);
                    }
                    oVar4.s(z2);
                    if (z11) {
                        oVar4.W(936433721);
                        a7.b(qf.c.f(R.string.t_0af29b62d4, "Invitation expires"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 0, 0, 131070);
                        for (vf.g gVar2 : th.F(new vf.g(qf.c.f(R.string.t_899761ff54, "15 minutes"), 900), new vf.g(qf.c.f(R.string.t_f030c3d667, "1 hour"), 3600), new vf.g(qf.c.f(R.string.t_cb4780f874, "24 hours"), 86400), new vf.g(qf.c.f(R.string.t_80c3052d33, "Never"), null))) {
                            String str3 = (String) gVar2.f34445a;
                            Integer num = (Integer) gVar2.f34446b;
                            x0.f fVar = x0.b.F;
                            oVar4.W(693286680);
                            q1.h0 h0VarA3 = x.a1.a(x.i.f35174a, fVar, oVar4);
                            oVar4.W(-1323940314);
                            int i15 = oVar4.P;
                            l0.e1 e1VarO3 = oVar4.o();
                            s1.k.f31854y.getClass();
                            s1.i iVar3 = s1.j.f31843b;
                            t0.a aVarH3 = q1.v0.h(lVar);
                            oVar4.Z();
                            if (oVar4.O) {
                                oVar4.n(iVar3);
                            } else {
                                oVar4.l0();
                            }
                            l0.p.V(h0VarA3, s1.j.f31847f, oVar4);
                            l0.p.V(e1VarO3, s1.j.f31846e, oVar4);
                            s1.h hVar3 = s1.j.f31848g;
                            if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i15))) {
                                l.c.r(i15, oVar4, i15, hVar3);
                            }
                            l.c.v(oVar4, aVarH3, oVar4, 0, 2058660585);
                            boolean zA2 = kotlin.jvm.internal.m.a((Integer) t0Var2.getValue(), num);
                            oVar4.W(-1633490746);
                            boolean zG = oVar4.g(num);
                            Object objM2 = oVar4.M();
                            if (zG || objM2 == o0Var) {
                                objM2 = new af.c0(7, num, t0Var2);
                                oVar4.i0(objM2);
                            }
                            oVar4.s(false);
                            of.f0.k(zA2, (kg.a) objM2, null, false, null, null, oVar4, 0, 60);
                            a7.b(str3, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 0, 0, 131070);
                            l.c.w(oVar4, false, true, false, false);
                        }
                        z8 = false;
                        z10 = true;
                    } else {
                        z8 = false;
                        z10 = true;
                        oVar4.W(936952661);
                    }
                    oVar4.s(z8);
                    l.c.w(oVar4, z8, z10, z8, z8);
                    break;
                } else {
                    oVar.Q();
                }
                return vf.r.f34459a;
            case 2:
                ((Integer) obj2).getClass();
                ef.p1.p((ef.q1) this.f2833c, (kg.c) this.f2834d, this.f2832b, (l0.o) obj, l0.p.X(385));
                break;
            case 3:
                ((Integer) obj2).getClass();
                gf.c3.c(this.f2832b, (kg.a) this.f2833c, (x0.o) this.f2834d, (l0.o) obj, l0.p.X(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                lf.x.G0(this.f2832b, (kg.c) this.f2833c, (x0.o) this.f2834d, (l0.o) obj, l0.p.X(1));
                break;
            case 5:
                boolean z12 = this.f2832b;
                h1.f fVar2 = (h1.f) this.f2834d;
                String str4 = (String) this.f2833c;
                l0.o oVar5 = (l0.o) obj;
                if ((3 & ((Integer) obj2).intValue()) == 2 && oVar5.E()) {
                    oVar5.Q();
                } else {
                    x0.l lVar2 = x0.l.f35300a;
                    float f11 = 14;
                    x0.o oVarK = androidx.compose.foundation.layout.a.k(lVar2, f11, z12 ? 22 : f11);
                    x0.f fVar3 = x0.b.F;
                    x.d dVar2 = x.i.f35174a;
                    x.f fVar4 = new x.f(12);
                    oVar5.W(693286680);
                    q1.h0 h0VarA4 = x.a1.a(fVar4, fVar3, oVar5);
                    oVar5.W(-1323940314);
                    int i16 = oVar5.P;
                    l0.e1 e1VarO4 = oVar5.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar4 = s1.j.f31843b;
                    t0.a aVarH4 = q1.v0.h(oVarK);
                    oVar5.Z();
                    if (oVar5.O) {
                        oVar5.n(iVar4);
                    } else {
                        oVar5.l0();
                    }
                    l0.p.V(h0VarA4, s1.j.f31847f, oVar5);
                    l0.p.V(e1VarO4, s1.j.f31846e, oVar5);
                    s1.h hVar4 = s1.j.f31848g;
                    if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i16))) {
                        l.c.r(i16, oVar5, i16, hVar4);
                    }
                    l.c.s(0, aVarH4, new l0.r1(oVar5), oVar5, 2058660585);
                    of.f0.g(fVar2, null, androidx.compose.foundation.layout.c.l(lVar2, z12 ? 34 : 24), z12 ? of.k.f28729f : of.k.f28743u, oVar5, 48, 0);
                    long j10 = d1.u.f19345c;
                    f2.s sVar = f2.s.D;
                    if (z12) {
                        oVar5.W(1540640432);
                        b0Var = ((c7) oVar5.l(d7.f24060a)).f24014h;
                    } else {
                        oVar5.W(1540641774);
                        b0Var = ((c7) oVar5.l(d7.f24060a)).j;
                    }
                    oVar5.s(false);
                    a7.b(str4, null, j10, 0L, sVar, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar5, 196992, 0, 65498);
                    l.c.w(oVar5, false, true, false, false);
                }
                return vf.r.f34459a;
            case 6:
                ((Integer) obj2).getClass();
                lf.x.o0((xe.g) this.f2833c, this.f2832b, (kg.a) this.f2834d, (l0.o) obj, l0.p.X(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                lf.x.i0((Boolean) this.f2833c, this.f2832b, (kg.a) this.f2834d, (l0.o) obj, l0.p.X(1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                g6.e((String) this.f2833c, this.f2832b, (kg.a) this.f2834d, (l0.o) obj, l0.p.X(1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                g6.a((String) this.f2833c, this.f2832b, (kg.c) this.f2834d, (l0.o) obj, l0.p.X(1));
                break;
            case 10:
                boolean z13 = this.f2832b;
                kg.c cVar = (kg.c) this.f2833c;
                l0.t0 t0Var3 = (l0.t0) this.f2834d;
                l0.o oVar6 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar6.E()) {
                    oVar6.Q();
                } else {
                    boolean z14 = ((Boolean) t0Var3.getValue()).booleanValue() && !z13;
                    oVar6.W(-1633490746);
                    boolean zG2 = oVar6.g(cVar);
                    Object objM3 = oVar6.M();
                    if (zG2 || objM3 == l0.k.f26310a) {
                        objM3 = new ef.e1(cVar, t0Var3, 1);
                        oVar6.i0(objM3);
                    }
                    oVar6.s(false);
                    of.f0.o((kg.a) objM3, null, z14, null, null, null, null, t0.f.b(oVar6, 1399495102, new u2(i10, z13)), oVar6, 805306368, 506);
                }
                return vf.r.f34459a;
            default:
                ((Integer) obj2).getClass();
                mf.a.a((zk) this.f2833c, (x0.o) this.f2834d, this.f2832b, (l0.o) obj, l0.p.X(1));
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ z0(Object obj, Object obj2, boolean z2, int i4, int i10) {
        this.f2831a = i10;
        this.f2833c = obj;
        this.f2834d = obj2;
        this.f2832b = z2;
    }

    public /* synthetic */ z0(Object obj, boolean z2, vf.a aVar, int i4, int i10) {
        this.f2831a = i10;
        this.f2833c = obj;
        this.f2832b = z2;
        this.f2834d = aVar;
    }

    public /* synthetic */ z0(boolean z2, h1.f fVar, String str) {
        this.f2831a = 5;
        this.f2832b = z2;
        this.f2834d = fVar;
        this.f2833c = str;
    }

    public /* synthetic */ z0(boolean z2, vf.a aVar, x0.o oVar, int i4, int i10) {
        this.f2831a = i10;
        this.f2832b = z2;
        this.f2833c = aVar;
        this.f2834d = oVar;
    }
}
