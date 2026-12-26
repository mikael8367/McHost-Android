package androidx.compose.animation;

import com.unity3d.services.UnityAdsConstants;
import d0.y1;
import gf.m1;
import kg.c;
import kg.e;
import kg.f;
import kotlin.jvm.internal.m;
import l0.a1;
import l0.e1;
import l0.i1;
import l0.k;
import l0.o0;
import l0.p;
import l0.r1;
import lf.p3;
import m2.i;
import q1.h0;
import q1.k0;
import q1.v0;
import s.c0;
import s.d0;
import s.n0;
import s.q;
import s.u;
import s.v;
import s.x;
import s1.h;
import s1.j;
import t.c1;
import t.d1;
import t.g0;
import t.t0;
import t.y0;
import x.t;
import x0.l;
import x0.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final void a(y0 y0Var, c cVar, o oVar, c0 c0Var, d0 d0Var, e eVar, t0.a aVar, l0.o oVar2, int i4) {
        int i10;
        boolean z2;
        boolean z8;
        t0 t0VarI;
        boolean z10;
        t0 t0VarI2;
        boolean z11;
        t0 t0VarI3;
        boolean z12;
        t0 t0VarI4;
        o0 o0Var = o0.f26392e;
        a1 a1Var = y0Var.f32481c;
        oVar2.X(-891967166);
        if ((i4 & 14) == 0) {
            i10 = (oVar2.g(y0Var) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 112) == 0) {
            i10 |= oVar2.i(cVar) ? 32 : 16;
        }
        if ((i4 & 896) == 0) {
            i10 |= oVar2.g(oVar) ? 256 : 128;
        }
        if ((i4 & 7168) == 0) {
            i10 |= oVar2.g(c0Var) ? 2048 : 1024;
        }
        if ((57344 & i4) == 0) {
            i10 |= oVar2.g(d0Var) ? 16384 : 8192;
        }
        if ((458752 & i4) == 0) {
            i10 |= oVar2.i(eVar) ? 131072 : 65536;
        }
        int i11 = i10 | 1572864;
        if ((29360128 & i4) == 0) {
            i11 |= oVar2.i(aVar) ? 8388608 : 4194304;
        }
        if ((23967451 & i11) == 4793490 && oVar2.E()) {
            oVar2.Q();
        } else if (((Boolean) cVar.invoke(a1Var.getValue())).booleanValue() || ((Boolean) cVar.invoke(y0Var.b())).booleanValue() || y0Var.d()) {
            oVar2.W(1215497572);
            oVar2.W(1157296644);
            boolean zG = oVar2.g(y0Var);
            Object objM = oVar2.M();
            Object obj = k.f26310a;
            if (zG || objM == obj) {
                objM = y0Var.b();
                oVar2.i0(objM);
            }
            oVar2.s(false);
            if (y0Var.d()) {
                objM = y0Var.b();
            }
            oVar2.W(-466616829);
            u uVarD = d(y0Var, cVar, objM, oVar2);
            oVar2.s(false);
            Object value = a1Var.getValue();
            oVar2.W(-466616829);
            u uVarD2 = d(y0Var, cVar, value, oVar2);
            oVar2.s(false);
            oVar2.W(-198307638);
            oVar2.W(1157296644);
            boolean zG2 = oVar2.g(y0Var);
            Object objM2 = oVar2.M();
            if (zG2 || objM2 == obj) {
                z2 = false;
                objM2 = new y0(new g0(uVarD), l.c.n(new StringBuilder(), y0Var.f32480b, " > EnterExitTransition"), 0);
                oVar2.i0(objM2);
            } else {
                z2 = false;
            }
            oVar2.s(z2);
            y0 y0Var2 = (y0) objM2;
            oVar2.W(1951131101);
            boolean zG3 = oVar2.g(y0Var) | oVar2.g(y0Var2);
            Object objM3 = oVar2.M();
            if (zG3 || objM3 == obj) {
                objM3 = new p3(18, y0Var, y0Var2);
                oVar2.i0(objM3);
            }
            oVar2.s(false);
            p.e(y0Var2, (c) objM3, oVar2);
            if (y0Var.d()) {
                y0Var2.g(uVarD, uVarD2);
            } else {
                y0Var2.h(uVarD2, oVar2, 0);
                y0Var2.j.setValue(Boolean.FALSE);
            }
            oVar2.s(false);
            oVar2.s(false);
            Object objR = p.R(eVar, oVar2);
            Object objB = y0Var2.b();
            a1 a1Var2 = y0Var2.f32481c;
            Object objInvoke = eVar.invoke(objB, a1Var2.getValue());
            oVar2.W(-311852107);
            boolean zG4 = oVar2.g(y0Var2) | oVar2.g(objR);
            Object objM4 = oVar2.M();
            ag.c cVar2 = null;
            if (zG4 || objM4 == obj) {
                objM4 = new m1(y0Var2, objR, cVar2, 26);
                oVar2.i0(objM4);
            }
            oVar2.s(false);
            l0.t0 t0VarO = p.O(objInvoke, (e) objM4, oVar2);
            Object objB2 = y0Var2.b();
            u uVar = u.f31766c;
            if (objB2 != uVar || a1Var2.getValue() != uVar || !((Boolean) t0VarO.getValue()).booleanValue()) {
                oVar2.W(1157296644);
                boolean zG5 = oVar2.g(y0Var);
                Object objM5 = oVar2.M();
                if (zG5 || objM5 == obj) {
                    objM5 = new q();
                    oVar2.i0(objM5);
                }
                oVar2.s(false);
                q qVar = (q) objM5;
                c1 c1Var = x.f31777a;
                oVar2.W(914000546);
                oVar2.W(21614502);
                oVar2.W(1157296644);
                boolean zG6 = oVar2.g(y0Var2);
                Object objM6 = oVar2.M();
                if (zG6 || objM6 == obj) {
                    objM6 = p.M(c0Var, o0Var);
                    oVar2.i0(objM6);
                }
                oVar2.s(false);
                l0.t0 t0Var = (l0.t0) objM6;
                Object objB3 = y0Var2.b();
                Object value2 = a1Var2.getValue();
                u uVar2 = u.f31765b;
                if (objB3 == value2 && y0Var2.b() == uVar2) {
                    if (y0Var2.d()) {
                        t0Var.setValue(c0Var);
                    } else {
                        t0Var.setValue(c0.f31695b);
                    }
                } else if (a1Var2.getValue() == uVar2) {
                    t0Var.setValue(((c0) t0Var.getValue()).a(c0Var));
                }
                c0 c0Var2 = (c0) t0Var.getValue();
                oVar2.s(false);
                oVar2.W(-1363864804);
                oVar2.W(1157296644);
                boolean zG7 = oVar2.g(y0Var2);
                Object objM7 = oVar2.M();
                if (zG7 || objM7 == obj) {
                    objM7 = p.M(d0Var, o0Var);
                    oVar2.i0(objM7);
                }
                oVar2.s(false);
                l0.t0 t0Var2 = (l0.t0) objM7;
                if (y0Var2.b() == a1Var2.getValue() && y0Var2.b() == uVar2) {
                    if (y0Var2.d()) {
                        t0Var2.setValue(d0Var);
                    } else {
                        t0Var2.setValue(d0.f31703b);
                    }
                } else if (a1Var2.getValue() != uVar2) {
                    t0Var2.setValue(((d0) t0Var2.getValue()).a(d0Var));
                }
                d0 d0Var2 = (d0) t0Var2.getValue();
                oVar2.s(false);
                n0 n0Var = c0Var2.f31696a;
                boolean z13 = (n0Var.f31745b == null && d0Var2.f31705a.f31745b == null) ? false : true;
                boolean z14 = (n0Var.f31746c == null && d0Var2.f31705a.f31746c == null) ? false : true;
                int i12 = 1;
                oVar2.W(1657242209);
                if (z13) {
                    int i13 = i.f28111c;
                    c1 c1Var2 = d1.f32367g;
                    oVar2.W(-492369756);
                    Object objM8 = oVar2.M();
                    if (objM8 == obj) {
                        objM8 = "Built-in slide";
                        oVar2.i0("Built-in slide");
                    }
                    z8 = false;
                    oVar2.s(false);
                    t0VarI = t.c.i(y0Var2, c1Var2, (String) objM8, oVar2, 0);
                } else {
                    z8 = false;
                    t0VarI = null;
                }
                oVar2.s(z8);
                oVar2.W(1657242379);
                if (z14) {
                    c1 c1Var3 = d1.f32368h;
                    oVar2.W(-492369756);
                    Object objM9 = oVar2.M();
                    if (objM9 == obj) {
                        objM9 = "Built-in shrink/expand";
                        oVar2.i0("Built-in shrink/expand");
                    }
                    z10 = false;
                    oVar2.s(false);
                    t0VarI2 = t.c.i(y0Var2, c1Var3, (String) objM9, oVar2, 0);
                } else {
                    z10 = false;
                    t0VarI2 = null;
                }
                oVar2.s(z10);
                oVar2.W(1657242547);
                if (z14) {
                    int i14 = i.f28111c;
                    c1 c1Var4 = d1.f32367g;
                    oVar2.W(-492369756);
                    Object objM10 = oVar2.M();
                    if (objM10 == obj) {
                        objM10 = "Built-in InterruptionHandlingOffset";
                        oVar2.i0("Built-in InterruptionHandlingOffset");
                    }
                    z11 = false;
                    oVar2.s(false);
                    t0VarI3 = t.c.i(y0Var2, c1Var4, (String) objM10, oVar2, 0);
                } else {
                    z11 = false;
                    t0VarI3 = null;
                }
                oVar2.s(z11);
                n0 n0Var2 = d0Var2.f31705a;
                boolean z15 = !z14;
                oVar2.W(642253525);
                boolean z16 = (n0Var.f31744a == null && d0Var2.f31705a.f31744a == null) ? false : true;
                oVar2.W(-1158245383);
                if (z16) {
                    c1 c1Var5 = d1.f32361a;
                    oVar2.W(-492369756);
                    Object objM11 = oVar2.M();
                    if (objM11 == obj) {
                        objM11 = "Built-in alpha";
                        oVar2.i0("Built-in alpha");
                    }
                    z12 = false;
                    oVar2.s(false);
                    t0VarI4 = t.c.i(y0Var2, c1Var5, (String) objM11, oVar2, 0);
                } else {
                    z12 = false;
                    t0VarI4 = null;
                }
                oVar2.s(z12);
                oVar2.W(-1158245186);
                oVar2.s(z12);
                v vVar = new v(t0VarI4, null, y0Var2, c0Var2, d0Var2, null);
                oVar2.s(z12);
                l lVar = l.f35300a;
                o oVarJ = androidx.compose.ui.graphics.a.b(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, !z15, 126975).j(new EnterExitTransitionElement(y0Var2, t0VarI2, t0VarI3, t0VarI, c0Var2, d0Var2, vVar));
                oVar2.s(false);
                o oVarJ2 = oVar.j(oVarJ.j(lVar));
                oVar2.W(-492369756);
                Object objM12 = oVar2.M();
                if (objM12 == obj) {
                    objM12 = new k0(qVar, i12);
                    oVar2.i0(objM12);
                }
                oVar2.s(false);
                h0 h0Var = (h0) objM12;
                oVar2.W(-1323940314);
                int i15 = oVar2.P;
                e1 e1VarO = oVar2.o();
                s1.k.f31854y.getClass();
                kg.a aVar2 = j.f31843b;
                t0.a aVarH = v0.h(oVarJ2);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(aVar2);
                } else {
                    oVar2.l0();
                }
                p.V(h0Var, j.f31847f, oVar2);
                p.V(e1VarO, j.f31846e, oVar2);
                h hVar = j.f31848g;
                if (oVar2.O || !m.a(oVar2.M(), Integer.valueOf(i15))) {
                    l.c.r(i15, oVar2, i15, hVar);
                }
                l.c.s(0, aVarH, new r1(oVar2), oVar2, 2058660585);
                aVar.invoke(qVar, oVar2, Integer.valueOf(((i11 >> 18) & 112) | 8));
                oVar2.s(false);
                oVar2.s(true);
                oVar2.s(false);
            }
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new s.m(y0Var, cVar, oVar, c0Var, d0Var, eVar, aVar, i4);
        }
    }

    public static final void b(t tVar, boolean z2, o oVar, c0 c0Var, d0 d0Var, String str, t0.a aVar, l0.o oVar2, int i4, int i10) {
        int i11;
        t0.a aVar2;
        c0 c0Var2;
        d0 d0Var2;
        String str2;
        oVar2.X(1766503102);
        if ((i4 & 112) == 0) {
            i11 = (oVar2.h(z2) ? 32 : 16) | i4;
        } else {
            i11 = i4;
        }
        int i12 = i11 | 384;
        int i13 = i10 & 4;
        if (i13 != 0) {
            i12 = i11 | 3456;
        } else if ((i4 & 7168) == 0) {
            i12 |= oVar2.g(c0Var) ? 2048 : 1024;
        }
        int i14 = i10 & 8;
        if (i14 != 0) {
            i12 |= 24576;
        } else if ((i4 & 57344) == 0) {
            i12 |= oVar2.g(d0Var) ? 16384 : 8192;
        }
        int i15 = i12 | 196608;
        if ((3670016 & i4) == 0) {
            aVar2 = aVar;
            i15 |= oVar2.i(aVar2) ? 1048576 : 524288;
        } else {
            aVar2 = aVar;
        }
        if ((2995921 & i15) == 599184 && oVar2.E()) {
            oVar2.Q();
            c0Var2 = c0Var;
            d0Var2 = d0Var;
            str2 = str;
        } else {
            c0 c0VarA = i13 != 0 ? x.b(null, 3).a(x.a(null, 15)) : c0Var;
            d0 d0VarA = i14 != 0 ? x.c(null, 3).a(x.d(null, 15)) : d0Var;
            int i16 = i15 >> 3;
            y0 y0VarR = t.c.r(Boolean.valueOf(z2), "AnimatedVisibility", oVar2, (i16 & 14) | ((i15 >> 12) & 112));
            int i17 = (i15 & 57344) | (i15 & 896) | 48 | (i15 & 7168) | (i16 & 458752);
            c0 c0Var3 = c0VarA;
            c(y0VarR, c0Var3, d0VarA, aVar2, oVar2, i17);
            oVar = l.f35300a;
            c0Var2 = c0Var3;
            d0Var2 = d0VarA;
            str2 = "AnimatedVisibility";
        }
        o oVar3 = oVar;
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new s.o(tVar, z2, oVar3, c0Var2, d0Var2, str2, aVar, i4, i10);
        }
    }

    public static final void c(y0 y0Var, c0 c0Var, d0 d0Var, t0.a aVar, l0.o oVar, int i4) {
        int i10;
        l0.o oVar2;
        y0 y0Var2;
        c0 c0Var2;
        d0 d0Var2;
        t0.a aVar2;
        s.c cVar = s.c.f31690c;
        oVar.X(429978603);
        if ((i4 & 14) == 0) {
            i10 = (oVar.g(y0Var) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 112) == 0) {
            i10 |= oVar.i(cVar) ? 32 : 16;
        }
        int i11 = i4 & 896;
        l lVar = l.f35300a;
        if (i11 == 0) {
            i10 |= oVar.g(lVar) ? 256 : 128;
        }
        if ((i4 & 7168) == 0) {
            i10 |= oVar.g(c0Var) ? 2048 : 1024;
        }
        if ((i4 & 57344) == 0) {
            i10 |= oVar.g(d0Var) ? 16384 : 8192;
        }
        if ((458752 & i4) == 0) {
            i10 |= oVar.i(aVar) ? 131072 : 65536;
        }
        if ((374491 & i10) == 74898 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
            aVar2 = aVar;
            d0Var2 = d0Var;
            c0Var2 = c0Var;
            y0Var2 = y0Var;
        } else {
            oVar.W(-311853878);
            boolean zI = oVar.i(cVar) | oVar.g(y0Var);
            Object objM = oVar.M();
            if (zI || objM == k.f26310a) {
                objM = new y1(y0Var, 6);
                oVar.i0(objM);
            }
            oVar.s(false);
            oVar2 = oVar;
            a(y0Var, cVar, androidx.compose.ui.layout.a.b(lVar, (f) objM), c0Var, d0Var, s.f.f31710c, aVar, oVar2, (57344 & i10) | 196608 | (i10 & 14) | (i10 & 112) | (i10 & 7168) | ((i10 << 6) & 29360128));
            y0Var2 = y0Var;
            c0Var2 = c0Var;
            d0Var2 = d0Var;
            aVar2 = aVar;
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new f0.c0(y0Var2, c0Var2, d0Var2, aVar2, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0025  */
    /* JADX WARN: Code duplicated, block: B:9:0x0037  */
    public static final u d(y0 y0Var, c cVar, Object obj, l0.o oVar) throws Throwable {
        oVar.W(361571134);
        oVar.U(-721835388, y0Var);
        boolean zD = y0Var.d();
        u uVar = u.f31764a;
        u uVar2 = u.f31766c;
        u uVar3 = u.f31765b;
        if (!zD) {
            oVar.W(-492369756);
            Object objM = oVar.M();
            if (objM == k.f26310a) {
                objM = p.M(Boolean.FALSE, o0.f26392e);
                oVar.i0(objM);
            }
            oVar.s(false);
            l0.t0 t0Var = (l0.t0) objM;
            if (((Boolean) cVar.invoke(y0Var.b())).booleanValue()) {
                t0Var.setValue(Boolean.TRUE);
            }
            if (((Boolean) cVar.invoke(obj)).booleanValue()) {
                uVar = uVar3;
            } else if (((Boolean) t0Var.getValue()).booleanValue()) {
                uVar = uVar2;
            }
        } else if (((Boolean) cVar.invoke(obj)).booleanValue()) {
            uVar = uVar3;
        } else if (((Boolean) cVar.invoke(y0Var.b())).booleanValue()) {
            uVar = uVar2;
        }
        oVar.s(false);
        oVar.s(false);
        return uVar;
    }
}
