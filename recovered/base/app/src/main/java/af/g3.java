package af;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import cf.n5;
import cf.pd;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;
import lf.q6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g3 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f572a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f577f;

    public /* synthetic */ g3(c3 c3Var, boolean z2, kg.a aVar, kg.e eVar, kg.c cVar, int i4) {
        this.f575d = c3Var;
        this.f573b = z2;
        this.f574c = aVar;
        this.f576e = eVar;
        this.f577f = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0357  */
    /* JADX WARN: Code duplicated, block: B:57:0x0185  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        l0.o oVar;
        boolean z2;
        String str;
        Object objI;
        String str2;
        Object objI2;
        switch (this.f572a) {
            case 0:
                ((Integer) obj2).getClass();
                n3.a((c3) this.f575d, this.f573b, (kg.a) this.f574c, (kg.e) this.f576e, (kg.c) this.f577f, (l0.o) obj, l0.p.X(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                kf.h0.p((String) this.f575d, (h1.f) this.f576e, this.f573b, (kg.a) this.f574c, (t0.a) this.f577f, (l0.o) obj, l0.p.X(27649));
                break;
            case 2:
                l0.t0 t0Var = (l0.t0) this.f575d;
                l0.t0 t0Var2 = (l0.t0) this.f576e;
                boolean z8 = this.f573b;
                l0.x0 x0Var = (l0.x0) this.f577f;
                kg.a aVar = (kg.a) this.f574c;
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    oVar2.W(-1224400529);
                    boolean zG = oVar2.g(t0Var) | oVar2.g(t0Var2) | oVar2.h(z8) | oVar2.g(x0Var) | oVar2.g(aVar);
                    Object objM = oVar2.M();
                    if (zG || objM == l0.k.f26310a) {
                        objM = new bf.c0(aVar, t0Var, t0Var2, x0Var, z8);
                        oVar2.i0(objM);
                    }
                    oVar2.s(false);
                    of.f0.o((kg.a) objM, null, false, null, null, null, null, lf.q.f27344a, oVar2, 805306368, 510);
                }
                return vf.r.f34459a;
            case 3:
                x0.l lVar = x0.l.f35300a;
                pd pdVar = (pd) this.f575d;
                gf.z zVar = (gf.z) this.f574c;
                boolean z10 = this.f573b;
                l0.t0 t0Var3 = (l0.t0) this.f576e;
                l0.t0 t0Var4 = (l0.t0) this.f577f;
                l0.o oVar3 = (l0.o) obj;
                int iIntValue = ((Integer) obj2).intValue();
                l0.o0 o0Var = l0.k.f26310a;
                if ((iIntValue & 3) != 2 || !oVar3.E()) {
                    if (pdVar.f4601a) {
                        oVar3.W(-192833432);
                        x.d dVar = x.i.f35174a;
                        q1.h0 h0VarA = x.a1.a(x8.b.e(12, oVar3, 693286680), x0.b.E, oVar3);
                        oVar3.W(-1323940314);
                        int i4 = oVar3.P;
                        l0.e1 e1VarO = oVar3.o();
                        s1.k.f31854y.getClass();
                        s1.i iVar = s1.j.f31843b;
                        t0.a aVarH = q1.v0.h(lVar);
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
                        l.c.v(oVar3, aVarH, oVar3, 0, 2058660585);
                        of.f0.d(androidx.compose.foundation.layout.c.l(lVar, 24), 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0L, 0, oVar3, 6, 30);
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI2 = context.getString(R.string.t_156be35ae1);
                            } catch (Throwable th2) {
                                objI2 = n5.i(th2);
                            }
                            if (objI2 instanceof vf.h) {
                                objI2 = null;
                            }
                            str2 = (String) objI2;
                            if (str2 == null) {
                                str2 = "Loading Paper versions…";
                            }
                        } else {
                            str2 = "Loading Paper versions…";
                        }
                        a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 384, 0, 131066);
                        l.c.w(oVar3, false, true, false, false);
                        oVar3.s(false);
                        oVar = oVar3;
                        break;
                    } else if (pdVar.f4603c != null) {
                        oVar3.W(-1682516314);
                        String str3 = pdVar.f4603c;
                        if (str3 == null) {
                            str3 = "";
                        }
                        a7.b(str3, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 384, 0, 131066);
                        oVar3.W(5004770);
                        boolean zI = oVar3.i(zVar);
                        Object objM2 = oVar3.M();
                        if (zI || objM2 == o0Var) {
                            objM2 = new gf.w(zVar, 1);
                            oVar3.i0(objM2);
                        }
                        oVar3.s(false);
                        of.f0.o((kg.a) objM2, null, false, null, null, null, null, lf.q.f27375i0, oVar3, 805306368, 510);
                        oVar3.s(false);
                        oVar = oVar3;
                    } else {
                        oVar3.W(-192810633);
                        oVar3.W(733328855);
                        q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar3);
                        oVar3.W(-1323940314);
                        int i10 = oVar3.P;
                        l0.e1 e1VarO2 = oVar3.o();
                        s1.k.f31854y.getClass();
                        s1.i iVar2 = s1.j.f31843b;
                        t0.a aVarH2 = q1.v0.h(lVar);
                        oVar3.Z();
                        if (oVar3.O) {
                            oVar3.n(iVar2);
                        } else {
                            oVar3.l0();
                        }
                        l0.p.V(h0VarC, s1.j.f31847f, oVar3);
                        l0.p.V(e1VarO2, s1.j.f31846e, oVar3);
                        s1.h hVar2 = s1.j.f31848g;
                        if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i10))) {
                            l.c.r(i10, oVar3, i10, hVar2);
                        }
                        l.c.v(oVar3, aVarH2, oVar3, 0, 2058660585);
                        boolean z11 = !z10;
                        FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                        d1.m0 m0VarA = of.h0.a(12);
                        oVar3.W(5004770);
                        Object objM3 = oVar3.M();
                        if (objM3 == o0Var) {
                            objM3 = new lf.c(t0Var3, 13);
                            oVar3.i0(objM3);
                        }
                        oVar3.s(false);
                        int i11 = 7;
                        of.f0.j((kg.a) objM3, fillElement, z11, m0VarA, null, null, null, null, t0.f.b(oVar3, 232535094, new ef.b1(t0Var4, i11)), oVar3, 805306422, 496);
                        oVar = oVar3;
                        boolean zBooleanValue = ((Boolean) t0Var3.getValue()).booleanValue();
                        oVar.W(5004770);
                        Object objM4 = oVar.M();
                        if (objM4 == o0Var) {
                            objM4 = new lf.c(t0Var3, 14);
                            oVar.i0(objM4);
                        }
                        oVar.s(false);
                        j0.t1.d(zBooleanValue, (kg.a) objM4, androidx.compose.foundation.layout.c.i(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 320, 1), 0L, null, null, t0.f.b(oVar, -1974339977, new bf.r2(i11, (Object) pdVar, (Object) t0Var3, t0Var4)), oVar, 1573296, 56);
                        l.c.w(oVar, false, true, false, false);
                        oVar.s(false);
                    }
                    if (pdVar.f4604d.contains((String) t0Var4.getValue())) {
                        oVar.W(-192763158);
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI = context2.getString(R.string.t_cbe610f0d9);
                            } catch (Throwable th3) {
                                objI = n5.i(th3);
                            }
                            str = (String) (objI instanceof vf.h ? null : objI);
                            if (str == null) {
                                str = "Not Stable";
                            }
                        } else {
                            str = "Not Stable";
                        }
                        a7.b(str, null, of.k.A, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                        z2 = false;
                    } else {
                        z2 = false;
                        oVar.W(-1680555099);
                    }
                    oVar.s(z2);
                    if (sg.k.s0((String) t0Var4.getValue()) || pdVar.f4606f.isEmpty() || pdVar.f4606f.contains((String) t0Var4.getValue())) {
                        oVar.W(-1680061083);
                        oVar.s(false);
                    } else {
                        oVar.W(-192753081);
                        a7.b(qf.c.b(new Object[]{wf.m.s0(wf.m.H0(pdVar.f4606f, yf.a.f36612c), null, null, null, null, 63), (String) t0Var4.getValue()}, R.string.t_d0891147d0, "McHost Supported plugins were tested on Minecraft %1$s. Plugins for %2$s are not tested yet."), null, of.k.A, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                        oVar.s(false);
                    }
                    break;
                } else {
                    oVar3.Q();
                }
                return vf.r.f34459a;
            case 4:
                boolean z12 = this.f573b;
                gf.u uVar = (gf.u) this.f575d;
                we.b bVar = (we.b) this.f574c;
                l0.h2 h2Var = (l0.h2) this.f576e;
                l0.t0 t0Var5 = (l0.t0) this.f577f;
                l0.o oVar4 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    boolean z13 = (z12 || ((gf.m) h2Var.getValue()).f22639k) ? false : true;
                    oVar4.W(-1746271574);
                    boolean zI2 = oVar4.i(uVar) | oVar4.g(bVar);
                    Object objM5 = oVar4.M();
                    if (zI2 || objM5 == l0.k.f26310a) {
                        objM5 = new r0(25, uVar, bVar, t0Var5);
                        oVar4.i0(objM5);
                    }
                    oVar4.s(false);
                    of.f0.o((kg.a) objM5, null, z13, null, null, null, null, lf.q.f27415u0, oVar4, 805306368, 506);
                }
                return vf.r.f34459a;
            default:
                ((Integer) obj2).getClass();
                q6.e((String) this.f575d, (String) this.f576e, (h1.f) this.f577f, this.f573b, (kg.a) this.f574c, (l0.o) obj, l0.p.X(1));
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ g3(pd pdVar, gf.z zVar, boolean z2, l0.t0 t0Var, l0.t0 t0Var2) {
        this.f575d = pdVar;
        this.f574c = zVar;
        this.f573b = z2;
        this.f576e = t0Var;
        this.f577f = t0Var2;
    }

    public /* synthetic */ g3(String str, h1.f fVar, boolean z2, kg.a aVar, t0.a aVar2, int i4) {
        this.f575d = str;
        this.f576e = fVar;
        this.f573b = z2;
        this.f574c = aVar;
        this.f577f = aVar2;
    }

    public /* synthetic */ g3(String str, String str2, h1.f fVar, boolean z2, kg.a aVar, int i4) {
        this.f575d = str;
        this.f576e = str2;
        this.f577f = fVar;
        this.f573b = z2;
        this.f574c = aVar;
    }

    public /* synthetic */ g3(kg.a aVar, l0.t0 t0Var, l0.t0 t0Var2, l0.x0 x0Var, boolean z2) {
        this.f575d = t0Var;
        this.f576e = t0Var2;
        this.f573b = z2;
        this.f577f = x0Var;
        this.f574c = aVar;
    }

    public /* synthetic */ g3(boolean z2, gf.u uVar, we.b bVar, l0.t0 t0Var, l0.t0 t0Var2) {
        this.f573b = z2;
        this.f575d = uVar;
        this.f574c = bVar;
        this.f576e = t0Var;
        this.f577f = t0Var2;
    }
}
