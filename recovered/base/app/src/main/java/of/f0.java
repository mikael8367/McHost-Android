package of;

import cf.l3;
import cf.pj;
import cf.sj;
import cf.th;
import com.unity3d.services.UnityAdsConstants;
import d1.m0;
import gf.u2;
import j0.c2;
import j0.d2;
import j0.e2;
import j0.h1;
import j0.h5;
import j0.j2;
import j0.k1;
import j0.k2;
import j0.l6;
import j0.m2;
import j0.m4;
import j0.n0;
import j0.q5;
import j0.r5;
import j0.s1;
import j0.t1;
import j0.x4;
import j0.y3;
import j0.y4;
import j0.z0;
import java.util.HashMap;
import java.util.List;
import kb.a2;
import l0.e1;
import l0.i1;
import l0.o0;
import l0.r1;
import lf.b7;
import lf.g7;
import q1.v0;
import x.t0;
import x.u0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f28688a = new g0(3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1, 4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f28689b = th.F(new vf.g(0, 0), new vf.g(1, 0), new vf.g(2, 0), new vf.g(2, 1), new vf.g(2, 2), new vf.g(1, 2), new vf.g(0, 2), new vf.g(0, 1));

    /* JADX WARN: Code duplicated, block: B:102:0x0143  */
    /* JADX WARN: Code duplicated, block: B:105:0x0155  */
    /* JADX WARN: Code duplicated, block: B:110:0x0185  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:25:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:90:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0113  */
    /* JADX WARN: Code duplicated, block: B:92:0x0116  */
    /* JADX WARN: Code duplicated, block: B:94:0x0119  */
    /* JADX WARN: Code duplicated, block: B:96:0x011d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0125  */
    public static final void a(kg.a onClick, x0.o oVar, boolean z2, m0 m0Var, j0.m0 m0Var2, t0 t0Var, w.k kVar, kg.f content, l0.o oVar2, int i4, int i10) throws Throwable {
        int i11;
        x0.o oVar3;
        int i12;
        boolean z8;
        int i13;
        int i14;
        m0 m0Var3;
        int i15;
        j0.m0 m0Var4;
        int i16;
        t0 t0Var2;
        int i17;
        x0.o oVar4;
        Object objM;
        w.k kVar2;
        m0 m0Var5;
        j0.m0 m0Var6;
        t0 t0Var3;
        int i18;
        x0.o oVar5;
        boolean z10;
        boolean z11;
        j0.m0 m0Var7;
        t0 t0Var4;
        w.k kVar3;
        m0 m0Var8;
        x0.o oVar6;
        i1 i1VarW;
        int i19;
        kotlin.jvm.internal.m.f(onClick, "onClick");
        kotlin.jvm.internal.m.f(content, "content");
        oVar2.X(-1534482536);
        if ((i4 & 6) == 0) {
            i11 = (oVar2.i(onClick) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        int i20 = i10 & 2;
        if (i20 == 0) {
            if ((i4 & 48) == 0) {
                oVar3 = oVar;
                i11 |= oVar2.g(oVar3) ? 32 : 16;
            }
            i12 = i10 & 4;
            if (i12 != 0) {
                if ((i4 & 384) == 0) {
                    z8 = z2;
                    if (oVar2.h(z8)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i11 |= i13;
                }
                i14 = i10 & 8;
                if (i14 != 0) {
                    if ((i4 & 3072) == 0) {
                        m0Var3 = m0Var;
                        if (oVar2.g(m0Var3)) {
                            i15 = 2048;
                        } else {
                            i15 = 1024;
                        }
                        i11 |= i15;
                    }
                    if ((i4 & 24576) == 0) {
                        if ((i10 & 16) == 0) {
                            m0Var4 = m0Var2;
                            int i21 = oVar2.g(m0Var4) ? 16384 : 8192;
                            i11 |= i21;
                        } else {
                            m0Var4 = m0Var2;
                        }
                        i11 |= i21;
                    } else {
                        m0Var4 = m0Var2;
                    }
                    i16 = i11 | 1769472;
                    if ((12582912 & i4) == 0) {
                        if ((i10 & 128) == 0) {
                            t0Var2 = t0Var;
                            int i22 = oVar2.g(t0Var2) ? 8388608 : 4194304;
                            i16 |= i22;
                        } else {
                            t0Var2 = t0Var;
                        }
                        i16 |= i22;
                    } else {
                        t0Var2 = t0Var;
                    }
                    i17 = i16 | 100663296;
                    if ((805306368 & i4) == 0) {
                        if (oVar2.i(content)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i17 |= i19;
                    }
                    if ((306783379 & i17) == 306783378 || !oVar2.E()) {
                        oVar2.S();
                        if ((i4 & 1) != 0 || oVar2.C()) {
                            if (i20 != 0) {
                                oVar4 = x0.l.f35300a;
                            } else {
                                oVar4 = oVar3;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if (i14 != 0) {
                                m0Var3 = f28688a;
                            }
                            if ((i10 & 16) != 0) {
                                u0 u0Var = n0.f24398a;
                                oVar2.W(1449248637);
                                j0.m0 m0VarB = n0.b((j0.i1) oVar2.l(k1.f24278a));
                                oVar2.s(false);
                                i17 &= -57345;
                                m0Var4 = m0VarB;
                            }
                            if ((i10 & 128) != 0) {
                                i17 &= -29360129;
                                t0Var2 = n0.f24398a;
                            }
                            oVar2.W(1849434622);
                            objM = oVar2.M();
                            if (objM == l0.k.f26310a) {
                                objM = s.f0.v(oVar2);
                            }
                            oVar2.s(false);
                            kVar2 = (w.k) objM;
                            m0Var5 = m0Var3;
                            m0Var6 = m0Var4;
                            t0Var3 = t0Var2;
                            i18 = i17;
                            oVar5 = oVar4;
                            z10 = z8;
                        } else {
                            oVar2.Q();
                            if ((i10 & 16) != 0) {
                                i17 &= -57345;
                            }
                            if ((i10 & 128) != 0) {
                                i17 &= -29360129;
                            }
                            x0.o oVar7 = oVar3;
                            i18 = i17;
                            oVar5 = oVar7;
                            kVar2 = kVar;
                            z10 = z8;
                            m0Var5 = m0Var3;
                            m0Var6 = m0Var4;
                            t0Var3 = t0Var2;
                        }
                        oVar2.t();
                        t1.a(onClick, oVar5, z10, q(m0Var5), m0Var6, null, null, t0Var3, kVar2, content, oVar2, i18 & 2147476478);
                        z11 = z10;
                        m0Var7 = m0Var6;
                        t0Var4 = t0Var3;
                        kVar3 = kVar2;
                        m0Var8 = m0Var5;
                        oVar6 = oVar5;
                    } else {
                        oVar2.Q();
                        oVar6 = oVar3;
                        z11 = z8;
                        m0Var8 = m0Var3;
                        m0Var7 = m0Var4;
                        t0Var4 = t0Var2;
                        kVar3 = kVar;
                    }
                    i1VarW = oVar2.w();
                    if (i1VarW != null) {
                        i1VarW.f26296d = new x(onClick, oVar6, z11, m0Var8, m0Var7, t0Var4, kVar3, content, i4, i10, 1);
                    }
                }
                i11 |= 3072;
                m0Var3 = m0Var;
                if ((i4 & 24576) == 0) {
                    if ((i10 & 16) == 0) {
                        m0Var4 = m0Var2;
                        if (oVar2.g(m0Var4)) {
                        }
                        i11 |= i21;
                    } else {
                        m0Var4 = m0Var2;
                    }
                    i11 |= i21;
                } else {
                    m0Var4 = m0Var2;
                }
                i16 = i11 | 1769472;
                if ((12582912 & i4) == 0) {
                    if ((i10 & 128) == 0) {
                        t0Var2 = t0Var;
                        if (oVar2.g(t0Var2)) {
                        }
                        i16 |= i22;
                    } else {
                        t0Var2 = t0Var;
                    }
                    i16 |= i22;
                } else {
                    t0Var2 = t0Var;
                }
                i17 = i16 | 100663296;
                if ((805306368 & i4) == 0) {
                    if (oVar2.i(content)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i17 |= i19;
                }
                if ((306783379 & i17) == 306783378) {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var2 = n0.f24398a;
                            oVar2.W(1449248637);
                            j0.m0 m0VarB2 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarB2;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        kVar2 = (w.k) objM;
                        m0Var5 = m0Var3;
                        m0Var6 = m0Var4;
                        t0Var3 = t0Var2;
                        i18 = i17;
                        oVar5 = oVar4;
                        z10 = z8;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var3 = n0.f24398a;
                            oVar2.W(1449248637);
                            j0.m0 m0VarB3 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarB3;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        kVar2 = (w.k) objM;
                        m0Var5 = m0Var3;
                        m0Var6 = m0Var4;
                        t0Var3 = t0Var2;
                        i18 = i17;
                        oVar5 = oVar4;
                        z10 = z8;
                    }
                    oVar2.t();
                    t1.a(onClick, oVar5, z10, q(m0Var5), m0Var6, null, null, t0Var3, kVar2, content, oVar2, i18 & 2147476478);
                    z11 = z10;
                    m0Var7 = m0Var6;
                    t0Var4 = t0Var3;
                    kVar3 = kVar2;
                    m0Var8 = m0Var5;
                    oVar6 = oVar5;
                } else {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var4 = n0.f24398a;
                            oVar2.W(1449248637);
                            j0.m0 m0VarB4 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarB4;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        kVar2 = (w.k) objM;
                        m0Var5 = m0Var3;
                        m0Var6 = m0Var4;
                        t0Var3 = t0Var2;
                        i18 = i17;
                        oVar5 = oVar4;
                        z10 = z8;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var5 = n0.f24398a;
                            oVar2.W(1449248637);
                            j0.m0 m0VarB5 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarB5;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        kVar2 = (w.k) objM;
                        m0Var5 = m0Var3;
                        m0Var6 = m0Var4;
                        t0Var3 = t0Var2;
                        i18 = i17;
                        oVar5 = oVar4;
                        z10 = z8;
                    }
                    oVar2.t();
                    t1.a(onClick, oVar5, z10, q(m0Var5), m0Var6, null, null, t0Var3, kVar2, content, oVar2, i18 & 2147476478);
                    z11 = z10;
                    m0Var7 = m0Var6;
                    t0Var4 = t0Var3;
                    kVar3 = kVar2;
                    m0Var8 = m0Var5;
                    oVar6 = oVar5;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new x(onClick, oVar6, z11, m0Var8, m0Var7, t0Var4, kVar3, content, i4, i10, 1);
                }
            }
            i11 |= 384;
            z8 = z2;
            i14 = i10 & 8;
            if (i14 != 0) {
                if ((i4 & 3072) == 0) {
                    m0Var3 = m0Var;
                    if (oVar2.g(m0Var3)) {
                        i15 = 2048;
                    } else {
                        i15 = 1024;
                    }
                    i11 |= i15;
                }
                if ((i4 & 24576) == 0) {
                    if ((i10 & 16) == 0) {
                        m0Var4 = m0Var2;
                        if (oVar2.g(m0Var4)) {
                        }
                        i11 |= i21;
                    } else {
                        m0Var4 = m0Var2;
                    }
                    i11 |= i21;
                } else {
                    m0Var4 = m0Var2;
                }
                i16 = i11 | 1769472;
                if ((12582912 & i4) == 0) {
                    if ((i10 & 128) == 0) {
                        t0Var2 = t0Var;
                        if (oVar2.g(t0Var2)) {
                        }
                        i16 |= i22;
                    } else {
                        t0Var2 = t0Var;
                    }
                    i16 |= i22;
                } else {
                    t0Var2 = t0Var;
                }
                i17 = i16 | 100663296;
                if ((805306368 & i4) == 0) {
                    if (oVar2.i(content)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i17 |= i19;
                }
                if ((306783379 & i17) == 306783378) {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var6 = n0.f24398a;
                            oVar2.W(1449248637);
                            j0.m0 m0VarB6 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarB6;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        kVar2 = (w.k) objM;
                        m0Var5 = m0Var3;
                        m0Var6 = m0Var4;
                        t0Var3 = t0Var2;
                        i18 = i17;
                        oVar5 = oVar4;
                        z10 = z8;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var7 = n0.f24398a;
                            oVar2.W(1449248637);
                            j0.m0 m0VarB7 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarB7;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        kVar2 = (w.k) objM;
                        m0Var5 = m0Var3;
                        m0Var6 = m0Var4;
                        t0Var3 = t0Var2;
                        i18 = i17;
                        oVar5 = oVar4;
                        z10 = z8;
                    }
                    oVar2.t();
                    t1.a(onClick, oVar5, z10, q(m0Var5), m0Var6, null, null, t0Var3, kVar2, content, oVar2, i18 & 2147476478);
                    z11 = z10;
                    m0Var7 = m0Var6;
                    t0Var4 = t0Var3;
                    kVar3 = kVar2;
                    m0Var8 = m0Var5;
                    oVar6 = oVar5;
                } else {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var8 = n0.f24398a;
                            oVar2.W(1449248637);
                            j0.m0 m0VarB8 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarB8;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        kVar2 = (w.k) objM;
                        m0Var5 = m0Var3;
                        m0Var6 = m0Var4;
                        t0Var3 = t0Var2;
                        i18 = i17;
                        oVar5 = oVar4;
                        z10 = z8;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var9 = n0.f24398a;
                            oVar2.W(1449248637);
                            j0.m0 m0VarB9 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarB9;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        kVar2 = (w.k) objM;
                        m0Var5 = m0Var3;
                        m0Var6 = m0Var4;
                        t0Var3 = t0Var2;
                        i18 = i17;
                        oVar5 = oVar4;
                        z10 = z8;
                    }
                    oVar2.t();
                    t1.a(onClick, oVar5, z10, q(m0Var5), m0Var6, null, null, t0Var3, kVar2, content, oVar2, i18 & 2147476478);
                    z11 = z10;
                    m0Var7 = m0Var6;
                    t0Var4 = t0Var3;
                    kVar3 = kVar2;
                    m0Var8 = m0Var5;
                    oVar6 = oVar5;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new x(onClick, oVar6, z11, m0Var8, m0Var7, t0Var4, kVar3, content, i4, i10, 1);
                }
            }
            i11 |= 3072;
            m0Var3 = m0Var;
            if ((i4 & 24576) == 0) {
                if ((i10 & 16) == 0) {
                    m0Var4 = m0Var2;
                    if (oVar2.g(m0Var4)) {
                    }
                    i11 |= i21;
                } else {
                    m0Var4 = m0Var2;
                }
                i11 |= i21;
            } else {
                m0Var4 = m0Var2;
            }
            i16 = i11 | 1769472;
            if ((12582912 & i4) == 0) {
                if ((i10 & 128) == 0) {
                    t0Var2 = t0Var;
                    if (oVar2.g(t0Var2)) {
                    }
                    i16 |= i22;
                } else {
                    t0Var2 = t0Var;
                }
                i16 |= i22;
            } else {
                t0Var2 = t0Var;
            }
            i17 = i16 | 100663296;
            if ((805306368 & i4) == 0) {
                if (oVar2.i(content)) {
                    i19 = 536870912;
                } else {
                    i19 = 268435456;
                }
                i17 |= i19;
            }
            if ((306783379 & i17) == 306783378) {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var10 = n0.f24398a;
                        oVar2.W(1449248637);
                        j0.m0 m0VarB10 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarB10;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    kVar2 = (w.k) objM;
                    m0Var5 = m0Var3;
                    m0Var6 = m0Var4;
                    t0Var3 = t0Var2;
                    i18 = i17;
                    oVar5 = oVar4;
                    z10 = z8;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var11 = n0.f24398a;
                        oVar2.W(1449248637);
                        j0.m0 m0VarB11 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarB11;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    kVar2 = (w.k) objM;
                    m0Var5 = m0Var3;
                    m0Var6 = m0Var4;
                    t0Var3 = t0Var2;
                    i18 = i17;
                    oVar5 = oVar4;
                    z10 = z8;
                }
                oVar2.t();
                t1.a(onClick, oVar5, z10, q(m0Var5), m0Var6, null, null, t0Var3, kVar2, content, oVar2, i18 & 2147476478);
                z11 = z10;
                m0Var7 = m0Var6;
                t0Var4 = t0Var3;
                kVar3 = kVar2;
                m0Var8 = m0Var5;
                oVar6 = oVar5;
            } else {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var12 = n0.f24398a;
                        oVar2.W(1449248637);
                        j0.m0 m0VarB12 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarB12;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    kVar2 = (w.k) objM;
                    m0Var5 = m0Var3;
                    m0Var6 = m0Var4;
                    t0Var3 = t0Var2;
                    i18 = i17;
                    oVar5 = oVar4;
                    z10 = z8;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var13 = n0.f24398a;
                        oVar2.W(1449248637);
                        j0.m0 m0VarB13 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarB13;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    kVar2 = (w.k) objM;
                    m0Var5 = m0Var3;
                    m0Var6 = m0Var4;
                    t0Var3 = t0Var2;
                    i18 = i17;
                    oVar5 = oVar4;
                    z10 = z8;
                }
                oVar2.t();
                t1.a(onClick, oVar5, z10, q(m0Var5), m0Var6, null, null, t0Var3, kVar2, content, oVar2, i18 & 2147476478);
                z11 = z10;
                m0Var7 = m0Var6;
                t0Var4 = t0Var3;
                kVar3 = kVar2;
                m0Var8 = m0Var5;
                oVar6 = oVar5;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new x(onClick, oVar6, z11, m0Var8, m0Var7, t0Var4, kVar3, content, i4, i10, 1);
            }
        }
        i11 |= 48;
        oVar3 = oVar;
        i12 = i10 & 4;
        if (i12 != 0) {
            if ((i4 & 384) == 0) {
                z8 = z2;
                if (oVar2.h(z8)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i11 |= i13;
            }
            i14 = i10 & 8;
            if (i14 != 0) {
                if ((i4 & 3072) == 0) {
                    m0Var3 = m0Var;
                    if (oVar2.g(m0Var3)) {
                        i15 = 2048;
                    } else {
                        i15 = 1024;
                    }
                    i11 |= i15;
                }
                if ((i4 & 24576) == 0) {
                    if ((i10 & 16) == 0) {
                        m0Var4 = m0Var2;
                        if (oVar2.g(m0Var4)) {
                        }
                        i11 |= i21;
                    } else {
                        m0Var4 = m0Var2;
                    }
                    i11 |= i21;
                } else {
                    m0Var4 = m0Var2;
                }
                i16 = i11 | 1769472;
                if ((12582912 & i4) == 0) {
                    if ((i10 & 128) == 0) {
                        t0Var2 = t0Var;
                        if (oVar2.g(t0Var2)) {
                        }
                        i16 |= i22;
                    } else {
                        t0Var2 = t0Var;
                    }
                    i16 |= i22;
                } else {
                    t0Var2 = t0Var;
                }
                i17 = i16 | 100663296;
                if ((805306368 & i4) == 0) {
                    if (oVar2.i(content)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i17 |= i19;
                }
                if ((306783379 & i17) == 306783378) {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var14 = n0.f24398a;
                            oVar2.W(1449248637);
                            j0.m0 m0VarB14 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarB14;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        kVar2 = (w.k) objM;
                        m0Var5 = m0Var3;
                        m0Var6 = m0Var4;
                        t0Var3 = t0Var2;
                        i18 = i17;
                        oVar5 = oVar4;
                        z10 = z8;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var15 = n0.f24398a;
                            oVar2.W(1449248637);
                            j0.m0 m0VarB15 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarB15;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        kVar2 = (w.k) objM;
                        m0Var5 = m0Var3;
                        m0Var6 = m0Var4;
                        t0Var3 = t0Var2;
                        i18 = i17;
                        oVar5 = oVar4;
                        z10 = z8;
                    }
                    oVar2.t();
                    t1.a(onClick, oVar5, z10, q(m0Var5), m0Var6, null, null, t0Var3, kVar2, content, oVar2, i18 & 2147476478);
                    z11 = z10;
                    m0Var7 = m0Var6;
                    t0Var4 = t0Var3;
                    kVar3 = kVar2;
                    m0Var8 = m0Var5;
                    oVar6 = oVar5;
                } else {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var16 = n0.f24398a;
                            oVar2.W(1449248637);
                            j0.m0 m0VarB16 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarB16;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        kVar2 = (w.k) objM;
                        m0Var5 = m0Var3;
                        m0Var6 = m0Var4;
                        t0Var3 = t0Var2;
                        i18 = i17;
                        oVar5 = oVar4;
                        z10 = z8;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var17 = n0.f24398a;
                            oVar2.W(1449248637);
                            j0.m0 m0VarB17 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarB17;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        kVar2 = (w.k) objM;
                        m0Var5 = m0Var3;
                        m0Var6 = m0Var4;
                        t0Var3 = t0Var2;
                        i18 = i17;
                        oVar5 = oVar4;
                        z10 = z8;
                    }
                    oVar2.t();
                    t1.a(onClick, oVar5, z10, q(m0Var5), m0Var6, null, null, t0Var3, kVar2, content, oVar2, i18 & 2147476478);
                    z11 = z10;
                    m0Var7 = m0Var6;
                    t0Var4 = t0Var3;
                    kVar3 = kVar2;
                    m0Var8 = m0Var5;
                    oVar6 = oVar5;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new x(onClick, oVar6, z11, m0Var8, m0Var7, t0Var4, kVar3, content, i4, i10, 1);
                }
            }
            i11 |= 3072;
            m0Var3 = m0Var;
            if ((i4 & 24576) == 0) {
                if ((i10 & 16) == 0) {
                    m0Var4 = m0Var2;
                    if (oVar2.g(m0Var4)) {
                    }
                    i11 |= i21;
                } else {
                    m0Var4 = m0Var2;
                }
                i11 |= i21;
            } else {
                m0Var4 = m0Var2;
            }
            i16 = i11 | 1769472;
            if ((12582912 & i4) == 0) {
                if ((i10 & 128) == 0) {
                    t0Var2 = t0Var;
                    if (oVar2.g(t0Var2)) {
                    }
                    i16 |= i22;
                } else {
                    t0Var2 = t0Var;
                }
                i16 |= i22;
            } else {
                t0Var2 = t0Var;
            }
            i17 = i16 | 100663296;
            if ((805306368 & i4) == 0) {
                if (oVar2.i(content)) {
                    i19 = 536870912;
                } else {
                    i19 = 268435456;
                }
                i17 |= i19;
            }
            if ((306783379 & i17) == 306783378) {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var18 = n0.f24398a;
                        oVar2.W(1449248637);
                        j0.m0 m0VarB18 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarB18;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    kVar2 = (w.k) objM;
                    m0Var5 = m0Var3;
                    m0Var6 = m0Var4;
                    t0Var3 = t0Var2;
                    i18 = i17;
                    oVar5 = oVar4;
                    z10 = z8;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var19 = n0.f24398a;
                        oVar2.W(1449248637);
                        j0.m0 m0VarB19 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarB19;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    kVar2 = (w.k) objM;
                    m0Var5 = m0Var3;
                    m0Var6 = m0Var4;
                    t0Var3 = t0Var2;
                    i18 = i17;
                    oVar5 = oVar4;
                    z10 = z8;
                }
                oVar2.t();
                t1.a(onClick, oVar5, z10, q(m0Var5), m0Var6, null, null, t0Var3, kVar2, content, oVar2, i18 & 2147476478);
                z11 = z10;
                m0Var7 = m0Var6;
                t0Var4 = t0Var3;
                kVar3 = kVar2;
                m0Var8 = m0Var5;
                oVar6 = oVar5;
            } else {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var110 = n0.f24398a;
                        oVar2.W(1449248637);
                        j0.m0 m0VarB110 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarB110;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    kVar2 = (w.k) objM;
                    m0Var5 = m0Var3;
                    m0Var6 = m0Var4;
                    t0Var3 = t0Var2;
                    i18 = i17;
                    oVar5 = oVar4;
                    z10 = z8;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var111 = n0.f24398a;
                        oVar2.W(1449248637);
                        j0.m0 m0VarB111 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarB111;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    kVar2 = (w.k) objM;
                    m0Var5 = m0Var3;
                    m0Var6 = m0Var4;
                    t0Var3 = t0Var2;
                    i18 = i17;
                    oVar5 = oVar4;
                    z10 = z8;
                }
                oVar2.t();
                t1.a(onClick, oVar5, z10, q(m0Var5), m0Var6, null, null, t0Var3, kVar2, content, oVar2, i18 & 2147476478);
                z11 = z10;
                m0Var7 = m0Var6;
                t0Var4 = t0Var3;
                kVar3 = kVar2;
                m0Var8 = m0Var5;
                oVar6 = oVar5;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new x(onClick, oVar6, z11, m0Var8, m0Var7, t0Var4, kVar3, content, i4, i10, 1);
            }
        }
        i11 |= 384;
        z8 = z2;
        i14 = i10 & 8;
        if (i14 != 0) {
            if ((i4 & 3072) == 0) {
                m0Var3 = m0Var;
                if (oVar2.g(m0Var3)) {
                    i15 = 2048;
                } else {
                    i15 = 1024;
                }
                i11 |= i15;
            }
            if ((i4 & 24576) == 0) {
                if ((i10 & 16) == 0) {
                    m0Var4 = m0Var2;
                    if (oVar2.g(m0Var4)) {
                    }
                    i11 |= i21;
                } else {
                    m0Var4 = m0Var2;
                }
                i11 |= i21;
            } else {
                m0Var4 = m0Var2;
            }
            i16 = i11 | 1769472;
            if ((12582912 & i4) == 0) {
                if ((i10 & 128) == 0) {
                    t0Var2 = t0Var;
                    if (oVar2.g(t0Var2)) {
                    }
                    i16 |= i22;
                } else {
                    t0Var2 = t0Var;
                }
                i16 |= i22;
            } else {
                t0Var2 = t0Var;
            }
            i17 = i16 | 100663296;
            if ((805306368 & i4) == 0) {
                if (oVar2.i(content)) {
                    i19 = 536870912;
                } else {
                    i19 = 268435456;
                }
                i17 |= i19;
            }
            if ((306783379 & i17) == 306783378) {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var112 = n0.f24398a;
                        oVar2.W(1449248637);
                        j0.m0 m0VarB112 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarB112;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    kVar2 = (w.k) objM;
                    m0Var5 = m0Var3;
                    m0Var6 = m0Var4;
                    t0Var3 = t0Var2;
                    i18 = i17;
                    oVar5 = oVar4;
                    z10 = z8;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var113 = n0.f24398a;
                        oVar2.W(1449248637);
                        j0.m0 m0VarB113 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarB113;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    kVar2 = (w.k) objM;
                    m0Var5 = m0Var3;
                    m0Var6 = m0Var4;
                    t0Var3 = t0Var2;
                    i18 = i17;
                    oVar5 = oVar4;
                    z10 = z8;
                }
                oVar2.t();
                t1.a(onClick, oVar5, z10, q(m0Var5), m0Var6, null, null, t0Var3, kVar2, content, oVar2, i18 & 2147476478);
                z11 = z10;
                m0Var7 = m0Var6;
                t0Var4 = t0Var3;
                kVar3 = kVar2;
                m0Var8 = m0Var5;
                oVar6 = oVar5;
            } else {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var114 = n0.f24398a;
                        oVar2.W(1449248637);
                        j0.m0 m0VarB114 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarB114;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    kVar2 = (w.k) objM;
                    m0Var5 = m0Var3;
                    m0Var6 = m0Var4;
                    t0Var3 = t0Var2;
                    i18 = i17;
                    oVar5 = oVar4;
                    z10 = z8;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var115 = n0.f24398a;
                        oVar2.W(1449248637);
                        j0.m0 m0VarB115 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarB115;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    kVar2 = (w.k) objM;
                    m0Var5 = m0Var3;
                    m0Var6 = m0Var4;
                    t0Var3 = t0Var2;
                    i18 = i17;
                    oVar5 = oVar4;
                    z10 = z8;
                }
                oVar2.t();
                t1.a(onClick, oVar5, z10, q(m0Var5), m0Var6, null, null, t0Var3, kVar2, content, oVar2, i18 & 2147476478);
                z11 = z10;
                m0Var7 = m0Var6;
                t0Var4 = t0Var3;
                kVar3 = kVar2;
                m0Var8 = m0Var5;
                oVar6 = oVar5;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new x(onClick, oVar6, z11, m0Var8, m0Var7, t0Var4, kVar3, content, i4, i10, 1);
            }
        }
        i11 |= 3072;
        m0Var3 = m0Var;
        if ((i4 & 24576) == 0) {
            if ((i10 & 16) == 0) {
                m0Var4 = m0Var2;
                if (oVar2.g(m0Var4)) {
                }
                i11 |= i21;
            } else {
                m0Var4 = m0Var2;
            }
            i11 |= i21;
        } else {
            m0Var4 = m0Var2;
        }
        i16 = i11 | 1769472;
        if ((12582912 & i4) == 0) {
            if ((i10 & 128) == 0) {
                t0Var2 = t0Var;
                if (oVar2.g(t0Var2)) {
                }
                i16 |= i22;
            } else {
                t0Var2 = t0Var;
            }
            i16 |= i22;
        } else {
            t0Var2 = t0Var;
        }
        i17 = i16 | 100663296;
        if ((805306368 & i4) == 0) {
            if (oVar2.i(content)) {
                i19 = 536870912;
            } else {
                i19 = 268435456;
            }
            i17 |= i19;
        }
        if ((306783379 & i17) == 306783378) {
            oVar2.S();
            if ((i4 & 1) != 0) {
                if (i20 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    z8 = true;
                }
                if (i14 != 0) {
                    m0Var3 = f28688a;
                }
                if ((i10 & 16) != 0) {
                    u0 u0Var116 = n0.f24398a;
                    oVar2.W(1449248637);
                    j0.m0 m0VarB116 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                    oVar2.s(false);
                    i17 &= -57345;
                    m0Var4 = m0VarB116;
                }
                if ((i10 & 128) != 0) {
                    i17 &= -29360129;
                    t0Var2 = n0.f24398a;
                }
                oVar2.W(1849434622);
                objM = oVar2.M();
                if (objM == l0.k.f26310a) {
                    objM = s.f0.v(oVar2);
                }
                oVar2.s(false);
                kVar2 = (w.k) objM;
                m0Var5 = m0Var3;
                m0Var6 = m0Var4;
                t0Var3 = t0Var2;
                i18 = i17;
                oVar5 = oVar4;
                z10 = z8;
            } else {
                if (i20 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    z8 = true;
                }
                if (i14 != 0) {
                    m0Var3 = f28688a;
                }
                if ((i10 & 16) != 0) {
                    u0 u0Var117 = n0.f24398a;
                    oVar2.W(1449248637);
                    j0.m0 m0VarB117 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                    oVar2.s(false);
                    i17 &= -57345;
                    m0Var4 = m0VarB117;
                }
                if ((i10 & 128) != 0) {
                    i17 &= -29360129;
                    t0Var2 = n0.f24398a;
                }
                oVar2.W(1849434622);
                objM = oVar2.M();
                if (objM == l0.k.f26310a) {
                    objM = s.f0.v(oVar2);
                }
                oVar2.s(false);
                kVar2 = (w.k) objM;
                m0Var5 = m0Var3;
                m0Var6 = m0Var4;
                t0Var3 = t0Var2;
                i18 = i17;
                oVar5 = oVar4;
                z10 = z8;
            }
            oVar2.t();
            t1.a(onClick, oVar5, z10, q(m0Var5), m0Var6, null, null, t0Var3, kVar2, content, oVar2, i18 & 2147476478);
            z11 = z10;
            m0Var7 = m0Var6;
            t0Var4 = t0Var3;
            kVar3 = kVar2;
            m0Var8 = m0Var5;
            oVar6 = oVar5;
        } else {
            oVar2.S();
            if ((i4 & 1) != 0) {
                if (i20 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    z8 = true;
                }
                if (i14 != 0) {
                    m0Var3 = f28688a;
                }
                if ((i10 & 16) != 0) {
                    u0 u0Var118 = n0.f24398a;
                    oVar2.W(1449248637);
                    j0.m0 m0VarB118 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                    oVar2.s(false);
                    i17 &= -57345;
                    m0Var4 = m0VarB118;
                }
                if ((i10 & 128) != 0) {
                    i17 &= -29360129;
                    t0Var2 = n0.f24398a;
                }
                oVar2.W(1849434622);
                objM = oVar2.M();
                if (objM == l0.k.f26310a) {
                    objM = s.f0.v(oVar2);
                }
                oVar2.s(false);
                kVar2 = (w.k) objM;
                m0Var5 = m0Var3;
                m0Var6 = m0Var4;
                t0Var3 = t0Var2;
                i18 = i17;
                oVar5 = oVar4;
                z10 = z8;
            } else {
                if (i20 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    z8 = true;
                }
                if (i14 != 0) {
                    m0Var3 = f28688a;
                }
                if ((i10 & 16) != 0) {
                    u0 u0Var119 = n0.f24398a;
                    oVar2.W(1449248637);
                    j0.m0 m0VarB119 = n0.b((j0.i1) oVar2.l(k1.f24278a));
                    oVar2.s(false);
                    i17 &= -57345;
                    m0Var4 = m0VarB119;
                }
                if ((i10 & 128) != 0) {
                    i17 &= -29360129;
                    t0Var2 = n0.f24398a;
                }
                oVar2.W(1849434622);
                objM = oVar2.M();
                if (objM == l0.k.f26310a) {
                    objM = s.f0.v(oVar2);
                }
                oVar2.s(false);
                kVar2 = (w.k) objM;
                m0Var5 = m0Var3;
                m0Var6 = m0Var4;
                t0Var3 = t0Var2;
                i18 = i17;
                oVar5 = oVar4;
                z10 = z8;
            }
            oVar2.t();
            t1.a(onClick, oVar5, z10, q(m0Var5), m0Var6, null, null, t0Var3, kVar2, content, oVar2, i18 & 2147476478);
            z11 = z10;
            m0Var7 = m0Var6;
            t0Var4 = t0Var3;
            kVar3 = kVar2;
            m0Var8 = m0Var5;
            oVar6 = oVar5;
        }
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new x(onClick, oVar6, z11, m0Var8, m0Var7, t0Var4, kVar3, content, i4, i10, 1);
        }
    }

    public static final void b(boolean z2, kg.c cVar, x0.o oVar, boolean z8, z0 z0Var, w.k kVar, l0.o oVar2, int i4, int i10) throws Throwable {
        boolean z10;
        int i11;
        z0 z0Var2;
        int i12;
        w.k kVar2;
        boolean z11;
        x0.o oVar3;
        w.k kVar3;
        z0 z0Var3;
        oVar2.X(279193224);
        int i13 = i4 | (oVar2.h(z2) ? 4 : 2);
        if ((i4 & 48) == 0) {
            i13 |= oVar2.i(cVar) ? 32 : 16;
        }
        int i14 = i13 | 384;
        int i15 = i10 & 8;
        if (i15 != 0) {
            i11 = i13 | 3456;
            z10 = z8;
        } else {
            z10 = z8;
            i11 = i14 | (oVar2.h(z10) ? 2048 : 1024);
        }
        int i16 = i11 | 196608;
        if ((66707 & i16) == 66706 && oVar2.E()) {
            oVar2.Q();
            z0Var3 = z0Var;
            kVar3 = kVar;
            z11 = z10;
            oVar3 = oVar;
        } else {
            oVar2.S();
            int i17 = i4 & 1;
            x0.l lVar = x0.l.f35300a;
            o0 o0Var = l0.k.f26310a;
            if (i17 == 0 || oVar2.C()) {
                if (i15 != 0) {
                    z10 = true;
                }
                oVar2.W(-9530498);
                j0.i1 i1Var = (j0.i1) oVar2.l(k1.f24278a);
                z0Var2 = i1Var.S;
                if (z0Var2 == null) {
                    long jC = k1.c(i1Var, k0.a.f25167c);
                    long j = d1.u.f19348f;
                    int i18 = k0.a.f25165a;
                    long jC2 = k1.c(i1Var, i18);
                    int i19 = k0.a.f25166b;
                    z0 z0Var4 = new z0(jC, j, jC2, j, d1.u.c(0.38f, k1.c(i1Var, i19)), j, d1.u.c(0.38f, k1.c(i1Var, i19)), k1.c(i1Var, i18), k1.c(i1Var, k0.a.f25169e), d1.u.c(0.38f, k1.c(i1Var, i19)), d1.u.c(0.38f, k1.c(i1Var, k0.a.f25168d)), d1.u.c(0.38f, k1.c(i1Var, i19)));
                    i1Var.S = z0Var4;
                    z0Var2 = z0Var4;
                }
                oVar2.s(false);
                int i20 = i16 & (-57345);
                oVar2.W(1849434622);
                Object objM = oVar2.M();
                if (objM == o0Var) {
                    objM = s.f0.v(oVar2);
                }
                oVar2.s(false);
                i12 = i20;
                kVar2 = (w.k) objM;
                z11 = z10;
                oVar3 = lVar;
            } else {
                oVar2.Q();
                z0Var2 = z0Var;
                z11 = z10;
                i12 = i16 & (-57345);
                oVar3 = oVar;
                kVar2 = kVar;
            }
            oVar2.t();
            float f10 = z11 ? 1.0f : 0.4f;
            x0.o oVarL = androidx.compose.foundation.layout.c.l(oVar3.j(cVar != null ? cf.f0.v(z2, kVar2, z11, new y1.g(1), cVar) : lVar), 40);
            x0.g gVar = x0.b.f35287d;
            oVar2.W(733328855);
            q1.h0 h0VarC = x.n.c(gVar, false, oVar2);
            oVar2.W(-1323940314);
            int i21 = oVar2.P;
            e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = v0.h(oVarL);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarC, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i21))) {
                l.c.r(i21, oVar2, i21, hVar);
            }
            l.c.s(0, aVarH, new r1(oVar2), oVar2, 2058660585);
            x0.o oVarL2 = androidx.compose.foundation.layout.c.l(lVar, 22);
            oVar2.W(-1633490746);
            boolean zD = oVar2.d(f10) | ((i12 & 14) == 4);
            Object objM2 = oVar2.M();
            if (zD || objM2 == o0Var) {
                objM2 = new q(z2, f10, 1);
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            sj.a(oVarL2, (kg.c) objM2, oVar2, 6);
            l.c.w(oVar2, false, true, false, false);
            kVar3 = kVar2;
            z0Var3 = z0Var2;
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new ef.o0(z2, cVar, oVar3, z11, z0Var3, kVar3, i4, i10, 5);
        }
    }

    public static final void c(final kg.a progress, final x0.o oVar, final long j, final float f10, final long j10, int i4, l0.o oVar2, final int i10) throws Throwable {
        final int i11;
        kotlin.jvm.internal.m.f(progress, "progress");
        oVar2.X(-1631432933);
        int i12 = 2;
        if (((i10 | (oVar2.i(progress) ? 4 : 2)) & 8339) == 8338 && oVar2.E()) {
            oVar2.Q();
            i11 = i4;
        } else {
            oVar2.S();
            if ((i10 & 1) != 0 && !oVar2.C()) {
                oVar2.Q();
                i12 = i4;
            }
            oVar2.t();
            float fM = l3.m(((Number) progress.invoke()).floatValue(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
            x0.o oVarL = androidx.compose.foundation.layout.c.l(y1.l.a(oVar, true, new y3(fM, new pg.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f), 3)), 40);
            oVar2.W(-1746271574);
            boolean zD = oVar2.d(fM);
            Object objM = oVar2.M();
            if (zD || objM == l0.k.f26310a) {
                objM = new u(fM, 0, j, j10);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            sj.a(oVarL, (kg.c) objM, oVar2, 0);
            i11 = i12;
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e(oVar, j, f10, j10, i11, i10) { // from class: of.v

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ x0.o f28774b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f28775c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f28776d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f28777e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ int f28778f;

                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    int iX = l0.p.X(28081);
                    f0.c(this.f28773a, this.f28774b, this.f28775c, this.f28776d, this.f28777e, this.f28778f, (l0.o) obj, iX);
                    return vf.r.f34459a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:33:0x006c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0083  */
    /* JADX WARN: Code duplicated, block: B:39:0x0086  */
    /* JADX WARN: Code duplicated, block: B:41:0x0089  */
    /* JADX WARN: Code duplicated, block: B:44:0x008f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0091  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:59:0x0101  */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    public static final void d(x0.o oVar, long j, float f10, long j10, int i4, l0.o oVar2, final int i10, final int i11) throws Throwable {
        x0.o oVar3;
        int i12;
        long j11;
        x0.o oVar4;
        float f11;
        long j12;
        int i13;
        int i14;
        t.b0 b0VarE;
        boolean zG;
        Object objM;
        final x0.o oVar5;
        final float f12;
        final int i15;
        final long j13;
        final long j14;
        i1 i1VarW;
        oVar2.X(696165071);
        int i16 = i11 & 1;
        if (i16 != 0) {
            i12 = i10 | 6;
            oVar3 = oVar;
        } else if ((i10 & 6) == 0) {
            oVar3 = oVar;
            i12 = i10 | (oVar2.g(oVar3) ? 4 : 2);
        } else {
            oVar3 = oVar;
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 == 0) {
            if ((i10 & 48) == 0) {
                j11 = j;
                i12 |= oVar2.f(j11) ? 32 : 16;
            }
            if ((i12 & 19) == 18 || !oVar2.E()) {
                oVar2.S();
                if ((i10 & 1) != 0 || oVar2.C()) {
                    if (i16 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i17 != 0) {
                        j11 = k.f28729f;
                    }
                    if ((i11 & 4) != 0) {
                        f11 = 4;
                    } else {
                        f11 = f10;
                    }
                    j12 = d1.u.f19348f;
                    i13 = i12 & (-57345);
                    i14 = 2;
                } else {
                    oVar2.Q();
                    int i18 = i12 & (-57345);
                    j12 = j10;
                    i14 = i4;
                    i13 = i18;
                    oVar4 = oVar3;
                    f11 = f10;
                }
                oVar2.t();
                b0VarE = t.c.e(t.c.n("pixel spinner", oVar2), 8.0f, t.c.m(t.c.p(900, 0, t.v.f32464d, 2), 4), "step", oVar2);
                x0.o oVarL = androidx.compose.foundation.layout.c.l(y1.l.a(oVar4, true, u.k.f33102e), 40);
                oVar2.W(-1633490746);
                zG = oVar2.g(b0VarE) | ((i13 & 112) == 32);
                objM = oVar2.M();
                if (zG || objM == l0.k.f26310a) {
                    objM = new bf.t0(b0VarE, 4, j11);
                    oVar2.i0(objM);
                }
                oVar2.s(false);
                sj.a(oVarL, (kg.c) objM, oVar2, 0);
                oVar5 = oVar4;
                f12 = f11;
                i15 = i14;
                j13 = j12;
            } else {
                oVar2.Q();
                f12 = f10;
                j13 = j10;
                i15 = i4;
                oVar5 = oVar3;
            }
            j14 = j11;
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: of.a0
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        ((Integer) obj2).getClass();
                        f0.d(oVar5, j14, f12, j13, i15, (l0.o) obj, l0.p.X(i10 | 1), i11);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i12 |= 48;
        j11 = j;
        if ((i12 & 19) == 18) {
            oVar2.S();
            if ((i10 & 1) != 0) {
                if (i16 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if (i17 != 0) {
                    j11 = k.f28729f;
                }
                if ((i11 & 4) != 0) {
                    f11 = 4;
                } else {
                    f11 = f10;
                }
                j12 = d1.u.f19348f;
                i13 = i12 & (-57345);
                i14 = 2;
            } else {
                if (i16 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if (i17 != 0) {
                    j11 = k.f28729f;
                }
                if ((i11 & 4) != 0) {
                    f11 = 4;
                } else {
                    f11 = f10;
                }
                j12 = d1.u.f19348f;
                i13 = i12 & (-57345);
                i14 = 2;
            }
            oVar2.t();
            b0VarE = t.c.e(t.c.n("pixel spinner", oVar2), 8.0f, t.c.m(t.c.p(900, 0, t.v.f32464d, 2), 4), "step", oVar2);
            x0.o oVarL2 = androidx.compose.foundation.layout.c.l(y1.l.a(oVar4, true, u.k.f33102e), 40);
            oVar2.W(-1633490746);
            zG = oVar2.g(b0VarE) | ((i13 & 112) == 32);
            objM = oVar2.M();
            if (zG) {
                objM = new bf.t0(b0VarE, 4, j11);
                oVar2.i0(objM);
            } else {
                objM = new bf.t0(b0VarE, 4, j11);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            sj.a(oVarL2, (kg.c) objM, oVar2, 0);
            oVar5 = oVar4;
            f12 = f11;
            i15 = i14;
            j13 = j12;
        } else {
            oVar2.S();
            if ((i10 & 1) != 0) {
                if (i16 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if (i17 != 0) {
                    j11 = k.f28729f;
                }
                if ((i11 & 4) != 0) {
                    f11 = 4;
                } else {
                    f11 = f10;
                }
                j12 = d1.u.f19348f;
                i13 = i12 & (-57345);
                i14 = 2;
            } else {
                if (i16 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if (i17 != 0) {
                    j11 = k.f28729f;
                }
                if ((i11 & 4) != 0) {
                    f11 = 4;
                } else {
                    f11 = f10;
                }
                j12 = d1.u.f19348f;
                i13 = i12 & (-57345);
                i14 = 2;
            }
            oVar2.t();
            b0VarE = t.c.e(t.c.n("pixel spinner", oVar2), 8.0f, t.c.m(t.c.p(900, 0, t.v.f32464d, 2), 4), "step", oVar2);
            x0.o oVarL3 = androidx.compose.foundation.layout.c.l(y1.l.a(oVar4, true, u.k.f33102e), 40);
            oVar2.W(-1633490746);
            zG = oVar2.g(b0VarE) | ((i13 & 112) == 32);
            objM = oVar2.M();
            if (zG) {
                objM = new bf.t0(b0VarE, 4, j11);
                oVar2.i0(objM);
            } else {
                objM = new bf.t0(b0VarE, 4, j11);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            sj.a(oVarL3, (kg.c) objM, oVar2, 0);
            oVar5 = oVar4;
            f12 = f11;
            i15 = i14;
            j13 = j12;
        }
        j14 = j11;
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: of.a0
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    f0.d(oVar5, j14, f12, j13, i15, (l0.o) obj, l0.p.X(i10 | 1), i11);
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void e(kg.a onClick, x0.o oVar, boolean z2, m0 m0Var, k2 k2Var, w.k kVar, t0.a aVar, l0.o oVar2, int i4) throws Throwable {
        w.k kVar2;
        boolean z8;
        m0 m0Var2;
        boolean z10;
        w.k kVar3;
        m0 m0Var3;
        kotlin.jvm.internal.m.f(onClick, "onClick");
        oVar2.X(-102389753);
        int i10 = i4 | (oVar2.i(onClick) ? 4 : 2) | (oVar2.g(oVar) ? 32 : 16) | 3456 | (oVar2.g(k2Var) ? 16384 : 8192) | 196608;
        if ((599187 & i10) == 599186 && oVar2.E()) {
            oVar2.Q();
            z10 = z2;
            m0Var3 = m0Var;
            kVar3 = kVar;
        } else {
            oVar2.S();
            if ((i4 & 1) == 0 || oVar2.C()) {
                oVar2.W(1849434622);
                Object objM = oVar2.M();
                if (objM == l0.k.f26310a) {
                    objM = s.f0.v(oVar2);
                }
                kVar2 = (w.k) objM;
                oVar2.s(false);
                z8 = true;
                m0Var2 = f28688a;
            } else {
                oVar2.Q();
                z8 = z2;
                m0Var2 = m0Var;
                kVar2 = kVar;
            }
            oVar2.t();
            boolean z11 = z8;
            w.k kVar4 = kVar2;
            t1.g(onClick, oVar, z11, q(m0Var2), k2Var, kVar4, aVar, oVar2, i10 & 4187134);
            z10 = z11;
            kVar3 = kVar4;
            m0Var3 = m0Var2;
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new u2(onClick, oVar, z10, m0Var3, k2Var, kVar3, aVar, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x006f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00da  */
    /* JADX WARN: Code duplicated, block: B:76:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:80:0x0101  */
    /* JADX WARN: Code duplicated, block: B:81:0x0105  */
    /* JADX WARN: Code duplicated, block: B:84:0x010b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0136  */
    /* JADX WARN: Code duplicated, block: B:92:0x0170  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    public static final void f(final boolean z2, final kg.a onClick, final t0.a aVar, x0.o oVar, boolean z8, kg.e eVar, m0 m0Var, x4 x4Var, y4 y4Var, w.k kVar, l0.o oVar2, final int i4, final int i10) throws Throwable {
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        kg.e eVar2;
        int i13;
        int i14;
        final x4 x4VarA;
        int i15;
        kg.e eVar3;
        Object objM;
        final w.k kVar2;
        x0.o oVar3;
        m0 m0Var2;
        x4 x4Var2;
        kg.e eVar4;
        y4 y4Var2;
        int i16;
        boolean z12;
        final kg.e eVar5;
        final y4 y4Var3;
        final boolean z13;
        final m0 m0Var3;
        final x0.o oVar4;
        i1 i1VarW;
        l0.o oVar5 = oVar2;
        kotlin.jvm.internal.m.f(onClick, "onClick");
        oVar5.X(1702841166);
        if ((i4 & 6) == 0) {
            z10 = z2;
            i11 = (oVar5.h(z10) ? 4 : 2) | i4;
        } else {
            z10 = z2;
            i11 = i4;
        }
        if ((i4 & 48) == 0) {
            i11 |= oVar5.i(onClick) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i11 |= oVar5.i(aVar) ? 256 : 128;
        }
        int i17 = i11 | 3072;
        int i18 = i10 & 16;
        if (i18 == 0) {
            if ((i4 & 24576) == 0) {
                z11 = z8;
                i17 |= oVar5.h(z11) ? 16384 : 8192;
            }
            i12 = i10 & 32;
            if (i12 != 0) {
                if ((196608 & i4) == 0) {
                    eVar2 = eVar;
                    if (oVar5.i(eVar2)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i17 |= i13;
                }
                i14 = i17 | 14155776;
                if ((100663296 & i4) == 0) {
                    if ((i10 & 256) == 0) {
                        x4VarA = x4Var;
                        int i19 = oVar5.g(x4VarA) ? 67108864 : 33554432;
                        i14 |= i19;
                    } else {
                        x4VarA = x4Var;
                    }
                    i14 |= i19;
                } else {
                    x4VarA = x4Var;
                }
                if ((805306368 & i4) == 0) {
                    i14 |= 268435456;
                }
                i15 = i14;
                if ((i15 & 306783379) == 306783378 || !oVar5.E()) {
                    oVar5.S();
                    if ((i4 & 1) != 0 || oVar5.C()) {
                        if (i18 != 0) {
                            z11 = true;
                        }
                        boolean z14 = z11;
                        if (i12 != 0) {
                            eVar3 = null;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((i10 & 256) != 0) {
                            float f10 = c2.f23989a;
                            long j = k.f28732i;
                            long j10 = k.f28729f;
                            oVar5 = oVar2;
                            i15 &= -234881025;
                            x4VarA = c2.a(k.f28726c, k.f28743u, j, j10, j10, oVar2, 2428);
                        }
                        y4 y4VarB = c2.b(oVar5);
                        int i20 = i15 & (-1879048193);
                        oVar5.W(1849434622);
                        objM = oVar5.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar5);
                        }
                        oVar5.s(false);
                        kVar2 = (w.k) objM;
                        oVar3 = x0.l.f35300a;
                        m0Var2 = f28688a;
                        x4Var2 = x4VarA;
                        eVar4 = eVar3;
                        y4Var2 = y4VarB;
                        i16 = i20;
                        z12 = z14;
                    } else {
                        oVar5.Q();
                        if ((i10 & 256) != 0) {
                            i15 &= -234881025;
                        }
                        z12 = z11;
                        i16 = i15 & (-1879048193);
                        oVar3 = oVar;
                        m0Var2 = m0Var;
                        kVar2 = kVar;
                        eVar4 = eVar2;
                        x4Var2 = x4VarA;
                        y4Var2 = y4Var;
                    }
                    oVar5.t();
                    h1.a(z10, onClick, aVar, oVar3, z12, eVar4, q(m0Var2), x4Var2, y4Var2, null, kVar2, oVar5, i16 & 2118123518, 54);
                    eVar5 = eVar4;
                    y4Var3 = y4Var2;
                    z13 = z12;
                    x4VarA = x4Var2;
                    m0Var3 = m0Var2;
                    oVar4 = oVar3;
                } else {
                    oVar5.Q();
                    oVar4 = oVar;
                    y4Var3 = y4Var;
                    kVar2 = kVar;
                    z13 = z11;
                    eVar5 = eVar2;
                    m0Var3 = m0Var;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new kg.e() { // from class: of.y
                        @Override // kg.e
                        public final Object invoke(Object obj, Object obj2) throws Throwable {
                            ((Integer) obj2).getClass();
                            f0.f(z2, onClick, aVar, oVar4, z13, eVar5, m0Var3, x4VarA, y4Var3, kVar2, (l0.o) obj, l0.p.X(i4 | 1), i10);
                            return vf.r.f34459a;
                        }
                    };
                }
            }
            i17 |= 196608;
            eVar2 = eVar;
            i14 = i17 | 14155776;
            if ((100663296 & i4) == 0) {
                if ((i10 & 256) == 0) {
                    x4VarA = x4Var;
                    if (oVar5.g(x4VarA)) {
                    }
                    i14 |= i19;
                } else {
                    x4VarA = x4Var;
                }
                i14 |= i19;
            } else {
                x4VarA = x4Var;
            }
            if ((805306368 & i4) == 0) {
                i14 |= 268435456;
            }
            i15 = i14;
            if ((i15 & 306783379) == 306783378) {
                oVar5.S();
                if ((i4 & 1) != 0) {
                    if (i18 != 0) {
                        z11 = true;
                    }
                    boolean z15 = z11;
                    if (i12 != 0) {
                        eVar3 = null;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i10 & 256) != 0) {
                        float f11 = c2.f23989a;
                        long j11 = k.f28732i;
                        long j12 = k.f28729f;
                        oVar5 = oVar2;
                        i15 &= -234881025;
                        x4VarA = c2.a(k.f28726c, k.f28743u, j11, j12, j12, oVar2, 2428);
                    }
                    y4 y4VarB2 = c2.b(oVar5);
                    int i21 = i15 & (-1879048193);
                    oVar5.W(1849434622);
                    objM = oVar5.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar5);
                    }
                    oVar5.s(false);
                    kVar2 = (w.k) objM;
                    oVar3 = x0.l.f35300a;
                    m0Var2 = f28688a;
                    x4Var2 = x4VarA;
                    eVar4 = eVar3;
                    y4Var2 = y4VarB2;
                    i16 = i21;
                    z12 = z15;
                } else {
                    if (i18 != 0) {
                        z11 = true;
                    }
                    boolean z16 = z11;
                    if (i12 != 0) {
                        eVar3 = null;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i10 & 256) != 0) {
                        float f12 = c2.f23989a;
                        long j13 = k.f28732i;
                        long j14 = k.f28729f;
                        oVar5 = oVar2;
                        i15 &= -234881025;
                        x4VarA = c2.a(k.f28726c, k.f28743u, j13, j14, j14, oVar2, 2428);
                    }
                    y4 y4VarB3 = c2.b(oVar5);
                    int i22 = i15 & (-1879048193);
                    oVar5.W(1849434622);
                    objM = oVar5.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar5);
                    }
                    oVar5.s(false);
                    kVar2 = (w.k) objM;
                    oVar3 = x0.l.f35300a;
                    m0Var2 = f28688a;
                    x4Var2 = x4VarA;
                    eVar4 = eVar3;
                    y4Var2 = y4VarB3;
                    i16 = i22;
                    z12 = z16;
                }
                oVar5.t();
                h1.a(z10, onClick, aVar, oVar3, z12, eVar4, q(m0Var2), x4Var2, y4Var2, null, kVar2, oVar5, i16 & 2118123518, 54);
                eVar5 = eVar4;
                y4Var3 = y4Var2;
                z13 = z12;
                x4VarA = x4Var2;
                m0Var3 = m0Var2;
                oVar4 = oVar3;
            } else {
                oVar5.S();
                if ((i4 & 1) != 0) {
                    if (i18 != 0) {
                        z11 = true;
                    }
                    boolean z17 = z11;
                    if (i12 != 0) {
                        eVar3 = null;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i10 & 256) != 0) {
                        float f13 = c2.f23989a;
                        long j15 = k.f28732i;
                        long j16 = k.f28729f;
                        oVar5 = oVar2;
                        i15 &= -234881025;
                        x4VarA = c2.a(k.f28726c, k.f28743u, j15, j16, j16, oVar2, 2428);
                    }
                    y4 y4VarB4 = c2.b(oVar5);
                    int i23 = i15 & (-1879048193);
                    oVar5.W(1849434622);
                    objM = oVar5.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar5);
                    }
                    oVar5.s(false);
                    kVar2 = (w.k) objM;
                    oVar3 = x0.l.f35300a;
                    m0Var2 = f28688a;
                    x4Var2 = x4VarA;
                    eVar4 = eVar3;
                    y4Var2 = y4VarB4;
                    i16 = i23;
                    z12 = z17;
                } else {
                    if (i18 != 0) {
                        z11 = true;
                    }
                    boolean z18 = z11;
                    if (i12 != 0) {
                        eVar3 = null;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i10 & 256) != 0) {
                        float f14 = c2.f23989a;
                        long j17 = k.f28732i;
                        long j18 = k.f28729f;
                        oVar5 = oVar2;
                        i15 &= -234881025;
                        x4VarA = c2.a(k.f28726c, k.f28743u, j17, j18, j18, oVar2, 2428);
                    }
                    y4 y4VarB5 = c2.b(oVar5);
                    int i24 = i15 & (-1879048193);
                    oVar5.W(1849434622);
                    objM = oVar5.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar5);
                    }
                    oVar5.s(false);
                    kVar2 = (w.k) objM;
                    oVar3 = x0.l.f35300a;
                    m0Var2 = f28688a;
                    x4Var2 = x4VarA;
                    eVar4 = eVar3;
                    y4Var2 = y4VarB5;
                    i16 = i24;
                    z12 = z18;
                }
                oVar5.t();
                h1.a(z10, onClick, aVar, oVar3, z12, eVar4, q(m0Var2), x4Var2, y4Var2, null, kVar2, oVar5, i16 & 2118123518, 54);
                eVar5 = eVar4;
                y4Var3 = y4Var2;
                z13 = z12;
                x4VarA = x4Var2;
                m0Var3 = m0Var2;
                oVar4 = oVar3;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: of.y
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        ((Integer) obj2).getClass();
                        f0.f(z2, onClick, aVar, oVar4, z13, eVar5, m0Var3, x4VarA, y4Var3, kVar2, (l0.o) obj, l0.p.X(i4 | 1), i10);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i17 = i11 | 27648;
        z11 = z8;
        i12 = i10 & 32;
        if (i12 != 0) {
            if ((196608 & i4) == 0) {
                eVar2 = eVar;
                if (oVar5.i(eVar2)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i17 |= i13;
            }
            i14 = i17 | 14155776;
            if ((100663296 & i4) == 0) {
                if ((i10 & 256) == 0) {
                    x4VarA = x4Var;
                    if (oVar5.g(x4VarA)) {
                    }
                    i14 |= i19;
                } else {
                    x4VarA = x4Var;
                }
                i14 |= i19;
            } else {
                x4VarA = x4Var;
            }
            if ((805306368 & i4) == 0) {
                i14 |= 268435456;
            }
            i15 = i14;
            if ((i15 & 306783379) == 306783378) {
                oVar5.S();
                if ((i4 & 1) != 0) {
                    if (i18 != 0) {
                        z11 = true;
                    }
                    boolean z19 = z11;
                    if (i12 != 0) {
                        eVar3 = null;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i10 & 256) != 0) {
                        float f15 = c2.f23989a;
                        long j19 = k.f28732i;
                        long j110 = k.f28729f;
                        oVar5 = oVar2;
                        i15 &= -234881025;
                        x4VarA = c2.a(k.f28726c, k.f28743u, j19, j110, j110, oVar2, 2428);
                    }
                    y4 y4VarB6 = c2.b(oVar5);
                    int i25 = i15 & (-1879048193);
                    oVar5.W(1849434622);
                    objM = oVar5.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar5);
                    }
                    oVar5.s(false);
                    kVar2 = (w.k) objM;
                    oVar3 = x0.l.f35300a;
                    m0Var2 = f28688a;
                    x4Var2 = x4VarA;
                    eVar4 = eVar3;
                    y4Var2 = y4VarB6;
                    i16 = i25;
                    z12 = z19;
                } else {
                    if (i18 != 0) {
                        z11 = true;
                    }
                    boolean z110 = z11;
                    if (i12 != 0) {
                        eVar3 = null;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i10 & 256) != 0) {
                        float f16 = c2.f23989a;
                        long j111 = k.f28732i;
                        long j112 = k.f28729f;
                        oVar5 = oVar2;
                        i15 &= -234881025;
                        x4VarA = c2.a(k.f28726c, k.f28743u, j111, j112, j112, oVar2, 2428);
                    }
                    y4 y4VarB7 = c2.b(oVar5);
                    int i26 = i15 & (-1879048193);
                    oVar5.W(1849434622);
                    objM = oVar5.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar5);
                    }
                    oVar5.s(false);
                    kVar2 = (w.k) objM;
                    oVar3 = x0.l.f35300a;
                    m0Var2 = f28688a;
                    x4Var2 = x4VarA;
                    eVar4 = eVar3;
                    y4Var2 = y4VarB7;
                    i16 = i26;
                    z12 = z110;
                }
                oVar5.t();
                h1.a(z10, onClick, aVar, oVar3, z12, eVar4, q(m0Var2), x4Var2, y4Var2, null, kVar2, oVar5, i16 & 2118123518, 54);
                eVar5 = eVar4;
                y4Var3 = y4Var2;
                z13 = z12;
                x4VarA = x4Var2;
                m0Var3 = m0Var2;
                oVar4 = oVar3;
            } else {
                oVar5.S();
                if ((i4 & 1) != 0) {
                    if (i18 != 0) {
                        z11 = true;
                    }
                    boolean z111 = z11;
                    if (i12 != 0) {
                        eVar3 = null;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i10 & 256) != 0) {
                        float f17 = c2.f23989a;
                        long j113 = k.f28732i;
                        long j114 = k.f28729f;
                        oVar5 = oVar2;
                        i15 &= -234881025;
                        x4VarA = c2.a(k.f28726c, k.f28743u, j113, j114, j114, oVar2, 2428);
                    }
                    y4 y4VarB8 = c2.b(oVar5);
                    int i27 = i15 & (-1879048193);
                    oVar5.W(1849434622);
                    objM = oVar5.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar5);
                    }
                    oVar5.s(false);
                    kVar2 = (w.k) objM;
                    oVar3 = x0.l.f35300a;
                    m0Var2 = f28688a;
                    x4Var2 = x4VarA;
                    eVar4 = eVar3;
                    y4Var2 = y4VarB8;
                    i16 = i27;
                    z12 = z111;
                } else {
                    if (i18 != 0) {
                        z11 = true;
                    }
                    boolean z112 = z11;
                    if (i12 != 0) {
                        eVar3 = null;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i10 & 256) != 0) {
                        float f18 = c2.f23989a;
                        long j115 = k.f28732i;
                        long j116 = k.f28729f;
                        oVar5 = oVar2;
                        i15 &= -234881025;
                        x4VarA = c2.a(k.f28726c, k.f28743u, j115, j116, j116, oVar2, 2428);
                    }
                    y4 y4VarB9 = c2.b(oVar5);
                    int i28 = i15 & (-1879048193);
                    oVar5.W(1849434622);
                    objM = oVar5.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar5);
                    }
                    oVar5.s(false);
                    kVar2 = (w.k) objM;
                    oVar3 = x0.l.f35300a;
                    m0Var2 = f28688a;
                    x4Var2 = x4VarA;
                    eVar4 = eVar3;
                    y4Var2 = y4VarB9;
                    i16 = i28;
                    z12 = z112;
                }
                oVar5.t();
                h1.a(z10, onClick, aVar, oVar3, z12, eVar4, q(m0Var2), x4Var2, y4Var2, null, kVar2, oVar5, i16 & 2118123518, 54);
                eVar5 = eVar4;
                y4Var3 = y4Var2;
                z13 = z12;
                x4VarA = x4Var2;
                m0Var3 = m0Var2;
                oVar4 = oVar3;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: of.y
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        ((Integer) obj2).getClass();
                        f0.f(z2, onClick, aVar, oVar4, z13, eVar5, m0Var3, x4VarA, y4Var3, kVar2, (l0.o) obj, l0.p.X(i4 | 1), i10);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i17 |= 196608;
        eVar2 = eVar;
        i14 = i17 | 14155776;
        if ((100663296 & i4) == 0) {
            if ((i10 & 256) == 0) {
                x4VarA = x4Var;
                if (oVar5.g(x4VarA)) {
                }
                i14 |= i19;
            } else {
                x4VarA = x4Var;
            }
            i14 |= i19;
        } else {
            x4VarA = x4Var;
        }
        if ((805306368 & i4) == 0) {
            i14 |= 268435456;
        }
        i15 = i14;
        if ((i15 & 306783379) == 306783378) {
            oVar5.S();
            if ((i4 & 1) != 0) {
                if (i18 != 0) {
                    z11 = true;
                }
                boolean z113 = z11;
                if (i12 != 0) {
                    eVar3 = null;
                } else {
                    eVar3 = eVar2;
                }
                if ((i10 & 256) != 0) {
                    float f19 = c2.f23989a;
                    long j117 = k.f28732i;
                    long j118 = k.f28729f;
                    oVar5 = oVar2;
                    i15 &= -234881025;
                    x4VarA = c2.a(k.f28726c, k.f28743u, j117, j118, j118, oVar2, 2428);
                }
                y4 y4VarB10 = c2.b(oVar5);
                int i29 = i15 & (-1879048193);
                oVar5.W(1849434622);
                objM = oVar5.M();
                if (objM == l0.k.f26310a) {
                    objM = s.f0.v(oVar5);
                }
                oVar5.s(false);
                kVar2 = (w.k) objM;
                oVar3 = x0.l.f35300a;
                m0Var2 = f28688a;
                x4Var2 = x4VarA;
                eVar4 = eVar3;
                y4Var2 = y4VarB10;
                i16 = i29;
                z12 = z113;
            } else {
                if (i18 != 0) {
                    z11 = true;
                }
                boolean z114 = z11;
                if (i12 != 0) {
                    eVar3 = null;
                } else {
                    eVar3 = eVar2;
                }
                if ((i10 & 256) != 0) {
                    float f110 = c2.f23989a;
                    long j119 = k.f28732i;
                    long j1110 = k.f28729f;
                    oVar5 = oVar2;
                    i15 &= -234881025;
                    x4VarA = c2.a(k.f28726c, k.f28743u, j119, j1110, j1110, oVar2, 2428);
                }
                y4 y4VarB11 = c2.b(oVar5);
                int i210 = i15 & (-1879048193);
                oVar5.W(1849434622);
                objM = oVar5.M();
                if (objM == l0.k.f26310a) {
                    objM = s.f0.v(oVar5);
                }
                oVar5.s(false);
                kVar2 = (w.k) objM;
                oVar3 = x0.l.f35300a;
                m0Var2 = f28688a;
                x4Var2 = x4VarA;
                eVar4 = eVar3;
                y4Var2 = y4VarB11;
                i16 = i210;
                z12 = z114;
            }
            oVar5.t();
            h1.a(z10, onClick, aVar, oVar3, z12, eVar4, q(m0Var2), x4Var2, y4Var2, null, kVar2, oVar5, i16 & 2118123518, 54);
            eVar5 = eVar4;
            y4Var3 = y4Var2;
            z13 = z12;
            x4VarA = x4Var2;
            m0Var3 = m0Var2;
            oVar4 = oVar3;
        } else {
            oVar5.S();
            if ((i4 & 1) != 0) {
                if (i18 != 0) {
                    z11 = true;
                }
                boolean z115 = z11;
                if (i12 != 0) {
                    eVar3 = null;
                } else {
                    eVar3 = eVar2;
                }
                if ((i10 & 256) != 0) {
                    float f111 = c2.f23989a;
                    long j1111 = k.f28732i;
                    long j1112 = k.f28729f;
                    oVar5 = oVar2;
                    i15 &= -234881025;
                    x4VarA = c2.a(k.f28726c, k.f28743u, j1111, j1112, j1112, oVar2, 2428);
                }
                y4 y4VarB12 = c2.b(oVar5);
                int i211 = i15 & (-1879048193);
                oVar5.W(1849434622);
                objM = oVar5.M();
                if (objM == l0.k.f26310a) {
                    objM = s.f0.v(oVar5);
                }
                oVar5.s(false);
                kVar2 = (w.k) objM;
                oVar3 = x0.l.f35300a;
                m0Var2 = f28688a;
                x4Var2 = x4VarA;
                eVar4 = eVar3;
                y4Var2 = y4VarB12;
                i16 = i211;
                z12 = z115;
            } else {
                if (i18 != 0) {
                    z11 = true;
                }
                boolean z116 = z11;
                if (i12 != 0) {
                    eVar3 = null;
                } else {
                    eVar3 = eVar2;
                }
                if ((i10 & 256) != 0) {
                    float f112 = c2.f23989a;
                    long j1113 = k.f28732i;
                    long j1114 = k.f28729f;
                    oVar5 = oVar2;
                    i15 &= -234881025;
                    x4VarA = c2.a(k.f28726c, k.f28743u, j1113, j1114, j1114, oVar2, 2428);
                }
                y4 y4VarB13 = c2.b(oVar5);
                int i212 = i15 & (-1879048193);
                oVar5.W(1849434622);
                objM = oVar5.M();
                if (objM == l0.k.f26310a) {
                    objM = s.f0.v(oVar5);
                }
                oVar5.s(false);
                kVar2 = (w.k) objM;
                oVar3 = x0.l.f35300a;
                m0Var2 = f28688a;
                x4Var2 = x4VarA;
                eVar4 = eVar3;
                y4Var2 = y4VarB13;
                i16 = i212;
                z12 = z116;
            }
            oVar5.t();
            h1.a(z10, onClick, aVar, oVar3, z12, eVar4, q(m0Var2), x4Var2, y4Var2, null, kVar2, oVar5, i16 & 2118123518, 54);
            eVar5 = eVar4;
            y4Var3 = y4Var2;
            z13 = z12;
            x4VarA = x4Var2;
            m0Var3 = m0Var2;
            oVar4 = oVar3;
        }
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: of.y
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    f0.f(z2, onClick, aVar, oVar4, z13, eVar5, m0Var3, x4VarA, y4Var3, kVar2, (l0.o) obj, l0.p.X(i4 | 1), i10);
                    return vf.r.f34459a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0152  */
    /* JADX WARN: Code duplicated, block: B:103:0x015b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0173  */
    /* JADX WARN: Code duplicated, block: B:110:0x0195  */
    /* JADX WARN: Code duplicated, block: B:111:0x0197  */
    /* JADX WARN: Code duplicated, block: B:114:0x019e  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:124:0x00d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:55:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00dc A[Catch: all -> 0x00fc, TryCatch #0 {all -> 0x00fc, blocks: (B:72:0x00d4, B:74:0x00dc, B:76:0x00ee, B:81:0x0101, B:82:0x0104), top: B:124:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x00ee A[Catch: all -> 0x00fc, TryCatch #0 {all -> 0x00fc, blocks: (B:72:0x00d4, B:74:0x00dc, B:76:0x00ee, B:81:0x0101, B:82:0x0104), top: B:124:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:87:0x0112  */
    /* JADX WARN: Code duplicated, block: B:89:0x0118  */
    /* JADX WARN: Code duplicated, block: B:93:0x012e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0130  */
    /* JADX WARN: Code duplicated, block: B:97:0x0137  */
    /* JADX WARN: Code duplicated, block: B:99:0x013b  */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Object, java.util.Map] */
    public static final void g(final h1.f imageVector, final String str, x0.o oVar, long j, l0.o oVar2, final int i4, final int i10) {
        int i11;
        String str2;
        x0.o oVar3;
        long j10;
        x0.o oVar4;
        long j11;
        x0.o oVar5;
        int i12;
        boolean z2;
        Object objM;
        HashMap map;
        String str3;
        Object obj;
        Integer num;
        d1.f fVarE;
        d1.f fVar;
        boolean z8;
        Object objM2;
        final long j12;
        final x0.o oVar6;
        long j13;
        boolean z10;
        Object objM3;
        x0.o oVarB;
        i1 i1VarW;
        i1 i1VarW2;
        kotlin.jvm.internal.m.f(imageVector, "imageVector");
        oVar2.X(1706091245);
        if ((i4 & 6) == 0) {
            i11 = (oVar2.g(imageVector) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        if ((i4 & 48) == 0) {
            str2 = str;
            i11 |= oVar2.g(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        int i13 = i10 & 4;
        if (i13 == 0) {
            if ((i4 & 384) == 0) {
                oVar3 = oVar;
                i11 |= oVar2.g(oVar3) ? 256 : 128;
            }
            if ((i4 & 3072) == 0) {
                if ((i10 & 8) == 0) {
                    j10 = j;
                    int i14 = oVar2.f(j10) ? 2048 : 1024;
                    i11 |= i14;
                } else {
                    j10 = j;
                }
                i11 |= i14;
            } else {
                j10 = j;
            }
            if ((i11 & 1171) == 1170 || !oVar2.E()) {
                oVar2.S();
                if ((i4 & 1) != 0 || oVar2.C()) {
                    if (i13 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if ((i10 & 8) != 0) {
                        i11 &= -7169;
                        oVar5 = oVar4;
                        j11 = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                    } else {
                        j11 = j10;
                        oVar5 = oVar4;
                    }
                } else {
                    oVar2.Q();
                    if ((i10 & 8) != 0) {
                        i11 &= -7169;
                    }
                    j11 = j10;
                    oVar5 = oVar3;
                }
                oVar2.t();
                oVar2.W(5004770);
                i12 = i11 & 14;
                if (i12 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objM = oVar2.M();
                if (z2 || objM == l0.k.f26310a) {
                    map = m.f28751b;
                    synchronized (map) {
                        try {
                            str3 = imageVector.f22958a;
                            obj = map.get(str3);
                            if (obj == null) {
                                ?? r15 = o.f28753a;
                                String str4 = imageVector.f22958a;
                                num = (Integer) r15.get(sg.k.M0('.', str4, str4));
                                if (num != null) {
                                    fVarE = m.e(m.a(imageVector), num.intValue());
                                } else {
                                    fVarE = null;
                                }
                                obj = fVarE;
                                map.put(str3, obj);
                            }
                            objM = (d1.f) obj;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    oVar2.i0(objM);
                }
                fVar = (d1.f) objM;
                oVar2.s(false);
                if (fVar != null) {
                    j13 = d1.u.f19349g;
                    if (j11 != j13 && d1.h0.q(j11) > 0.25f) {
                        oVar2.W(-478171587);
                        oVar2.W(5004770);
                        if (i12 == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objM3 = oVar2.M();
                        if (z10 || objM3 == l0.k.f26310a) {
                            objM3 = new p(fVar);
                            oVar2.i0(objM3);
                        }
                        p pVar = (p) objM3;
                        oVar2.s(false);
                        if (d1.u.e(j11) < 1.0f) {
                            oVarB = a.a.b(oVar5, d1.u.e(j11));
                        } else {
                            oVarB = oVar5;
                        }
                        m2.a(pVar, str2, oVarB, j13, oVar2, (i11 & 112) | 3072);
                        oVar2.s(false);
                        i1VarW = oVar2.w();
                        if (i1VarW != null) {
                            final int i15 = 0;
                            final x0.o oVar7 = oVar5;
                            final long j14 = j11;
                            i1VarW.f26296d = new kg.e() { // from class: of.w
                                @Override // kg.e
                                public final Object invoke(Object obj2, Object obj3) {
                                    switch (i15) {
                                        case 0:
                                            ((Integer) obj3).getClass();
                                            f0.g(imageVector, str, oVar7, j14, (l0.o) obj2, l0.p.X(i4 | 1), i10);
                                            break;
                                        default:
                                            ((Integer) obj3).getClass();
                                            f0.g(imageVector, str, oVar7, j14, (l0.o) obj2, l0.p.X(i4 | 1), i10);
                                            break;
                                    }
                                    return vf.r.f34459a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                }
                x0.o oVar8 = oVar5;
                long j15 = j11;
                oVar2.W(-477933259);
                oVar2.s(false);
                oVar2.W(5004770);
                if (i12 == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objM2 = oVar2.M();
                if (z8 || objM2 == l0.k.f26310a) {
                    objM2 = new p(m.a(imageVector));
                    oVar2.i0(objM2);
                }
                oVar2.s(false);
                m2.a((p) objM2, str, oVar8, j15, oVar2, i11 & 8176);
                j12 = j15;
                oVar6 = oVar8;
            } else {
                oVar2.Q();
                oVar6 = oVar3;
                j12 = j10;
            }
            i1VarW2 = oVar2.w();
            if (i1VarW2 != null) {
                final int i16 = 1;
                i1VarW2.f26296d = new kg.e() { // from class: of.w
                    @Override // kg.e
                    public final Object invoke(Object obj2, Object obj3) {
                        switch (i16) {
                            case 0:
                                ((Integer) obj3).getClass();
                                f0.g(imageVector, str, oVar6, j12, (l0.o) obj2, l0.p.X(i4 | 1), i10);
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                f0.g(imageVector, str, oVar6, j12, (l0.o) obj2, l0.p.X(i4 | 1), i10);
                                break;
                        }
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i11 |= 384;
        oVar3 = oVar;
        if ((i4 & 3072) == 0) {
            if ((i10 & 8) == 0) {
                j10 = j;
                if (oVar2.f(j10)) {
                }
                i11 |= i14;
            } else {
                j10 = j;
            }
            i11 |= i14;
        } else {
            j10 = j;
        }
        if ((i11 & 1171) == 1170) {
            oVar2.S();
            if ((i4 & 1) != 0) {
                if (i13 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if ((i10 & 8) != 0) {
                    i11 &= -7169;
                    oVar5 = oVar4;
                    j11 = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                } else {
                    j11 = j10;
                    oVar5 = oVar4;
                }
            } else {
                if (i13 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if ((i10 & 8) != 0) {
                    i11 &= -7169;
                    oVar5 = oVar4;
                    j11 = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                } else {
                    j11 = j10;
                    oVar5 = oVar4;
                }
            }
            oVar2.t();
            oVar2.W(5004770);
            i12 = i11 & 14;
            if (i12 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objM = oVar2.M();
            if (z2) {
                map = m.f28751b;
                synchronized (map) {
                    str3 = imageVector.f22958a;
                    obj = map.get(str3);
                    if (obj == null) {
                        ?? r16 = o.f28753a;
                        String str5 = imageVector.f22958a;
                        num = (Integer) r16.get(sg.k.M0('.', str5, str5));
                        if (num != null) {
                            fVarE = m.e(m.a(imageVector), num.intValue());
                        } else {
                            fVarE = null;
                        }
                        obj = fVarE;
                        map.put(str3, obj);
                    }
                    objM = (d1.f) obj;
                    oVar2.i0(objM);
                }
            } else {
                map = m.f28751b;
                synchronized (map) {
                    str3 = imageVector.f22958a;
                    obj = map.get(str3);
                    if (obj == null) {
                        ?? r17 = o.f28753a;
                        String str6 = imageVector.f22958a;
                        num = (Integer) r17.get(sg.k.M0('.', str6, str6));
                        if (num != null) {
                            fVarE = m.e(m.a(imageVector), num.intValue());
                        } else {
                            fVarE = null;
                        }
                        obj = fVarE;
                        map.put(str3, obj);
                    }
                    objM = (d1.f) obj;
                    oVar2.i0(objM);
                }
            }
            fVar = (d1.f) objM;
            oVar2.s(false);
            if (fVar != null) {
                j13 = d1.u.f19349g;
                if (j11 != j13) {
                    oVar2.W(-478171587);
                    oVar2.W(5004770);
                    if (i12 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objM3 = oVar2.M();
                    if (z10) {
                        objM3 = new p(fVar);
                        oVar2.i0(objM3);
                    } else {
                        objM3 = new p(fVar);
                        oVar2.i0(objM3);
                    }
                    p pVar2 = (p) objM3;
                    oVar2.s(false);
                    if (d1.u.e(j11) < 1.0f) {
                        oVarB = a.a.b(oVar5, d1.u.e(j11));
                    } else {
                        oVarB = oVar5;
                    }
                    m2.a(pVar2, str2, oVarB, j13, oVar2, (i11 & 112) | 3072);
                    oVar2.s(false);
                    i1VarW = oVar2.w();
                    if (i1VarW != null) {
                        final int i17 = 0;
                        final x0.o oVar9 = oVar5;
                        final long j16 = j11;
                        i1VarW.f26296d = new kg.e() { // from class: of.w
                            @Override // kg.e
                            public final Object invoke(Object obj2, Object obj3) {
                                switch (i17) {
                                    case 0:
                                        ((Integer) obj3).getClass();
                                        f0.g(imageVector, str, oVar9, j16, (l0.o) obj2, l0.p.X(i4 | 1), i10);
                                        break;
                                    default:
                                        ((Integer) obj3).getClass();
                                        f0.g(imageVector, str, oVar9, j16, (l0.o) obj2, l0.p.X(i4 | 1), i10);
                                        break;
                                }
                                return vf.r.f34459a;
                            }
                        };
                        return;
                    }
                    return;
                }
            }
            x0.o oVar10 = oVar5;
            long j17 = j11;
            oVar2.W(-477933259);
            oVar2.s(false);
            oVar2.W(5004770);
            if (i12 == 4) {
                z8 = true;
            } else {
                z8 = false;
            }
            objM2 = oVar2.M();
            if (z8) {
                objM2 = new p(m.a(imageVector));
                oVar2.i0(objM2);
            } else {
                objM2 = new p(m.a(imageVector));
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            m2.a((p) objM2, str, oVar10, j17, oVar2, i11 & 8176);
            j12 = j17;
            oVar6 = oVar10;
        } else {
            oVar2.S();
            if ((i4 & 1) != 0) {
                if (i13 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if ((i10 & 8) != 0) {
                    i11 &= -7169;
                    oVar5 = oVar4;
                    j11 = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                } else {
                    j11 = j10;
                    oVar5 = oVar4;
                }
            } else {
                if (i13 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if ((i10 & 8) != 0) {
                    i11 &= -7169;
                    oVar5 = oVar4;
                    j11 = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                } else {
                    j11 = j10;
                    oVar5 = oVar4;
                }
            }
            oVar2.t();
            oVar2.W(5004770);
            i12 = i11 & 14;
            if (i12 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objM = oVar2.M();
            if (z2) {
                map = m.f28751b;
                synchronized (map) {
                    str3 = imageVector.f22958a;
                    obj = map.get(str3);
                    if (obj == null) {
                        ?? r18 = o.f28753a;
                        String str7 = imageVector.f22958a;
                        num = (Integer) r18.get(sg.k.M0('.', str7, str7));
                        if (num != null) {
                            fVarE = m.e(m.a(imageVector), num.intValue());
                        } else {
                            fVarE = null;
                        }
                        obj = fVarE;
                        map.put(str3, obj);
                    }
                    objM = (d1.f) obj;
                    oVar2.i0(objM);
                }
            } else {
                map = m.f28751b;
                synchronized (map) {
                    str3 = imageVector.f22958a;
                    obj = map.get(str3);
                    if (obj == null) {
                        ?? r19 = o.f28753a;
                        String str8 = imageVector.f22958a;
                        num = (Integer) r19.get(sg.k.M0('.', str8, str8));
                        if (num != null) {
                            fVarE = m.e(m.a(imageVector), num.intValue());
                        } else {
                            fVarE = null;
                        }
                        obj = fVarE;
                        map.put(str3, obj);
                    }
                    objM = (d1.f) obj;
                    oVar2.i0(objM);
                }
            }
            fVar = (d1.f) objM;
            oVar2.s(false);
            if (fVar != null) {
                j13 = d1.u.f19349g;
                if (j11 != j13) {
                    oVar2.W(-478171587);
                    oVar2.W(5004770);
                    if (i12 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objM3 = oVar2.M();
                    if (z10) {
                        objM3 = new p(fVar);
                        oVar2.i0(objM3);
                    } else {
                        objM3 = new p(fVar);
                        oVar2.i0(objM3);
                    }
                    p pVar3 = (p) objM3;
                    oVar2.s(false);
                    if (d1.u.e(j11) < 1.0f) {
                        oVarB = a.a.b(oVar5, d1.u.e(j11));
                    } else {
                        oVarB = oVar5;
                    }
                    m2.a(pVar3, str2, oVarB, j13, oVar2, (i11 & 112) | 3072);
                    oVar2.s(false);
                    i1VarW = oVar2.w();
                    if (i1VarW != null) {
                        final int i18 = 0;
                        final x0.o oVar11 = oVar5;
                        final long j18 = j11;
                        i1VarW.f26296d = new kg.e() { // from class: of.w
                            @Override // kg.e
                            public final Object invoke(Object obj2, Object obj3) {
                                switch (i18) {
                                    case 0:
                                        ((Integer) obj3).getClass();
                                        f0.g(imageVector, str, oVar11, j18, (l0.o) obj2, l0.p.X(i4 | 1), i10);
                                        break;
                                    default:
                                        ((Integer) obj3).getClass();
                                        f0.g(imageVector, str, oVar11, j18, (l0.o) obj2, l0.p.X(i4 | 1), i10);
                                        break;
                                }
                                return vf.r.f34459a;
                            }
                        };
                        return;
                    }
                    return;
                }
            }
            x0.o oVar12 = oVar5;
            long j19 = j11;
            oVar2.W(-477933259);
            oVar2.s(false);
            oVar2.W(5004770);
            if (i12 == 4) {
                z8 = true;
            } else {
                z8 = false;
            }
            objM2 = oVar2.M();
            if (z8) {
                objM2 = new p(m.a(imageVector));
                oVar2.i0(objM2);
            } else {
                objM2 = new p(m.a(imageVector));
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            m2.a((p) objM2, str, oVar12, j19, oVar2, i11 & 8176);
            j12 = j19;
            oVar6 = oVar12;
        }
        i1VarW2 = oVar2.w();
        if (i1VarW2 != null) {
            final int i19 = 1;
            i1VarW2.f26296d = new kg.e() { // from class: of.w
                @Override // kg.e
                public final Object invoke(Object obj2, Object obj3) {
                    switch (i19) {
                        case 0:
                            ((Integer) obj3).getClass();
                            f0.g(imageVector, str, oVar6, j12, (l0.o) obj2, l0.p.X(i4 | 1), i10);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            f0.g(imageVector, str, oVar6, j12, (l0.o) obj2, l0.p.X(i4 | 1), i10);
                            break;
                    }
                    return vf.r.f34459a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:50:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    /* JADX WARN: Code duplicated, block: B:54:0x009e  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:75:0x011a  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to calculate best type for var: r22v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v0 ??, new type: l0.o
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r22v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v0 ??, new type: l0.o
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v0 l0.o, new type: l0.o
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 5 more
     */
    public static final void h(x0.o oVar, long j, long j10, int i4, l0.o oVar2, final int i10, final int i11) {
        x0.o oVar3;
        int i12;
        long j11;
        int i13;
        long j12;
        int i14;
        final x0.o oVar4;
        long j13;
        int i15;
        long j14;
        int i16;
        long j15;
        t.b0 b0VarE;
        boolean z2;
        boolean z8;
        Object objM;
        final int i17;
        final long j16;
        final long j17;
        i1 i1VarW;
        oVar2.X(-133795041);
        int i18 = i11 & 1;
        if (i18 != 0) {
            i12 = i10 | 6;
            oVar3 = oVar;
        } else if ((i10 & 6) == 0) {
            oVar3 = oVar;
            i12 = (oVar2.g(oVar3) ? 4 : 2) | i10;
        } else {
            oVar3 = oVar;
            i12 = i10;
        }
        int i19 = i11 & 2;
        if (i19 == 0) {
            if ((i10 & 48) == 0) {
                j11 = j;
                i12 |= oVar2.f(j11) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & 384) == 0) {
                    j12 = j10;
                    if (oVar2.f(j12)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                if ((i12 & 147) == 146 || !oVar2.E()) {
                    oVar2.S();
                    if ((i10 & 1) != 0 || oVar2.C()) {
                        if (i18 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i19 != 0) {
                            j11 = k.f28729f;
                        }
                        if (i13 != 0) {
                            j13 = k.f28727d;
                        } else {
                            j13 = j12;
                        }
                        i15 = i12 & (-7169);
                        j14 = j13;
                        i16 = 2;
                    } else {
                        oVar2.Q();
                        i15 = i12 & (-7169);
                        oVar4 = oVar3;
                        j14 = j12;
                        i16 = i4;
                    }
                    j15 = j11;
                    oVar2.t();
                    b0VarE = t.c.e(t.c.n("pixel bar", oVar2), 1.0f, t.c.m(t.c.p(1400, 0, t.v.f32464d, 2), 4), "slide", oVar2);
                    x0.o oVarM = androidx.compose.foundation.layout.c.m(y1.l.a(oVar4, true, u.k.f33102e), 240, 6);
                    oVar2.W(-1746271574);
                    boolean zG = oVar2.g(b0VarE);
                    if ((i15 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z8 = ((i15 & 896) == 256) | zG | z2;
                    objM = oVar2.M();
                    if (z8 || objM == l0.k.f26310a) {
                        bf.u0 u0Var = new bf.u0(j15, j14, b0VarE, 1);
                        oVar2.i0(u0Var);
                        objM = u0Var;
                    }
                    oVar2.s(r15);
                    sj.a(oVarM, (kg.c) objM, oVar2, 0);
                    i17 = i16;
                    j16 = j15;
                    j17 = j14;
                } else {
                    oVar2.Q();
                    i17 = i4;
                    oVar4 = oVar3;
                    j16 = j11;
                    j17 = j12;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new kg.e() { // from class: of.b0
                        @Override // kg.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            f0.h(oVar4, j16, j17, i17, (l0.o) obj, l0.p.X(i10 | 1), i11);
                            return vf.r.f34459a;
                        }
                    };
                }
            }
            i12 |= 384;
            j12 = j10;
            if ((i12 & 147) == 146) {
                oVar2.S();
                if ((i10 & 1) != 0) {
                    if (i18 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i19 != 0) {
                        j11 = k.f28729f;
                    }
                    if (i13 != 0) {
                        j13 = k.f28727d;
                    } else {
                        j13 = j12;
                    }
                    i15 = i12 & (-7169);
                    j14 = j13;
                    i16 = 2;
                } else {
                    if (i18 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i19 != 0) {
                        j11 = k.f28729f;
                    }
                    if (i13 != 0) {
                        j13 = k.f28727d;
                    } else {
                        j13 = j12;
                    }
                    i15 = i12 & (-7169);
                    j14 = j13;
                    i16 = 2;
                }
                j15 = j11;
                oVar2.t();
                b0VarE = t.c.e(t.c.n("pixel bar", oVar2), 1.0f, t.c.m(t.c.p(1400, 0, t.v.f32464d, 2), 4), "slide", oVar2);
                x0.o oVarM2 = androidx.compose.foundation.layout.c.m(y1.l.a(oVar4, true, u.k.f33102e), 240, 6);
                oVar2.W(-1746271574);
                boolean zG2 = oVar2.g(b0VarE);
                if ((i15 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z8 = ((i15 & 896) == 256) | zG2 | z2;
                objM = oVar2.M();
                if (z8) {
                    bf.u0 u0Var2 = new bf.u0(j15, j14, b0VarE, 1);
                    oVar2.i0(u0Var2);
                    objM = u0Var2;
                } else {
                    bf.u0 u0Var3 = new bf.u0(j15, j14, b0VarE, 1);
                    oVar2.i0(u0Var3);
                    objM = u0Var3;
                }
                oVar2.s(r15);
                sj.a(oVarM2, (kg.c) objM, oVar2, 0);
                i17 = i16;
                j16 = j15;
                j17 = j14;
            } else {
                oVar2.S();
                if ((i10 & 1) != 0) {
                    if (i18 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i19 != 0) {
                        j11 = k.f28729f;
                    }
                    if (i13 != 0) {
                        j13 = k.f28727d;
                    } else {
                        j13 = j12;
                    }
                    i15 = i12 & (-7169);
                    j14 = j13;
                    i16 = 2;
                } else {
                    if (i18 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i19 != 0) {
                        j11 = k.f28729f;
                    }
                    if (i13 != 0) {
                        j13 = k.f28727d;
                    } else {
                        j13 = j12;
                    }
                    i15 = i12 & (-7169);
                    j14 = j13;
                    i16 = 2;
                }
                j15 = j11;
                oVar2.t();
                b0VarE = t.c.e(t.c.n("pixel bar", oVar2), 1.0f, t.c.m(t.c.p(1400, 0, t.v.f32464d, 2), 4), "slide", oVar2);
                x0.o oVarM3 = androidx.compose.foundation.layout.c.m(y1.l.a(oVar4, true, u.k.f33102e), 240, 6);
                oVar2.W(-1746271574);
                boolean zG3 = oVar2.g(b0VarE);
                if ((i15 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z8 = ((i15 & 896) == 256) | zG3 | z2;
                objM = oVar2.M();
                if (z8) {
                    bf.u0 u0Var4 = new bf.u0(j15, j14, b0VarE, 1);
                    oVar2.i0(u0Var4);
                    objM = u0Var4;
                } else {
                    bf.u0 u0Var5 = new bf.u0(j15, j14, b0VarE, 1);
                    oVar2.i0(u0Var5);
                    objM = u0Var5;
                }
                oVar2.s(r15);
                sj.a(oVarM3, (kg.c) objM, oVar2, 0);
                i17 = i16;
                j16 = j15;
                j17 = j14;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: of.b0
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        f0.h(oVar4, j16, j17, i17, (l0.o) obj, l0.p.X(i10 | 1), i11);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i12 |= 48;
        j11 = j;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & 384) == 0) {
                j12 = j10;
                if (oVar2.f(j12)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            if ((i12 & 147) == 146) {
                oVar2.S();
                if ((i10 & 1) != 0) {
                    if (i18 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i19 != 0) {
                        j11 = k.f28729f;
                    }
                    if (i13 != 0) {
                        j13 = k.f28727d;
                    } else {
                        j13 = j12;
                    }
                    i15 = i12 & (-7169);
                    j14 = j13;
                    i16 = 2;
                } else {
                    if (i18 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i19 != 0) {
                        j11 = k.f28729f;
                    }
                    if (i13 != 0) {
                        j13 = k.f28727d;
                    } else {
                        j13 = j12;
                    }
                    i15 = i12 & (-7169);
                    j14 = j13;
                    i16 = 2;
                }
                j15 = j11;
                oVar2.t();
                b0VarE = t.c.e(t.c.n("pixel bar", oVar2), 1.0f, t.c.m(t.c.p(1400, 0, t.v.f32464d, 2), 4), "slide", oVar2);
                x0.o oVarM4 = androidx.compose.foundation.layout.c.m(y1.l.a(oVar4, true, u.k.f33102e), 240, 6);
                oVar2.W(-1746271574);
                boolean zG4 = oVar2.g(b0VarE);
                if ((i15 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z8 = ((i15 & 896) == 256) | zG4 | z2;
                objM = oVar2.M();
                if (z8) {
                    bf.u0 u0Var6 = new bf.u0(j15, j14, b0VarE, 1);
                    oVar2.i0(u0Var6);
                    objM = u0Var6;
                } else {
                    bf.u0 u0Var7 = new bf.u0(j15, j14, b0VarE, 1);
                    oVar2.i0(u0Var7);
                    objM = u0Var7;
                }
                oVar2.s(r15);
                sj.a(oVarM4, (kg.c) objM, oVar2, 0);
                i17 = i16;
                j16 = j15;
                j17 = j14;
            } else {
                oVar2.S();
                if ((i10 & 1) != 0) {
                    if (i18 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i19 != 0) {
                        j11 = k.f28729f;
                    }
                    if (i13 != 0) {
                        j13 = k.f28727d;
                    } else {
                        j13 = j12;
                    }
                    i15 = i12 & (-7169);
                    j14 = j13;
                    i16 = 2;
                } else {
                    if (i18 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i19 != 0) {
                        j11 = k.f28729f;
                    }
                    if (i13 != 0) {
                        j13 = k.f28727d;
                    } else {
                        j13 = j12;
                    }
                    i15 = i12 & (-7169);
                    j14 = j13;
                    i16 = 2;
                }
                j15 = j11;
                oVar2.t();
                b0VarE = t.c.e(t.c.n("pixel bar", oVar2), 1.0f, t.c.m(t.c.p(1400, 0, t.v.f32464d, 2), 4), "slide", oVar2);
                x0.o oVarM5 = androidx.compose.foundation.layout.c.m(y1.l.a(oVar4, true, u.k.f33102e), 240, 6);
                oVar2.W(-1746271574);
                boolean zG5 = oVar2.g(b0VarE);
                if ((i15 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z8 = ((i15 & 896) == 256) | zG5 | z2;
                objM = oVar2.M();
                if (z8) {
                    bf.u0 u0Var8 = new bf.u0(j15, j14, b0VarE, 1);
                    oVar2.i0(u0Var8);
                    objM = u0Var8;
                } else {
                    bf.u0 u0Var9 = new bf.u0(j15, j14, b0VarE, 1);
                    oVar2.i0(u0Var9);
                    objM = u0Var9;
                }
                oVar2.s(r15);
                sj.a(oVarM5, (kg.c) objM, oVar2, 0);
                i17 = i16;
                j16 = j15;
                j17 = j14;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: of.b0
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        f0.h(oVar4, j16, j17, i17, (l0.o) obj, l0.p.X(i10 | 1), i11);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i12 |= 384;
        j12 = j10;
        if ((i12 & 147) == 146) {
            oVar2.S();
            if ((i10 & 1) != 0) {
                if (i18 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if (i19 != 0) {
                    j11 = k.f28729f;
                }
                if (i13 != 0) {
                    j13 = k.f28727d;
                } else {
                    j13 = j12;
                }
                i15 = i12 & (-7169);
                j14 = j13;
                i16 = 2;
            } else {
                if (i18 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if (i19 != 0) {
                    j11 = k.f28729f;
                }
                if (i13 != 0) {
                    j13 = k.f28727d;
                } else {
                    j13 = j12;
                }
                i15 = i12 & (-7169);
                j14 = j13;
                i16 = 2;
            }
            j15 = j11;
            oVar2.t();
            b0VarE = t.c.e(t.c.n("pixel bar", oVar2), 1.0f, t.c.m(t.c.p(1400, 0, t.v.f32464d, 2), 4), "slide", oVar2);
            x0.o oVarM6 = androidx.compose.foundation.layout.c.m(y1.l.a(oVar4, true, u.k.f33102e), 240, 6);
            oVar2.W(-1746271574);
            boolean zG6 = oVar2.g(b0VarE);
            if ((i15 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            z8 = ((i15 & 896) == 256) | zG6 | z2;
            objM = oVar2.M();
            if (z8) {
                bf.u0 u0Var10 = new bf.u0(j15, j14, b0VarE, 1);
                oVar2.i0(u0Var10);
                objM = u0Var10;
            } else {
                bf.u0 u0Var11 = new bf.u0(j15, j14, b0VarE, 1);
                oVar2.i0(u0Var11);
                objM = u0Var11;
            }
            oVar2.s(r15);
            sj.a(oVarM6, (kg.c) objM, oVar2, 0);
            i17 = i16;
            j16 = j15;
            j17 = j14;
        } else {
            oVar2.S();
            if ((i10 & 1) != 0) {
                if (i18 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if (i19 != 0) {
                    j11 = k.f28729f;
                }
                if (i13 != 0) {
                    j13 = k.f28727d;
                } else {
                    j13 = j12;
                }
                i15 = i12 & (-7169);
                j14 = j13;
                i16 = 2;
            } else {
                if (i18 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if (i19 != 0) {
                    j11 = k.f28729f;
                }
                if (i13 != 0) {
                    j13 = k.f28727d;
                } else {
                    j13 = j12;
                }
                i15 = i12 & (-7169);
                j14 = j13;
                i16 = 2;
            }
            j15 = j11;
            oVar2.t();
            b0VarE = t.c.e(t.c.n("pixel bar", oVar2), 1.0f, t.c.m(t.c.p(1400, 0, t.v.f32464d, 2), 4), "slide", oVar2);
            x0.o oVarM7 = androidx.compose.foundation.layout.c.m(y1.l.a(oVar4, true, u.k.f33102e), 240, 6);
            oVar2.W(-1746271574);
            boolean zG7 = oVar2.g(b0VarE);
            if ((i15 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            z8 = ((i15 & 896) == 256) | zG7 | z2;
            objM = oVar2.M();
            if (z8) {
                bf.u0 u0Var12 = new bf.u0(j15, j14, b0VarE, 1);
                oVar2.i0(u0Var12);
                objM = u0Var12;
            } else {
                bf.u0 u0Var13 = new bf.u0(j15, j14, b0VarE, 1);
                oVar2.i0(u0Var13);
                objM = u0Var13;
            }
            oVar2.s(r15);
            sj.a(oVarM7, (kg.c) objM, oVar2, 0);
            i17 = i16;
            j16 = j15;
            j17 = j14;
        }
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: of.b0
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    f0.h(oVar4, j16, j17, i17, (l0.o) obj, l0.p.X(i10 | 1), i11);
                    return vf.r.f34459a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x008f  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:70:0x0105  */
    /* JADX WARN: Code duplicated, block: B:72:0x0109  */
    /* JADX WARN: Code duplicated, block: B:76:0x0127  */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    public static final void i(final kg.a progress, x0.o oVar, long j, long j10, int i4, l0.o oVar2, final int i10, final int i11) throws Throwable {
        x0.o oVar3;
        int i12;
        long j11;
        int i13;
        int i14;
        long j12;
        int i15;
        x0.o oVar4;
        int i16;
        int i17;
        long j13;
        long j14;
        float fM;
        boolean z2;
        boolean z8;
        Object objM;
        final int i18;
        final x0.o oVar5;
        final long j15;
        final long j16;
        i1 i1VarW;
        kotlin.jvm.internal.m.f(progress, "progress");
        oVar2.X(1359346387);
        int i19 = (oVar2.i(progress) ? 4 : 2) | i10;
        int i20 = i11 & 2;
        if (i20 == 0) {
            if ((i10 & 48) == 0) {
                oVar3 = oVar;
                i19 |= oVar2.g(oVar3) ? 32 : 16;
            }
            i12 = i11 & 4;
            if (i12 != 0) {
                if ((i10 & 384) == 0) {
                    j11 = j;
                    if (oVar2.f(j11)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i19 |= i13;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    if ((i10 & 3072) == 0) {
                        j12 = j10;
                        if (oVar2.f(j12)) {
                            i15 = 2048;
                        } else {
                            i15 = 1024;
                        }
                        i19 |= i15;
                    }
                    if ((i19 & 1171) == 1170 || !oVar2.E()) {
                        oVar2.S();
                        if ((i10 & 1) != 0 || oVar2.C()) {
                            if (i20 != 0) {
                                oVar4 = x0.l.f35300a;
                            } else {
                                oVar4 = oVar3;
                            }
                            if (i12 != 0) {
                                j11 = k.f28729f;
                            }
                            if (i14 != 0) {
                                j12 = k.f28727d;
                            }
                            i16 = i19 & (-57345);
                            i17 = 2;
                        } else {
                            oVar2.Q();
                            i16 = i19 & (-57345);
                            oVar4 = oVar3;
                            i17 = i4;
                        }
                        j13 = j11;
                        j14 = j12;
                        oVar2.t();
                        fM = l3.m(((Number) progress.invoke()).floatValue(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
                        x0.o oVarM = androidx.compose.foundation.layout.c.m(y1.l.a(oVar4, true, new y3(fM, new pg.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f), 3)), 240, 6);
                        oVar2.W(-1746271574);
                        boolean zD = oVar2.d(fM);
                        if ((i16 & 896) == 256) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 = z2 | zD | ((i16 & 7168) == 2048);
                        objM = oVar2.M();
                        if (z8 || objM == l0.k.f26310a) {
                            u uVar = new u(fM, 1, j13, j14);
                            oVar2.i0(uVar);
                            objM = uVar;
                        }
                        oVar2.s(false);
                        sj.a(oVarM, (kg.c) objM, oVar2, 0);
                        i18 = i17;
                        oVar5 = oVar4;
                        j15 = j13;
                        j16 = j14;
                    } else {
                        oVar2.Q();
                        i18 = i4;
                        oVar5 = oVar3;
                        j15 = j11;
                        j16 = j12;
                    }
                    i1VarW = oVar2.w();
                    if (i1VarW != null) {
                        i1VarW.f26296d = new kg.e() { // from class: of.c0
                            @Override // kg.e
                            public final Object invoke(Object obj, Object obj2) throws Throwable {
                                ((Integer) obj2).getClass();
                                f0.i(progress, oVar5, j15, j16, i18, (l0.o) obj, l0.p.X(i10 | 1), i11);
                                return vf.r.f34459a;
                            }
                        };
                    }
                }
                i19 |= 3072;
                j12 = j10;
                if ((i19 & 1171) == 1170) {
                    oVar2.S();
                    if ((i10 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            j11 = k.f28729f;
                        }
                        if (i14 != 0) {
                            j12 = k.f28727d;
                        }
                        i16 = i19 & (-57345);
                        i17 = 2;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            j11 = k.f28729f;
                        }
                        if (i14 != 0) {
                            j12 = k.f28727d;
                        }
                        i16 = i19 & (-57345);
                        i17 = 2;
                    }
                    j13 = j11;
                    j14 = j12;
                    oVar2.t();
                    fM = l3.m(((Number) progress.invoke()).floatValue(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
                    x0.o oVarM2 = androidx.compose.foundation.layout.c.m(y1.l.a(oVar4, true, new y3(fM, new pg.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f), 3)), 240, 6);
                    oVar2.W(-1746271574);
                    boolean zD2 = oVar2.d(fM);
                    if ((i16 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z8 = z2 | zD2 | ((i16 & 7168) == 2048);
                    objM = oVar2.M();
                    if (z8) {
                        u uVar2 = new u(fM, 1, j13, j14);
                        oVar2.i0(uVar2);
                        objM = uVar2;
                    } else {
                        u uVar3 = new u(fM, 1, j13, j14);
                        oVar2.i0(uVar3);
                        objM = uVar3;
                    }
                    oVar2.s(false);
                    sj.a(oVarM2, (kg.c) objM, oVar2, 0);
                    i18 = i17;
                    oVar5 = oVar4;
                    j15 = j13;
                    j16 = j14;
                } else {
                    oVar2.S();
                    if ((i10 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            j11 = k.f28729f;
                        }
                        if (i14 != 0) {
                            j12 = k.f28727d;
                        }
                        i16 = i19 & (-57345);
                        i17 = 2;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            j11 = k.f28729f;
                        }
                        if (i14 != 0) {
                            j12 = k.f28727d;
                        }
                        i16 = i19 & (-57345);
                        i17 = 2;
                    }
                    j13 = j11;
                    j14 = j12;
                    oVar2.t();
                    fM = l3.m(((Number) progress.invoke()).floatValue(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
                    x0.o oVarM3 = androidx.compose.foundation.layout.c.m(y1.l.a(oVar4, true, new y3(fM, new pg.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f), 3)), 240, 6);
                    oVar2.W(-1746271574);
                    boolean zD3 = oVar2.d(fM);
                    if ((i16 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z8 = z2 | zD3 | ((i16 & 7168) == 2048);
                    objM = oVar2.M();
                    if (z8) {
                        u uVar4 = new u(fM, 1, j13, j14);
                        oVar2.i0(uVar4);
                        objM = uVar4;
                    } else {
                        u uVar5 = new u(fM, 1, j13, j14);
                        oVar2.i0(uVar5);
                        objM = uVar5;
                    }
                    oVar2.s(false);
                    sj.a(oVarM3, (kg.c) objM, oVar2, 0);
                    i18 = i17;
                    oVar5 = oVar4;
                    j15 = j13;
                    j16 = j14;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new kg.e() { // from class: of.c0
                        @Override // kg.e
                        public final Object invoke(Object obj, Object obj2) throws Throwable {
                            ((Integer) obj2).getClass();
                            f0.i(progress, oVar5, j15, j16, i18, (l0.o) obj, l0.p.X(i10 | 1), i11);
                            return vf.r.f34459a;
                        }
                    };
                }
            }
            i19 |= 384;
            j11 = j;
            i14 = i11 & 8;
            if (i14 != 0) {
                if ((i10 & 3072) == 0) {
                    j12 = j10;
                    if (oVar2.f(j12)) {
                        i15 = 2048;
                    } else {
                        i15 = 1024;
                    }
                    i19 |= i15;
                }
                if ((i19 & 1171) == 1170) {
                    oVar2.S();
                    if ((i10 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            j11 = k.f28729f;
                        }
                        if (i14 != 0) {
                            j12 = k.f28727d;
                        }
                        i16 = i19 & (-57345);
                        i17 = 2;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            j11 = k.f28729f;
                        }
                        if (i14 != 0) {
                            j12 = k.f28727d;
                        }
                        i16 = i19 & (-57345);
                        i17 = 2;
                    }
                    j13 = j11;
                    j14 = j12;
                    oVar2.t();
                    fM = l3.m(((Number) progress.invoke()).floatValue(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
                    x0.o oVarM4 = androidx.compose.foundation.layout.c.m(y1.l.a(oVar4, true, new y3(fM, new pg.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f), 3)), 240, 6);
                    oVar2.W(-1746271574);
                    boolean zD4 = oVar2.d(fM);
                    if ((i16 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z8 = z2 | zD4 | ((i16 & 7168) == 2048);
                    objM = oVar2.M();
                    if (z8) {
                        u uVar6 = new u(fM, 1, j13, j14);
                        oVar2.i0(uVar6);
                        objM = uVar6;
                    } else {
                        u uVar7 = new u(fM, 1, j13, j14);
                        oVar2.i0(uVar7);
                        objM = uVar7;
                    }
                    oVar2.s(false);
                    sj.a(oVarM4, (kg.c) objM, oVar2, 0);
                    i18 = i17;
                    oVar5 = oVar4;
                    j15 = j13;
                    j16 = j14;
                } else {
                    oVar2.S();
                    if ((i10 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            j11 = k.f28729f;
                        }
                        if (i14 != 0) {
                            j12 = k.f28727d;
                        }
                        i16 = i19 & (-57345);
                        i17 = 2;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            j11 = k.f28729f;
                        }
                        if (i14 != 0) {
                            j12 = k.f28727d;
                        }
                        i16 = i19 & (-57345);
                        i17 = 2;
                    }
                    j13 = j11;
                    j14 = j12;
                    oVar2.t();
                    fM = l3.m(((Number) progress.invoke()).floatValue(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
                    x0.o oVarM5 = androidx.compose.foundation.layout.c.m(y1.l.a(oVar4, true, new y3(fM, new pg.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f), 3)), 240, 6);
                    oVar2.W(-1746271574);
                    boolean zD5 = oVar2.d(fM);
                    if ((i16 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z8 = z2 | zD5 | ((i16 & 7168) == 2048);
                    objM = oVar2.M();
                    if (z8) {
                        u uVar8 = new u(fM, 1, j13, j14);
                        oVar2.i0(uVar8);
                        objM = uVar8;
                    } else {
                        u uVar9 = new u(fM, 1, j13, j14);
                        oVar2.i0(uVar9);
                        objM = uVar9;
                    }
                    oVar2.s(false);
                    sj.a(oVarM5, (kg.c) objM, oVar2, 0);
                    i18 = i17;
                    oVar5 = oVar4;
                    j15 = j13;
                    j16 = j14;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new kg.e() { // from class: of.c0
                        @Override // kg.e
                        public final Object invoke(Object obj, Object obj2) throws Throwable {
                            ((Integer) obj2).getClass();
                            f0.i(progress, oVar5, j15, j16, i18, (l0.o) obj, l0.p.X(i10 | 1), i11);
                            return vf.r.f34459a;
                        }
                    };
                }
            }
            i19 |= 3072;
            j12 = j10;
            if ((i19 & 1171) == 1170) {
                oVar2.S();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        j11 = k.f28729f;
                    }
                    if (i14 != 0) {
                        j12 = k.f28727d;
                    }
                    i16 = i19 & (-57345);
                    i17 = 2;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        j11 = k.f28729f;
                    }
                    if (i14 != 0) {
                        j12 = k.f28727d;
                    }
                    i16 = i19 & (-57345);
                    i17 = 2;
                }
                j13 = j11;
                j14 = j12;
                oVar2.t();
                fM = l3.m(((Number) progress.invoke()).floatValue(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
                x0.o oVarM6 = androidx.compose.foundation.layout.c.m(y1.l.a(oVar4, true, new y3(fM, new pg.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f), 3)), 240, 6);
                oVar2.W(-1746271574);
                boolean zD6 = oVar2.d(fM);
                if ((i16 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z8 = z2 | zD6 | ((i16 & 7168) == 2048);
                objM = oVar2.M();
                if (z8) {
                    u uVar10 = new u(fM, 1, j13, j14);
                    oVar2.i0(uVar10);
                    objM = uVar10;
                } else {
                    u uVar11 = new u(fM, 1, j13, j14);
                    oVar2.i0(uVar11);
                    objM = uVar11;
                }
                oVar2.s(false);
                sj.a(oVarM6, (kg.c) objM, oVar2, 0);
                i18 = i17;
                oVar5 = oVar4;
                j15 = j13;
                j16 = j14;
            } else {
                oVar2.S();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        j11 = k.f28729f;
                    }
                    if (i14 != 0) {
                        j12 = k.f28727d;
                    }
                    i16 = i19 & (-57345);
                    i17 = 2;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        j11 = k.f28729f;
                    }
                    if (i14 != 0) {
                        j12 = k.f28727d;
                    }
                    i16 = i19 & (-57345);
                    i17 = 2;
                }
                j13 = j11;
                j14 = j12;
                oVar2.t();
                fM = l3.m(((Number) progress.invoke()).floatValue(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
                x0.o oVarM7 = androidx.compose.foundation.layout.c.m(y1.l.a(oVar4, true, new y3(fM, new pg.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f), 3)), 240, 6);
                oVar2.W(-1746271574);
                boolean zD7 = oVar2.d(fM);
                if ((i16 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z8 = z2 | zD7 | ((i16 & 7168) == 2048);
                objM = oVar2.M();
                if (z8) {
                    u uVar12 = new u(fM, 1, j13, j14);
                    oVar2.i0(uVar12);
                    objM = uVar12;
                } else {
                    u uVar13 = new u(fM, 1, j13, j14);
                    oVar2.i0(uVar13);
                    objM = uVar13;
                }
                oVar2.s(false);
                sj.a(oVarM7, (kg.c) objM, oVar2, 0);
                i18 = i17;
                oVar5 = oVar4;
                j15 = j13;
                j16 = j14;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: of.c0
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        ((Integer) obj2).getClass();
                        f0.i(progress, oVar5, j15, j16, i18, (l0.o) obj, l0.p.X(i10 | 1), i11);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i19 |= 48;
        oVar3 = oVar;
        i12 = i11 & 4;
        if (i12 != 0) {
            if ((i10 & 384) == 0) {
                j11 = j;
                if (oVar2.f(j11)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i19 |= i13;
            }
            i14 = i11 & 8;
            if (i14 != 0) {
                if ((i10 & 3072) == 0) {
                    j12 = j10;
                    if (oVar2.f(j12)) {
                        i15 = 2048;
                    } else {
                        i15 = 1024;
                    }
                    i19 |= i15;
                }
                if ((i19 & 1171) == 1170) {
                    oVar2.S();
                    if ((i10 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            j11 = k.f28729f;
                        }
                        if (i14 != 0) {
                            j12 = k.f28727d;
                        }
                        i16 = i19 & (-57345);
                        i17 = 2;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            j11 = k.f28729f;
                        }
                        if (i14 != 0) {
                            j12 = k.f28727d;
                        }
                        i16 = i19 & (-57345);
                        i17 = 2;
                    }
                    j13 = j11;
                    j14 = j12;
                    oVar2.t();
                    fM = l3.m(((Number) progress.invoke()).floatValue(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
                    x0.o oVarM8 = androidx.compose.foundation.layout.c.m(y1.l.a(oVar4, true, new y3(fM, new pg.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f), 3)), 240, 6);
                    oVar2.W(-1746271574);
                    boolean zD8 = oVar2.d(fM);
                    if ((i16 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z8 = z2 | zD8 | ((i16 & 7168) == 2048);
                    objM = oVar2.M();
                    if (z8) {
                        u uVar14 = new u(fM, 1, j13, j14);
                        oVar2.i0(uVar14);
                        objM = uVar14;
                    } else {
                        u uVar15 = new u(fM, 1, j13, j14);
                        oVar2.i0(uVar15);
                        objM = uVar15;
                    }
                    oVar2.s(false);
                    sj.a(oVarM8, (kg.c) objM, oVar2, 0);
                    i18 = i17;
                    oVar5 = oVar4;
                    j15 = j13;
                    j16 = j14;
                } else {
                    oVar2.S();
                    if ((i10 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            j11 = k.f28729f;
                        }
                        if (i14 != 0) {
                            j12 = k.f28727d;
                        }
                        i16 = i19 & (-57345);
                        i17 = 2;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            j11 = k.f28729f;
                        }
                        if (i14 != 0) {
                            j12 = k.f28727d;
                        }
                        i16 = i19 & (-57345);
                        i17 = 2;
                    }
                    j13 = j11;
                    j14 = j12;
                    oVar2.t();
                    fM = l3.m(((Number) progress.invoke()).floatValue(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
                    x0.o oVarM9 = androidx.compose.foundation.layout.c.m(y1.l.a(oVar4, true, new y3(fM, new pg.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f), 3)), 240, 6);
                    oVar2.W(-1746271574);
                    boolean zD9 = oVar2.d(fM);
                    if ((i16 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z8 = z2 | zD9 | ((i16 & 7168) == 2048);
                    objM = oVar2.M();
                    if (z8) {
                        u uVar16 = new u(fM, 1, j13, j14);
                        oVar2.i0(uVar16);
                        objM = uVar16;
                    } else {
                        u uVar17 = new u(fM, 1, j13, j14);
                        oVar2.i0(uVar17);
                        objM = uVar17;
                    }
                    oVar2.s(false);
                    sj.a(oVarM9, (kg.c) objM, oVar2, 0);
                    i18 = i17;
                    oVar5 = oVar4;
                    j15 = j13;
                    j16 = j14;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new kg.e() { // from class: of.c0
                        @Override // kg.e
                        public final Object invoke(Object obj, Object obj2) throws Throwable {
                            ((Integer) obj2).getClass();
                            f0.i(progress, oVar5, j15, j16, i18, (l0.o) obj, l0.p.X(i10 | 1), i11);
                            return vf.r.f34459a;
                        }
                    };
                }
            }
            i19 |= 3072;
            j12 = j10;
            if ((i19 & 1171) == 1170) {
                oVar2.S();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        j11 = k.f28729f;
                    }
                    if (i14 != 0) {
                        j12 = k.f28727d;
                    }
                    i16 = i19 & (-57345);
                    i17 = 2;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        j11 = k.f28729f;
                    }
                    if (i14 != 0) {
                        j12 = k.f28727d;
                    }
                    i16 = i19 & (-57345);
                    i17 = 2;
                }
                j13 = j11;
                j14 = j12;
                oVar2.t();
                fM = l3.m(((Number) progress.invoke()).floatValue(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
                x0.o oVarM10 = androidx.compose.foundation.layout.c.m(y1.l.a(oVar4, true, new y3(fM, new pg.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f), 3)), 240, 6);
                oVar2.W(-1746271574);
                boolean zD10 = oVar2.d(fM);
                if ((i16 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z8 = z2 | zD10 | ((i16 & 7168) == 2048);
                objM = oVar2.M();
                if (z8) {
                    u uVar18 = new u(fM, 1, j13, j14);
                    oVar2.i0(uVar18);
                    objM = uVar18;
                } else {
                    u uVar19 = new u(fM, 1, j13, j14);
                    oVar2.i0(uVar19);
                    objM = uVar19;
                }
                oVar2.s(false);
                sj.a(oVarM10, (kg.c) objM, oVar2, 0);
                i18 = i17;
                oVar5 = oVar4;
                j15 = j13;
                j16 = j14;
            } else {
                oVar2.S();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        j11 = k.f28729f;
                    }
                    if (i14 != 0) {
                        j12 = k.f28727d;
                    }
                    i16 = i19 & (-57345);
                    i17 = 2;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        j11 = k.f28729f;
                    }
                    if (i14 != 0) {
                        j12 = k.f28727d;
                    }
                    i16 = i19 & (-57345);
                    i17 = 2;
                }
                j13 = j11;
                j14 = j12;
                oVar2.t();
                fM = l3.m(((Number) progress.invoke()).floatValue(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
                x0.o oVarM11 = androidx.compose.foundation.layout.c.m(y1.l.a(oVar4, true, new y3(fM, new pg.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f), 3)), 240, 6);
                oVar2.W(-1746271574);
                boolean zD11 = oVar2.d(fM);
                if ((i16 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z8 = z2 | zD11 | ((i16 & 7168) == 2048);
                objM = oVar2.M();
                if (z8) {
                    u uVar110 = new u(fM, 1, j13, j14);
                    oVar2.i0(uVar110);
                    objM = uVar110;
                } else {
                    u uVar111 = new u(fM, 1, j13, j14);
                    oVar2.i0(uVar111);
                    objM = uVar111;
                }
                oVar2.s(false);
                sj.a(oVarM11, (kg.c) objM, oVar2, 0);
                i18 = i17;
                oVar5 = oVar4;
                j15 = j13;
                j16 = j14;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: of.c0
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        ((Integer) obj2).getClass();
                        f0.i(progress, oVar5, j15, j16, i18, (l0.o) obj, l0.p.X(i10 | 1), i11);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i19 |= 384;
        j11 = j;
        i14 = i11 & 8;
        if (i14 != 0) {
            if ((i10 & 3072) == 0) {
                j12 = j10;
                if (oVar2.f(j12)) {
                    i15 = 2048;
                } else {
                    i15 = 1024;
                }
                i19 |= i15;
            }
            if ((i19 & 1171) == 1170) {
                oVar2.S();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        j11 = k.f28729f;
                    }
                    if (i14 != 0) {
                        j12 = k.f28727d;
                    }
                    i16 = i19 & (-57345);
                    i17 = 2;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        j11 = k.f28729f;
                    }
                    if (i14 != 0) {
                        j12 = k.f28727d;
                    }
                    i16 = i19 & (-57345);
                    i17 = 2;
                }
                j13 = j11;
                j14 = j12;
                oVar2.t();
                fM = l3.m(((Number) progress.invoke()).floatValue(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
                x0.o oVarM12 = androidx.compose.foundation.layout.c.m(y1.l.a(oVar4, true, new y3(fM, new pg.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f), 3)), 240, 6);
                oVar2.W(-1746271574);
                boolean zD12 = oVar2.d(fM);
                if ((i16 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z8 = z2 | zD12 | ((i16 & 7168) == 2048);
                objM = oVar2.M();
                if (z8) {
                    u uVar112 = new u(fM, 1, j13, j14);
                    oVar2.i0(uVar112);
                    objM = uVar112;
                } else {
                    u uVar113 = new u(fM, 1, j13, j14);
                    oVar2.i0(uVar113);
                    objM = uVar113;
                }
                oVar2.s(false);
                sj.a(oVarM12, (kg.c) objM, oVar2, 0);
                i18 = i17;
                oVar5 = oVar4;
                j15 = j13;
                j16 = j14;
            } else {
                oVar2.S();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        j11 = k.f28729f;
                    }
                    if (i14 != 0) {
                        j12 = k.f28727d;
                    }
                    i16 = i19 & (-57345);
                    i17 = 2;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        j11 = k.f28729f;
                    }
                    if (i14 != 0) {
                        j12 = k.f28727d;
                    }
                    i16 = i19 & (-57345);
                    i17 = 2;
                }
                j13 = j11;
                j14 = j12;
                oVar2.t();
                fM = l3.m(((Number) progress.invoke()).floatValue(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
                x0.o oVarM13 = androidx.compose.foundation.layout.c.m(y1.l.a(oVar4, true, new y3(fM, new pg.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f), 3)), 240, 6);
                oVar2.W(-1746271574);
                boolean zD13 = oVar2.d(fM);
                if ((i16 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z8 = z2 | zD13 | ((i16 & 7168) == 2048);
                objM = oVar2.M();
                if (z8) {
                    u uVar114 = new u(fM, 1, j13, j14);
                    oVar2.i0(uVar114);
                    objM = uVar114;
                } else {
                    u uVar115 = new u(fM, 1, j13, j14);
                    oVar2.i0(uVar115);
                    objM = uVar115;
                }
                oVar2.s(false);
                sj.a(oVarM13, (kg.c) objM, oVar2, 0);
                i18 = i17;
                oVar5 = oVar4;
                j15 = j13;
                j16 = j14;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: of.c0
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        ((Integer) obj2).getClass();
                        f0.i(progress, oVar5, j15, j16, i18, (l0.o) obj, l0.p.X(i10 | 1), i11);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i19 |= 3072;
        j12 = j10;
        if ((i19 & 1171) == 1170) {
            oVar2.S();
            if ((i10 & 1) != 0) {
                if (i20 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    j11 = k.f28729f;
                }
                if (i14 != 0) {
                    j12 = k.f28727d;
                }
                i16 = i19 & (-57345);
                i17 = 2;
            } else {
                if (i20 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    j11 = k.f28729f;
                }
                if (i14 != 0) {
                    j12 = k.f28727d;
                }
                i16 = i19 & (-57345);
                i17 = 2;
            }
            j13 = j11;
            j14 = j12;
            oVar2.t();
            fM = l3.m(((Number) progress.invoke()).floatValue(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
            x0.o oVarM14 = androidx.compose.foundation.layout.c.m(y1.l.a(oVar4, true, new y3(fM, new pg.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f), 3)), 240, 6);
            oVar2.W(-1746271574);
            boolean zD14 = oVar2.d(fM);
            if ((i16 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            z8 = z2 | zD14 | ((i16 & 7168) == 2048);
            objM = oVar2.M();
            if (z8) {
                u uVar116 = new u(fM, 1, j13, j14);
                oVar2.i0(uVar116);
                objM = uVar116;
            } else {
                u uVar117 = new u(fM, 1, j13, j14);
                oVar2.i0(uVar117);
                objM = uVar117;
            }
            oVar2.s(false);
            sj.a(oVarM14, (kg.c) objM, oVar2, 0);
            i18 = i17;
            oVar5 = oVar4;
            j15 = j13;
            j16 = j14;
        } else {
            oVar2.S();
            if ((i10 & 1) != 0) {
                if (i20 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    j11 = k.f28729f;
                }
                if (i14 != 0) {
                    j12 = k.f28727d;
                }
                i16 = i19 & (-57345);
                i17 = 2;
            } else {
                if (i20 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    j11 = k.f28729f;
                }
                if (i14 != 0) {
                    j12 = k.f28727d;
                }
                i16 = i19 & (-57345);
                i17 = 2;
            }
            j13 = j11;
            j14 = j12;
            oVar2.t();
            fM = l3.m(((Number) progress.invoke()).floatValue(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
            x0.o oVarM15 = androidx.compose.foundation.layout.c.m(y1.l.a(oVar4, true, new y3(fM, new pg.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f), 3)), 240, 6);
            oVar2.W(-1746271574);
            boolean zD15 = oVar2.d(fM);
            if ((i16 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            z8 = z2 | zD15 | ((i16 & 7168) == 2048);
            objM = oVar2.M();
            if (z8) {
                u uVar118 = new u(fM, 1, j13, j14);
                oVar2.i0(uVar118);
                objM = uVar118;
            } else {
                u uVar119 = new u(fM, 1, j13, j14);
                oVar2.i0(uVar119);
                objM = uVar119;
            }
            oVar2.s(false);
            sj.a(oVarM15, (kg.c) objM, oVar2, 0);
            i18 = i17;
            oVar5 = oVar4;
            j15 = j13;
            j16 = j14;
        }
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: of.c0
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    f0.i(progress, oVar5, j15, j16, i18, (l0.o) obj, l0.p.X(i10 | 1), i11);
                    return vf.r.f34459a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x013a  */
    /* JADX WARN: Code duplicated, block: B:106:0x013d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0140  */
    /* JADX WARN: Code duplicated, block: B:110:0x0144  */
    /* JADX WARN: Code duplicated, block: B:113:0x014c  */
    /* JADX WARN: Code duplicated, block: B:116:0x016a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0189  */
    /* JADX WARN: Code duplicated, block: B:120:0x0191  */
    /* JADX WARN: Code duplicated, block: B:123:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:128:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:25:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00df  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:89:0x0102  */
    /* JADX WARN: Code duplicated, block: B:91:0x0112  */
    public static final void j(kg.a onClick, x0.o oVar, boolean z2, m0 m0Var, j0.m0 m0Var2, u.n nVar, t0 t0Var, w.k kVar, kg.f content, l0.o oVar2, int i4, int i10) {
        int i11;
        x0.o oVar3;
        int i12;
        boolean z8;
        int i13;
        int i14;
        m0 m0Var3;
        int i15;
        j0.m0 m0Var4;
        int i16;
        u.n nVar2;
        t0 t0Var2;
        int i17;
        x0.o oVar4;
        Object objM;
        boolean z10;
        j0.m0 m0Var5;
        u.n nVar3;
        t0 t0Var3;
        m0 m0Var6;
        w.k kVar2;
        int i18;
        x0.o oVar5;
        boolean z11;
        w.k kVar3;
        x0.o oVar6;
        t0 t0Var4;
        u.n nVar4;
        j0.m0 m0Var7;
        m0 m0Var8;
        i1 i1VarW;
        int i19;
        kotlin.jvm.internal.m.f(onClick, "onClick");
        kotlin.jvm.internal.m.f(content, "content");
        oVar2.X(-64393702);
        if ((i4 & 6) == 0) {
            i11 = (oVar2.i(onClick) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        int i20 = i10 & 2;
        if (i20 == 0) {
            if ((i4 & 48) == 0) {
                oVar3 = oVar;
                i11 |= oVar2.g(oVar3) ? 32 : 16;
            }
            i12 = i10 & 4;
            if (i12 != 0) {
                if ((i4 & 384) == 0) {
                    z8 = z2;
                    if (oVar2.h(z8)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i11 |= i13;
                }
                i14 = i10 & 8;
                if (i14 != 0) {
                    if ((i4 & 3072) == 0) {
                        m0Var3 = m0Var;
                        if (oVar2.g(m0Var3)) {
                            i15 = 2048;
                        } else {
                            i15 = 1024;
                        }
                        i11 |= i15;
                    }
                    if ((i4 & 24576) == 0) {
                        if ((i10 & 16) == 0) {
                            m0Var4 = m0Var2;
                            int i21 = oVar2.g(m0Var4) ? 16384 : 8192;
                            i11 |= i21;
                        } else {
                            m0Var4 = m0Var2;
                        }
                        i11 |= i21;
                    } else {
                        m0Var4 = m0Var2;
                    }
                    i16 = i11 | 196608;
                    if ((1572864 & i4) == 0) {
                        if ((i10 & 64) == 0) {
                            nVar2 = nVar;
                            int i22 = oVar2.g(nVar2) ? 1048576 : 524288;
                            i16 |= i22;
                        } else {
                            nVar2 = nVar;
                        }
                        i16 |= i22;
                    } else {
                        nVar2 = nVar;
                    }
                    if ((12582912 & i4) == 0) {
                        if ((i10 & 128) == 0) {
                            t0Var2 = t0Var;
                            int i23 = oVar2.g(t0Var2) ? 8388608 : 4194304;
                            i16 |= i23;
                        } else {
                            t0Var2 = t0Var;
                        }
                        i16 |= i23;
                    } else {
                        t0Var2 = t0Var;
                    }
                    i17 = i16 | 100663296;
                    if ((805306368 & i4) == 0) {
                        if (oVar2.i(content)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i17 |= i19;
                    }
                    if ((306783379 & i17) == 306783378 || !oVar2.E()) {
                        oVar2.S();
                        if ((i4 & 1) != 0 || oVar2.C()) {
                            if (i20 != 0) {
                                oVar4 = x0.l.f35300a;
                            } else {
                                oVar4 = oVar3;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if (i14 != 0) {
                                m0Var3 = f28688a;
                            }
                            if ((i10 & 16) != 0) {
                                u0 u0Var = n0.f24398a;
                                oVar2.W(-1344886725);
                                j0.m0 m0VarC = n0.c((j0.i1) oVar2.l(k1.f24278a));
                                oVar2.s(false);
                                i17 &= -57345;
                                m0Var4 = m0VarC;
                            }
                            if ((i10 & 64) != 0) {
                                u0 u0Var2 = n0.f24398a;
                                oVar2.W(-563957672);
                                u.n nVarB = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                                oVar2.s(false);
                                i17 &= -3670017;
                                nVar2 = nVarB;
                            }
                            if ((i10 & 128) != 0) {
                                i17 &= -29360129;
                                t0Var2 = n0.f24398a;
                            }
                            oVar2.W(1849434622);
                            objM = oVar2.M();
                            if (objM == l0.k.f26310a) {
                                objM = s.f0.v(oVar2);
                            }
                            oVar2.s(false);
                            z10 = z8;
                            m0Var5 = m0Var4;
                            nVar3 = nVar2;
                            t0Var3 = t0Var2;
                            m0Var6 = m0Var3;
                            kVar2 = (w.k) objM;
                            i18 = i17;
                            oVar5 = oVar4;
                        } else {
                            oVar2.Q();
                            if ((i10 & 16) != 0) {
                                i17 &= -57345;
                            }
                            if ((i10 & 64) != 0) {
                                i17 &= -3670017;
                            }
                            if ((i10 & 128) != 0) {
                                i17 &= -29360129;
                            }
                            i18 = i17;
                            oVar5 = oVar3;
                            z10 = z8;
                            m0Var5 = m0Var4;
                            nVar3 = nVar2;
                            t0Var3 = t0Var2;
                            m0Var6 = m0Var3;
                            kVar2 = kVar;
                        }
                        oVar2.t();
                        t1.m(onClick, oVar5, z10, q(m0Var6), m0Var5, nVar3, t0Var3, kVar2, content, oVar2, 2147476478 & i18);
                        z11 = z10;
                        kVar3 = kVar2;
                        oVar6 = oVar5;
                        t0Var4 = t0Var3;
                        nVar4 = nVar3;
                        m0Var7 = m0Var5;
                        m0Var8 = m0Var6;
                    } else {
                        oVar2.Q();
                        kVar3 = kVar;
                        oVar6 = oVar3;
                        z11 = z8;
                        m0Var8 = m0Var3;
                        m0Var7 = m0Var4;
                        nVar4 = nVar2;
                        t0Var4 = t0Var2;
                    }
                    i1VarW = oVar2.w();
                    if (i1VarW != null) {
                        i1VarW.f26296d = new b7(onClick, oVar6, z11, m0Var8, m0Var7, nVar4, t0Var4, kVar3, content, i4, i10);
                    }
                }
                i11 |= 3072;
                m0Var3 = m0Var;
                if ((i4 & 24576) == 0) {
                    if ((i10 & 16) == 0) {
                        m0Var4 = m0Var2;
                        if (oVar2.g(m0Var4)) {
                        }
                        i11 |= i21;
                    } else {
                        m0Var4 = m0Var2;
                    }
                    i11 |= i21;
                } else {
                    m0Var4 = m0Var2;
                }
                i16 = i11 | 196608;
                if ((1572864 & i4) == 0) {
                    if ((i10 & 64) == 0) {
                        nVar2 = nVar;
                        if (oVar2.g(nVar2)) {
                        }
                        i16 |= i22;
                    } else {
                        nVar2 = nVar;
                    }
                    i16 |= i22;
                } else {
                    nVar2 = nVar;
                }
                if ((12582912 & i4) == 0) {
                    if ((i10 & 128) == 0) {
                        t0Var2 = t0Var;
                        if (oVar2.g(t0Var2)) {
                        }
                        i16 |= i23;
                    } else {
                        t0Var2 = t0Var;
                    }
                    i16 |= i23;
                } else {
                    t0Var2 = t0Var;
                }
                i17 = i16 | 100663296;
                if ((805306368 & i4) == 0) {
                    if (oVar2.i(content)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i17 |= i19;
                }
                if ((306783379 & i17) == 306783378) {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var3 = n0.f24398a;
                            oVar2.W(-1344886725);
                            j0.m0 m0VarC2 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarC2;
                        }
                        if ((i10 & 64) != 0) {
                            u0 u0Var4 = n0.f24398a;
                            oVar2.W(-563957672);
                            u.n nVarB2 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                            oVar2.s(false);
                            i17 &= -3670017;
                            nVar2 = nVarB2;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        z10 = z8;
                        m0Var5 = m0Var4;
                        nVar3 = nVar2;
                        t0Var3 = t0Var2;
                        m0Var6 = m0Var3;
                        kVar2 = (w.k) objM;
                        i18 = i17;
                        oVar5 = oVar4;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var5 = n0.f24398a;
                            oVar2.W(-1344886725);
                            j0.m0 m0VarC3 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarC3;
                        }
                        if ((i10 & 64) != 0) {
                            u0 u0Var6 = n0.f24398a;
                            oVar2.W(-563957672);
                            u.n nVarB3 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                            oVar2.s(false);
                            i17 &= -3670017;
                            nVar2 = nVarB3;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        z10 = z8;
                        m0Var5 = m0Var4;
                        nVar3 = nVar2;
                        t0Var3 = t0Var2;
                        m0Var6 = m0Var3;
                        kVar2 = (w.k) objM;
                        i18 = i17;
                        oVar5 = oVar4;
                    }
                    oVar2.t();
                    t1.m(onClick, oVar5, z10, q(m0Var6), m0Var5, nVar3, t0Var3, kVar2, content, oVar2, 2147476478 & i18);
                    z11 = z10;
                    kVar3 = kVar2;
                    oVar6 = oVar5;
                    t0Var4 = t0Var3;
                    nVar4 = nVar3;
                    m0Var7 = m0Var5;
                    m0Var8 = m0Var6;
                } else {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var7 = n0.f24398a;
                            oVar2.W(-1344886725);
                            j0.m0 m0VarC4 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarC4;
                        }
                        if ((i10 & 64) != 0) {
                            u0 u0Var8 = n0.f24398a;
                            oVar2.W(-563957672);
                            u.n nVarB4 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                            oVar2.s(false);
                            i17 &= -3670017;
                            nVar2 = nVarB4;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        z10 = z8;
                        m0Var5 = m0Var4;
                        nVar3 = nVar2;
                        t0Var3 = t0Var2;
                        m0Var6 = m0Var3;
                        kVar2 = (w.k) objM;
                        i18 = i17;
                        oVar5 = oVar4;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var9 = n0.f24398a;
                            oVar2.W(-1344886725);
                            j0.m0 m0VarC5 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarC5;
                        }
                        if ((i10 & 64) != 0) {
                            u0 u0Var10 = n0.f24398a;
                            oVar2.W(-563957672);
                            u.n nVarB5 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                            oVar2.s(false);
                            i17 &= -3670017;
                            nVar2 = nVarB5;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        z10 = z8;
                        m0Var5 = m0Var4;
                        nVar3 = nVar2;
                        t0Var3 = t0Var2;
                        m0Var6 = m0Var3;
                        kVar2 = (w.k) objM;
                        i18 = i17;
                        oVar5 = oVar4;
                    }
                    oVar2.t();
                    t1.m(onClick, oVar5, z10, q(m0Var6), m0Var5, nVar3, t0Var3, kVar2, content, oVar2, 2147476478 & i18);
                    z11 = z10;
                    kVar3 = kVar2;
                    oVar6 = oVar5;
                    t0Var4 = t0Var3;
                    nVar4 = nVar3;
                    m0Var7 = m0Var5;
                    m0Var8 = m0Var6;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new b7(onClick, oVar6, z11, m0Var8, m0Var7, nVar4, t0Var4, kVar3, content, i4, i10);
                }
            }
            i11 |= 384;
            z8 = z2;
            i14 = i10 & 8;
            if (i14 != 0) {
                if ((i4 & 3072) == 0) {
                    m0Var3 = m0Var;
                    if (oVar2.g(m0Var3)) {
                        i15 = 2048;
                    } else {
                        i15 = 1024;
                    }
                    i11 |= i15;
                }
                if ((i4 & 24576) == 0) {
                    if ((i10 & 16) == 0) {
                        m0Var4 = m0Var2;
                        if (oVar2.g(m0Var4)) {
                        }
                        i11 |= i21;
                    } else {
                        m0Var4 = m0Var2;
                    }
                    i11 |= i21;
                } else {
                    m0Var4 = m0Var2;
                }
                i16 = i11 | 196608;
                if ((1572864 & i4) == 0) {
                    if ((i10 & 64) == 0) {
                        nVar2 = nVar;
                        if (oVar2.g(nVar2)) {
                        }
                        i16 |= i22;
                    } else {
                        nVar2 = nVar;
                    }
                    i16 |= i22;
                } else {
                    nVar2 = nVar;
                }
                if ((12582912 & i4) == 0) {
                    if ((i10 & 128) == 0) {
                        t0Var2 = t0Var;
                        if (oVar2.g(t0Var2)) {
                        }
                        i16 |= i23;
                    } else {
                        t0Var2 = t0Var;
                    }
                    i16 |= i23;
                } else {
                    t0Var2 = t0Var;
                }
                i17 = i16 | 100663296;
                if ((805306368 & i4) == 0) {
                    if (oVar2.i(content)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i17 |= i19;
                }
                if ((306783379 & i17) == 306783378) {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var11 = n0.f24398a;
                            oVar2.W(-1344886725);
                            j0.m0 m0VarC6 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarC6;
                        }
                        if ((i10 & 64) != 0) {
                            u0 u0Var12 = n0.f24398a;
                            oVar2.W(-563957672);
                            u.n nVarB6 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                            oVar2.s(false);
                            i17 &= -3670017;
                            nVar2 = nVarB6;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        z10 = z8;
                        m0Var5 = m0Var4;
                        nVar3 = nVar2;
                        t0Var3 = t0Var2;
                        m0Var6 = m0Var3;
                        kVar2 = (w.k) objM;
                        i18 = i17;
                        oVar5 = oVar4;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var13 = n0.f24398a;
                            oVar2.W(-1344886725);
                            j0.m0 m0VarC7 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarC7;
                        }
                        if ((i10 & 64) != 0) {
                            u0 u0Var14 = n0.f24398a;
                            oVar2.W(-563957672);
                            u.n nVarB7 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                            oVar2.s(false);
                            i17 &= -3670017;
                            nVar2 = nVarB7;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        z10 = z8;
                        m0Var5 = m0Var4;
                        nVar3 = nVar2;
                        t0Var3 = t0Var2;
                        m0Var6 = m0Var3;
                        kVar2 = (w.k) objM;
                        i18 = i17;
                        oVar5 = oVar4;
                    }
                    oVar2.t();
                    t1.m(onClick, oVar5, z10, q(m0Var6), m0Var5, nVar3, t0Var3, kVar2, content, oVar2, 2147476478 & i18);
                    z11 = z10;
                    kVar3 = kVar2;
                    oVar6 = oVar5;
                    t0Var4 = t0Var3;
                    nVar4 = nVar3;
                    m0Var7 = m0Var5;
                    m0Var8 = m0Var6;
                } else {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var15 = n0.f24398a;
                            oVar2.W(-1344886725);
                            j0.m0 m0VarC8 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarC8;
                        }
                        if ((i10 & 64) != 0) {
                            u0 u0Var16 = n0.f24398a;
                            oVar2.W(-563957672);
                            u.n nVarB8 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                            oVar2.s(false);
                            i17 &= -3670017;
                            nVar2 = nVarB8;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        z10 = z8;
                        m0Var5 = m0Var4;
                        nVar3 = nVar2;
                        t0Var3 = t0Var2;
                        m0Var6 = m0Var3;
                        kVar2 = (w.k) objM;
                        i18 = i17;
                        oVar5 = oVar4;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var17 = n0.f24398a;
                            oVar2.W(-1344886725);
                            j0.m0 m0VarC9 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarC9;
                        }
                        if ((i10 & 64) != 0) {
                            u0 u0Var18 = n0.f24398a;
                            oVar2.W(-563957672);
                            u.n nVarB9 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                            oVar2.s(false);
                            i17 &= -3670017;
                            nVar2 = nVarB9;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        z10 = z8;
                        m0Var5 = m0Var4;
                        nVar3 = nVar2;
                        t0Var3 = t0Var2;
                        m0Var6 = m0Var3;
                        kVar2 = (w.k) objM;
                        i18 = i17;
                        oVar5 = oVar4;
                    }
                    oVar2.t();
                    t1.m(onClick, oVar5, z10, q(m0Var6), m0Var5, nVar3, t0Var3, kVar2, content, oVar2, 2147476478 & i18);
                    z11 = z10;
                    kVar3 = kVar2;
                    oVar6 = oVar5;
                    t0Var4 = t0Var3;
                    nVar4 = nVar3;
                    m0Var7 = m0Var5;
                    m0Var8 = m0Var6;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new b7(onClick, oVar6, z11, m0Var8, m0Var7, nVar4, t0Var4, kVar3, content, i4, i10);
                }
            }
            i11 |= 3072;
            m0Var3 = m0Var;
            if ((i4 & 24576) == 0) {
                if ((i10 & 16) == 0) {
                    m0Var4 = m0Var2;
                    if (oVar2.g(m0Var4)) {
                    }
                    i11 |= i21;
                } else {
                    m0Var4 = m0Var2;
                }
                i11 |= i21;
            } else {
                m0Var4 = m0Var2;
            }
            i16 = i11 | 196608;
            if ((1572864 & i4) == 0) {
                if ((i10 & 64) == 0) {
                    nVar2 = nVar;
                    if (oVar2.g(nVar2)) {
                    }
                    i16 |= i22;
                } else {
                    nVar2 = nVar;
                }
                i16 |= i22;
            } else {
                nVar2 = nVar;
            }
            if ((12582912 & i4) == 0) {
                if ((i10 & 128) == 0) {
                    t0Var2 = t0Var;
                    if (oVar2.g(t0Var2)) {
                    }
                    i16 |= i23;
                } else {
                    t0Var2 = t0Var;
                }
                i16 |= i23;
            } else {
                t0Var2 = t0Var;
            }
            i17 = i16 | 100663296;
            if ((805306368 & i4) == 0) {
                if (oVar2.i(content)) {
                    i19 = 536870912;
                } else {
                    i19 = 268435456;
                }
                i17 |= i19;
            }
            if ((306783379 & i17) == 306783378) {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var19 = n0.f24398a;
                        oVar2.W(-1344886725);
                        j0.m0 m0VarC10 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarC10;
                    }
                    if ((i10 & 64) != 0) {
                        u0 u0Var110 = n0.f24398a;
                        oVar2.W(-563957672);
                        u.n nVarB10 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                        oVar2.s(false);
                        i17 &= -3670017;
                        nVar2 = nVarB10;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    z10 = z8;
                    m0Var5 = m0Var4;
                    nVar3 = nVar2;
                    t0Var3 = t0Var2;
                    m0Var6 = m0Var3;
                    kVar2 = (w.k) objM;
                    i18 = i17;
                    oVar5 = oVar4;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var111 = n0.f24398a;
                        oVar2.W(-1344886725);
                        j0.m0 m0VarC11 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarC11;
                    }
                    if ((i10 & 64) != 0) {
                        u0 u0Var112 = n0.f24398a;
                        oVar2.W(-563957672);
                        u.n nVarB11 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                        oVar2.s(false);
                        i17 &= -3670017;
                        nVar2 = nVarB11;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    z10 = z8;
                    m0Var5 = m0Var4;
                    nVar3 = nVar2;
                    t0Var3 = t0Var2;
                    m0Var6 = m0Var3;
                    kVar2 = (w.k) objM;
                    i18 = i17;
                    oVar5 = oVar4;
                }
                oVar2.t();
                t1.m(onClick, oVar5, z10, q(m0Var6), m0Var5, nVar3, t0Var3, kVar2, content, oVar2, 2147476478 & i18);
                z11 = z10;
                kVar3 = kVar2;
                oVar6 = oVar5;
                t0Var4 = t0Var3;
                nVar4 = nVar3;
                m0Var7 = m0Var5;
                m0Var8 = m0Var6;
            } else {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var113 = n0.f24398a;
                        oVar2.W(-1344886725);
                        j0.m0 m0VarC12 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarC12;
                    }
                    if ((i10 & 64) != 0) {
                        u0 u0Var114 = n0.f24398a;
                        oVar2.W(-563957672);
                        u.n nVarB12 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                        oVar2.s(false);
                        i17 &= -3670017;
                        nVar2 = nVarB12;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    z10 = z8;
                    m0Var5 = m0Var4;
                    nVar3 = nVar2;
                    t0Var3 = t0Var2;
                    m0Var6 = m0Var3;
                    kVar2 = (w.k) objM;
                    i18 = i17;
                    oVar5 = oVar4;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var115 = n0.f24398a;
                        oVar2.W(-1344886725);
                        j0.m0 m0VarC13 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarC13;
                    }
                    if ((i10 & 64) != 0) {
                        u0 u0Var116 = n0.f24398a;
                        oVar2.W(-563957672);
                        u.n nVarB13 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                        oVar2.s(false);
                        i17 &= -3670017;
                        nVar2 = nVarB13;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    z10 = z8;
                    m0Var5 = m0Var4;
                    nVar3 = nVar2;
                    t0Var3 = t0Var2;
                    m0Var6 = m0Var3;
                    kVar2 = (w.k) objM;
                    i18 = i17;
                    oVar5 = oVar4;
                }
                oVar2.t();
                t1.m(onClick, oVar5, z10, q(m0Var6), m0Var5, nVar3, t0Var3, kVar2, content, oVar2, 2147476478 & i18);
                z11 = z10;
                kVar3 = kVar2;
                oVar6 = oVar5;
                t0Var4 = t0Var3;
                nVar4 = nVar3;
                m0Var7 = m0Var5;
                m0Var8 = m0Var6;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new b7(onClick, oVar6, z11, m0Var8, m0Var7, nVar4, t0Var4, kVar3, content, i4, i10);
            }
        }
        i11 |= 48;
        oVar3 = oVar;
        i12 = i10 & 4;
        if (i12 != 0) {
            if ((i4 & 384) == 0) {
                z8 = z2;
                if (oVar2.h(z8)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i11 |= i13;
            }
            i14 = i10 & 8;
            if (i14 != 0) {
                if ((i4 & 3072) == 0) {
                    m0Var3 = m0Var;
                    if (oVar2.g(m0Var3)) {
                        i15 = 2048;
                    } else {
                        i15 = 1024;
                    }
                    i11 |= i15;
                }
                if ((i4 & 24576) == 0) {
                    if ((i10 & 16) == 0) {
                        m0Var4 = m0Var2;
                        if (oVar2.g(m0Var4)) {
                        }
                        i11 |= i21;
                    } else {
                        m0Var4 = m0Var2;
                    }
                    i11 |= i21;
                } else {
                    m0Var4 = m0Var2;
                }
                i16 = i11 | 196608;
                if ((1572864 & i4) == 0) {
                    if ((i10 & 64) == 0) {
                        nVar2 = nVar;
                        if (oVar2.g(nVar2)) {
                        }
                        i16 |= i22;
                    } else {
                        nVar2 = nVar;
                    }
                    i16 |= i22;
                } else {
                    nVar2 = nVar;
                }
                if ((12582912 & i4) == 0) {
                    if ((i10 & 128) == 0) {
                        t0Var2 = t0Var;
                        if (oVar2.g(t0Var2)) {
                        }
                        i16 |= i23;
                    } else {
                        t0Var2 = t0Var;
                    }
                    i16 |= i23;
                } else {
                    t0Var2 = t0Var;
                }
                i17 = i16 | 100663296;
                if ((805306368 & i4) == 0) {
                    if (oVar2.i(content)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i17 |= i19;
                }
                if ((306783379 & i17) == 306783378) {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var117 = n0.f24398a;
                            oVar2.W(-1344886725);
                            j0.m0 m0VarC14 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarC14;
                        }
                        if ((i10 & 64) != 0) {
                            u0 u0Var118 = n0.f24398a;
                            oVar2.W(-563957672);
                            u.n nVarB14 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                            oVar2.s(false);
                            i17 &= -3670017;
                            nVar2 = nVarB14;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        z10 = z8;
                        m0Var5 = m0Var4;
                        nVar3 = nVar2;
                        t0Var3 = t0Var2;
                        m0Var6 = m0Var3;
                        kVar2 = (w.k) objM;
                        i18 = i17;
                        oVar5 = oVar4;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var119 = n0.f24398a;
                            oVar2.W(-1344886725);
                            j0.m0 m0VarC15 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarC15;
                        }
                        if ((i10 & 64) != 0) {
                            u0 u0Var1110 = n0.f24398a;
                            oVar2.W(-563957672);
                            u.n nVarB15 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                            oVar2.s(false);
                            i17 &= -3670017;
                            nVar2 = nVarB15;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        z10 = z8;
                        m0Var5 = m0Var4;
                        nVar3 = nVar2;
                        t0Var3 = t0Var2;
                        m0Var6 = m0Var3;
                        kVar2 = (w.k) objM;
                        i18 = i17;
                        oVar5 = oVar4;
                    }
                    oVar2.t();
                    t1.m(onClick, oVar5, z10, q(m0Var6), m0Var5, nVar3, t0Var3, kVar2, content, oVar2, 2147476478 & i18);
                    z11 = z10;
                    kVar3 = kVar2;
                    oVar6 = oVar5;
                    t0Var4 = t0Var3;
                    nVar4 = nVar3;
                    m0Var7 = m0Var5;
                    m0Var8 = m0Var6;
                } else {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var1111 = n0.f24398a;
                            oVar2.W(-1344886725);
                            j0.m0 m0VarC16 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarC16;
                        }
                        if ((i10 & 64) != 0) {
                            u0 u0Var1112 = n0.f24398a;
                            oVar2.W(-563957672);
                            u.n nVarB16 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                            oVar2.s(false);
                            i17 &= -3670017;
                            nVar2 = nVarB16;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        z10 = z8;
                        m0Var5 = m0Var4;
                        nVar3 = nVar2;
                        t0Var3 = t0Var2;
                        m0Var6 = m0Var3;
                        kVar2 = (w.k) objM;
                        i18 = i17;
                        oVar5 = oVar4;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if (i14 != 0) {
                            m0Var3 = f28688a;
                        }
                        if ((i10 & 16) != 0) {
                            u0 u0Var1113 = n0.f24398a;
                            oVar2.W(-1344886725);
                            j0.m0 m0VarC17 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                            oVar2.s(false);
                            i17 &= -57345;
                            m0Var4 = m0VarC17;
                        }
                        if ((i10 & 64) != 0) {
                            u0 u0Var1114 = n0.f24398a;
                            oVar2.W(-563957672);
                            u.n nVarB17 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                            oVar2.s(false);
                            i17 &= -3670017;
                            nVar2 = nVarB17;
                        }
                        if ((i10 & 128) != 0) {
                            i17 &= -29360129;
                            t0Var2 = n0.f24398a;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        if (objM == l0.k.f26310a) {
                            objM = s.f0.v(oVar2);
                        }
                        oVar2.s(false);
                        z10 = z8;
                        m0Var5 = m0Var4;
                        nVar3 = nVar2;
                        t0Var3 = t0Var2;
                        m0Var6 = m0Var3;
                        kVar2 = (w.k) objM;
                        i18 = i17;
                        oVar5 = oVar4;
                    }
                    oVar2.t();
                    t1.m(onClick, oVar5, z10, q(m0Var6), m0Var5, nVar3, t0Var3, kVar2, content, oVar2, 2147476478 & i18);
                    z11 = z10;
                    kVar3 = kVar2;
                    oVar6 = oVar5;
                    t0Var4 = t0Var3;
                    nVar4 = nVar3;
                    m0Var7 = m0Var5;
                    m0Var8 = m0Var6;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new b7(onClick, oVar6, z11, m0Var8, m0Var7, nVar4, t0Var4, kVar3, content, i4, i10);
                }
            }
            i11 |= 3072;
            m0Var3 = m0Var;
            if ((i4 & 24576) == 0) {
                if ((i10 & 16) == 0) {
                    m0Var4 = m0Var2;
                    if (oVar2.g(m0Var4)) {
                    }
                    i11 |= i21;
                } else {
                    m0Var4 = m0Var2;
                }
                i11 |= i21;
            } else {
                m0Var4 = m0Var2;
            }
            i16 = i11 | 196608;
            if ((1572864 & i4) == 0) {
                if ((i10 & 64) == 0) {
                    nVar2 = nVar;
                    if (oVar2.g(nVar2)) {
                    }
                    i16 |= i22;
                } else {
                    nVar2 = nVar;
                }
                i16 |= i22;
            } else {
                nVar2 = nVar;
            }
            if ((12582912 & i4) == 0) {
                if ((i10 & 128) == 0) {
                    t0Var2 = t0Var;
                    if (oVar2.g(t0Var2)) {
                    }
                    i16 |= i23;
                } else {
                    t0Var2 = t0Var;
                }
                i16 |= i23;
            } else {
                t0Var2 = t0Var;
            }
            i17 = i16 | 100663296;
            if ((805306368 & i4) == 0) {
                if (oVar2.i(content)) {
                    i19 = 536870912;
                } else {
                    i19 = 268435456;
                }
                i17 |= i19;
            }
            if ((306783379 & i17) == 306783378) {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var1115 = n0.f24398a;
                        oVar2.W(-1344886725);
                        j0.m0 m0VarC18 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarC18;
                    }
                    if ((i10 & 64) != 0) {
                        u0 u0Var1116 = n0.f24398a;
                        oVar2.W(-563957672);
                        u.n nVarB18 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                        oVar2.s(false);
                        i17 &= -3670017;
                        nVar2 = nVarB18;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    z10 = z8;
                    m0Var5 = m0Var4;
                    nVar3 = nVar2;
                    t0Var3 = t0Var2;
                    m0Var6 = m0Var3;
                    kVar2 = (w.k) objM;
                    i18 = i17;
                    oVar5 = oVar4;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var1117 = n0.f24398a;
                        oVar2.W(-1344886725);
                        j0.m0 m0VarC19 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarC19;
                    }
                    if ((i10 & 64) != 0) {
                        u0 u0Var1118 = n0.f24398a;
                        oVar2.W(-563957672);
                        u.n nVarB19 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                        oVar2.s(false);
                        i17 &= -3670017;
                        nVar2 = nVarB19;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    z10 = z8;
                    m0Var5 = m0Var4;
                    nVar3 = nVar2;
                    t0Var3 = t0Var2;
                    m0Var6 = m0Var3;
                    kVar2 = (w.k) objM;
                    i18 = i17;
                    oVar5 = oVar4;
                }
                oVar2.t();
                t1.m(onClick, oVar5, z10, q(m0Var6), m0Var5, nVar3, t0Var3, kVar2, content, oVar2, 2147476478 & i18);
                z11 = z10;
                kVar3 = kVar2;
                oVar6 = oVar5;
                t0Var4 = t0Var3;
                nVar4 = nVar3;
                m0Var7 = m0Var5;
                m0Var8 = m0Var6;
            } else {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var1119 = n0.f24398a;
                        oVar2.W(-1344886725);
                        j0.m0 m0VarC110 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarC110;
                    }
                    if ((i10 & 64) != 0) {
                        u0 u0Var11110 = n0.f24398a;
                        oVar2.W(-563957672);
                        u.n nVarB110 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                        oVar2.s(false);
                        i17 &= -3670017;
                        nVar2 = nVarB110;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    z10 = z8;
                    m0Var5 = m0Var4;
                    nVar3 = nVar2;
                    t0Var3 = t0Var2;
                    m0Var6 = m0Var3;
                    kVar2 = (w.k) objM;
                    i18 = i17;
                    oVar5 = oVar4;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var11111 = n0.f24398a;
                        oVar2.W(-1344886725);
                        j0.m0 m0VarC111 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarC111;
                    }
                    if ((i10 & 64) != 0) {
                        u0 u0Var11112 = n0.f24398a;
                        oVar2.W(-563957672);
                        u.n nVarB111 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                        oVar2.s(false);
                        i17 &= -3670017;
                        nVar2 = nVarB111;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    z10 = z8;
                    m0Var5 = m0Var4;
                    nVar3 = nVar2;
                    t0Var3 = t0Var2;
                    m0Var6 = m0Var3;
                    kVar2 = (w.k) objM;
                    i18 = i17;
                    oVar5 = oVar4;
                }
                oVar2.t();
                t1.m(onClick, oVar5, z10, q(m0Var6), m0Var5, nVar3, t0Var3, kVar2, content, oVar2, 2147476478 & i18);
                z11 = z10;
                kVar3 = kVar2;
                oVar6 = oVar5;
                t0Var4 = t0Var3;
                nVar4 = nVar3;
                m0Var7 = m0Var5;
                m0Var8 = m0Var6;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new b7(onClick, oVar6, z11, m0Var8, m0Var7, nVar4, t0Var4, kVar3, content, i4, i10);
            }
        }
        i11 |= 384;
        z8 = z2;
        i14 = i10 & 8;
        if (i14 != 0) {
            if ((i4 & 3072) == 0) {
                m0Var3 = m0Var;
                if (oVar2.g(m0Var3)) {
                    i15 = 2048;
                } else {
                    i15 = 1024;
                }
                i11 |= i15;
            }
            if ((i4 & 24576) == 0) {
                if ((i10 & 16) == 0) {
                    m0Var4 = m0Var2;
                    if (oVar2.g(m0Var4)) {
                    }
                    i11 |= i21;
                } else {
                    m0Var4 = m0Var2;
                }
                i11 |= i21;
            } else {
                m0Var4 = m0Var2;
            }
            i16 = i11 | 196608;
            if ((1572864 & i4) == 0) {
                if ((i10 & 64) == 0) {
                    nVar2 = nVar;
                    if (oVar2.g(nVar2)) {
                    }
                    i16 |= i22;
                } else {
                    nVar2 = nVar;
                }
                i16 |= i22;
            } else {
                nVar2 = nVar;
            }
            if ((12582912 & i4) == 0) {
                if ((i10 & 128) == 0) {
                    t0Var2 = t0Var;
                    if (oVar2.g(t0Var2)) {
                    }
                    i16 |= i23;
                } else {
                    t0Var2 = t0Var;
                }
                i16 |= i23;
            } else {
                t0Var2 = t0Var;
            }
            i17 = i16 | 100663296;
            if ((805306368 & i4) == 0) {
                if (oVar2.i(content)) {
                    i19 = 536870912;
                } else {
                    i19 = 268435456;
                }
                i17 |= i19;
            }
            if ((306783379 & i17) == 306783378) {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var11113 = n0.f24398a;
                        oVar2.W(-1344886725);
                        j0.m0 m0VarC112 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarC112;
                    }
                    if ((i10 & 64) != 0) {
                        u0 u0Var11114 = n0.f24398a;
                        oVar2.W(-563957672);
                        u.n nVarB112 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                        oVar2.s(false);
                        i17 &= -3670017;
                        nVar2 = nVarB112;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    z10 = z8;
                    m0Var5 = m0Var4;
                    nVar3 = nVar2;
                    t0Var3 = t0Var2;
                    m0Var6 = m0Var3;
                    kVar2 = (w.k) objM;
                    i18 = i17;
                    oVar5 = oVar4;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var11115 = n0.f24398a;
                        oVar2.W(-1344886725);
                        j0.m0 m0VarC113 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarC113;
                    }
                    if ((i10 & 64) != 0) {
                        u0 u0Var11116 = n0.f24398a;
                        oVar2.W(-563957672);
                        u.n nVarB113 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                        oVar2.s(false);
                        i17 &= -3670017;
                        nVar2 = nVarB113;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    z10 = z8;
                    m0Var5 = m0Var4;
                    nVar3 = nVar2;
                    t0Var3 = t0Var2;
                    m0Var6 = m0Var3;
                    kVar2 = (w.k) objM;
                    i18 = i17;
                    oVar5 = oVar4;
                }
                oVar2.t();
                t1.m(onClick, oVar5, z10, q(m0Var6), m0Var5, nVar3, t0Var3, kVar2, content, oVar2, 2147476478 & i18);
                z11 = z10;
                kVar3 = kVar2;
                oVar6 = oVar5;
                t0Var4 = t0Var3;
                nVar4 = nVar3;
                m0Var7 = m0Var5;
                m0Var8 = m0Var6;
            } else {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var11117 = n0.f24398a;
                        oVar2.W(-1344886725);
                        j0.m0 m0VarC114 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarC114;
                    }
                    if ((i10 & 64) != 0) {
                        u0 u0Var11118 = n0.f24398a;
                        oVar2.W(-563957672);
                        u.n nVarB114 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                        oVar2.s(false);
                        i17 &= -3670017;
                        nVar2 = nVarB114;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    z10 = z8;
                    m0Var5 = m0Var4;
                    nVar3 = nVar2;
                    t0Var3 = t0Var2;
                    m0Var6 = m0Var3;
                    kVar2 = (w.k) objM;
                    i18 = i17;
                    oVar5 = oVar4;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if (i14 != 0) {
                        m0Var3 = f28688a;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var11119 = n0.f24398a;
                        oVar2.W(-1344886725);
                        j0.m0 m0VarC115 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i17 &= -57345;
                        m0Var4 = m0VarC115;
                    }
                    if ((i10 & 64) != 0) {
                        u0 u0Var111110 = n0.f24398a;
                        oVar2.W(-563957672);
                        u.n nVarB115 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                        oVar2.s(false);
                        i17 &= -3670017;
                        nVar2 = nVarB115;
                    }
                    if ((i10 & 128) != 0) {
                        i17 &= -29360129;
                        t0Var2 = n0.f24398a;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    z10 = z8;
                    m0Var5 = m0Var4;
                    nVar3 = nVar2;
                    t0Var3 = t0Var2;
                    m0Var6 = m0Var3;
                    kVar2 = (w.k) objM;
                    i18 = i17;
                    oVar5 = oVar4;
                }
                oVar2.t();
                t1.m(onClick, oVar5, z10, q(m0Var6), m0Var5, nVar3, t0Var3, kVar2, content, oVar2, 2147476478 & i18);
                z11 = z10;
                kVar3 = kVar2;
                oVar6 = oVar5;
                t0Var4 = t0Var3;
                nVar4 = nVar3;
                m0Var7 = m0Var5;
                m0Var8 = m0Var6;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new b7(onClick, oVar6, z11, m0Var8, m0Var7, nVar4, t0Var4, kVar3, content, i4, i10);
            }
        }
        i11 |= 3072;
        m0Var3 = m0Var;
        if ((i4 & 24576) == 0) {
            if ((i10 & 16) == 0) {
                m0Var4 = m0Var2;
                if (oVar2.g(m0Var4)) {
                }
                i11 |= i21;
            } else {
                m0Var4 = m0Var2;
            }
            i11 |= i21;
        } else {
            m0Var4 = m0Var2;
        }
        i16 = i11 | 196608;
        if ((1572864 & i4) == 0) {
            if ((i10 & 64) == 0) {
                nVar2 = nVar;
                if (oVar2.g(nVar2)) {
                }
                i16 |= i22;
            } else {
                nVar2 = nVar;
            }
            i16 |= i22;
        } else {
            nVar2 = nVar;
        }
        if ((12582912 & i4) == 0) {
            if ((i10 & 128) == 0) {
                t0Var2 = t0Var;
                if (oVar2.g(t0Var2)) {
                }
                i16 |= i23;
            } else {
                t0Var2 = t0Var;
            }
            i16 |= i23;
        } else {
            t0Var2 = t0Var;
        }
        i17 = i16 | 100663296;
        if ((805306368 & i4) == 0) {
            if (oVar2.i(content)) {
                i19 = 536870912;
            } else {
                i19 = 268435456;
            }
            i17 |= i19;
        }
        if ((306783379 & i17) == 306783378) {
            oVar2.S();
            if ((i4 & 1) != 0) {
                if (i20 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    z8 = true;
                }
                if (i14 != 0) {
                    m0Var3 = f28688a;
                }
                if ((i10 & 16) != 0) {
                    u0 u0Var111111 = n0.f24398a;
                    oVar2.W(-1344886725);
                    j0.m0 m0VarC116 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                    oVar2.s(false);
                    i17 &= -57345;
                    m0Var4 = m0VarC116;
                }
                if ((i10 & 64) != 0) {
                    u0 u0Var111112 = n0.f24398a;
                    oVar2.W(-563957672);
                    u.n nVarB116 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                    oVar2.s(false);
                    i17 &= -3670017;
                    nVar2 = nVarB116;
                }
                if ((i10 & 128) != 0) {
                    i17 &= -29360129;
                    t0Var2 = n0.f24398a;
                }
                oVar2.W(1849434622);
                objM = oVar2.M();
                if (objM == l0.k.f26310a) {
                    objM = s.f0.v(oVar2);
                }
                oVar2.s(false);
                z10 = z8;
                m0Var5 = m0Var4;
                nVar3 = nVar2;
                t0Var3 = t0Var2;
                m0Var6 = m0Var3;
                kVar2 = (w.k) objM;
                i18 = i17;
                oVar5 = oVar4;
            } else {
                if (i20 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    z8 = true;
                }
                if (i14 != 0) {
                    m0Var3 = f28688a;
                }
                if ((i10 & 16) != 0) {
                    u0 u0Var111113 = n0.f24398a;
                    oVar2.W(-1344886725);
                    j0.m0 m0VarC117 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                    oVar2.s(false);
                    i17 &= -57345;
                    m0Var4 = m0VarC117;
                }
                if ((i10 & 64) != 0) {
                    u0 u0Var111114 = n0.f24398a;
                    oVar2.W(-563957672);
                    u.n nVarB117 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                    oVar2.s(false);
                    i17 &= -3670017;
                    nVar2 = nVarB117;
                }
                if ((i10 & 128) != 0) {
                    i17 &= -29360129;
                    t0Var2 = n0.f24398a;
                }
                oVar2.W(1849434622);
                objM = oVar2.M();
                if (objM == l0.k.f26310a) {
                    objM = s.f0.v(oVar2);
                }
                oVar2.s(false);
                z10 = z8;
                m0Var5 = m0Var4;
                nVar3 = nVar2;
                t0Var3 = t0Var2;
                m0Var6 = m0Var3;
                kVar2 = (w.k) objM;
                i18 = i17;
                oVar5 = oVar4;
            }
            oVar2.t();
            t1.m(onClick, oVar5, z10, q(m0Var6), m0Var5, nVar3, t0Var3, kVar2, content, oVar2, 2147476478 & i18);
            z11 = z10;
            kVar3 = kVar2;
            oVar6 = oVar5;
            t0Var4 = t0Var3;
            nVar4 = nVar3;
            m0Var7 = m0Var5;
            m0Var8 = m0Var6;
        } else {
            oVar2.S();
            if ((i4 & 1) != 0) {
                if (i20 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    z8 = true;
                }
                if (i14 != 0) {
                    m0Var3 = f28688a;
                }
                if ((i10 & 16) != 0) {
                    u0 u0Var111115 = n0.f24398a;
                    oVar2.W(-1344886725);
                    j0.m0 m0VarC118 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                    oVar2.s(false);
                    i17 &= -57345;
                    m0Var4 = m0VarC118;
                }
                if ((i10 & 64) != 0) {
                    u0 u0Var111116 = n0.f24398a;
                    oVar2.W(-563957672);
                    u.n nVarB118 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                    oVar2.s(false);
                    i17 &= -3670017;
                    nVar2 = nVarB118;
                }
                if ((i10 & 128) != 0) {
                    i17 &= -29360129;
                    t0Var2 = n0.f24398a;
                }
                oVar2.W(1849434622);
                objM = oVar2.M();
                if (objM == l0.k.f26310a) {
                    objM = s.f0.v(oVar2);
                }
                oVar2.s(false);
                z10 = z8;
                m0Var5 = m0Var4;
                nVar3 = nVar2;
                t0Var3 = t0Var2;
                m0Var6 = m0Var3;
                kVar2 = (w.k) objM;
                i18 = i17;
                oVar5 = oVar4;
            } else {
                if (i20 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    z8 = true;
                }
                if (i14 != 0) {
                    m0Var3 = f28688a;
                }
                if ((i10 & 16) != 0) {
                    u0 u0Var111117 = n0.f24398a;
                    oVar2.W(-1344886725);
                    j0.m0 m0VarC119 = n0.c((j0.i1) oVar2.l(k1.f24278a));
                    oVar2.s(false);
                    i17 &= -57345;
                    m0Var4 = m0VarC119;
                }
                if ((i10 & 64) != 0) {
                    u0 u0Var111118 = n0.f24398a;
                    oVar2.W(-563957672);
                    u.n nVarB119 = pj.b(k0.s.f25357a, k1.d(24, oVar2));
                    oVar2.s(false);
                    i17 &= -3670017;
                    nVar2 = nVarB119;
                }
                if ((i10 & 128) != 0) {
                    i17 &= -29360129;
                    t0Var2 = n0.f24398a;
                }
                oVar2.W(1849434622);
                objM = oVar2.M();
                if (objM == l0.k.f26310a) {
                    objM = s.f0.v(oVar2);
                }
                oVar2.s(false);
                z10 = z8;
                m0Var5 = m0Var4;
                nVar3 = nVar2;
                t0Var3 = t0Var2;
                m0Var6 = m0Var3;
                kVar2 = (w.k) objM;
                i18 = i17;
                oVar5 = oVar4;
            }
            oVar2.t();
            t1.m(onClick, oVar5, z10, q(m0Var6), m0Var5, nVar3, t0Var3, kVar2, content, oVar2, 2147476478 & i18);
            z11 = z10;
            kVar3 = kVar2;
            oVar6 = oVar5;
            t0Var4 = t0Var3;
            nVar4 = nVar3;
            m0Var7 = m0Var5;
            m0Var8 = m0Var6;
        }
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new b7(onClick, oVar6, z11, m0Var8, m0Var7, nVar4, t0Var4, kVar3, content, i4, i10);
        }
    }

    public static final void k(boolean z2, kg.a aVar, x0.o oVar, boolean z8, m4 m4Var, w.k kVar, l0.o oVar2, int i4, int i10) throws Throwable {
        boolean z10;
        int i11;
        boolean z11;
        m4 m4Var2;
        int i12;
        o0 o0Var;
        x0.o oVar3;
        w.k kVar2;
        w.k kVar3;
        x0.o oVar4;
        m4 m4Var3;
        oVar2.X(-827678239);
        int i13 = i4 | (oVar2.h(z2) ? 4 : 2) | (oVar2.i(aVar) ? 32 : 16);
        int i14 = i13 | 384;
        int i15 = i10 & 8;
        if (i15 != 0) {
            i11 = i13 | 3456;
            z10 = z8;
        } else {
            z10 = z8;
            i11 = i14 | (oVar2.h(z10) ? 2048 : 1024);
        }
        int i16 = i11 | 196608;
        if ((66707 & i16) == 66706 && oVar2.E()) {
            oVar2.Q();
            oVar4 = oVar;
            m4Var3 = m4Var;
            kVar3 = kVar;
            z11 = z10;
        } else {
            oVar2.S();
            int i17 = i4 & 1;
            x0.l lVar = x0.l.f35300a;
            o0 o0Var2 = l0.k.f26310a;
            if (i17 == 0 || oVar2.C()) {
                z11 = i15 != 0 ? true : z8;
                oVar2.W(-1191566130);
                j0.i1 i1Var = (j0.i1) oVar2.l(k1.f24278a);
                m4Var2 = i1Var.V;
                if (m4Var2 == null) {
                    m4 m4Var4 = new m4(k1.c(i1Var, 26), k1.c(i1Var, 19), d1.u.c(0.38f, k1.c(i1Var, 18)), d1.u.c(0.38f, k1.c(i1Var, 18)));
                    i1Var.V = m4Var4;
                    m4Var2 = m4Var4;
                }
                oVar2.s(false);
                i12 = i16 & (-57345);
                oVar2.W(1849434622);
                Object objM = oVar2.M();
                o0Var = o0Var2;
                if (objM == o0Var) {
                    objM = s.f0.v(oVar2);
                }
                oVar2.s(false);
                oVar3 = lVar;
                kVar2 = (w.k) objM;
            } else {
                oVar2.Q();
                i12 = i16 & (-57345);
                z11 = z8;
                m4Var2 = m4Var;
                kVar2 = kVar;
                o0Var = o0Var2;
                oVar3 = oVar;
            }
            int i18 = i12;
            oVar2.t();
            float f10 = z11 ? 1.0f : 0.4f;
            x0.o oVarL = androidx.compose.foundation.layout.c.l(oVar3.j(aVar != null ? cf.v.N(lVar, z2, kVar2, null, z11, new y1.g(3), aVar) : lVar), 40);
            x0.g gVar = x0.b.f35287d;
            oVar2.W(733328855);
            q1.h0 h0VarC = x.n.c(gVar, false, oVar2);
            oVar2.W(-1323940314);
            int i19 = oVar2.P;
            e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = v0.h(oVarL);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarC, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i19))) {
                l.c.r(i19, oVar2, i19, hVar);
            }
            l.c.s(0, aVarH, new r1(oVar2), oVar2, 2058660585);
            x0.o oVarL2 = androidx.compose.foundation.layout.c.l(lVar, 20);
            oVar2.W(-1633490746);
            boolean zD = oVar2.d(f10) | ((i18 & 14) == 4);
            Object objM2 = oVar2.M();
            if (zD || objM2 == o0Var) {
                objM2 = new q(z2, f10, 2);
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            sj.a(oVarL2, (kg.c) objM2, oVar2, 6);
            l.c.w(oVar2, false, true, false, false);
            kVar3 = kVar2;
            oVar4 = oVar3;
            m4Var3 = m4Var2;
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new g7(z2, aVar, oVar4, z11, m4Var3, kVar3, i4, i10);
        }
    }

    public static final void l(final float f10, final kg.c onValueChange, x0.o oVar, boolean z2, final pg.d dVar, final h5 h5Var, w.k kVar, l0.o oVar2, final int i4) throws Throwable {
        boolean z8;
        w.k kVar2;
        x0.o oVar3;
        final boolean z10;
        final w.k kVar3;
        final x0.o oVar4;
        kotlin.jvm.internal.m.f(onValueChange, "onValueChange");
        oVar2.X(2000240084);
        int i10 = i4 | (oVar2.d(f10) ? 4 : 2) | (oVar2.i(onValueChange) ? 32 : 16) | 3456 | (oVar2.g(dVar) ? 16384 : 8192) | 1572864 | (oVar2.g(h5Var) ? 8388608 : 4194304) | 100663296;
        if ((38347923 & i10) == 38347922 && oVar2.E()) {
            oVar2.Q();
            oVar4 = oVar;
            z10 = z2;
            kVar3 = kVar;
        } else {
            oVar2.S();
            if ((i4 & 1) == 0 || oVar2.C()) {
                oVar2.W(1849434622);
                Object objM = oVar2.M();
                if (objM == l0.k.f26310a) {
                    objM = s.f0.v(oVar2);
                }
                oVar2.s(false);
                z8 = true;
                kVar2 = (w.k) objM;
                oVar3 = x0.l.f35300a;
            } else {
                oVar2.Q();
                oVar3 = oVar;
                z8 = z2;
                kVar2 = kVar;
            }
            oVar2.t();
            q5.a(f10, onValueChange, oVar3, z8, h5Var, kVar2, t0.f.b(oVar2, 639455512, new bf.u2(7, z8)), t0.f.b(oVar2, -1632012233, new kg.f() { // from class: of.r
                @Override // kg.f
                public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
                    r5 it = (r5) obj;
                    l0.o oVar5 = (l0.o) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    kotlin.jvm.internal.m.f(it, "it");
                    if ((iIntValue & 17) == 16 && oVar5.E()) {
                        oVar5.Q();
                    } else {
                        pg.d dVar2 = dVar;
                        float f11 = dVar2.f29946b;
                        float f12 = dVar2.f29945a;
                        final float fM = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        if (f11 > f12) {
                            fM = l3.m((f10 - f12) / (f11 - f12), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
                        }
                        x0.o oVarG = androidx.compose.foundation.layout.c.g(androidx.compose.foundation.layout.c.f1153a, 8);
                        oVar5.W(-1633490746);
                        final h5 h5Var2 = h5Var;
                        boolean zG = oVar5.g(h5Var2) | oVar5.d(fM);
                        Object objM2 = oVar5.M();
                        if (zG || objM2 == l0.k.f26310a) {
                            objM2 = new kg.c() { // from class: of.t
                                @Override // kg.c
                                public final Object invoke(Object obj4) {
                                    f1.d Canvas = (f1.d) obj4;
                                    kotlin.jvm.internal.m.f(Canvas, "$this$Canvas");
                                    h5 h5Var3 = h5Var2;
                                    f1.d.s(Canvas, h5Var3.f24187d, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 126);
                                    f1.d.s(Canvas, h5Var3.f24185b, c1.c.f2936b, a2.a(c1.f.d(Canvas.f()) * fM, c1.f.b(Canvas.f())), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                                    return vf.r.f34459a;
                                }
                            };
                            oVar5.i0(objM2);
                        }
                        oVar5.s(false);
                        sj.a(oVarG, (kg.c) objM2, oVar5, 6);
                    }
                    return vf.r.f34459a;
                }
            }), dVar, oVar2, (i10 & 14) | 905969664 | (i10 & 112) | 28032 | ((i10 >> 6) & 458752) | 14155776, (i10 >> 12) & 14);
            z10 = z8;
            kVar3 = kVar2;
            oVar4 = oVar3;
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e(f10, onValueChange, oVar4, z10, dVar, h5Var, kVar3, i4) { // from class: of.s
                public final /* synthetic */ w.k C;

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ float f28761a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ kg.c f28762b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ x0.o f28763c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f28764d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ pg.d f28765e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ h5 f28766f;

                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    int iX = l0.p.X(196609);
                    f0.l(this.f28761a, this.f28762b, this.f28763c, this.f28764d, this.f28765e, this.f28766f, this.C, (l0.o) obj, iX);
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void m(final kg.a onClick, x0.o oVar, m0 m0Var, final long j, final long j10, e2 e2Var, w.k kVar, final t0.a aVar, l0.o oVar2, final int i4) throws Throwable {
        int i10;
        e2 e2Var2;
        w.k kVar2;
        m0 m0Var2;
        int i11;
        x0.o oVar3;
        final x0.o oVar4;
        final w.k kVar3;
        final m0 m0Var3;
        final e2 e2Var3;
        kotlin.jvm.internal.m.f(onClick, "onClick");
        oVar2.X(-605817389);
        if ((i4 & 6) == 0) {
            i10 = i4 | (oVar2.i(onClick) ? 4 : 2);
        } else {
            i10 = i4;
        }
        int i12 = i10 | 1638832;
        if ((4793491 & i12) == 4793490 && oVar2.E()) {
            oVar2.Q();
            oVar4 = oVar;
            m0Var3 = m0Var;
            e2Var3 = e2Var;
            kVar3 = kVar;
        } else {
            oVar2.S();
            if ((i4 & 1) == 0 || oVar2.C()) {
                e2 e2VarA = d2.a(oVar2);
                int i13 = i12 & (-458753);
                oVar2.W(1849434622);
                Object objM = oVar2.M();
                if (objM == l0.k.f26310a) {
                    objM = s.f0.v(oVar2);
                }
                oVar2.s(false);
                x0.l lVar = x0.l.f35300a;
                e2Var2 = e2VarA;
                kVar2 = (w.k) objM;
                m0Var2 = f28688a;
                i11 = i13;
                oVar3 = lVar;
            } else {
                oVar2.Q();
                m0Var2 = m0Var;
                e2Var2 = e2Var;
                kVar2 = kVar;
                i11 = i12 & (-458753);
                oVar3 = oVar;
            }
            oVar2.t();
            j2.b(onClick, oVar3, q(m0Var2), j, j10, e2Var2, kVar2, aVar, oVar2, i11 & 33553534);
            oVar4 = oVar3;
            kVar3 = kVar2;
            m0Var3 = m0Var2;
            e2Var3 = e2Var2;
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: of.z
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    f0.m(onClick, oVar4, m0Var3, j, j10, e2Var3, kVar3, aVar, (l0.o) obj, l0.p.X(i4 | 1));
                    return vf.r.f34459a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:65:0x0160  */
    /* JADX WARN: Code duplicated, block: B:67:0x0169  */
    /* JADX WARN: Code duplicated, block: B:70:0x017d  */
    /* JADX WARN: Code duplicated, block: B:74:0x018c  */
    /* JADX WARN: Code duplicated, block: B:75:0x018f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0194  */
    /* JADX WARN: Code duplicated, block: B:78:0x019f  */
    /* JADX WARN: Code duplicated, block: B:81:0x01da  */
    /* JADX WARN: Code duplicated, block: B:82:0x01de  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:90:0x0225  */
    /* JADX WARN: Code duplicated, block: B:91:0x0227  */
    /* JADX WARN: Code duplicated, block: B:94:0x0233 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:95:0x0235  */
    /* JADX WARN: Code duplicated, block: B:99:0x0256  */
    public static final void n(boolean z2, kg.c cVar, x0.o oVar, boolean z8, l6 l6Var, w.k kVar, l0.o oVar2, int i4, int i10) {
        int i11;
        x0.o oVar3;
        int i12;
        boolean z10;
        int i13;
        int i14;
        int i15;
        x0.l lVar;
        o0 o0Var;
        l6 l6Var2;
        Object objM;
        w.k kVar2;
        j0.i1 i1Var;
        long j;
        float f10;
        x0.o oVarV;
        int i16;
        kg.a aVar;
        s1.h hVar;
        boolean z11;
        boolean zD;
        Object objM2;
        w.k kVar3;
        l6 l6Var3;
        x0.o oVar4;
        boolean z12;
        i1 i1VarW;
        oVar2.X(1553557157);
        if ((i4 & 6) == 0) {
            i11 = (oVar2.h(z2) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        if ((i4 & 48) == 0) {
            i11 |= oVar2.i(cVar) ? 32 : 16;
        }
        int i17 = i10 & 4;
        if (i17 == 0) {
            if ((i4 & 384) == 0) {
                oVar3 = oVar;
                i11 |= oVar2.g(oVar3) ? 256 : 128;
            }
            i12 = i10 & 16;
            if (i12 != 0) {
                if ((i4 & 24576) == 0) {
                    z10 = z8;
                    if (oVar2.h(z10)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i11 |= i13;
                }
                i14 = i11 | 1572864;
                if ((532627 & i14) == 532626 || !oVar2.E()) {
                    oVar2.S();
                    i15 = i4 & 1;
                    lVar = x0.l.f35300a;
                    o0Var = l0.k.f26310a;
                    if (i15 != 0 || oVar2.C()) {
                        if (i17 != 0) {
                            oVar3 = lVar;
                        }
                        if (i12 != 0) {
                            z10 = true;
                        }
                        if ((i10 & 32) != 0) {
                            oVar2.W(435552781);
                            i1Var = (j0.i1) oVar2.l(k1.f24278a);
                            l6Var2 = i1Var.X;
                            j = i1Var.f24215p;
                            if (l6Var2 == null) {
                                long jC = k1.c(i1Var, 10);
                                long jC2 = k1.c(i1Var, 26);
                                long j10 = d1.u.f19348f;
                                l6 l6Var4 = new l6(jC, jC2, j10, k1.c(i1Var, 11), k1.c(i1Var, 24), k1.c(i1Var, 44), k1.c(i1Var, 24), k1.c(i1Var, 44), d1.h0.l(d1.u.c(1.0f, k1.c(i1Var, 35)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), j10, d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 44)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 44)), j));
                                i1Var.X = l6Var4;
                                l6Var2 = l6Var4;
                            }
                            oVar2.s(false);
                            i14 &= -458753;
                        } else {
                            lVar = lVar;
                            l6Var2 = l6Var;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        o0Var = o0Var;
                        if (objM == o0Var) {
                            objM = s.f0.v(oVar2);
                        }
                        kVar2 = (w.k) objM;
                        oVar2.s(false);
                    } else {
                        oVar2.Q();
                        if ((i10 & 32) != 0) {
                            i14 &= -458753;
                        }
                        l6Var2 = l6Var;
                        kVar2 = kVar;
                        lVar = lVar;
                    }
                    oVar2.t();
                    if (z10) {
                        f10 = 1.0f;
                    } else {
                        f10 = 0.4f;
                    }
                    if (cVar != null) {
                        oVarV = cf.f0.v(z2, kVar2, z10, new y1.g(2), cVar);
                    } else {
                        oVarV = lVar;
                    }
                    x0.o oVarM = androidx.compose.foundation.layout.c.m(oVar3.j(oVarV), 52, 32);
                    x0.g gVar = x0.b.f35287d;
                    oVar2.W(733328855);
                    q1.h0 h0VarC = x.n.c(gVar, false, oVar2);
                    oVar2.W(-1323940314);
                    i16 = oVar2.P;
                    e1 e1VarO = oVar2.o();
                    s1.k.f31854y.getClass();
                    aVar = s1.j.f31843b;
                    t0.a aVarH = v0.h(oVarM);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(aVar);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarC, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar2);
                    hVar = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i16))) {
                        l.c.r(i16, oVar2, i16, hVar);
                    }
                    l.c.s(0, aVarH, new r1(oVar2), oVar2, 2058660585);
                    x0.o oVarM2 = androidx.compose.foundation.layout.c.m(lVar, 48, 26);
                    oVar2.W(-1633490746);
                    if ((i14 & 14) == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zD = z11 | oVar2.d(f10);
                    objM2 = oVar2.M();
                    if (zD || objM2 == o0Var) {
                        objM2 = new q(z2, f10, 0);
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    sj.a(oVarM2, (kg.c) objM2, oVar2, 6);
                    l.c.w(oVar2, false, true, false, false);
                    kVar3 = kVar2;
                    l6Var3 = l6Var2;
                } else {
                    oVar2.Q();
                    l6Var3 = l6Var;
                    kVar3 = kVar;
                }
                oVar4 = oVar3;
                z12 = z10;
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new ef.o0(z2, cVar, oVar4, z12, l6Var3, kVar3, i4, i10, 4);
                }
            }
            i11 |= 24576;
            z10 = z8;
            i14 = i11 | 1572864;
            if ((532627 & i14) == 532626) {
                oVar2.S();
                i15 = i4 & 1;
                lVar = x0.l.f35300a;
                o0Var = l0.k.f26310a;
                if (i15 != 0) {
                    if (i17 != 0) {
                        oVar3 = lVar;
                    }
                    if (i12 != 0) {
                        z10 = true;
                    }
                    if ((i10 & 32) != 0) {
                        oVar2.W(435552781);
                        i1Var = (j0.i1) oVar2.l(k1.f24278a);
                        l6Var2 = i1Var.X;
                        j = i1Var.f24215p;
                        if (l6Var2 == null) {
                            long jC3 = k1.c(i1Var, 10);
                            long jC4 = k1.c(i1Var, 26);
                            long j11 = d1.u.f19348f;
                            l6 l6Var5 = new l6(jC3, jC4, j11, k1.c(i1Var, 11), k1.c(i1Var, 24), k1.c(i1Var, 44), k1.c(i1Var, 24), k1.c(i1Var, 44), d1.h0.l(d1.u.c(1.0f, k1.c(i1Var, 35)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), j11, d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 44)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 44)), j));
                            i1Var.X = l6Var5;
                            l6Var2 = l6Var5;
                        }
                        oVar2.s(false);
                        i14 &= -458753;
                    } else {
                        lVar = lVar;
                        l6Var2 = l6Var;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    o0Var = o0Var;
                    if (objM == o0Var) {
                        objM = s.f0.v(oVar2);
                    }
                    kVar2 = (w.k) objM;
                    oVar2.s(false);
                } else {
                    if (i17 != 0) {
                        oVar3 = lVar;
                    }
                    if (i12 != 0) {
                        z10 = true;
                    }
                    if ((i10 & 32) != 0) {
                        oVar2.W(435552781);
                        i1Var = (j0.i1) oVar2.l(k1.f24278a);
                        l6Var2 = i1Var.X;
                        j = i1Var.f24215p;
                        if (l6Var2 == null) {
                            long jC5 = k1.c(i1Var, 10);
                            long jC6 = k1.c(i1Var, 26);
                            long j12 = d1.u.f19348f;
                            l6 l6Var6 = new l6(jC5, jC6, j12, k1.c(i1Var, 11), k1.c(i1Var, 24), k1.c(i1Var, 44), k1.c(i1Var, 24), k1.c(i1Var, 44), d1.h0.l(d1.u.c(1.0f, k1.c(i1Var, 35)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), j12, d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 44)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 44)), j));
                            i1Var.X = l6Var6;
                            l6Var2 = l6Var6;
                        }
                        oVar2.s(false);
                        i14 &= -458753;
                    } else {
                        lVar = lVar;
                        l6Var2 = l6Var;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    o0Var = o0Var;
                    if (objM == o0Var) {
                        objM = s.f0.v(oVar2);
                    }
                    kVar2 = (w.k) objM;
                    oVar2.s(false);
                }
                oVar2.t();
                if (z10) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.4f;
                }
                if (cVar != null) {
                    oVarV = cf.f0.v(z2, kVar2, z10, new y1.g(2), cVar);
                } else {
                    oVarV = lVar;
                }
                x0.o oVarM3 = androidx.compose.foundation.layout.c.m(oVar3.j(oVarV), 52, 32);
                x0.g gVar2 = x0.b.f35287d;
                oVar2.W(733328855);
                q1.h0 h0VarC2 = x.n.c(gVar2, false, oVar2);
                oVar2.W(-1323940314);
                i16 = oVar2.P;
                e1 e1VarO2 = oVar2.o();
                s1.k.f31854y.getClass();
                aVar = s1.j.f31843b;
                t0.a aVarH2 = v0.h(oVarM3);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(aVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarC2, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO2, s1.j.f31846e, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    l.c.r(i16, oVar2, i16, hVar);
                } else {
                    l.c.r(i16, oVar2, i16, hVar);
                }
                l.c.s(0, aVarH2, new r1(oVar2), oVar2, 2058660585);
                x0.o oVarM4 = androidx.compose.foundation.layout.c.m(lVar, 48, 26);
                oVar2.W(-1633490746);
                if ((i14 & 14) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zD = z11 | oVar2.d(f10);
                objM2 = oVar2.M();
                if (zD) {
                    objM2 = new q(z2, f10, 0);
                    oVar2.i0(objM2);
                } else {
                    objM2 = new q(z2, f10, 0);
                    oVar2.i0(objM2);
                }
                oVar2.s(false);
                sj.a(oVarM4, (kg.c) objM2, oVar2, 6);
                l.c.w(oVar2, false, true, false, false);
                kVar3 = kVar2;
                l6Var3 = l6Var2;
            } else {
                oVar2.S();
                i15 = i4 & 1;
                lVar = x0.l.f35300a;
                o0Var = l0.k.f26310a;
                if (i15 != 0) {
                    if (i17 != 0) {
                        oVar3 = lVar;
                    }
                    if (i12 != 0) {
                        z10 = true;
                    }
                    if ((i10 & 32) != 0) {
                        oVar2.W(435552781);
                        i1Var = (j0.i1) oVar2.l(k1.f24278a);
                        l6Var2 = i1Var.X;
                        j = i1Var.f24215p;
                        if (l6Var2 == null) {
                            long jC7 = k1.c(i1Var, 10);
                            long jC8 = k1.c(i1Var, 26);
                            long j13 = d1.u.f19348f;
                            l6 l6Var7 = new l6(jC7, jC8, j13, k1.c(i1Var, 11), k1.c(i1Var, 24), k1.c(i1Var, 44), k1.c(i1Var, 24), k1.c(i1Var, 44), d1.h0.l(d1.u.c(1.0f, k1.c(i1Var, 35)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), j13, d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 44)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 44)), j));
                            i1Var.X = l6Var7;
                            l6Var2 = l6Var7;
                        }
                        oVar2.s(false);
                        i14 &= -458753;
                    } else {
                        lVar = lVar;
                        l6Var2 = l6Var;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    o0Var = o0Var;
                    if (objM == o0Var) {
                        objM = s.f0.v(oVar2);
                    }
                    kVar2 = (w.k) objM;
                    oVar2.s(false);
                } else {
                    if (i17 != 0) {
                        oVar3 = lVar;
                    }
                    if (i12 != 0) {
                        z10 = true;
                    }
                    if ((i10 & 32) != 0) {
                        oVar2.W(435552781);
                        i1Var = (j0.i1) oVar2.l(k1.f24278a);
                        l6Var2 = i1Var.X;
                        j = i1Var.f24215p;
                        if (l6Var2 == null) {
                            long jC9 = k1.c(i1Var, 10);
                            long jC10 = k1.c(i1Var, 26);
                            long j14 = d1.u.f19348f;
                            l6 l6Var8 = new l6(jC9, jC10, j14, k1.c(i1Var, 11), k1.c(i1Var, 24), k1.c(i1Var, 44), k1.c(i1Var, 24), k1.c(i1Var, 44), d1.h0.l(d1.u.c(1.0f, k1.c(i1Var, 35)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), j14, d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 44)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 44)), j));
                            i1Var.X = l6Var8;
                            l6Var2 = l6Var8;
                        }
                        oVar2.s(false);
                        i14 &= -458753;
                    } else {
                        lVar = lVar;
                        l6Var2 = l6Var;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    o0Var = o0Var;
                    if (objM == o0Var) {
                        objM = s.f0.v(oVar2);
                    }
                    kVar2 = (w.k) objM;
                    oVar2.s(false);
                }
                oVar2.t();
                if (z10) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.4f;
                }
                if (cVar != null) {
                    oVarV = cf.f0.v(z2, kVar2, z10, new y1.g(2), cVar);
                } else {
                    oVarV = lVar;
                }
                x0.o oVarM5 = androidx.compose.foundation.layout.c.m(oVar3.j(oVarV), 52, 32);
                x0.g gVar3 = x0.b.f35287d;
                oVar2.W(733328855);
                q1.h0 h0VarC3 = x.n.c(gVar3, false, oVar2);
                oVar2.W(-1323940314);
                i16 = oVar2.P;
                e1 e1VarO3 = oVar2.o();
                s1.k.f31854y.getClass();
                aVar = s1.j.f31843b;
                t0.a aVarH3 = v0.h(oVarM5);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(aVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarC3, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO3, s1.j.f31846e, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    l.c.r(i16, oVar2, i16, hVar);
                } else {
                    l.c.r(i16, oVar2, i16, hVar);
                }
                l.c.s(0, aVarH3, new r1(oVar2), oVar2, 2058660585);
                x0.o oVarM6 = androidx.compose.foundation.layout.c.m(lVar, 48, 26);
                oVar2.W(-1633490746);
                if ((i14 & 14) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zD = z11 | oVar2.d(f10);
                objM2 = oVar2.M();
                if (zD) {
                    objM2 = new q(z2, f10, 0);
                    oVar2.i0(objM2);
                } else {
                    objM2 = new q(z2, f10, 0);
                    oVar2.i0(objM2);
                }
                oVar2.s(false);
                sj.a(oVarM6, (kg.c) objM2, oVar2, 6);
                l.c.w(oVar2, false, true, false, false);
                kVar3 = kVar2;
                l6Var3 = l6Var2;
            }
            oVar4 = oVar3;
            z12 = z10;
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new ef.o0(z2, cVar, oVar4, z12, l6Var3, kVar3, i4, i10, 4);
            }
        }
        i11 |= 384;
        oVar3 = oVar;
        i12 = i10 & 16;
        if (i12 != 0) {
            if ((i4 & 24576) == 0) {
                z10 = z8;
                if (oVar2.h(z10)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i11 |= i13;
            }
            i14 = i11 | 1572864;
            if ((532627 & i14) == 532626) {
                oVar2.S();
                i15 = i4 & 1;
                lVar = x0.l.f35300a;
                o0Var = l0.k.f26310a;
                if (i15 != 0) {
                    if (i17 != 0) {
                        oVar3 = lVar;
                    }
                    if (i12 != 0) {
                        z10 = true;
                    }
                    if ((i10 & 32) != 0) {
                        oVar2.W(435552781);
                        i1Var = (j0.i1) oVar2.l(k1.f24278a);
                        l6Var2 = i1Var.X;
                        j = i1Var.f24215p;
                        if (l6Var2 == null) {
                            long jC11 = k1.c(i1Var, 10);
                            long jC12 = k1.c(i1Var, 26);
                            long j15 = d1.u.f19348f;
                            l6 l6Var9 = new l6(jC11, jC12, j15, k1.c(i1Var, 11), k1.c(i1Var, 24), k1.c(i1Var, 44), k1.c(i1Var, 24), k1.c(i1Var, 44), d1.h0.l(d1.u.c(1.0f, k1.c(i1Var, 35)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), j15, d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 44)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 44)), j));
                            i1Var.X = l6Var9;
                            l6Var2 = l6Var9;
                        }
                        oVar2.s(false);
                        i14 &= -458753;
                    } else {
                        lVar = lVar;
                        l6Var2 = l6Var;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    o0Var = o0Var;
                    if (objM == o0Var) {
                        objM = s.f0.v(oVar2);
                    }
                    kVar2 = (w.k) objM;
                    oVar2.s(false);
                } else {
                    if (i17 != 0) {
                        oVar3 = lVar;
                    }
                    if (i12 != 0) {
                        z10 = true;
                    }
                    if ((i10 & 32) != 0) {
                        oVar2.W(435552781);
                        i1Var = (j0.i1) oVar2.l(k1.f24278a);
                        l6Var2 = i1Var.X;
                        j = i1Var.f24215p;
                        if (l6Var2 == null) {
                            long jC13 = k1.c(i1Var, 10);
                            long jC14 = k1.c(i1Var, 26);
                            long j16 = d1.u.f19348f;
                            l6 l6Var10 = new l6(jC13, jC14, j16, k1.c(i1Var, 11), k1.c(i1Var, 24), k1.c(i1Var, 44), k1.c(i1Var, 24), k1.c(i1Var, 44), d1.h0.l(d1.u.c(1.0f, k1.c(i1Var, 35)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), j16, d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 44)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 44)), j));
                            i1Var.X = l6Var10;
                            l6Var2 = l6Var10;
                        }
                        oVar2.s(false);
                        i14 &= -458753;
                    } else {
                        lVar = lVar;
                        l6Var2 = l6Var;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    o0Var = o0Var;
                    if (objM == o0Var) {
                        objM = s.f0.v(oVar2);
                    }
                    kVar2 = (w.k) objM;
                    oVar2.s(false);
                }
                oVar2.t();
                if (z10) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.4f;
                }
                if (cVar != null) {
                    oVarV = cf.f0.v(z2, kVar2, z10, new y1.g(2), cVar);
                } else {
                    oVarV = lVar;
                }
                x0.o oVarM7 = androidx.compose.foundation.layout.c.m(oVar3.j(oVarV), 52, 32);
                x0.g gVar4 = x0.b.f35287d;
                oVar2.W(733328855);
                q1.h0 h0VarC4 = x.n.c(gVar4, false, oVar2);
                oVar2.W(-1323940314);
                i16 = oVar2.P;
                e1 e1VarO4 = oVar2.o();
                s1.k.f31854y.getClass();
                aVar = s1.j.f31843b;
                t0.a aVarH4 = v0.h(oVarM7);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(aVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarC4, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO4, s1.j.f31846e, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    l.c.r(i16, oVar2, i16, hVar);
                } else {
                    l.c.r(i16, oVar2, i16, hVar);
                }
                l.c.s(0, aVarH4, new r1(oVar2), oVar2, 2058660585);
                x0.o oVarM8 = androidx.compose.foundation.layout.c.m(lVar, 48, 26);
                oVar2.W(-1633490746);
                if ((i14 & 14) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zD = z11 | oVar2.d(f10);
                objM2 = oVar2.M();
                if (zD) {
                    objM2 = new q(z2, f10, 0);
                    oVar2.i0(objM2);
                } else {
                    objM2 = new q(z2, f10, 0);
                    oVar2.i0(objM2);
                }
                oVar2.s(false);
                sj.a(oVarM8, (kg.c) objM2, oVar2, 6);
                l.c.w(oVar2, false, true, false, false);
                kVar3 = kVar2;
                l6Var3 = l6Var2;
            } else {
                oVar2.S();
                i15 = i4 & 1;
                lVar = x0.l.f35300a;
                o0Var = l0.k.f26310a;
                if (i15 != 0) {
                    if (i17 != 0) {
                        oVar3 = lVar;
                    }
                    if (i12 != 0) {
                        z10 = true;
                    }
                    if ((i10 & 32) != 0) {
                        oVar2.W(435552781);
                        i1Var = (j0.i1) oVar2.l(k1.f24278a);
                        l6Var2 = i1Var.X;
                        j = i1Var.f24215p;
                        if (l6Var2 == null) {
                            long jC15 = k1.c(i1Var, 10);
                            long jC16 = k1.c(i1Var, 26);
                            long j17 = d1.u.f19348f;
                            l6 l6Var11 = new l6(jC15, jC16, j17, k1.c(i1Var, 11), k1.c(i1Var, 24), k1.c(i1Var, 44), k1.c(i1Var, 24), k1.c(i1Var, 44), d1.h0.l(d1.u.c(1.0f, k1.c(i1Var, 35)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), j17, d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 44)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 44)), j));
                            i1Var.X = l6Var11;
                            l6Var2 = l6Var11;
                        }
                        oVar2.s(false);
                        i14 &= -458753;
                    } else {
                        lVar = lVar;
                        l6Var2 = l6Var;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    o0Var = o0Var;
                    if (objM == o0Var) {
                        objM = s.f0.v(oVar2);
                    }
                    kVar2 = (w.k) objM;
                    oVar2.s(false);
                } else {
                    if (i17 != 0) {
                        oVar3 = lVar;
                    }
                    if (i12 != 0) {
                        z10 = true;
                    }
                    if ((i10 & 32) != 0) {
                        oVar2.W(435552781);
                        i1Var = (j0.i1) oVar2.l(k1.f24278a);
                        l6Var2 = i1Var.X;
                        j = i1Var.f24215p;
                        if (l6Var2 == null) {
                            long jC17 = k1.c(i1Var, 10);
                            long jC18 = k1.c(i1Var, 26);
                            long j18 = d1.u.f19348f;
                            l6 l6Var12 = new l6(jC17, jC18, j18, k1.c(i1Var, 11), k1.c(i1Var, 24), k1.c(i1Var, 44), k1.c(i1Var, 24), k1.c(i1Var, 44), d1.h0.l(d1.u.c(1.0f, k1.c(i1Var, 35)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), j18, d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 44)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 44)), j));
                            i1Var.X = l6Var12;
                            l6Var2 = l6Var12;
                        }
                        oVar2.s(false);
                        i14 &= -458753;
                    } else {
                        lVar = lVar;
                        l6Var2 = l6Var;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    o0Var = o0Var;
                    if (objM == o0Var) {
                        objM = s.f0.v(oVar2);
                    }
                    kVar2 = (w.k) objM;
                    oVar2.s(false);
                }
                oVar2.t();
                if (z10) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.4f;
                }
                if (cVar != null) {
                    oVarV = cf.f0.v(z2, kVar2, z10, new y1.g(2), cVar);
                } else {
                    oVarV = lVar;
                }
                x0.o oVarM9 = androidx.compose.foundation.layout.c.m(oVar3.j(oVarV), 52, 32);
                x0.g gVar5 = x0.b.f35287d;
                oVar2.W(733328855);
                q1.h0 h0VarC5 = x.n.c(gVar5, false, oVar2);
                oVar2.W(-1323940314);
                i16 = oVar2.P;
                e1 e1VarO5 = oVar2.o();
                s1.k.f31854y.getClass();
                aVar = s1.j.f31843b;
                t0.a aVarH5 = v0.h(oVarM9);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(aVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarC5, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO5, s1.j.f31846e, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    l.c.r(i16, oVar2, i16, hVar);
                } else {
                    l.c.r(i16, oVar2, i16, hVar);
                }
                l.c.s(0, aVarH5, new r1(oVar2), oVar2, 2058660585);
                x0.o oVarM10 = androidx.compose.foundation.layout.c.m(lVar, 48, 26);
                oVar2.W(-1633490746);
                if ((i14 & 14) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zD = z11 | oVar2.d(f10);
                objM2 = oVar2.M();
                if (zD) {
                    objM2 = new q(z2, f10, 0);
                    oVar2.i0(objM2);
                } else {
                    objM2 = new q(z2, f10, 0);
                    oVar2.i0(objM2);
                }
                oVar2.s(false);
                sj.a(oVarM10, (kg.c) objM2, oVar2, 6);
                l.c.w(oVar2, false, true, false, false);
                kVar3 = kVar2;
                l6Var3 = l6Var2;
            }
            oVar4 = oVar3;
            z12 = z10;
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new ef.o0(z2, cVar, oVar4, z12, l6Var3, kVar3, i4, i10, 4);
            }
        }
        i11 |= 24576;
        z10 = z8;
        i14 = i11 | 1572864;
        if ((532627 & i14) == 532626) {
            oVar2.S();
            i15 = i4 & 1;
            lVar = x0.l.f35300a;
            o0Var = l0.k.f26310a;
            if (i15 != 0) {
                if (i17 != 0) {
                    oVar3 = lVar;
                }
                if (i12 != 0) {
                    z10 = true;
                }
                if ((i10 & 32) != 0) {
                    oVar2.W(435552781);
                    i1Var = (j0.i1) oVar2.l(k1.f24278a);
                    l6Var2 = i1Var.X;
                    j = i1Var.f24215p;
                    if (l6Var2 == null) {
                        long jC19 = k1.c(i1Var, 10);
                        long jC110 = k1.c(i1Var, 26);
                        long j19 = d1.u.f19348f;
                        l6 l6Var13 = new l6(jC19, jC110, j19, k1.c(i1Var, 11), k1.c(i1Var, 24), k1.c(i1Var, 44), k1.c(i1Var, 24), k1.c(i1Var, 44), d1.h0.l(d1.u.c(1.0f, k1.c(i1Var, 35)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), j19, d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 44)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 44)), j));
                        i1Var.X = l6Var13;
                        l6Var2 = l6Var13;
                    }
                    oVar2.s(false);
                    i14 &= -458753;
                } else {
                    lVar = lVar;
                    l6Var2 = l6Var;
                }
                oVar2.W(1849434622);
                objM = oVar2.M();
                o0Var = o0Var;
                if (objM == o0Var) {
                    objM = s.f0.v(oVar2);
                }
                kVar2 = (w.k) objM;
                oVar2.s(false);
            } else {
                if (i17 != 0) {
                    oVar3 = lVar;
                }
                if (i12 != 0) {
                    z10 = true;
                }
                if ((i10 & 32) != 0) {
                    oVar2.W(435552781);
                    i1Var = (j0.i1) oVar2.l(k1.f24278a);
                    l6Var2 = i1Var.X;
                    j = i1Var.f24215p;
                    if (l6Var2 == null) {
                        long jC111 = k1.c(i1Var, 10);
                        long jC112 = k1.c(i1Var, 26);
                        long j110 = d1.u.f19348f;
                        l6 l6Var14 = new l6(jC111, jC112, j110, k1.c(i1Var, 11), k1.c(i1Var, 24), k1.c(i1Var, 44), k1.c(i1Var, 24), k1.c(i1Var, 44), d1.h0.l(d1.u.c(1.0f, k1.c(i1Var, 35)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), j110, d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 44)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 44)), j));
                        i1Var.X = l6Var14;
                        l6Var2 = l6Var14;
                    }
                    oVar2.s(false);
                    i14 &= -458753;
                } else {
                    lVar = lVar;
                    l6Var2 = l6Var;
                }
                oVar2.W(1849434622);
                objM = oVar2.M();
                o0Var = o0Var;
                if (objM == o0Var) {
                    objM = s.f0.v(oVar2);
                }
                kVar2 = (w.k) objM;
                oVar2.s(false);
            }
            oVar2.t();
            if (z10) {
                f10 = 1.0f;
            } else {
                f10 = 0.4f;
            }
            if (cVar != null) {
                oVarV = cf.f0.v(z2, kVar2, z10, new y1.g(2), cVar);
            } else {
                oVarV = lVar;
            }
            x0.o oVarM11 = androidx.compose.foundation.layout.c.m(oVar3.j(oVarV), 52, 32);
            x0.g gVar6 = x0.b.f35287d;
            oVar2.W(733328855);
            q1.h0 h0VarC6 = x.n.c(gVar6, false, oVar2);
            oVar2.W(-1323940314);
            i16 = oVar2.P;
            e1 e1VarO6 = oVar2.o();
            s1.k.f31854y.getClass();
            aVar = s1.j.f31843b;
            t0.a aVarH6 = v0.h(oVarM11);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(aVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarC6, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO6, s1.j.f31846e, oVar2);
            hVar = s1.j.f31848g;
            if (oVar2.O) {
                l.c.r(i16, oVar2, i16, hVar);
            } else {
                l.c.r(i16, oVar2, i16, hVar);
            }
            l.c.s(0, aVarH6, new r1(oVar2), oVar2, 2058660585);
            x0.o oVarM12 = androidx.compose.foundation.layout.c.m(lVar, 48, 26);
            oVar2.W(-1633490746);
            if ((i14 & 14) == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            zD = z11 | oVar2.d(f10);
            objM2 = oVar2.M();
            if (zD) {
                objM2 = new q(z2, f10, 0);
                oVar2.i0(objM2);
            } else {
                objM2 = new q(z2, f10, 0);
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            sj.a(oVarM12, (kg.c) objM2, oVar2, 6);
            l.c.w(oVar2, false, true, false, false);
            kVar3 = kVar2;
            l6Var3 = l6Var2;
        } else {
            oVar2.S();
            i15 = i4 & 1;
            lVar = x0.l.f35300a;
            o0Var = l0.k.f26310a;
            if (i15 != 0) {
                if (i17 != 0) {
                    oVar3 = lVar;
                }
                if (i12 != 0) {
                    z10 = true;
                }
                if ((i10 & 32) != 0) {
                    oVar2.W(435552781);
                    i1Var = (j0.i1) oVar2.l(k1.f24278a);
                    l6Var2 = i1Var.X;
                    j = i1Var.f24215p;
                    if (l6Var2 == null) {
                        long jC113 = k1.c(i1Var, 10);
                        long jC114 = k1.c(i1Var, 26);
                        long j111 = d1.u.f19348f;
                        l6 l6Var15 = new l6(jC113, jC114, j111, k1.c(i1Var, 11), k1.c(i1Var, 24), k1.c(i1Var, 44), k1.c(i1Var, 24), k1.c(i1Var, 44), d1.h0.l(d1.u.c(1.0f, k1.c(i1Var, 35)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), j111, d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 44)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 44)), j));
                        i1Var.X = l6Var15;
                        l6Var2 = l6Var15;
                    }
                    oVar2.s(false);
                    i14 &= -458753;
                } else {
                    lVar = lVar;
                    l6Var2 = l6Var;
                }
                oVar2.W(1849434622);
                objM = oVar2.M();
                o0Var = o0Var;
                if (objM == o0Var) {
                    objM = s.f0.v(oVar2);
                }
                kVar2 = (w.k) objM;
                oVar2.s(false);
            } else {
                if (i17 != 0) {
                    oVar3 = lVar;
                }
                if (i12 != 0) {
                    z10 = true;
                }
                if ((i10 & 32) != 0) {
                    oVar2.W(435552781);
                    i1Var = (j0.i1) oVar2.l(k1.f24278a);
                    l6Var2 = i1Var.X;
                    j = i1Var.f24215p;
                    if (l6Var2 == null) {
                        long jC115 = k1.c(i1Var, 10);
                        long jC116 = k1.c(i1Var, 26);
                        long j112 = d1.u.f19348f;
                        l6 l6Var16 = new l6(jC115, jC116, j112, k1.c(i1Var, 11), k1.c(i1Var, 24), k1.c(i1Var, 44), k1.c(i1Var, 24), k1.c(i1Var, 44), d1.h0.l(d1.u.c(1.0f, k1.c(i1Var, 35)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), j112, d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 44)), j), d1.h0.l(d1.u.c(0.12f, k1.c(i1Var, 18)), j), d1.h0.l(d1.u.c(0.38f, k1.c(i1Var, 44)), j));
                        i1Var.X = l6Var16;
                        l6Var2 = l6Var16;
                    }
                    oVar2.s(false);
                    i14 &= -458753;
                } else {
                    lVar = lVar;
                    l6Var2 = l6Var;
                }
                oVar2.W(1849434622);
                objM = oVar2.M();
                o0Var = o0Var;
                if (objM == o0Var) {
                    objM = s.f0.v(oVar2);
                }
                kVar2 = (w.k) objM;
                oVar2.s(false);
            }
            oVar2.t();
            if (z10) {
                f10 = 1.0f;
            } else {
                f10 = 0.4f;
            }
            if (cVar != null) {
                oVarV = cf.f0.v(z2, kVar2, z10, new y1.g(2), cVar);
            } else {
                oVarV = lVar;
            }
            x0.o oVarM13 = androidx.compose.foundation.layout.c.m(oVar3.j(oVarV), 52, 32);
            x0.g gVar7 = x0.b.f35287d;
            oVar2.W(733328855);
            q1.h0 h0VarC7 = x.n.c(gVar7, false, oVar2);
            oVar2.W(-1323940314);
            i16 = oVar2.P;
            e1 e1VarO7 = oVar2.o();
            s1.k.f31854y.getClass();
            aVar = s1.j.f31843b;
            t0.a aVarH7 = v0.h(oVarM13);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(aVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarC7, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO7, s1.j.f31846e, oVar2);
            hVar = s1.j.f31848g;
            if (oVar2.O) {
                l.c.r(i16, oVar2, i16, hVar);
            } else {
                l.c.r(i16, oVar2, i16, hVar);
            }
            l.c.s(0, aVarH7, new r1(oVar2), oVar2, 2058660585);
            x0.o oVarM14 = androidx.compose.foundation.layout.c.m(lVar, 48, 26);
            oVar2.W(-1633490746);
            if ((i14 & 14) == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            zD = z11 | oVar2.d(f10);
            objM2 = oVar2.M();
            if (zD) {
                objM2 = new q(z2, f10, 0);
                oVar2.i0(objM2);
            } else {
                objM2 = new q(z2, f10, 0);
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            sj.a(oVarM14, (kg.c) objM2, oVar2, 6);
            l.c.w(oVar2, false, true, false, false);
            kVar3 = kVar2;
            l6Var3 = l6Var2;
        }
        oVar4 = oVar3;
        z12 = z10;
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new ef.o0(z2, cVar, oVar4, z12, l6Var3, kVar3, i4, i10, 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x008b  */
    /* JADX WARN: Code duplicated, block: B:49:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:89:0x011c  */
    /* JADX WARN: Code duplicated, block: B:92:0x012e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0159  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    public static final void o(kg.a onClick, x0.o oVar, boolean z2, m0 m0Var, j0.m0 m0Var2, t0 t0Var, w.k kVar, kg.f content, l0.o oVar2, int i4, int i10) {
        int i11;
        boolean z8;
        int i12;
        j0.m0 m0Var3;
        int i13;
        t0 t0Var2;
        int i14;
        x0.o oVar3;
        boolean z10;
        Object objM;
        m0 m0Var4;
        j0.m0 m0Var5;
        t0 t0Var3;
        w.k kVar2;
        boolean z11;
        w.k kVar3;
        x0.o oVar4;
        m0 m0Var6;
        i1 i1VarW;
        int i15;
        kotlin.jvm.internal.m.f(onClick, "onClick");
        kotlin.jvm.internal.m.f(content, "content");
        oVar2.X(1878438373);
        if ((i4 & 6) == 0) {
            i11 = (oVar2.i(onClick) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        int i16 = i10 & 2;
        if (i16 != 0) {
            i11 |= 48;
        } else if ((i4 & 48) == 0) {
            i11 |= oVar2.g(oVar) ? 32 : 16;
        }
        int i17 = i10 & 4;
        if (i17 == 0) {
            if ((i4 & 384) == 0) {
                z8 = z2;
                i11 |= oVar2.h(z8) ? 256 : 128;
            }
            i12 = i11 | 3072;
            if ((i4 & 24576) == 0) {
                if ((i10 & 16) == 0) {
                    m0Var3 = m0Var2;
                    int i18 = oVar2.g(m0Var3) ? 16384 : 8192;
                    i12 |= i18;
                } else {
                    m0Var3 = m0Var2;
                }
                i12 |= i18;
            } else {
                m0Var3 = m0Var2;
            }
            i13 = i12 | 1769472;
            if ((12582912 & i4) == 0) {
                if ((i10 & 128) == 0) {
                    t0Var2 = t0Var;
                    int i19 = oVar2.g(t0Var2) ? 8388608 : 4194304;
                    i13 |= i19;
                } else {
                    t0Var2 = t0Var;
                }
                i13 |= i19;
            } else {
                t0Var2 = t0Var;
            }
            i14 = i13 | 100663296;
            if ((805306368 & i4) == 0) {
                if (oVar2.i(content)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i14 |= i15;
            }
            if ((306783379 & i14) == 306783378 || !oVar2.E()) {
                oVar2.S();
                if ((i4 & 1) != 0 || oVar2.C()) {
                    if (i16 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i17 != 0) {
                        z10 = true;
                    } else {
                        z10 = z8;
                    }
                    if ((i10 & 16) != 0) {
                        u0 u0Var = n0.f24398a;
                        oVar2.W(1880341584);
                        j0.m0 m0VarD = n0.d((j0.i1) oVar2.l(k1.f24278a));
                        oVar2.s(false);
                        i14 &= -57345;
                        m0Var3 = m0VarD;
                    }
                    if ((i10 & 128) != 0) {
                        i14 &= -29360129;
                        t0Var2 = n0.f24399b;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    if (objM == l0.k.f26310a) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    m0Var4 = f28688a;
                    m0Var5 = m0Var3;
                    t0Var3 = t0Var2;
                    kVar2 = (w.k) objM;
                } else {
                    oVar2.Q();
                    if ((i10 & 16) != 0) {
                        i14 &= -57345;
                    }
                    if ((i10 & 128) != 0) {
                        i14 &= -29360129;
                    }
                    oVar3 = oVar;
                    m0Var4 = m0Var;
                    z10 = z8;
                    m0Var5 = m0Var3;
                    t0Var3 = t0Var2;
                    kVar2 = kVar;
                }
                oVar2.t();
                t1.q(onClick, oVar3, z10, q(m0Var4), m0Var5, t0Var3, kVar2, content, oVar2, 2147476478 & i14, 0);
                z11 = z10;
                kVar3 = kVar2;
                oVar4 = oVar3;
                t0Var2 = t0Var3;
                m0Var3 = m0Var5;
                m0Var6 = m0Var4;
            } else {
                oVar2.Q();
                oVar4 = oVar;
                kVar3 = kVar;
                z11 = z8;
                m0Var6 = m0Var;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new x(onClick, oVar4, z11, m0Var6, m0Var3, t0Var2, kVar3, content, i4, i10, 0);
            }
        }
        i11 |= 384;
        z8 = z2;
        i12 = i11 | 3072;
        if ((i4 & 24576) == 0) {
            if ((i10 & 16) == 0) {
                m0Var3 = m0Var2;
                if (oVar2.g(m0Var3)) {
                }
                i12 |= i18;
            } else {
                m0Var3 = m0Var2;
            }
            i12 |= i18;
        } else {
            m0Var3 = m0Var2;
        }
        i13 = i12 | 1769472;
        if ((12582912 & i4) == 0) {
            if ((i10 & 128) == 0) {
                t0Var2 = t0Var;
                if (oVar2.g(t0Var2)) {
                }
                i13 |= i19;
            } else {
                t0Var2 = t0Var;
            }
            i13 |= i19;
        } else {
            t0Var2 = t0Var;
        }
        i14 = i13 | 100663296;
        if ((805306368 & i4) == 0) {
            if (oVar2.i(content)) {
                i15 = 536870912;
            } else {
                i15 = 268435456;
            }
            i14 |= i15;
        }
        if ((306783379 & i14) == 306783378) {
            oVar2.S();
            if ((i4 & 1) != 0) {
                if (i16 != 0) {
                    oVar3 = x0.l.f35300a;
                } else {
                    oVar3 = oVar;
                }
                if (i17 != 0) {
                    z10 = true;
                } else {
                    z10 = z8;
                }
                if ((i10 & 16) != 0) {
                    u0 u0Var2 = n0.f24398a;
                    oVar2.W(1880341584);
                    j0.m0 m0VarD2 = n0.d((j0.i1) oVar2.l(k1.f24278a));
                    oVar2.s(false);
                    i14 &= -57345;
                    m0Var3 = m0VarD2;
                }
                if ((i10 & 128) != 0) {
                    i14 &= -29360129;
                    t0Var2 = n0.f24399b;
                }
                oVar2.W(1849434622);
                objM = oVar2.M();
                if (objM == l0.k.f26310a) {
                    objM = s.f0.v(oVar2);
                }
                oVar2.s(false);
                m0Var4 = f28688a;
                m0Var5 = m0Var3;
                t0Var3 = t0Var2;
                kVar2 = (w.k) objM;
            } else {
                if (i16 != 0) {
                    oVar3 = x0.l.f35300a;
                } else {
                    oVar3 = oVar;
                }
                if (i17 != 0) {
                    z10 = true;
                } else {
                    z10 = z8;
                }
                if ((i10 & 16) != 0) {
                    u0 u0Var3 = n0.f24398a;
                    oVar2.W(1880341584);
                    j0.m0 m0VarD3 = n0.d((j0.i1) oVar2.l(k1.f24278a));
                    oVar2.s(false);
                    i14 &= -57345;
                    m0Var3 = m0VarD3;
                }
                if ((i10 & 128) != 0) {
                    i14 &= -29360129;
                    t0Var2 = n0.f24399b;
                }
                oVar2.W(1849434622);
                objM = oVar2.M();
                if (objM == l0.k.f26310a) {
                    objM = s.f0.v(oVar2);
                }
                oVar2.s(false);
                m0Var4 = f28688a;
                m0Var5 = m0Var3;
                t0Var3 = t0Var2;
                kVar2 = (w.k) objM;
            }
            oVar2.t();
            t1.q(onClick, oVar3, z10, q(m0Var4), m0Var5, t0Var3, kVar2, content, oVar2, 2147476478 & i14, 0);
            z11 = z10;
            kVar3 = kVar2;
            oVar4 = oVar3;
            t0Var2 = t0Var3;
            m0Var3 = m0Var5;
            m0Var6 = m0Var4;
        } else {
            oVar2.S();
            if ((i4 & 1) != 0) {
                if (i16 != 0) {
                    oVar3 = x0.l.f35300a;
                } else {
                    oVar3 = oVar;
                }
                if (i17 != 0) {
                    z10 = true;
                } else {
                    z10 = z8;
                }
                if ((i10 & 16) != 0) {
                    u0 u0Var4 = n0.f24398a;
                    oVar2.W(1880341584);
                    j0.m0 m0VarD4 = n0.d((j0.i1) oVar2.l(k1.f24278a));
                    oVar2.s(false);
                    i14 &= -57345;
                    m0Var3 = m0VarD4;
                }
                if ((i10 & 128) != 0) {
                    i14 &= -29360129;
                    t0Var2 = n0.f24399b;
                }
                oVar2.W(1849434622);
                objM = oVar2.M();
                if (objM == l0.k.f26310a) {
                    objM = s.f0.v(oVar2);
                }
                oVar2.s(false);
                m0Var4 = f28688a;
                m0Var5 = m0Var3;
                t0Var3 = t0Var2;
                kVar2 = (w.k) objM;
            } else {
                if (i16 != 0) {
                    oVar3 = x0.l.f35300a;
                } else {
                    oVar3 = oVar;
                }
                if (i17 != 0) {
                    z10 = true;
                } else {
                    z10 = z8;
                }
                if ((i10 & 16) != 0) {
                    u0 u0Var5 = n0.f24398a;
                    oVar2.W(1880341584);
                    j0.m0 m0VarD5 = n0.d((j0.i1) oVar2.l(k1.f24278a));
                    oVar2.s(false);
                    i14 &= -57345;
                    m0Var3 = m0VarD5;
                }
                if ((i10 & 128) != 0) {
                    i14 &= -29360129;
                    t0Var2 = n0.f24399b;
                }
                oVar2.W(1849434622);
                objM = oVar2.M();
                if (objM == l0.k.f26310a) {
                    objM = s.f0.v(oVar2);
                }
                oVar2.s(false);
                m0Var4 = f28688a;
                m0Var5 = m0Var3;
                t0Var3 = t0Var2;
                kVar2 = (w.k) objM;
            }
            oVar2.t();
            t1.q(onClick, oVar3, z10, q(m0Var4), m0Var5, t0Var3, kVar2, content, oVar2, 2147476478 & i14, 0);
            z11 = z10;
            kVar3 = kVar2;
            oVar4 = oVar3;
            t0Var2 = t0Var3;
            m0Var3 = m0Var5;
            m0Var6 = m0Var4;
        }
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new x(onClick, oVar4, z11, m0Var6, m0Var3, t0Var2, kVar3, content, i4, i10, 0);
        }
    }

    public static final void p(f1.d dVar, kg.e eVar) {
        float fB = c1.f.b(dVar.f()) * 1.6f;
        float fB2 = c1.f.b(dVar.f()) * 0.4f;
        float f10 = fB + fB2;
        int iD = (int) ((c1.f.d(dVar.f()) + fB2) / f10);
        if (iD < 1) {
            iD = 1;
        }
        float fD = (c1.f.d(dVar.f()) - (((iD - 1) * fB2) + (iD * fB))) / 2;
        for (int i4 = 0; i4 < iD; i4++) {
            f1.d.s(dVar, ((d1.u) eVar.invoke(Integer.valueOf(i4), Integer.valueOf(iD))).f19351a, d9.a.a((i4 * f10) + fD, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), a2.a(fB, c1.f.b(dVar.f())), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
        }
    }

    public static final m0 q(m0 m0Var) {
        return ((m0Var instanceof g0) || m0Var == d1.h0.f19312a) ? m0Var : f28688a;
    }
}
