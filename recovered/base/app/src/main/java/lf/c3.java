package lf;

import android.content.Context;
import cf.xd;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c3 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gf.u f26791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f26792c;

    public /* synthetic */ c3(gf.u uVar, l0.t0 t0Var, int i4) {
        this.f26790a = i4;
        this.f26791b = uVar;
        this.f26792c = t0Var;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:154:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:27:0x0083  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String str;
        l0.o0 o0Var;
        boolean z2;
        boolean z8;
        Object objI;
        Object objI2;
        String str2;
        Object objI3;
        Object objI4;
        String str3;
        Object objI5;
        switch (this.f26790a) {
            case 0:
                x0.l lVar = x0.l.f35300a;
                l0.t0 t0Var = this.f26792c;
                final gf.u uVar = this.f26791b;
                y.c item = (y.c) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                x0.e eVar = x0.b.H;
                l0.o0 o0Var2 = l0.k.f26310a;
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue & 17) == 16 && oVar.E()) {
                    oVar.Q();
                } else {
                    qf.a1.c(0, oVar);
                    if (sg.k.s0(((gf.m) t0Var.getValue()).f22631b) && ((gf.m) t0Var.getValue()).f22654z == xd.f5285c) {
                        String str4 = "No plugins found for this Minecraft version.";
                        if (((gf.m) t0Var.getValue()).f22648t) {
                            oVar.W(788694588);
                            Context context = qf.c.f30553c;
                            if (context != null) {
                                try {
                                    objI4 = context.getString(R.string.t_aa74b8eaa6);
                                } catch (Throwable th2) {
                                    objI4 = cf.n5.i(th2);
                                }
                                String str5 = (String) (objI4 instanceof vf.h ? null : objI4);
                                if (str5 != null) {
                                    str4 = str5;
                                }
                            }
                            j0.a7.b(str4, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
                            oVar.s(false);
                        } else if (((gf.m) t0Var.getValue()).f22647s) {
                            oVar.W(788700274);
                            oVar.W(-483455358);
                            q1.h0 h0VarA = x.s.a(x.i.f35176c, eVar, oVar);
                            oVar.W(-1323940314);
                            int i4 = oVar.P;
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
                            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                                l.c.r(i4, oVar, i4, hVar);
                            }
                            l.c.v(oVar, aVarH, oVar, 0, 2058660585);
                            Context context2 = qf.c.f30553c;
                            if (context2 != null) {
                                try {
                                    objI3 = context2.getString(R.string.t_170b53aa7b);
                                } catch (Throwable th3) {
                                    objI3 = cf.n5.i(th3);
                                }
                                str2 = (String) (objI3 instanceof vf.h ? null : objI3);
                                if (str2 == null) {
                                    str2 = "No tested plugins found. McHost may not have tested plugins for this Minecraft version yet.";
                                }
                            } else {
                                str2 = "No tested plugins found. McHost may not have tested plugins for this Minecraft version yet.";
                            }
                            j0.a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
                            oVar.W(5004770);
                            boolean zI = oVar.i(uVar);
                            Object objM = oVar.M();
                            if (zI || objM == o0Var2) {
                                final int i10 = 2;
                                objM = new kg.a() { // from class: lf.e3
                                    @Override // kg.a
                                    public final Object invoke() {
                                        switch (i10) {
                                            case 0:
                                                uVar.i(new af.i(xd.f5285c, 25));
                                                break;
                                            case 1:
                                                uVar.j(false);
                                                break;
                                            default:
                                                uVar.j(false);
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                };
                                oVar.i0(objM);
                            }
                            oVar.s(false);
                            of.f0.o((kg.a) objM, null, false, null, null, null, null, q.C0, oVar, 805306368, 510);
                            l.c.w(oVar, false, true, false, false);
                            oVar.s(false);
                        } else {
                            oVar.W(788712092);
                            Context context3 = qf.c.f30553c;
                            if (context3 != null) {
                                try {
                                    objI2 = context3.getString(R.string.t_aa74b8eaa6);
                                } catch (Throwable th4) {
                                    objI2 = cf.n5.i(th4);
                                }
                                String str6 = (String) (objI2 instanceof vf.h ? null : objI2);
                                if (str6 != null) {
                                    str4 = str6;
                                }
                            }
                            j0.a7.b(str4, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
                            oVar.s(false);
                        }
                    } else {
                        oVar.W(788670767);
                        oVar.W(-483455358);
                        q1.h0 h0VarA2 = x.s.a(x.i.f35176c, eVar, oVar);
                        oVar.W(-1323940314);
                        int i11 = oVar.P;
                        l0.e1 e1VarO2 = oVar.o();
                        s1.k.f31854y.getClass();
                        s1.i iVar2 = s1.j.f31843b;
                        t0.a aVarH2 = q1.v0.h(lVar);
                        oVar.Z();
                        if (oVar.O) {
                            oVar.n(iVar2);
                        } else {
                            oVar.l0();
                        }
                        l0.p.V(h0VarA2, s1.j.f31847f, oVar);
                        l0.p.V(e1VarO2, s1.j.f31846e, oVar);
                        s1.h hVar2 = s1.j.f31848g;
                        if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                            l.c.r(i11, oVar, i11, hVar2);
                        }
                        l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
                        Context context4 = qf.c.f30553c;
                        if (context4 != null) {
                            try {
                                objI = context4.getString(R.string.rz_empty_plugins);
                            } catch (Throwable th5) {
                                objI = cf.n5.i(th5);
                            }
                            str = (String) (objI instanceof vf.h ? null : objI);
                            if (str == null) {
                                str = "Nothing matches this search or category. Try other words or the category All.";
                            }
                        } else {
                            str = "Nothing matches this search or category. Try other words or the category All.";
                        }
                        j0.a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
                        if (((gf.m) t0Var.getValue()).f22654z != xd.f5285c) {
                            oVar.W(-1997516746);
                            oVar.W(5004770);
                            boolean zI2 = oVar.i(uVar);
                            Object objM2 = oVar.M();
                            if (zI2 || objM2 == o0Var2) {
                                final int i12 = 0;
                                objM2 = new kg.a() { // from class: lf.e3
                                    @Override // kg.a
                                    public final Object invoke() {
                                        switch (i12) {
                                            case 0:
                                                uVar.i(new af.i(xd.f5285c, 25));
                                                break;
                                            case 1:
                                                uVar.j(false);
                                                break;
                                            default:
                                                uVar.j(false);
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                };
                                oVar.i0(objM2);
                            }
                            oVar.s(false);
                            z2 = false;
                            o0Var = o0Var2;
                            of.f0.o((kg.a) objM2, null, false, null, null, null, null, q.A0, oVar, 805306368, 510);
                        } else {
                            o0Var = o0Var2;
                            z2 = false;
                            oVar.W(-1793254028);
                        }
                        oVar.s(z2);
                        if (!((gf.m) t0Var.getValue()).f22647s || ((gf.m) t0Var.getValue()).f22648t) {
                            z8 = false;
                            oVar.W(-1793059596);
                        } else {
                            oVar.W(-1997507343);
                            oVar.W(5004770);
                            boolean zI3 = oVar.i(uVar);
                            Object objM3 = oVar.M();
                            if (zI3 || objM3 == o0Var) {
                                final int i13 = 1;
                                objM3 = new kg.a() { // from class: lf.e3
                                    @Override // kg.a
                                    public final Object invoke() {
                                        switch (i13) {
                                            case 0:
                                                uVar.i(new af.i(xd.f5285c, 25));
                                                break;
                                            case 1:
                                                uVar.j(false);
                                                break;
                                            default:
                                                uVar.j(false);
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                };
                                oVar.i0(objM3);
                            }
                            z8 = false;
                            oVar.s(false);
                            of.f0.o((kg.a) objM3, null, false, null, null, null, null, q.B0, oVar, 805306368, 510);
                        }
                        oVar.s(z8);
                        l.c.w(oVar, z8, true, z8, z8);
                        oVar.s(z8);
                    }
                }
                break;
            case 1:
                gf.u uVar2 = this.f26791b;
                l0.t0 t0Var2 = this.f26792c;
                y.c item2 = (y.c) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item2, "$this$item");
                if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    j0.a7.b(qf.c.b(new Object[]{Integer.valueOf(((gf.m) t0Var2.getValue()).f22641m.size())}, R.string.t_9e3f5e9e80, "Managed plugins (%1$s)"), null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 384, 0, 131066);
                    oVar2.W(5004770);
                    boolean zI4 = oVar2.i(uVar2);
                    Object objM4 = oVar2.M();
                    if (zI4 || objM4 == l0.k.f26310a) {
                        androidx.room.h0 h0Var = new androidx.room.h0(0, uVar2, gf.u.class, "checkUpdates", "checkUpdates()V", 0, 10);
                        oVar2.i0(h0Var);
                        objM4 = h0Var;
                    }
                    boolean z10 = false;
                    oVar2.s(false);
                    kg.a aVar = (kg.a) ((qg.e) objM4);
                    if (!((gf.m) t0Var2.getValue()).f22646r && !((gf.m) t0Var2.getValue()).f22639k) {
                        z10 = true;
                    }
                    of.f0.o(aVar, null, z10, null, null, null, null, t0.f.b(oVar2, -1820714517, new ef.b1(t0Var2, 9)), oVar2, 805306368, 506);
                }
                break;
            default:
                gf.u uVar3 = this.f26791b;
                l0.t0 t0Var3 = this.f26792c;
                y.c item3 = (y.c) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item3, "$this$item");
                if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    if (((gf.m) t0Var3.getValue()).f22636g) {
                        oVar3.W(1029644968);
                        jf.a.c(0, oVar3);
                    } else {
                        oVar3.W(1854236392);
                    }
                    oVar3.s(false);
                    int i14 = ((gf.m) t0Var3.getValue()).f22633d;
                    int i15 = ((gf.m) t0Var3.getValue()).f22635f;
                    boolean z11 = ((gf.m) t0Var3.getValue()).f22636g;
                    Context context5 = qf.c.f30553c;
                    if (context5 != null) {
                        try {
                            objI5 = context5.getString(R.string.t_ab2e26dd8b);
                        } catch (Throwable th6) {
                            objI5 = cf.n5.i(th6);
                        }
                        if (objI5 instanceof vf.h) {
                            objI5 = null;
                        }
                        str3 = (String) objI5;
                        if (str3 == null) {
                            str3 = "Plugins";
                        }
                    } else {
                        str3 = "Plugins";
                    }
                    oVar3.W(5004770);
                    boolean zI5 = oVar3.i(uVar3);
                    Object objM5 = oVar3.M();
                    if (zI5 || objM5 == l0.k.f26310a) {
                        df.y1 y1Var = new df.y1(1, uVar3, gf.u.class, "page", "page(I)V", 0, 12);
                        oVar3.i0(y1Var);
                        objM5 = y1Var;
                    }
                    oVar3.s(false);
                    x.g(i14, i15, 0, z11, str3, (kg.c) ((qg.e) objM5), oVar3, 0, 4);
                }
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ c3(l0.t0 t0Var, gf.u uVar) {
        this.f26790a = 0;
        this.f26792c = t0Var;
        this.f26791b = uVar;
    }
}
