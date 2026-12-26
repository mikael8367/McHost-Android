package lf;

import android.content.Context;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a3 implements kg.e {
    public final /* synthetic */ Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26665a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f26666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f26667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1.r0 f26668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f26669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f26670f;

    public /* synthetic */ a3(boolean z2, t1.r0 r0Var, cf.l0 l0Var, boolean z8, boolean z10, kg.a aVar) {
        this.f26666b = z2;
        this.f26668d = r0Var;
        this.f26670f = l0Var;
        this.f26667c = z8;
        this.f26669e = z10;
        this.C = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x026d  */
    /* JADX WARN: Code duplicated, block: B:106:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:109:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:111:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:24:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00df  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:53:0x014c  */
    /* JADX WARN: Code duplicated, block: B:60:0x015d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0165  */
    /* JADX WARN: Code duplicated, block: B:68:0x018d  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:73:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:83:0x020d  */
    /* JADX WARN: Code duplicated, block: B:86:0x022a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0252  */
    /* JADX WARN: Code duplicated, block: B:96:0x0263  */
    /* JADX WARN: Code duplicated, block: B:97:0x0265  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        boolean z2;
        Context context;
        String str;
        Object objI;
        Context context2;
        String str2;
        l0.o oVar;
        int i4;
        Object objM;
        Context context3;
        String str3;
        boolean zI;
        Object objM2;
        boolean z8;
        Object objI2;
        Object obj3;
        boolean zI2;
        Object objM3;
        Object objI3;
        Context context4;
        Object objI4;
        switch (this.f26665a) {
            case 0:
                boolean z10 = this.f26666b;
                t1.r0 r0Var = this.f26668d;
                cf.l0 l0Var = (cf.l0) this.f26670f;
                boolean z11 = this.f26667c;
                boolean z12 = this.f26669e;
                kg.a aVar = (kg.a) this.C;
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else if (z10) {
                    oVar2.W(2083174580);
                    oVar2.W(-1633490746);
                    boolean zI3 = oVar2.i(r0Var) | oVar2.i(l0Var);
                    Object objM4 = oVar2.M();
                    if (zI3 || objM4 == l0.k.f26310a) {
                        objM4 = new af.c0(19, r0Var, l0Var);
                        oVar2.i0(objM4);
                    }
                    oVar2.s(false);
                    of.f0.a((kg.a) objM4, null, false, null, null, null, null, q.T0, oVar2, 805306368, 510);
                    oVar2.s(false);
                } else {
                    oVar2.W(154066997);
                    of.f0.a(aVar, null, (l0Var.f4187b == null || z11 || z12) ? false : true, null, null, null, null, t0.f.b(oVar2, -91471605, new bf.u2(3, z12)), oVar2, 805306368, 506);
                    oVar2.s(false);
                }
                break;
            default:
                boolean z13 = this.f26666b;
                boolean z14 = this.f26667c;
                t1.r0 r0Var2 = this.f26668d;
                String str4 = (String) this.f26670f;
                boolean z15 = this.f26669e;
                l0.t0 t0Var = (l0.t0) this.C;
                l0.o oVar3 = (l0.o) obj;
                int iIntValue = ((Integer) obj2).intValue();
                l0.o0 o0Var = l0.k.f26310a;
                if ((iIntValue & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    x0.l lVar = x0.l.f35300a;
                    x0.o oVarO = kb.a2.o(androidx.compose.foundation.layout.c.i(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 420, 1), kb.a2.l(oVar3));
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(10);
                    oVar3.W(-483455358);
                    q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar3);
                    oVar3.W(-1323940314);
                    int i10 = oVar3.P;
                    l0.e1 e1VarO = oVar3.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarO);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar);
                    } else {
                        oVar3.l0();
                    }
                    s1.h hVar = s1.j.f31847f;
                    l0.p.V(h0VarA, hVar, oVar3);
                    s1.h hVar2 = s1.j.f31846e;
                    l0.p.V(e1VarO, hVar2, oVar3);
                    s1.h hVar3 = s1.j.f31848g;
                    if (oVar3.O) {
                        z2 = z14;
                    } else {
                        z2 = z14;
                        if (!kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i10))) {
                        }
                        l.c.v(oVar3, aVarH, oVar3, 0, 2058660585);
                        if (z13) {
                            context4 = qf.c.f30553c;
                            if (context4 != null) {
                                try {
                                    objI4 = context4.getString(R.string.t_f61b6ffc21);
                                } catch (Throwable th2) {
                                    objI4 = cf.n5.i(th2);
                                }
                                if (objI4 instanceof vf.h) {
                                    objI4 = null;
                                }
                                str = (String) objI4;
                                if (str == null) {
                                    str = "Uses one available server slot. Restores all saved server files, including worlds and plugin data, with the same Paper version and fresh McHost settings. Remote access is not copied. External plugin databases cannot be restored.";
                                }
                            } else {
                                str = "Uses one available server slot. Restores all saved server files, including worlds and plugin data, with the same Paper version and fresh McHost settings. Remote access is not copied. External plugin databases cannot be restored.";
                            }
                        } else {
                            context = qf.c.f30553c;
                            if (context != null) {
                                try {
                                    objI = context.getString(R.string.t_f2b736c1b9);
                                } catch (Throwable th3) {
                                    objI = cf.n5.i(th3);
                                }
                                if (objI instanceof vf.h) {
                                    objI = null;
                                }
                                str = (String) objI;
                                if (str == null) {
                                    str = "Uses one available server slot. Restores the primary world with the same Paper version and fresh settings. Plugins, other worlds and remote access are not copied.";
                                }
                            } else {
                                str = "Uses one available server slot. Restores the primary world with the same Paper version and fresh settings. Plugins, other worlds and remote access are not copied.";
                            }
                        }
                        long j = of.k.f28743u;
                        j0.a7.b(str, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 384, 0, 131066);
                        context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI3 = context2.getString(R.string.t_85b0d7f7d0);
                            } catch (Throwable th4) {
                                objI3 = cf.n5.i(th4);
                            }
                            if (objI3 instanceof vf.h) {
                                objI3 = null;
                            }
                            str2 = (String) objI3;
                            if (str2 == null) {
                                str2 = "The original server stays unchanged. Paper may download libraries on first start.";
                            }
                        } else {
                            str2 = "The original server stays unchanged. Paper may download libraries on first start.";
                        }
                        j0.a7.b(str2, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 384, 0, 131066);
                        oVar = oVar3;
                        if (z2) {
                            oVar.W(1313389975);
                            oVar.W(-1633490746);
                            zI2 = oVar.i(r0Var2);
                            objM3 = oVar.M();
                            if (zI2 || objM3 == o0Var) {
                                objM3 = new kf.j0(r0Var2, 2);
                                oVar.i0(objM3);
                            }
                            z8 = false;
                            oVar.s(false);
                            x6.m((kg.a) objM3, oVar, 0);
                            oVar.s(false);
                        } else {
                            oVar.W(2060498976);
                            x0.f fVar2 = x0.b.F;
                            oVar.W(693286680);
                            q1.h0 h0VarA2 = x.a1.a(x.i.f35174a, fVar2, oVar);
                            oVar.W(-1323940314);
                            i4 = oVar.P;
                            l0.e1 e1VarO2 = oVar.o();
                            t0.a aVarH2 = q1.v0.h(lVar);
                            oVar.Z();
                            if (oVar.O) {
                                oVar.n(iVar);
                            } else {
                                oVar.l0();
                            }
                            l0.p.V(h0VarA2, hVar, oVar);
                            l0.p.V(e1VarO2, hVar2, oVar);
                            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                                l.c.r(i4, oVar, i4, hVar3);
                            }
                            l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
                            boolean zBooleanValue = ((Boolean) t0Var.getValue()).booleanValue();
                            oVar.W(5004770);
                            objM = oVar.M();
                            if (objM == o0Var) {
                                objM = new g2(t0Var, 23);
                                oVar.i0(objM);
                            }
                            oVar.s(false);
                            of.f0.b(zBooleanValue, (kg.c) objM, null, !z15, null, null, oVar, 48, 52);
                            context3 = qf.c.f30553c;
                            if (context3 != null) {
                                try {
                                    objI2 = context3.getString(R.string.t_3bdfdec0c9);
                                } catch (Throwable th5) {
                                    objI2 = cf.n5.i(th5);
                                }
                                if (objI2 instanceof vf.h) {
                                    obj3 = null;
                                } else {
                                    obj3 = objI2;
                                }
                                str3 = (String) obj3;
                                if (str3 == null) {
                                    str3 = "I accept the Minecraft EULA";
                                }
                            } else {
                                str3 = "I accept the Minecraft EULA";
                            }
                            j0.a7.b(str3, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
                            oVar = oVar;
                            l.c.w(oVar, false, true, false, false);
                            oVar.W(-1633490746);
                            zI = oVar.i(r0Var2);
                            objM2 = oVar.M();
                            if (zI || objM2 == o0Var) {
                                objM2 = new kf.j0(r0Var2, 3);
                                oVar.i0(objM2);
                            }
                            z8 = false;
                            oVar.s(false);
                            x6.g((kg.a) objM2, oVar, 0);
                            oVar.s(false);
                        }
                        if (str4 == null) {
                            oVar.W(2060832938);
                        } else {
                            oVar.W(2060832939);
                            l0.o oVar4 = oVar;
                            j0.a7.b(str4, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 384, 0, 131066);
                            oVar = oVar4;
                            z8 = false;
                        }
                        oVar.s(z8);
                        l.c.w(oVar, z8, true, z8, z8);
                    }
                    l.c.r(i10, oVar3, i10, hVar3);
                    l.c.v(oVar3, aVarH, oVar3, 0, 2058660585);
                    if (z13) {
                        context4 = qf.c.f30553c;
                        if (context4 != null) {
                            objI4 = context4.getString(R.string.t_f61b6ffc21);
                            if (objI4 instanceof vf.h) {
                                objI4 = null;
                            }
                            str = (String) objI4;
                            if (str == null) {
                                str = "Uses one available server slot. Restores all saved server files, including worlds and plugin data, with the same Paper version and fresh McHost settings. Remote access is not copied. External plugin databases cannot be restored.";
                            }
                        } else {
                            str = "Uses one available server slot. Restores all saved server files, including worlds and plugin data, with the same Paper version and fresh McHost settings. Remote access is not copied. External plugin databases cannot be restored.";
                        }
                    } else {
                        context = qf.c.f30553c;
                        if (context != null) {
                            objI = context.getString(R.string.t_f2b736c1b9);
                            if (objI instanceof vf.h) {
                                objI = null;
                            }
                            str = (String) objI;
                            if (str == null) {
                                str = "Uses one available server slot. Restores the primary world with the same Paper version and fresh settings. Plugins, other worlds and remote access are not copied.";
                            }
                        } else {
                            str = "Uses one available server slot. Restores the primary world with the same Paper version and fresh settings. Plugins, other worlds and remote access are not copied.";
                        }
                    }
                    long j10 = of.k.f28743u;
                    j0.a7.b(str, null, j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 384, 0, 131066);
                    context2 = qf.c.f30553c;
                    if (context2 != null) {
                        objI3 = context2.getString(R.string.t_85b0d7f7d0);
                        if (objI3 instanceof vf.h) {
                            objI3 = null;
                        }
                        str2 = (String) objI3;
                        if (str2 == null) {
                            str2 = "The original server stays unchanged. Paper may download libraries on first start.";
                        }
                    } else {
                        str2 = "The original server stays unchanged. Paper may download libraries on first start.";
                    }
                    j0.a7.b(str2, null, j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 384, 0, 131066);
                    oVar = oVar3;
                    if (z2) {
                        oVar.W(1313389975);
                        oVar.W(-1633490746);
                        zI2 = oVar.i(r0Var2);
                        objM3 = oVar.M();
                        if (zI2) {
                            objM3 = new kf.j0(r0Var2, 2);
                            oVar.i0(objM3);
                        } else {
                            objM3 = new kf.j0(r0Var2, 2);
                            oVar.i0(objM3);
                        }
                        z8 = false;
                        oVar.s(false);
                        x6.m((kg.a) objM3, oVar, 0);
                        oVar.s(false);
                    } else {
                        oVar.W(2060498976);
                        x0.f fVar3 = x0.b.F;
                        oVar.W(693286680);
                        q1.h0 h0VarA3 = x.a1.a(x.i.f35174a, fVar3, oVar);
                        oVar.W(-1323940314);
                        i4 = oVar.P;
                        l0.e1 e1VarO3 = oVar.o();
                        t0.a aVarH3 = q1.v0.h(lVar);
                        oVar.Z();
                        if (oVar.O) {
                            oVar.n(iVar);
                        } else {
                            oVar.l0();
                        }
                        l0.p.V(h0VarA3, hVar, oVar);
                        l0.p.V(e1VarO3, hVar2, oVar);
                        if (oVar.O) {
                            l.c.r(i4, oVar, i4, hVar3);
                        } else {
                            l.c.r(i4, oVar, i4, hVar3);
                        }
                        l.c.v(oVar, aVarH3, oVar, 0, 2058660585);
                        boolean zBooleanValue2 = ((Boolean) t0Var.getValue()).booleanValue();
                        oVar.W(5004770);
                        objM = oVar.M();
                        if (objM == o0Var) {
                            objM = new g2(t0Var, 23);
                            oVar.i0(objM);
                        }
                        oVar.s(false);
                        of.f0.b(zBooleanValue2, (kg.c) objM, null, !z15, null, null, oVar, 48, 52);
                        context3 = qf.c.f30553c;
                        if (context3 != null) {
                            objI2 = context3.getString(R.string.t_3bdfdec0c9);
                            if (objI2 instanceof vf.h) {
                                obj3 = null;
                            } else {
                                obj3 = objI2;
                            }
                            str3 = (String) obj3;
                            if (str3 == null) {
                                str3 = "I accept the Minecraft EULA";
                            }
                        } else {
                            str3 = "I accept the Minecraft EULA";
                        }
                        j0.a7.b(str3, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
                        oVar = oVar;
                        l.c.w(oVar, false, true, false, false);
                        oVar.W(-1633490746);
                        zI = oVar.i(r0Var2);
                        objM2 = oVar.M();
                        if (zI) {
                            objM2 = new kf.j0(r0Var2, 3);
                            oVar.i0(objM2);
                        } else {
                            objM2 = new kf.j0(r0Var2, 3);
                            oVar.i0(objM2);
                        }
                        z8 = false;
                        oVar.s(false);
                        x6.g((kg.a) objM2, oVar, 0);
                        oVar.s(false);
                    }
                    if (str4 == null) {
                        oVar.W(2060832938);
                    } else {
                        oVar.W(2060832939);
                        l0.o oVar5 = oVar;
                        j0.a7.b(str4, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar5, 384, 0, 131066);
                        oVar = oVar5;
                        z8 = false;
                    }
                    oVar.s(z8);
                    l.c.w(oVar, z8, true, z8, z8);
                }
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ a3(boolean z2, boolean z8, t1.r0 r0Var, String str, boolean z10, l0.t0 t0Var) {
        this.f26666b = z2;
        this.f26667c = z8;
        this.f26668d = r0Var;
        this.f26670f = str;
        this.f26669e = z10;
        this.C = t0Var;
    }
}
