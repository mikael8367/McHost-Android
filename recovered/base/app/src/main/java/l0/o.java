package l0;

import android.os.Trace;
import android.util.SparseArray;
import com.google.android.gms.internal.ads.lc;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o {
    public int A;
    public boolean B;
    public boolean E;
    public s1 F;
    public t1 G;
    public w1 H;
    public boolean I;
    public e1 J;
    public xc.c K;
    public final m0.a L;
    public c M;
    public m0.b N;
    public boolean O;
    public int P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k9.e f26364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f26365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t1 f26366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f26367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final xc.c f26368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final xc.c f26369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t f26370g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d1 f26372i;
    public int j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f26374l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f26376n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public q.l f26377o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f26378p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f26379q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public xc.c f26383u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f26384v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f26386x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f26388z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h1.g f26371h = new h1.g(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final lc f26373k = new lc();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final lc f26375m = new lc();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList f26380r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final lc f26381s = new lc();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public e1 f26382t = t0.d.f32500d;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final lc f26385w = new lc();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f26387y = -1;
    public final n C = new n(this, 0);
    public final h1.g D = new h1.g(1);

    public o(k9.e eVar, r rVar, t1 t1Var, HashSet hashSet, xc.c cVar, xc.c cVar2, t tVar) {
        this.f26364a = eVar;
        this.f26365b = rVar;
        this.f26366c = t1Var;
        this.f26367d = hashSet;
        this.f26368e = cVar;
        this.f26369f = cVar2;
        this.f26370g = tVar;
        s1 s1VarD = t1Var.d();
        s1VarD.c();
        this.F = s1VarD;
        t1 t1Var2 = new t1();
        this.G = t1Var2;
        w1 w1VarE = t1Var2.e();
        w1VarE.e();
        this.H = w1VarE;
        this.L = new m0.a(this, cVar);
        s1 s1VarD2 = this.G.d();
        try {
            c cVarA = s1VarD2.a(0);
            s1VarD2.c();
            this.M = cVarA;
            this.N = new m0.b();
        } catch (Throwable th2) {
            s1VarD2.c();
            throw th2;
        }
    }

    public static final int N(o oVar, int i4, boolean z2, int i10) {
        s1 s1Var = oVar.F;
        m0.a aVar = oVar.L;
        int[] iArr = s1Var.f26412b;
        int i11 = i4 * 5;
        if ((iArr[i11 + 1] & 134217728) != 0) {
            int i12 = iArr[i11];
            Object objJ = s1Var.j(iArr, i4);
            if (i12 == 206 && kotlin.jvm.internal.m.a(objJ, p.f26399e)) {
                Object objG = s1Var.g(i4, 0);
                l lVar = objG instanceof l ? (l) objG : null;
                if (lVar != null) {
                    for (o oVar2 : lVar.f26321a.f26335e) {
                        m0.a aVar2 = oVar2.L;
                        t1 t1Var = oVar2.f26366c;
                        if (t1Var.f26429b > 0 && p.k(t1Var.f26428a, 0)) {
                            xc.c cVar = new xc.c(27);
                            oVar2.K = cVar;
                            s1 s1VarD = t1Var.d();
                            try {
                                oVar2.F = s1VarD;
                                xc.c cVar2 = aVar2.f28022b;
                                try {
                                    aVar2.f28022b = cVar;
                                    N(oVar2, 0, false, 0);
                                    aVar2.c();
                                    aVar2.b();
                                    if (aVar2.f28023c) {
                                        ((m0.a0) aVar2.f28022b.f35910b).g(m0.u.f28063c);
                                        if (aVar2.f28023c) {
                                            aVar2.d(false);
                                            aVar2.d(false);
                                            ((m0.a0) aVar2.f28022b.f35910b).g(m0.g.f28046c);
                                            aVar2.f28023c = false;
                                        }
                                    }
                                    aVar2.f28022b = cVar2;
                                    s1VarD.c();
                                } catch (Throwable th2) {
                                    aVar2.f28022b = cVar2;
                                    throw th2;
                                }
                            } catch (Throwable th3) {
                                s1VarD.c();
                                throw th3;
                            }
                        }
                        oVar.f26365b.k(oVar2.f26370g);
                    }
                }
                return p.r(iArr, i4);
            }
            if (!p.p(iArr, i4)) {
                return p.r(iArr, i4);
            }
        } else if (p.k(iArr, i4)) {
            int i13 = iArr[i11 + 3] + i4;
            int iN = 0;
            for (int i14 = i4 + 1; i14 < i13; i14 += iArr[(i14 * 5) + 3]) {
                boolean zP = p.p(iArr, i14);
                if (zP) {
                    aVar.c();
                    aVar.f28028h.f22978a.add(s1Var.i(i14));
                }
                iN += N(oVar, i14, zP || z2, zP ? 0 : i10 + iN);
                if (zP) {
                    aVar.c();
                    aVar.a();
                }
            }
            if (!p.p(iArr, i4)) {
                return iN;
            }
        } else if (!p.p(iArr, i4)) {
            return p.r(iArr, i4);
        }
        return 1;
    }

    public final e1 A() {
        return o();
    }

    public final i1 B() {
        if (this.f26388z != 0) {
            return null;
        }
        h1.g gVar = this.D;
        if (gVar.f22978a.isEmpty()) {
            return null;
        }
        return (i1) l.c.d(1, gVar.f22978a);
    }

    public final boolean C() {
        if (!E() || this.f26384v) {
            return true;
        }
        i1 i1VarB = B();
        return (i1VarB == null || (i1VarB.f26293a & 4) == 0) ? false : true;
    }

    public final boolean D() {
        return this.O;
    }

    public final boolean E() {
        i1 i1VarB;
        return (this.O || this.f26386x || this.f26384v || (i1VarB = B()) == null || (i1VarB.f26293a & 8) != 0) ? false : true;
    }

    public final void F(ArrayList arrayList) {
        xc.c cVar = this.f26369f;
        m0.a aVar = this.L;
        xc.c cVar2 = aVar.f28022b;
        try {
            aVar.f28022b = cVar;
            ((m0.a0) cVar.f35910b).g(m0.s.f28061c);
            if (arrayList.size() <= 0) {
                ((m0.a0) aVar.f28022b.f35910b).g(m0.h.f28047c);
                aVar.f28026f = 0;
                aVar.f28022b = cVar2;
            } else {
                vf.g gVar = (vf.g) arrayList.get(0);
                s0 s0Var = (s0) gVar.f34445a;
                s0Var.getClass();
                throw null;
            }
        } catch (Throwable th2) {
            aVar.f28022b = cVar2;
            throw th2;
        }
    }

    public final Object G() {
        if (!this.O) {
            Object objH = this.F.h();
            if (!this.f26386x || (objH instanceof l)) {
                return objH;
            }
        } else if (this.f26379q) {
            p.z("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        return k.f26310a;
    }

    public final boolean H(com.google.android.gms.common.api.internal.j0 j0Var) {
        m0.a0 a0Var = (m0.a0) this.f26368e.f35910b;
        if (!a0Var.d()) {
            p.z("Expected applyChanges() to have been called");
            throw null;
        }
        if (j0Var.f6013b <= 0 && this.f26380r.isEmpty()) {
            return false;
        }
        q(j0Var, null);
        return a0Var.e();
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0203  */
    /* JADX WARN: Code duplicated, block: B:108:0x020c  */
    /* JADX WARN: Code duplicated, block: B:10:0x0038  */
    /* JADX WARN: Code duplicated, block: B:111:0x0217  */
    /* JADX WARN: Code duplicated, block: B:130:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x011f A[EDGE_INSN: B:138:0x011f->B:66:0x011f BREAK  A[LOOP:4: B:51:0x00d3->B:68:0x0123], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0123 A[LOOP:4: B:51:0x00d3->B:68:0x0123, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x0186  */
    /* JADX WARN: Code duplicated, block: B:83:0x0188  */
    /* JADX WARN: Code duplicated, block: B:86:0x018d  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:87:0x019b
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void I() {
        /*
            Method dump skipped, instruction units count: 623
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l0.o.I():void");
    }

    public final void J() {
        N(this, this.F.f26417g, false, 0);
        m0.a aVar = this.L;
        aVar.c();
        aVar.d(false);
        lc lcVar = aVar.f28024d;
        o oVar = aVar.f28021a;
        s1 s1Var = oVar.F;
        if (s1Var.f26413c > 0) {
            int i4 = s1Var.f26419i;
            int i10 = lcVar.f10087b;
            if ((i10 > 0 ? lcVar.f10086a[i10 - 1] : -2) != i4) {
                if (!aVar.f28023c && aVar.f28025e) {
                    aVar.d(false);
                    ((m0.a0) aVar.f28022b.f35910b).g(m0.j.f28049c);
                    aVar.f28023c = true;
                }
                if (i4 > 0) {
                    c cVarA = s1Var.a(i4);
                    lcVar.b(i4);
                    aVar.d(false);
                    m0.a0 a0Var = (m0.a0) aVar.f28022b.f35910b;
                    m0.i iVar = m0.i.f28048c;
                    int i11 = iVar.f28069b;
                    a0Var.h(iVar);
                    a.a.l(a0Var, 0, cVarA);
                    int i12 = a0Var.f28038g;
                    int i13 = iVar.f28068a;
                    if (i12 != m0.a0.a(a0Var, i13) || a0Var.f28039h != m0.a0.a(a0Var, i11)) {
                        StringBuilder sb2 = new StringBuilder();
                        int i14 = 0;
                        for (int i15 = 0; i15 < i13; i15++) {
                            if (((1 << i15) & a0Var.f28038g) != 0) {
                                if (i14 > 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(iVar.b(i15));
                                i14++;
                            }
                        }
                        String string = sb2.toString();
                        StringBuilder sbP = l.c.p(string, "StringBuilder().apply(builderAction).toString()");
                        int i16 = 0;
                        for (int i17 = 0; i17 < i11; i17++) {
                            if (((1 << i17) & a0Var.f28039h) != 0) {
                                if (i14 > 0) {
                                    sbP.append(", ");
                                }
                                sbP.append(iVar.c(i17));
                                i16++;
                            }
                        }
                        String string2 = sbP.toString();
                        kotlin.jvm.internal.m.e(string2, "StringBuilder().apply(builderAction).toString()");
                        StringBuilder sb3 = new StringBuilder("Error while pushing ");
                        sb3.append(iVar);
                        sb3.append(". Not all arguments were provided. Missing ");
                        l.c.u(sb3, i14, " int arguments (", string, ") and ");
                        throw new IllegalStateException(l.c.l(sb3, i16, " object arguments (", string2, ").").toString());
                    }
                    aVar.f28023c = true;
                }
            }
        }
        ((m0.a0) aVar.f28022b.f35910b).g(m0.q.f28059c);
        int i18 = aVar.f28026f;
        s1 s1Var2 = oVar.F;
        aVar.f28026f = s1Var2.f26412b[(s1Var2.f26417g * 5) + 3] + i18;
    }

    public final void K(e1 e1Var) {
        xc.c cVar = this.f26383u;
        if (cVar == null) {
            cVar = new xc.c(28);
            this.f26383u = cVar;
        }
        ((SparseArray) cVar.f35910b).put(this.F.f26417g, e1Var);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022  */
    public final void L(int i4, int i10, int i11) {
        s1 s1Var = this.F;
        if (i4 == i10) {
            i11 = i4;
        } else if (i4 != i11 && i10 != i11) {
            int[] iArr = s1Var.f26412b;
            int[] iArr2 = s1Var.f26412b;
            int i12 = iArr[(i4 * 5) + 2];
            if (i12 == i10) {
                i11 = i10;
            } else {
                int i13 = iArr[(i10 * 5) + 2];
                if (i13 == i4) {
                    i11 = i4;
                } else if (i12 == i13) {
                    i11 = i12;
                } else {
                    int iS = i4;
                    int i14 = 0;
                    while (iS > 0 && iS != i11) {
                        iS = p.s(iArr2, iS);
                        i14++;
                    }
                    int iS2 = i10;
                    int i15 = 0;
                    while (iS2 > 0 && iS2 != i11) {
                        iS2 = p.s(iArr2, iS2);
                        i15++;
                    }
                    int i16 = i14 - i15;
                    int i17 = i4;
                    for (int i18 = 0; i18 < i16; i18++) {
                        i17 = iArr[(i17 * 5) + 2];
                    }
                    int i19 = i15 - i14;
                    int i20 = i10;
                    for (int i21 = 0; i21 < i19; i21++) {
                        i20 = iArr[(i20 * 5) + 2];
                    }
                    i11 = i17;
                    for (int i22 = i20; i11 != i22; i22 = iArr[(i22 * 5) + 2]) {
                        i11 = iArr[(i11 * 5) + 2];
                    }
                }
            }
        }
        while (i4 > 0 && i4 != i11) {
            if (p.p(s1Var.f26412b, i4)) {
                this.L.a();
            }
            i4 = s1Var.f26412b[(i4 * 5) + 2];
        }
        r(i10, i11);
    }

    public final Object M() {
        if (!this.O) {
            Object objH = this.F.h();
            if (!this.f26386x || (objH instanceof l)) {
                return objH instanceof o1 ? ((o1) objH).f26394a : objH;
            }
        } else if (this.f26379q) {
            p.z("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        return k.f26310a;
    }

    public final void O() {
        if (this.f26380r.isEmpty()) {
            this.f26374l = this.F.l() + this.f26374l;
            return;
        }
        s1 s1Var = this.F;
        int iF = s1Var.f();
        int[] iArr = s1Var.f26412b;
        int i4 = s1Var.f26417g;
        Object objJ = i4 < s1Var.f26418h ? s1Var.j(iArr, i4) : null;
        Object objE = s1Var.e();
        c0(iF, objJ, objE);
        V(null, p.p(iArr, s1Var.f26417g));
        I();
        s1Var.d();
        d0(iF, objJ, objE);
    }

    public final void P() {
        s1 s1Var = this.F;
        int i4 = s1Var.f26419i;
        this.f26374l = i4 >= 0 ? p.r(s1Var.f26412b, i4) : 0;
        this.F.m();
    }

    public final void Q() {
        if (this.f26374l != 0) {
            p.z("No nodes can be emitted before calling skipAndEndGroup");
            throw null;
        }
        i1 i1VarB = B();
        if (i1VarB != null) {
            i1VarB.f26293a |= 16;
        }
        if (this.f26380r.isEmpty()) {
            P();
        } else {
            I();
        }
    }

    /* JADX WARN: Code duplicated, block: B:140:0x02bd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23, types: [int] */
    /* JADX WARN: Type inference failed for: r3v26 */
    public final void R(Object obj, int i4, int i10, Object obj2) {
        boolean z2;
        boolean z8;
        d1 d1Var;
        Object objL0;
        o oVar = this;
        Object obj3 = obj;
        if (oVar.f26379q) {
            p.z("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        oVar.c0(i4, obj3, obj2);
        boolean z10 = true;
        boolean z11 = i10 != 0;
        boolean z12 = oVar.O;
        Object obj4 = k.f26310a;
        if (z12) {
            oVar.F.j++;
            w1 w1Var = oVar.H;
            int i11 = w1Var.f26464r;
            if (z11) {
                w1Var.E(i4, obj4, obj4, true);
            } else if (obj2 != null) {
                if (obj3 != null) {
                    obj4 = obj3;
                }
                w1Var.E(i4, obj4, obj2, false);
            } else {
                if (obj3 == null) {
                    obj3 = obj4;
                }
                w1Var.E(i4, obj3, obj4, false);
            }
            d1 d1Var2 = oVar.f26372i;
            if (d1Var2 != null) {
                int i12 = (-2) - i11;
                k0 k0Var = new k0(-1, i4, i12, -1);
                d1Var2.f26250e.put(Integer.valueOf(i12), new f0(-1, oVar.j - d1Var2.f26247b, 0));
                d1Var2.f26249d.add(k0Var);
            }
            oVar.z(z11, null);
            return;
        }
        boolean z13 = i10 == 1 && oVar.f26386x;
        if (oVar.f26372i == null) {
            int iF = oVar.F.f();
            if (!z13 && iF == i4) {
                s1 s1Var = oVar.F;
                int i13 = s1Var.f26417g;
                if (kotlin.jvm.internal.m.a(obj3, i13 < s1Var.f26418h ? s1Var.j(s1Var.f26412b, i13) : null)) {
                    oVar.V(obj2, z11);
                    z2 = z13;
                    z8 = true;
                }
            }
            s1 s1Var2 = oVar.F;
            int[] iArr = s1Var2.f26412b;
            ArrayList arrayList = new ArrayList();
            if (s1Var2.j <= 0) {
                int i14 = s1Var2.f26417g;
                while (i14 < s1Var2.f26418h) {
                    int i15 = i14 * 5;
                    boolean z14 = z10;
                    arrayList.add(new k0(s1Var2.j(iArr, i14), iArr[i15], i14, p.p(iArr, i14) ? z14 : p.r(iArr, i14)));
                    i14 += iArr[i15 + 3];
                    z13 = z13;
                    z10 = z14;
                }
            }
            z2 = z13;
            z8 = z10;
            oVar.f26372i = new d1(oVar.j, arrayList);
        } else {
            z2 = z13;
            z8 = true;
        }
        d1 d1Var3 = oVar.f26372i;
        if (d1Var3 != null) {
            ArrayList arrayList2 = d1Var3.f26249d;
            HashMap map = d1Var3.f26250e;
            int i16 = d1Var3.f26247b;
            Object j0Var = obj3 != null ? new j0(Integer.valueOf(i4), obj3) : Integer.valueOf(i4);
            HashMap map2 = (HashMap) d1Var3.f26251f.getValue();
            LinkedHashSet linkedHashSet = (LinkedHashSet) map2.get(j0Var);
            if (linkedHashSet == null || (objL0 = wf.m.l0(linkedHashSet)) == null) {
                objL0 = null;
            } else {
                LinkedHashSet linkedHashSet2 = (LinkedHashSet) map2.get(j0Var);
                if (linkedHashSet2 != null) {
                    linkedHashSet2.remove(objL0);
                    if (linkedHashSet2.isEmpty()) {
                        map2.remove(j0Var);
                    }
                }
            }
            k0 k0Var2 = (k0) objL0;
            if (z2 || k0Var2 == null) {
                z11 = z11;
                oVar.F.j++;
                oVar.O = true;
                oVar.J = null;
                if (oVar.H.f26467u) {
                    w1 w1VarE = oVar.G.e();
                    oVar.H = w1VarE;
                    w1VarE.B();
                    oVar.I = false;
                    oVar.J = null;
                }
                oVar.H.d();
                w1 w1Var2 = oVar.H;
                int i17 = w1Var2.f26464r;
                if (z11) {
                    w1Var2.E(i4, obj4, obj4, true);
                } else if (obj2 != null) {
                    if (obj3 != null) {
                        obj4 = obj3;
                    }
                    w1Var2.E(i4, obj4, obj2, false);
                } else {
                    if (obj3 == null) {
                        obj3 = obj4;
                    }
                    w1Var2.E(i4, obj3, obj4, false);
                }
                oVar.M = oVar.H.b(i17);
                int i18 = (-2) - i17;
                k0 k0Var3 = new k0(-1, i4, i18, -1);
                map.put(Integer.valueOf(i18), new f0(-1, oVar.j - i16, 0));
                arrayList2.add(k0Var3);
                d1Var = new d1(z11 ? 0 : oVar.j, new ArrayList());
            } else {
                int i19 = k0Var2.f26313c;
                arrayList2.add(k0Var2);
                oVar.j = d1Var3.a(k0Var2) + i16;
                f0 f0Var = (f0) map.get(Integer.valueOf(i19));
                int i20 = f0Var != null ? f0Var.f26267a : -1;
                int i21 = d1Var3.f26248c;
                int i22 = i20 - i21;
                if (i20 > i21) {
                    for (f0 f0Var2 : map.values()) {
                        int i23 = f0Var2.f26267a;
                        if (i23 == i20) {
                            f0Var2.f26267a = i21;
                        } else if (i21 <= i23 && i23 < i20) {
                            f0Var2.f26267a = i23 + 1;
                        }
                    }
                } else if (i21 > i20) {
                    for (f0 f0Var3 : map.values()) {
                        int i24 = f0Var3.f26267a;
                        if (i24 == i20) {
                            f0Var3.f26267a = i21;
                        } else if (i20 + 1 <= i24 && i24 < i21) {
                            f0Var3.f26267a = i24 - 1;
                        }
                    }
                }
                m0.a aVar = oVar.L;
                int i25 = aVar.f28026f;
                o oVar2 = aVar.f28021a;
                aVar.f28026f = (i19 - oVar2.F.f26417g) + i25;
                oVar.F.k(i19);
                if (i22 > 0) {
                    aVar.d(false);
                    lc lcVar = aVar.f28024d;
                    s1 s1Var3 = oVar2.F;
                    if (s1Var3.f26413c > 0) {
                        int i26 = s1Var3.f26419i;
                        int i27 = lcVar.f10087b;
                        if ((i27 > 0 ? lcVar.f10086a[i27 - 1] : -2) != i26) {
                            if (!aVar.f28023c && aVar.f28025e) {
                                aVar.d(false);
                                ((m0.a0) aVar.f28022b.f35910b).g(m0.j.f28049c);
                                aVar.f28023c = z8;
                            }
                            if (i26 > 0) {
                                c cVarA = s1Var3.a(i26);
                                lcVar.b(i26);
                                aVar.d(false);
                                m0.a0 a0Var = (m0.a0) aVar.f28022b.f35910b;
                                m0.i iVar = m0.i.f28048c;
                                int i28 = iVar.f28069b;
                                a0Var.h(iVar);
                                a.a.l(a0Var, 0, cVarA);
                                int i29 = a0Var.f28038g;
                                int i30 = iVar.f28068a;
                                if (i29 != m0.a0.a(a0Var, i30) || a0Var.f28039h != m0.a0.a(a0Var, i28)) {
                                    int i31 = 1;
                                    StringBuilder sb2 = new StringBuilder();
                                    int i32 = 0;
                                    int i33 = 0;
                                    while (i32 < i30) {
                                        if (((i31 << i32) & a0Var.f28038g) != 0) {
                                            if (i33 > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(iVar.b(i32));
                                            i33++;
                                        }
                                        i32++;
                                        i31 = 1;
                                    }
                                    String string = sb2.toString();
                                    StringBuilder sbP = l.c.p(string, "StringBuilder().apply(builderAction).toString()");
                                    int i34 = 0;
                                    int i35 = 0;
                                    while (i34 < i28) {
                                        int i36 = i28;
                                        if (((1 << i34) & a0Var.f28039h) != 0) {
                                            if (i33 > 0) {
                                                sbP.append(", ");
                                            }
                                            sbP.append(iVar.c(i34));
                                            i35++;
                                        }
                                        i34++;
                                        i28 = i36;
                                    }
                                    String string2 = sbP.toString();
                                    kotlin.jvm.internal.m.e(string2, "StringBuilder().apply(builderAction).toString()");
                                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                                    sb3.append(iVar);
                                    sb3.append(". Not all arguments were provided. Missing ");
                                    l.c.u(sb3, i33, " int arguments (", string, ") and ");
                                    throw new IllegalStateException(l.c.l(sb3, i35, " object arguments (", string2, ").").toString());
                                }
                                aVar.f28023c = true;
                            }
                        }
                    }
                    m0.a0 a0Var2 = (m0.a0) aVar.f28022b.f35910b;
                    m0.n nVar = m0.n.f28056c;
                    int i37 = nVar.f28069b;
                    a0Var2.h(nVar);
                    a.a.k(a0Var2, 0, i22);
                    int i38 = a0Var2.f28038g;
                    int i39 = nVar.f28068a;
                    if (i38 != m0.a0.a(a0Var2, i39) || a0Var2.f28039h != m0.a0.a(a0Var2, i37)) {
                        StringBuilder sb4 = new StringBuilder();
                        int i40 = 0;
                        int i41 = 0;
                        while (i40 < i39) {
                            int i42 = i39;
                            if ((a0Var2.f28038g & (1 << i40)) != 0) {
                                if (i41 > 0) {
                                    sb4.append(", ");
                                }
                                sb4.append(nVar.b(i40));
                                i41++;
                            }
                            i40++;
                            i39 = i42;
                        }
                        String string3 = sb4.toString();
                        StringBuilder sbP2 = l.c.p(string3, "StringBuilder().apply(builderAction).toString()");
                        int i43 = 0;
                        int i44 = 0;
                        while (i43 < i37) {
                            int i45 = i37;
                            if (((1 << i43) & a0Var2.f28039h) != 0) {
                                if (i41 > 0) {
                                    sbP2.append(", ");
                                }
                                sbP2.append(nVar.c(i43));
                                i44++;
                            }
                            i43++;
                            i37 = i45;
                        }
                        String string4 = sbP2.toString();
                        kotlin.jvm.internal.m.e(string4, "StringBuilder().apply(builderAction).toString()");
                        StringBuilder sb5 = new StringBuilder("Error while pushing ");
                        sb5.append(nVar);
                        sb5.append(". Not all arguments were provided. Missing ");
                        l.c.u(sb5, i41, " int arguments (", string3, ") and ");
                        throw new IllegalStateException(l.c.l(sb5, i44, " object arguments (", string4, ").").toString());
                    }
                }
                oVar = this;
                oVar.V(obj2, z11);
            }
            oVar.z(z11, d1Var);
        }
        z11 = z11;
        d1Var = null;
        oVar.z(z11, d1Var);
    }

    public final void S() {
        R(null, -127, 0, null);
    }

    public final void T(int i4, u0 u0Var) {
        R(u0Var, i4, 0, null);
    }

    public final void U(int i4, Object obj) {
        R(obj, i4, 0, null);
    }

    public final void V(Object obj, boolean z2) {
        if (z2) {
            s1 s1Var = this.F;
            if (s1Var.j <= 0) {
                if (!p.p(s1Var.f26412b, s1Var.f26417g)) {
                    throw new IllegalArgumentException("Expected a node group");
                }
                s1Var.n();
                return;
            }
            return;
        }
        if (obj != null && this.F.e() != obj) {
            m0.a aVar = this.L;
            aVar.getClass();
            aVar.d(false);
            m0.a0 a0Var = (m0.a0) aVar.f28022b.f35910b;
            m0.v vVar = m0.v.f28064c;
            int i4 = vVar.f28069b;
            a0Var.h(vVar);
            a.a.l(a0Var, 0, obj);
            int i10 = a0Var.f28038g;
            int i11 = vVar.f28068a;
            if (i10 != m0.a0.a(a0Var, i11) || a0Var.f28039h != m0.a0.a(a0Var, i4)) {
                StringBuilder sb2 = new StringBuilder();
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    if (((1 << i13) & a0Var.f28038g) != 0) {
                        if (i12 > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(vVar.b(i13));
                        i12++;
                    }
                }
                String string = sb2.toString();
                StringBuilder sbP = l.c.p(string, "StringBuilder().apply(builderAction).toString()");
                int i14 = 0;
                for (int i15 = 0; i15 < i4; i15++) {
                    if (((1 << i15) & a0Var.f28039h) != 0) {
                        if (i12 > 0) {
                            sbP.append(", ");
                        }
                        sbP.append(vVar.c(i15));
                        i14++;
                    }
                }
                String string2 = sbP.toString();
                kotlin.jvm.internal.m.e(string2, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb3 = new StringBuilder("Error while pushing ");
                sb3.append(vVar);
                sb3.append(". Not all arguments were provided. Missing ");
                l.c.u(sb3, i12, " int arguments (", string, ") and ");
                throw new IllegalStateException(l.c.l(sb3, i14, " object arguments (", string2, ").").toString());
            }
        }
        this.F.n();
    }

    public final void W(int i4) {
        R(null, i4, 0, null);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    public final o X(int i4) {
        i1 i1Var;
        R(null, i4, 0, null);
        boolean z2 = this.O;
        h1.g gVar = this.D;
        t tVar = this.f26370g;
        if (z2) {
            i1 i1Var2 = new i1(tVar);
            gVar.f22978a.add(i1Var2);
            j0(i1Var2);
            i1Var2.f26297e = this.A;
            i1Var2.f26293a &= -17;
            return this;
        }
        int i10 = this.F.f26419i;
        ArrayList arrayList = this.f26380r;
        int iE = p.E(i10, arrayList);
        i0 i0Var = iE >= 0 ? (i0) arrayList.remove(iE) : null;
        Object objH = this.F.h();
        if (kotlin.jvm.internal.m.a(objH, k.f26310a)) {
            i1Var = new i1(tVar);
            j0(i1Var);
        } else {
            kotlin.jvm.internal.m.d(objH, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
            i1Var = (i1) objH;
        }
        if (i0Var == null) {
            int i11 = i1Var.f26293a;
            boolean z8 = (i11 & 64) != 0;
            if (z8) {
                i1Var.f26293a = i11 & (-65);
            }
            if (z8) {
                i1Var.f26293a |= 8;
            } else {
                i1Var.f26293a &= -9;
            }
        } else {
            i1Var.f26293a |= 8;
        }
        gVar.f22978a.add(i1Var);
        i1Var.f26297e = this.A;
        i1Var.f26293a &= -17;
        return this;
    }

    public final void Y(Object obj) {
        if (!this.O && this.F.f() == 207 && !kotlin.jvm.internal.m.a(this.F.e(), obj) && this.f26387y < 0) {
            this.f26387y = this.F.f26417g;
            this.f26386x = true;
        }
        R(null, 207, 0, obj);
    }

    public final void Z() {
        R(null, 125, 2, null);
        this.f26379q = true;
    }

    public final void a() {
        j();
        this.f26371h.f22978a.clear();
        this.f26373k.f10087b = 0;
        this.f26375m.f10087b = 0;
        this.f26381s.f10087b = 0;
        this.f26385w.f10087b = 0;
        this.f26383u = null;
        s1 s1Var = this.F;
        if (!s1Var.f26416f) {
            s1Var.c();
        }
        w1 w1Var = this.H;
        if (!w1Var.f26467u) {
            w1Var.e();
        }
        m0.b bVar = this.N;
        bVar.f28041b.b();
        bVar.f28040a.b();
        m();
        this.P = 0;
        this.f26388z = 0;
        this.f26379q = false;
        this.O = false;
        this.f26386x = false;
        this.E = false;
        this.f26387y = -1;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a0() {
        t1 t1Var = this.f26366c;
        this.F = t1Var.d();
        R(null, 100, 0, null);
        r rVar = this.f26365b;
        rVar.l();
        this.f26382t = rVar.e();
        this.f26385w.b(this.f26384v ? 1 : 0);
        this.f26384v = g(this.f26382t);
        this.J = null;
        if (!this.f26378p) {
            this.f26378p = rVar.c();
        }
        if (!this.B) {
            this.B = rVar.d();
        }
        Set set = (Set) p.P(this.f26382t, w0.b.f34487a);
        if (set != null) {
            set.add(t1Var);
            rVar.i(set);
        }
        R(null, rVar.f(), 0, null);
    }

    public final void b(Object obj, kg.e eVar) {
        int i4 = 0;
        if (this.O) {
            m0.a0 a0Var = this.N.f28040a;
            m0.w wVar = m0.w.f28065c;
            int i10 = wVar.f28069b;
            a0Var.h(wVar);
            a.a.l(a0Var, 0, obj);
            kotlin.jvm.internal.m.d(eVar, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
            kotlin.jvm.internal.f0.c(2, eVar);
            a.a.l(a0Var, 1, eVar);
            int i11 = a0Var.f28038g;
            int i12 = wVar.f28068a;
            if (i11 == m0.a0.a(a0Var, i12) && a0Var.f28039h == m0.a0.a(a0Var, i10)) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            int i13 = 0;
            while (i13 < i12) {
                int i14 = i12;
                if (((1 << i13) & a0Var.f28038g) != 0) {
                    if (i4 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(wVar.b(i13));
                    i4++;
                }
                i13++;
                i12 = i14;
            }
            String string = sb2.toString();
            StringBuilder sbP = l.c.p(string, "StringBuilder().apply(builderAction).toString()");
            int i15 = 0;
            int i16 = 0;
            while (i16 < i10) {
                int i17 = i10;
                if (((1 << i16) & a0Var.f28039h) != 0) {
                    if (i4 > 0) {
                        sbP.append(", ");
                    }
                    sbP.append(wVar.c(i16));
                    i15++;
                }
                i16++;
                i10 = i17;
            }
            String string2 = sbP.toString();
            kotlin.jvm.internal.m.e(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(wVar);
            sb3.append(". Not all arguments were provided. Missing ");
            l.c.u(sb3, i4, " int arguments (", string, ") and ");
            throw new IllegalStateException(l.c.l(sb3, i15, " object arguments (", string2, ").").toString());
        }
        m0.a aVar = this.L;
        aVar.b();
        m0.a0 a0Var2 = (m0.a0) aVar.f28022b.f35910b;
        m0.w wVar2 = m0.w.f28065c;
        int i18 = wVar2.f28069b;
        a0Var2.h(wVar2);
        int i19 = 0;
        a.a.l(a0Var2, 0, obj);
        kotlin.jvm.internal.m.d(eVar, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        kotlin.jvm.internal.f0.c(2, eVar);
        a.a.l(a0Var2, 1, eVar);
        int i20 = a0Var2.f28038g;
        int i21 = wVar2.f28068a;
        if (i20 == m0.a0.a(a0Var2, i21) && a0Var2.f28039h == m0.a0.a(a0Var2, i18)) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        for (int i22 = 0; i22 < i21; i22++) {
            if (((1 << i22) & a0Var2.f28038g) != 0) {
                if (i19 > 0) {
                    sb4.append(", ");
                }
                sb4.append(wVar2.b(i22));
                i19++;
            }
        }
        String string3 = sb4.toString();
        StringBuilder sbP2 = l.c.p(string3, "StringBuilder().apply(builderAction).toString()");
        int i23 = 0;
        int i24 = 0;
        while (i23 < i18) {
            int i25 = i18;
            if (((1 << i23) & a0Var2.f28039h) != 0) {
                if (i19 > 0) {
                    sbP2.append(", ");
                }
                sbP2.append(wVar2.c(i23));
                i24++;
            }
            i23++;
            i18 = i25;
        }
        String string4 = sbP2.toString();
        kotlin.jvm.internal.m.e(string4, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder("Error while pushing ");
        sb5.append(wVar2);
        sb5.append(". Not all arguments were provided. Missing ");
        l.c.u(sb5, i19, " int arguments (", string3, ") and ");
        throw new IllegalStateException(l.c.l(sb5, i24, " object arguments (", string4, ").").toString());
    }

    public final boolean b0(i1 i1Var, Object obj) {
        c cVar = i1Var.f26295c;
        if (cVar == null) {
            return false;
        }
        int iA = this.F.f26411a.a(cVar);
        if (!this.E || iA < this.F.f26417g) {
            return false;
        }
        ArrayList arrayList = this.f26380r;
        int iE = p.E(iA, arrayList);
        n0.b bVar = null;
        if (iE < 0) {
            int i4 = -(iE + 1);
            if (obj != null) {
                bVar = new n0.b();
                bVar.add(obj);
            }
            arrayList.add(i4, new i0(i1Var, iA, bVar));
            return true;
        }
        if (obj == null) {
            ((i0) arrayList.get(iE)).f26292c = null;
            return true;
        }
        n0.b bVar2 = ((i0) arrayList.get(iE)).f26292c;
        if (bVar2 != null) {
            bVar2.add(obj);
        }
        return true;
    }

    public final m c() throws Throwable {
        T(206, p.f26399e);
        if (this.O) {
            w1 w1Var = this.H;
            int i4 = w1Var.f26466t;
            int iN = w1Var.n(i4);
            int[] iArr = w1Var.f26449b;
            int i10 = (iN * 5) + 1;
            int i11 = iArr[i10];
            if ((i11 & 134217728) == 0) {
                iArr[i10] = i11 | 134217728;
                if (!p.k(iArr, iN)) {
                    w1Var.H(w1Var.v(w1Var.f26449b, i4));
                }
            }
        }
        Object objG = G();
        l lVar = objG instanceof l ? (l) objG : null;
        if (lVar == null) {
            lVar = new l(new m(this, this.P, this.f26378p, this.B, this.f26370g.K));
            j0(lVar);
        }
        m mVar = lVar.f26321a;
        mVar.f26336f.setValue(o());
        s(false);
        return mVar;
    }

    public final void c0(int i4, Object obj, Object obj2) {
        if (obj != null) {
            if (obj instanceof Enum) {
                this.P = ((Enum) obj).ordinal() ^ Integer.rotateLeft(this.P, 3);
                return;
            } else {
                this.P = obj.hashCode() ^ Integer.rotateLeft(this.P, 3);
                return;
            }
        }
        if (obj2 == null || i4 != 207 || obj2.equals(k.f26310a)) {
            this.P = i4 ^ Integer.rotateLeft(this.P, 3);
        } else {
            this.P = obj2.hashCode() ^ Integer.rotateLeft(this.P, 3);
        }
    }

    public final boolean d(float f10) {
        Object objG = G();
        if ((objG instanceof Float) && f10 == ((Number) objG).floatValue()) {
            return false;
        }
        j0(Float.valueOf(f10));
        return true;
    }

    public final void d0(int i4, Object obj, Object obj2) {
        if (obj != null) {
            if (obj instanceof Enum) {
                e0(((Enum) obj).ordinal());
                return;
            } else {
                e0(obj.hashCode());
                return;
            }
        }
        if (obj2 == null || i4 != 207 || obj2.equals(k.f26310a)) {
            e0(i4);
        } else {
            e0(obj2.hashCode());
        }
    }

    public final boolean e(int i4) {
        Object objG = G();
        if ((objG instanceof Integer) && i4 == ((Number) objG).intValue()) {
            return false;
        }
        j0(Integer.valueOf(i4));
        return true;
    }

    public final void e0(int i4) {
        this.P = Integer.rotateRight(Integer.hashCode(i4) ^ this.P, 3);
    }

    public final boolean f(long j) {
        Object objG = G();
        if ((objG instanceof Long) && j == ((Number) objG).longValue()) {
            return false;
        }
        j0(Long.valueOf(j));
        return true;
    }

    public final void f0(int i4, int i10) {
        long j;
        long j10;
        int i11;
        q.l lVar;
        int i12;
        long[] jArr;
        int i13 = i4;
        if (k0(i4) != i10) {
            if (i13 >= 0) {
                int[] iArr = this.f26376n;
                if (iArr == null) {
                    int i14 = this.F.f26413c;
                    int[] iArr2 = new int[i14];
                    Arrays.fill(iArr2, 0, i14, -1);
                    this.f26376n = iArr2;
                    iArr = iArr2;
                }
                iArr[i4] = i10;
                return;
            }
            q.l lVar2 = this.f26377o;
            char c10 = 6;
            if (lVar2 == null) {
                lVar2 = new q.l();
                lVar2.f30080a = q.s.f30115a;
                int[] iArr3 = q.h.f30072a;
                lVar2.f30081b = iArr3;
                lVar2.f30082c = iArr3;
                lVar2.c(q.s.d(6));
                this.f26377o = lVar2;
            }
            int i15 = -862048943;
            int iHashCode = Integer.hashCode(i13) * (-862048943);
            int i16 = iHashCode ^ (iHashCode << 16);
            int i17 = i16 >>> 7;
            int i18 = i16 & 127;
            int i19 = lVar2.f30083d;
            int i20 = i17 & i19;
            int i21 = 0;
            loop0: while (true) {
                long[] jArr2 = lVar2.f30080a;
                int i22 = i20 >> 3;
                int i23 = (i20 & 7) << 3;
                int i24 = i15;
                int i25 = i17;
                long j11 = (((-i23) >> 63) & (jArr2[i22 + 1] << (64 - i23))) | (jArr2[i22] >>> i23);
                long j12 = i18;
                char c11 = c10;
                int i26 = i18;
                long j13 = j11 ^ (j12 * 72340172838076673L);
                long j14 = -9187201950435737472L;
                long j15 = (~j13) & (j13 - 72340172838076673L) & (-9187201950435737472L);
                while (j15 != 0) {
                    int iNumberOfTrailingZeros = (i20 + (Long.numberOfTrailingZeros(j15) >> 3)) & i19;
                    long j16 = j14;
                    if (lVar2.f30081b[iNumberOfTrailingZeros] == i13) {
                        lVar = lVar2;
                        i12 = iNumberOfTrailingZeros;
                        break loop0;
                    } else {
                        j15 &= j15 - 1;
                        j14 = j16;
                    }
                }
                long j17 = j14;
                if ((((~j11) << c11) & j11 & j17) != 0) {
                    int iA = lVar2.a(i25);
                    long j18 = 255;
                    if (lVar2.f30085f != 0 || ((lVar2.f30080a[iA >> 3] >> ((iA & 7) << 3)) & 255) == 254) {
                        j = 255;
                        j10 = 128;
                        i11 = 0;
                        lVar = lVar2;
                    } else {
                        int i27 = lVar2.f30083d;
                        if (i27 > 8) {
                            j10 = 128;
                            if (Long.compareUnsigned(((long) lVar2.f30084e) * 32, ((long) i27) * 25) <= 0) {
                                long[] jArr3 = lVar2.f30080a;
                                int i28 = lVar2.f30083d;
                                int[] iArr4 = lVar2.f30081b;
                                int[] iArr5 = lVar2.f30082c;
                                int i29 = (i28 + 7) >> 3;
                                int i30 = 0;
                                while (i30 < i29) {
                                    long j19 = j18;
                                    long j20 = jArr3[i30] & j17;
                                    jArr3[i30] = ((~j20) + (j20 >>> 7)) & (-72340172838076674L);
                                    i30++;
                                    lVar2 = lVar2;
                                    j18 = j19;
                                }
                                q.l lVar3 = lVar2;
                                j = j18;
                                i11 = 0;
                                int iK = wf.l.K(jArr3);
                                int i31 = iK - 1;
                                jArr3[i31] = (jArr3[i31] & 72057594037927935L) | (-72057594037927936L);
                                jArr3[iK] = jArr3[0];
                                int i32 = 0;
                                while (i32 != i28) {
                                    int i33 = i32 >> 3;
                                    int i34 = (i32 & 7) << 3;
                                    long j21 = (jArr3[i33] >> i34) & j;
                                    if (j21 != 128 && j21 == 254) {
                                        int iHashCode2 = Integer.hashCode(iArr4[i32]) * i24;
                                        int i35 = iHashCode2 ^ (iHashCode2 << 16);
                                        int i36 = i35 >>> 7;
                                        q.l lVar4 = lVar3;
                                        int iA2 = lVar4.a(i36);
                                        int i37 = i36 & i28;
                                        if (((iA2 - i37) & i28) / 8 == ((i32 - i37) & i28) / 8) {
                                            jArr3[i33] = (jArr3[i33] & (~(j << i34))) | (((long) (i35 & 127)) << i34);
                                            jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        } else {
                                            int i38 = iA2 >> 3;
                                            long j22 = jArr3[i38];
                                            int i39 = (iA2 & 7) << 3;
                                            if (((j22 >> i39) & j) == 128) {
                                                jArr3[i38] = (j22 & (~(j << i39))) | (((long) (i35 & 127)) << i39);
                                                jArr3[i33] = (jArr3[i33] & (~(j << i34))) | (128 << i34);
                                                iArr4[iA2] = iArr4[i32];
                                                iArr4[i32] = 0;
                                                iArr5[iA2] = iArr5[i32];
                                                iArr5[i32] = 0;
                                            } else {
                                                jArr3[i38] = (j22 & (~(j << i39))) | (((long) (i35 & 127)) << i39);
                                                int i40 = iArr4[iA2];
                                                iArr4[iA2] = iArr4[i32];
                                                iArr4[i32] = i40;
                                                int i41 = iArr5[iA2];
                                                iArr5[iA2] = iArr5[i32];
                                                iArr5[i32] = i41;
                                                i32--;
                                            }
                                            jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        }
                                        i32++;
                                        lVar3 = lVar4;
                                    } else {
                                        i32++;
                                    }
                                }
                                lVar = lVar3;
                                lVar.f30085f = q.s.a(lVar.f30083d) - lVar.f30084e;
                            }
                            iA = lVar.a(i25);
                        } else {
                            j10 = 128;
                        }
                        j = 255;
                        i11 = 0;
                        lVar = lVar2;
                        int iB = q.s.b(lVar.f30083d);
                        long[] jArr4 = lVar.f30080a;
                        int[] iArr6 = lVar.f30081b;
                        int[] iArr7 = lVar.f30082c;
                        int i42 = lVar.f30083d;
                        lVar.c(iB);
                        long[] jArr5 = lVar.f30080a;
                        int[] iArr8 = lVar.f30081b;
                        int[] iArr9 = lVar.f30082c;
                        int i43 = lVar.f30083d;
                        int i44 = 0;
                        while (i44 < i42) {
                            if (((jArr4[i44 >> 3] >> ((i44 & 7) << 3)) & 255) < j10) {
                                int i45 = iArr6[i44];
                                int iHashCode3 = Integer.hashCode(i45) * i24;
                                int i46 = iHashCode3 ^ (iHashCode3 << 16);
                                jArr = jArr5;
                                int iA3 = lVar.a(i46 >>> 7);
                                long j23 = i46 & 127;
                                int i47 = iA3 >> 3;
                                int i48 = (iA3 & 7) << 3;
                                long j24 = (jArr[i47] & (~(255 << i48))) | (j23 << i48);
                                jArr[i47] = j24;
                                jArr[(((iA3 - 7) & i43) + (i43 & 7)) >> 3] = j24;
                                iArr8[iA3] = i45;
                                iArr9[iA3] = iArr7[i44];
                            } else {
                                jArr = jArr5;
                            }
                            i44++;
                            jArr5 = jArr;
                            jArr4 = jArr4;
                        }
                        iA = lVar.a(i25);
                    }
                    lVar.f30084e++;
                    int i49 = lVar.f30085f;
                    long[] jArr6 = lVar.f30080a;
                    int i50 = iA >> 3;
                    long j25 = jArr6[i50];
                    int i51 = (iA & 7) << 3;
                    lVar.f30085f = i49 - (((j25 >> i51) & j) != j10 ? i11 : 1);
                    int i52 = lVar.f30083d;
                    long j26 = (j25 & (~(j << i51))) | (j12 << i51);
                    jArr6[i50] = j26;
                    jArr6[(((iA - 7) & i52) + (i52 & 7)) >> 3] = j26;
                    i12 = ~iA;
                    break;
                }
                i21 += 8;
                i20 = (i20 + i21) & i19;
                i13 = i4;
                i17 = i25;
                c10 = c11;
                i15 = i24;
                i18 = i26;
            }
            if (i12 < 0) {
                i12 = ~i12;
            }
            lVar.f30081b[i12] = i4;
            lVar.f30082c[i12] = i10;
        }
    }

    public final boolean g(Object obj) {
        if (kotlin.jvm.internal.m.a(G(), obj)) {
            return false;
        }
        j0(obj);
        return true;
    }

    public final void g0(int i4, int i10) {
        int iK0 = k0(i4);
        if (iK0 != i10) {
            int i11 = i10 - iK0;
            h1.g gVar = this.f26371h;
            int size = gVar.f22978a.size() - 1;
            while (i4 != -1) {
                int iK1 = k0(i4) + i11;
                f0(i4, iK1);
                for (int i12 = size; -1 < i12; i12--) {
                    d1 d1Var = (d1) gVar.f22978a.get(i12);
                    if (d1Var != null && d1Var.b(i4, iK1)) {
                        size = i12 - 1;
                        break;
                    }
                }
                if (i4 < 0) {
                    i4 = this.F.f26419i;
                } else if (p.p(this.F.f26412b, i4)) {
                    return;
                } else {
                    i4 = p.s(this.F.f26412b, i4);
                }
            }
        }
    }

    public final boolean h(boolean z2) {
        Object objG = G();
        if ((objG instanceof Boolean) && z2 == ((Boolean) objG).booleanValue()) {
            return false;
        }
        j0(Boolean.valueOf(z2));
        return true;
    }

    public final t0.d h0(e1 e1Var, t0.d dVar) throws Throwable {
        t0.d dVar2 = (t0.d) e1Var;
        dVar2.getClass();
        t0.c cVar = new t0.c(dVar2);
        cVar.C = dVar2;
        cVar.putAll(dVar);
        t0.d dVarD = cVar.build();
        T(204, p.f26398d);
        G();
        j0(dVarD);
        G();
        j0(dVar);
        s(false);
        return dVarD;
    }

    public final boolean i(Object obj) {
        if (G() == obj) {
            return false;
        }
        j0(obj);
        return true;
    }

    public final void i0(Object obj) {
        if (obj instanceof n1) {
            if (this.O) {
                m0.a0 a0Var = (m0.a0) this.L.f28022b.f35910b;
                m0.p pVar = m0.p.f28058c;
                int i4 = pVar.f28069b;
                a0Var.h(pVar);
                a.a.l(a0Var, 0, (n1) obj);
                int i10 = a0Var.f28038g;
                int i11 = pVar.f28068a;
                if (i10 != m0.a0.a(a0Var, i11) || a0Var.f28039h != m0.a0.a(a0Var, i4)) {
                    StringBuilder sb2 = new StringBuilder();
                    int i12 = 0;
                    for (int i13 = 0; i13 < i11; i13++) {
                        if (((1 << i13) & a0Var.f28038g) != 0) {
                            if (i12 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(pVar.b(i13));
                            i12++;
                        }
                    }
                    String string = sb2.toString();
                    StringBuilder sbP = l.c.p(string, "StringBuilder().apply(builderAction).toString()");
                    int i14 = 0;
                    for (int i15 = 0; i15 < i4; i15++) {
                        if (((1 << i15) & a0Var.f28039h) != 0) {
                            if (i12 > 0) {
                                sbP.append(", ");
                            }
                            sbP.append(pVar.c(i15));
                            i14++;
                        }
                    }
                    String string2 = sbP.toString();
                    kotlin.jvm.internal.m.e(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                    sb3.append(pVar);
                    sb3.append(". Not all arguments were provided. Missing ");
                    l.c.u(sb3, i12, " int arguments (", string, ") and ");
                    throw new IllegalStateException(l.c.l(sb3, i14, " object arguments (", string2, ").").toString());
                }
            }
            this.f26367d.add(obj);
            o1 o1Var = new o1();
            o1Var.f26394a = (n1) obj;
            obj = o1Var;
        }
        j0(obj);
    }

    public final void j() {
        this.f26372i = null;
        this.j = 0;
        this.f26374l = 0;
        this.P = 0;
        this.f26379q = false;
        m0.a aVar = this.L;
        aVar.f28023c = false;
        aVar.f28024d.f10087b = 0;
        aVar.f28026f = 0;
        this.D.f22978a.clear();
        this.f26376n = null;
        this.f26377o = null;
    }

    public final void j0(Object obj) {
        int i4;
        int i10 = 1;
        if (this.O) {
            w1 w1Var = this.H;
            if (w1Var.f26459m > 0) {
                w1Var.q(1, w1Var.f26466t);
            }
            Object[] objArr = w1Var.f26450c;
            int i11 = w1Var.f26455h;
            w1Var.f26455h = i11 + 1;
            Object obj2 = objArr[w1Var.g(i11)];
            int i12 = w1Var.f26455h;
            if (i12 <= w1Var.f26456i) {
                w1Var.f26450c[w1Var.g(i12 - 1)] = obj;
                return;
            } else {
                p.z("Writing to an invalid slot");
                throw null;
            }
        }
        s1 s1Var = this.F;
        int iU = (s1Var.f26420k - p.u(s1Var.f26412b, s1Var.f26419i)) - 1;
        m0.a aVar = this.L;
        aVar.d(true);
        m0.a0 a0Var = (m0.a0) aVar.f28022b.f35910b;
        m0.k kVar = m0.k.f28052f;
        a0Var.h(kVar);
        a.a.l(a0Var, 0, obj);
        a.a.k(a0Var, 0, iU);
        if (a0Var.f28038g == m0.a0.a(a0Var, 1) && a0Var.f28039h == m0.a0.a(a0Var, 1)) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        if ((a0Var.f28038g & 1) != 0) {
            sb2.append(kVar.b(0));
            i4 = 1;
        } else {
            i4 = 0;
        }
        String string = sb2.toString();
        StringBuilder sbP = l.c.p(string, "StringBuilder().apply(builderAction).toString()");
        if ((a0Var.f28039h & 1) != 0) {
            if (i4 > 0) {
                sbP.append(", ");
            }
            sbP.append(kVar.c(0));
        } else {
            i10 = 0;
        }
        String string2 = sbP.toString();
        kotlin.jvm.internal.m.e(string2, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(kVar);
        sb3.append(". Not all arguments were provided. Missing ");
        l.c.u(sb3, i4, " int arguments (", string, ") and ");
        throw new IllegalStateException(l.c.l(sb3, i10, " object arguments (", string2, ").").toString());
    }

    public final int k(int i4, int i10, int i11) {
        int iHashCode;
        Object objB;
        if (i4 == i10) {
            return i11;
        }
        s1 s1Var = this.F;
        int[] iArr = s1Var.f26412b;
        if (p.o(iArr, i4)) {
            Object objJ = s1Var.j(iArr, i4);
            if (objJ != null) {
                iHashCode = objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode();
            } else {
                iHashCode = 0;
            }
        } else {
            int i12 = s1Var.f26412b[i4 * 5];
            iHashCode = (i12 != 207 || (objB = s1Var.b(iArr, i4)) == null || objB.equals(k.f26310a)) ? i12 : objB.hashCode();
        }
        return iHashCode == 126665345 ? iHashCode : Integer.rotateLeft(k(this.F.f26412b[(i4 * 5) + 2], i10, i11), 3) ^ iHashCode;
    }

    public final int k0(int i4) {
        int i10;
        if (i4 >= 0) {
            int[] iArr = this.f26376n;
            return (iArr == null || (i10 = iArr[i4]) < 0) ? p.r(this.F.f26412b, i4) : i10;
        }
        q.l lVar = this.f26377o;
        if (lVar == null || lVar.b(i4) < 0) {
            return 0;
        }
        int iB = lVar.b(i4);
        if (iB >= 0) {
            return lVar.f30082c[iB];
        }
        String message = "Cannot find value for key " + i4;
        kotlin.jvm.internal.m.f(message, "message");
        throw new NoSuchElementException(message);
    }

    public final Object l(g1 g1Var) {
        return p.P(o(), g1Var);
    }

    public final void l0() {
        if (!this.f26379q) {
            p.z("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.f26379q = false;
        if (this.O) {
            p.z("useNode() called while inserting");
            throw null;
        }
        s1 s1Var = this.F;
        Object objI = s1Var.i(s1Var.f26419i);
        m0.a aVar = this.L;
        aVar.f28028h.f22978a.add(objI);
        if (this.f26386x && (objI instanceof i)) {
            aVar.b();
            ((m0.a0) aVar.f28022b.f35910b).g(m0.y.f28067c);
        }
    }

    public final void m() {
        p.T(this.H.f26467u);
        t1 t1Var = new t1();
        this.G = t1Var;
        w1 w1VarE = t1Var.e();
        w1VarE.e();
        this.H = w1VarE;
    }

    public final void n(kg.a aVar) {
        int i4;
        int i10;
        int i11;
        int i12;
        if (!this.f26379q) {
            p.z("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.f26379q = false;
        if (!this.O) {
            p.z("createNode() can only be called when inserting");
            throw null;
        }
        lc lcVar = this.f26373k;
        int i13 = lcVar.f10086a[lcVar.f10087b - 1];
        w1 w1Var = this.H;
        c cVarB = w1Var.b(w1Var.f26466t);
        this.f26374l++;
        m0.b bVar = this.N;
        m0.a0 a0Var = bVar.f28040a;
        m0.k kVar = m0.k.f28050d;
        a0Var.h(kVar);
        a.a.l(a0Var, 0, aVar);
        a.a.k(a0Var, 0, i13);
        a.a.l(a0Var, 1, cVarB);
        if (a0Var.f28038g != m0.a0.a(a0Var, 1) || a0Var.f28039h != m0.a0.a(a0Var, 2)) {
            StringBuilder sb2 = new StringBuilder();
            if ((1 & a0Var.f28038g) != 0) {
                i4 = 0;
                sb2.append(kVar.b(0));
                i10 = 1;
            } else {
                i4 = 0;
                i10 = 0;
            }
            String string = sb2.toString();
            StringBuilder sbP = l.c.p(string, "StringBuilder().apply(builderAction).toString()");
            int i14 = i4;
            while (i4 < 2) {
                if (((1 << i4) & a0Var.f28039h) != 0) {
                    if (i10 > 0) {
                        sbP.append(", ");
                    }
                    sbP.append(kVar.c(i4));
                    i14++;
                }
                i4++;
            }
            String string2 = sbP.toString();
            kotlin.jvm.internal.m.e(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(kVar);
            sb3.append(". Not all arguments were provided. Missing ");
            l.c.u(sb3, i10, " int arguments (", string, ") and ");
            throw new IllegalStateException(l.c.l(sb3, i14, " object arguments (", string2, ").").toString());
        }
        m0.a0 a0Var2 = bVar.f28041b;
        m0.k kVar2 = m0.k.f28051e;
        a0Var2.h(kVar2);
        a.a.k(a0Var2, 0, i13);
        a.a.l(a0Var2, 0, cVarB);
        if (a0Var2.f28038g == m0.a0.a(a0Var2, 1) && a0Var2.f28039h == m0.a0.a(a0Var2, 1)) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        if ((a0Var2.f28038g & 1) != 0) {
            sb4.append(kVar2.b(0));
            i11 = 1;
        } else {
            i11 = 0;
        }
        String string3 = sb4.toString();
        StringBuilder sbP2 = l.c.p(string3, "StringBuilder().apply(builderAction).toString()");
        if ((a0Var2.f28039h & 1) != 0) {
            if (i11 > 0) {
                sbP2.append(", ");
            }
            sbP2.append(kVar2.c(0));
            i12 = 1;
        } else {
            i12 = 0;
        }
        String string4 = sbP2.toString();
        kotlin.jvm.internal.m.e(string4, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder("Error while pushing ");
        sb5.append(kVar2);
        sb5.append(". Not all arguments were provided. Missing ");
        l.c.u(sb5, i11, " int arguments (", string3, ") and ");
        throw new IllegalStateException(l.c.l(sb5, i12, " object arguments (", string4, ").").toString());
    }

    public final e1 o() {
        e1 e1Var;
        Object obj;
        Object obj2;
        int i4;
        e1 e1Var2 = this.J;
        if (e1Var2 != null) {
            return e1Var2;
        }
        int i10 = this.F.f26419i;
        u0 u0Var = p.f26397c;
        if (this.O && this.I) {
            int iV = this.H.f26466t;
            while (iV > 0) {
                w1 w1Var = this.H;
                if (w1Var.f26449b[w1Var.n(iV) * 5] == 202) {
                    w1 w1Var2 = this.H;
                    int iN = w1Var2.n(iV);
                    int i11 = 0;
                    if (p.o(w1Var2.f26449b, iN)) {
                        Object[] objArr = w1Var2.f26450c;
                        int[] iArr = w1Var2.f26449b;
                        int i12 = iN * 5;
                        int i13 = iArr[i12 + 4];
                        switch (iArr[i12 + 1] >> 30) {
                            case 0:
                                i4 = 0;
                                break;
                            case 1:
                            case 2:
                            case 4:
                                i4 = 1;
                                break;
                            case 3:
                            case 5:
                            case 6:
                                i4 = 2;
                                break;
                            default:
                                i4 = 3;
                                break;
                        }
                        obj = objArr[i4 + i13];
                    } else {
                        obj = null;
                    }
                    if (kotlin.jvm.internal.m.a(obj, u0Var)) {
                        w1 w1Var3 = this.H;
                        int iN2 = w1Var3.n(iV);
                        if (p.n(w1Var3.f26449b, iN2)) {
                            Object[] objArr2 = w1Var3.f26450c;
                            int[] iArr2 = w1Var3.f26449b;
                            int iF = w1Var3.f(iArr2, iN2);
                            switch (iArr2[(iN2 * 5) + 1] >> 29) {
                                case 0:
                                    break;
                                case 1:
                                case 2:
                                case 4:
                                    i11 = 1;
                                    break;
                                case 3:
                                case 5:
                                case 6:
                                    i11 = 2;
                                    break;
                                default:
                                    i11 = 3;
                                    break;
                            }
                            obj2 = objArr2[i11 + iF];
                        } else {
                            obj2 = k.f26310a;
                        }
                        kotlin.jvm.internal.m.d(obj2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        e1 e1Var3 = (e1) obj2;
                        this.J = e1Var3;
                        return e1Var3;
                    }
                }
                w1 w1Var4 = this.H;
                iV = w1Var4.v(w1Var4.f26449b, iV);
            }
        }
        if (this.F.f26413c > 0) {
            while (i10 > 0) {
                s1 s1Var = this.F;
                int[] iArr3 = s1Var.f26412b;
                int i14 = i10 * 5;
                if (iArr3[i14] == 202 && kotlin.jvm.internal.m.a(s1Var.j(iArr3, i10), u0Var)) {
                    xc.c cVar = this.f26383u;
                    if (cVar == null || (e1Var = (e1) ((SparseArray) cVar.f35910b).get(i10)) == null) {
                        s1 s1Var2 = this.F;
                        Object objB = s1Var2.b(s1Var2.f26412b, i10);
                        kotlin.jvm.internal.m.d(objB, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        e1Var = (e1) objB;
                    }
                    this.J = e1Var;
                    return e1Var;
                }
                i10 = this.F.f26412b[i14 + 2];
            }
        }
        e1 e1Var4 = this.f26382t;
        this.J = e1Var4;
        return e1Var4;
    }

    public final void p(boolean z2) {
        if (this.f26374l != 0) {
            p.z("No nodes can be emitted before calling dactivateToEndGroup");
            throw null;
        }
        if (this.O) {
            return;
        }
        if (!z2) {
            P();
            return;
        }
        s1 s1Var = this.F;
        int i4 = s1Var.f26417g;
        int i10 = s1Var.f26418h;
        m0.a aVar = this.L;
        aVar.getClass();
        aVar.d(false);
        ((m0.a0) aVar.f28022b.f35910b).g(m0.d.f28043c);
        p.t(this.f26380r, i4, i10);
        this.F.m();
    }

    public final void q(com.google.android.gms.common.api.internal.j0 j0Var, t0.a aVar) {
        u0 u0Var = p.f26395a;
        if (this.E) {
            p.z("Reentrant composition is not supported");
            throw null;
        }
        Trace.beginSection("Compose:recompose");
        try {
            this.A = v0.m.j().d();
            this.f26383u = null;
            int i4 = j0Var.f6013b;
            int i10 = 0;
            while (true) {
                ArrayList arrayList = this.f26380r;
                if (i10 >= i4) {
                    wf.q.X(arrayList, p.f26400f);
                    this.j = 0;
                    this.E = true;
                    try {
                        a0();
                        Object objG = G();
                        if (objG != aVar && aVar != null) {
                            j0(aVar);
                        }
                        n nVar = this.C;
                        n0.f fVarC = p.C();
                        try {
                            fVarC.b(nVar);
                            if (aVar != null) {
                                T(200, u0Var);
                                p.H(this, aVar);
                                s(false);
                            } else if (!this.f26384v || objG == null || objG.equals(k.f26310a)) {
                                O();
                            } else {
                                T(200, u0Var);
                                kotlin.jvm.internal.f0.c(2, objG);
                                p.H(this, (kg.e) objG);
                                s(false);
                            }
                            fVarC.m(fVarC.f28283c - 1);
                            y();
                            this.E = false;
                            arrayList.clear();
                            m();
                            Trace.endSection();
                            return;
                        } catch (Throwable th2) {
                            fVarC.m(fVarC.f28283c - 1);
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        this.E = false;
                        arrayList.clear();
                        a();
                        m();
                        throw th3;
                    }
                }
                Object obj = ((Object[]) j0Var.f6014c)[i10];
                kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.IdentityArrayMap");
                n0.b bVar = (n0.b) ((Object[]) j0Var.f6015d)[i10];
                i1 i1Var = (i1) obj;
                c cVar = i1Var.f26295c;
                if (cVar == null) {
                    Trace.endSection();
                    return;
                } else {
                    arrayList.add(new i0(i1Var, cVar.f26240a, bVar));
                    i10++;
                }
            }
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }

    public final void r(int i4, int i10) {
        if (i4 <= 0 || i4 == i10) {
            return;
        }
        r(this.F.f26412b[(i4 * 5) + 2], i10);
        if (p.p(this.F.f26412b, i4)) {
            this.L.f28028h.f22978a.add(this.F.i(i4));
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0258  */
    /* JADX WARN: Code duplicated, block: B:180:0x0455  */
    /* JADX WARN: Code duplicated, block: B:182:0x0460 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:183:0x0462  */
    /* JADX WARN: Code duplicated, block: B:188:0x047f  */
    /* JADX WARN: Code duplicated, block: B:190:0x048b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:191:0x048d  */
    /* JADX WARN: Code duplicated, block: B:234:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:329:0x046e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x0499 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void s(boolean z2) throws Throwable {
        int i4;
        Throwable th2;
        o oVar;
        int i10;
        o oVar2;
        m0.a0 a0Var;
        m0.l lVar;
        int i11;
        int i12;
        int i13;
        StringBuilder sb2;
        int i14;
        int i15;
        StringBuilder sbP;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        d1 d1Var;
        ArrayList arrayList;
        int i23;
        int i24;
        Object obj;
        Object obj2;
        int i25;
        int i26;
        if (this.O) {
            w1 w1Var = this.H;
            int i27 = w1Var.f26466t;
            int i28 = w1Var.f26449b[w1Var.n(i27) * 5];
            w1 w1Var2 = this.H;
            int iN = w1Var2.n(i27);
            if (p.o(w1Var2.f26449b, iN)) {
                Object[] objArr = w1Var2.f26450c;
                int[] iArr = w1Var2.f26449b;
                int i29 = iN * 5;
                int i30 = iArr[i29 + 4];
                switch (iArr[i29 + 1] >> 30) {
                    case 0:
                        i26 = 0;
                        break;
                    case 1:
                    case 2:
                    case 4:
                        i26 = 1;
                        break;
                    case 3:
                    case 5:
                    case 6:
                        i26 = 2;
                        break;
                    default:
                        i26 = 3;
                        break;
                }
                obj = objArr[i26 + i30];
            } else {
                obj = null;
            }
            w1 w1Var3 = this.H;
            int iN2 = w1Var3.n(i27);
            if (p.n(w1Var3.f26449b, iN2)) {
                Object[] objArr2 = w1Var3.f26450c;
                int[] iArr2 = w1Var3.f26449b;
                int iF = w1Var3.f(iArr2, iN2);
                switch (iArr2[(iN2 * 5) + 1] >> 29) {
                    case 0:
                        i25 = 0;
                        break;
                    case 1:
                    case 2:
                    case 4:
                        i25 = 1;
                        break;
                    case 3:
                    case 5:
                    case 6:
                        i25 = 2;
                        break;
                    default:
                        i25 = 3;
                        break;
                }
                obj2 = objArr2[i25 + iF];
            } else {
                obj2 = k.f26310a;
            }
            d0(i28, obj, obj2);
        } else {
            s1 s1Var = this.F;
            int i31 = s1Var.f26419i;
            int[] iArr3 = s1Var.f26412b;
            int i32 = iArr3[i31 * 5];
            Object objJ = s1Var.j(iArr3, i31);
            s1 s1Var2 = this.F;
            d0(i32, objJ, s1Var2.b(s1Var2.f26412b, i31));
        }
        int i33 = this.f26374l;
        d1 d1Var2 = this.f26372i;
        ArrayList arrayList2 = this.f26380r;
        m0.a aVar = this.L;
        if (d1Var2 != null) {
            HashMap map = d1Var2.f26250e;
            int i34 = d1Var2.f26247b;
            ArrayList arrayList3 = d1Var2.f26246a;
            if (arrayList3.size() > 0) {
                ArrayList arrayList4 = d1Var2.f26249d;
                HashSet hashSet = new HashSet(arrayList4.size());
                int size = arrayList4.size();
                for (int i35 = 0; i35 < size; i35++) {
                    hashSet.add(arrayList4.get(i35));
                }
                th2 = null;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size2 = arrayList4.size();
                int size3 = arrayList3.size();
                i4 = 1;
                int i36 = 0;
                int i37 = 0;
                int i38 = 0;
                while (i36 < size3) {
                    k0 k0Var = (k0) arrayList3.get(i36);
                    if (hashSet.contains(k0Var)) {
                        i19 = i36;
                        i20 = i34;
                        if (!linkedHashSet.contains(k0Var)) {
                            if (i37 < size2) {
                                k0 k0Var2 = (k0) arrayList4.get(i37);
                                if (k0Var2 != k0Var) {
                                    int iA = d1Var2.a(k0Var2);
                                    linkedHashSet.add(k0Var2);
                                    i23 = i38;
                                    if (iA != i23) {
                                        f0 f0Var = (f0) map.get(Integer.valueOf(k0Var2.f26313c));
                                        int i39 = f0Var != null ? f0Var.f26269c : k0Var2.f26314d;
                                        i21 = size2;
                                        int i40 = iA + i20;
                                        i22 = i37;
                                        int i41 = i23 + i20;
                                        if (i39 > 0) {
                                            d1Var = d1Var2;
                                            int i42 = aVar.f28031l;
                                            if (i42 > 0) {
                                                arrayList = arrayList3;
                                                if (aVar.j == i40 - i42 && aVar.f28030k == i41 - i42) {
                                                    aVar.f28031l = i42 + i39;
                                                }
                                            } else {
                                                arrayList = arrayList3;
                                            }
                                            aVar.c();
                                            aVar.j = i40;
                                            aVar.f28030k = i41;
                                            aVar.f28031l = i39;
                                        } else {
                                            d1Var = d1Var2;
                                            arrayList = arrayList3;
                                            aVar.getClass();
                                        }
                                        if (iA > i23) {
                                            for (f0 f0Var2 : map.values()) {
                                                int i43 = f0Var2.f26268b;
                                                if (iA <= i43 && i43 < iA + i39) {
                                                    f0Var2.f26268b = (i43 - iA) + i23;
                                                } else if (i23 <= i43 && i43 < iA) {
                                                    f0Var2.f26268b = i43 + i39;
                                                }
                                            }
                                        } else if (i23 > iA) {
                                            for (f0 f0Var3 : map.values()) {
                                                int i44 = f0Var3.f26268b;
                                                if (iA <= i44 && i44 < iA + i39) {
                                                    f0Var3.f26268b = (i44 - iA) + i23;
                                                } else if (iA + 1 <= i44 && i44 < i23) {
                                                    f0Var3.f26268b = i44 - i39;
                                                }
                                            }
                                        }
                                    } else {
                                        i21 = size2;
                                        i22 = i37;
                                        d1Var = d1Var2;
                                        arrayList = arrayList3;
                                    }
                                    i24 = i19;
                                } else {
                                    i21 = size2;
                                    i22 = i37;
                                    d1Var = d1Var2;
                                    arrayList = arrayList3;
                                    i23 = i38;
                                    i24 = i19 + 1;
                                }
                                i37 = i22 + 1;
                                f0 f0Var4 = (f0) map.get(Integer.valueOf(k0Var2.f26313c));
                                int i45 = (f0Var4 != null ? f0Var4.f26269c : k0Var2.f26314d) + i23;
                                i36 = i24;
                                linkedHashSet = linkedHashSet;
                                i38 = i45;
                                size2 = i21;
                                i34 = i20;
                                d1Var2 = d1Var;
                                arrayList3 = arrayList;
                            } else {
                                i36 = i19;
                                i34 = i20;
                            }
                        }
                    } else {
                        int iA2 = d1Var2.a(k0Var);
                        i19 = i36;
                        int i46 = k0Var.f26313c;
                        i20 = i34;
                        aVar.e(iA2 + i20, k0Var.f26314d);
                        d1Var2.b(i46, 0);
                        aVar.f28026f = (i46 - aVar.f28021a.F.f26417g) + aVar.f28026f;
                        this.F.k(i46);
                        J();
                        this.F.l();
                        p.t(arrayList2, i46, this.F.f26412b[(i46 * 5) + 3] + i46);
                    }
                    i36 = i19 + 1;
                    i34 = i20;
                }
                aVar.c();
                if (arrayList3.size() > 0) {
                    s1 s1Var3 = this.F;
                    aVar.f28026f = (s1Var3.f26418h - aVar.f28021a.F.f26417g) + aVar.f28026f;
                    s1Var3.m();
                }
            } else {
                i4 = 1;
                th2 = null;
            }
        } else {
            i4 = 1;
            th2 = null;
        }
        int i47 = this.j;
        while (true) {
            s1 s1Var4 = this.F;
            if (s1Var4.j <= 0 && (i18 = s1Var4.f26417g) != s1Var4.f26418h) {
                J();
                aVar.e(i47, this.F.l());
                p.t(arrayList2, i18, this.F.f26417g);
            }
        }
        boolean z8 = this.O;
        if (z8) {
            if (z2) {
                m0.b bVar = this.N;
                m0.a0 a0Var2 = bVar.f28041b;
                if (!a0Var2.e()) {
                    p.z("Cannot end node insertion, there are no pending operations that can be realized.");
                    throw th2;
                }
                m0.a0 a0Var3 = bVar.f28040a;
                if (a0Var2.d()) {
                    throw new NoSuchElementException("Cannot pop(), because the stack is empty.");
                }
                m0.z[] zVarArr = a0Var2.f28032a;
                int i48 = a0Var2.f28033b - 1;
                a0Var2.f28033b = i48;
                m0.z zVar = zVarArr[i48];
                kotlin.jvm.internal.m.c(zVar);
                int i49 = zVar.f28068a;
                int i50 = zVar.f28069b;
                a0Var2.f28032a[a0Var2.f28033b] = th2;
                a0Var3.h(zVar);
                int i51 = a0Var2.f28037f;
                int i52 = a0Var3.f28037f;
                for (int i53 = 0; i53 < i50; i53++) {
                    i52--;
                    i51--;
                    Object[] objArr3 = a0Var3.f28036e;
                    Object[] objArr4 = a0Var2.f28036e;
                    objArr3[i52] = objArr4[i51];
                    objArr4[i51] = th2;
                }
                int i54 = a0Var2.f28035d;
                int i55 = a0Var3.f28035d;
                for (int i56 = 0; i56 < i49; i56++) {
                    i55--;
                    i54--;
                    int[] iArr4 = a0Var3.f28034c;
                    int[] iArr5 = a0Var2.f28034c;
                    iArr4[i55] = iArr5[i54];
                    iArr5[i54] = 0;
                }
                a0Var2.f28037f -= i50;
                a0Var2.f28035d -= i49;
                i33 = i4;
            }
            s1 s1Var5 = this.F;
            int i57 = s1Var5.j;
            if (i57 <= 0) {
                throw new IllegalArgumentException("Unbalanced begin/end empty");
            }
            s1Var5.j = i57 - 1;
            w1 w1Var4 = this.H;
            int i58 = w1Var4.f26466t;
            w1Var4.h();
            if (this.F.j > 0) {
                oVar2 = this;
                z8 = z8;
            } else {
                int i59 = (-2) - i58;
                this.H.i();
                this.H.e();
                c cVar = this.M;
                if (this.N.f28040a.d()) {
                    t1 t1Var = this.G;
                    aVar.b();
                    aVar.d(false);
                    lc lcVar = aVar.f28024d;
                    s1 s1Var6 = aVar.f28021a.F;
                    if (s1Var6.f26413c > 0) {
                        int i60 = s1Var6.f26419i;
                        i10 = i59;
                        int i61 = lcVar.f10087b;
                        if ((i61 > 0 ? lcVar.f10086a[i61 - 1] : -2) != i60) {
                            if (!aVar.f28023c && aVar.f28025e) {
                                aVar.d(false);
                                ((m0.a0) aVar.f28022b.f35910b).g(m0.j.f28049c);
                                aVar.f28023c = i4;
                            }
                            if (i60 > 0) {
                                c cVarA = s1Var6.a(i60);
                                lcVar.b(i60);
                                aVar.d(false);
                                m0.a0 a0Var4 = (m0.a0) aVar.f28022b.f35910b;
                                m0.i iVar = m0.i.f28048c;
                                int i62 = iVar.f28069b;
                                a0Var4.h(iVar);
                                a.a.l(a0Var4, 0, cVarA);
                                int i63 = a0Var4.f28038g;
                                int i64 = iVar.f28068a;
                                if (i63 != m0.a0.a(a0Var4, i64) || a0Var4.f28039h != m0.a0.a(a0Var4, i62)) {
                                    int i65 = 1;
                                    StringBuilder sb3 = new StringBuilder();
                                    int i66 = 0;
                                    int i67 = 0;
                                    while (i66 < i64) {
                                        if (((i65 << i66) & a0Var4.f28038g) != 0) {
                                            if (i67 > 0) {
                                                sb3.append(", ");
                                            }
                                            sb3.append(iVar.b(i66));
                                            i67++;
                                        }
                                        i66++;
                                        i65 = 1;
                                    }
                                    String string = sb3.toString();
                                    StringBuilder sbP2 = l.c.p(string, "StringBuilder().apply(builderAction).toString()");
                                    int i68 = 0;
                                    int i69 = 0;
                                    while (i68 < i62) {
                                        int i70 = i62;
                                        if (((1 << i68) & a0Var4.f28039h) != 0) {
                                            if (i67 > 0) {
                                                sbP2.append(", ");
                                            }
                                            sbP2.append(iVar.c(i68));
                                            i69++;
                                        }
                                        i68++;
                                        i62 = i70;
                                    }
                                    String string2 = sbP2.toString();
                                    kotlin.jvm.internal.m.e(string2, "StringBuilder().apply(builderAction).toString()");
                                    StringBuilder sb4 = new StringBuilder("Error while pushing ");
                                    sb4.append(iVar);
                                    sb4.append(". Not all arguments were provided. Missing ");
                                    l.c.u(sb4, i67, " int arguments (", string, ") and ");
                                    throw new IllegalStateException(l.c.l(sb4, i69, " object arguments (", string2, ").").toString());
                                }
                                aVar.f28023c = true;
                            }
                        }
                        a0Var = (m0.a0) aVar.f28022b.f35910b;
                        lVar = m0.l.f28054c;
                        i11 = lVar.f28069b;
                        a0Var.h(lVar);
                        a.a.l(a0Var, 0, cVar);
                        a.a.l(a0Var, 1, t1Var);
                        i12 = a0Var.f28038g;
                        i13 = lVar.f28068a;
                        if (i12 == m0.a0.a(a0Var, i13) || a0Var.f28039h != m0.a0.a(a0Var, i11)) {
                            sb2 = new StringBuilder();
                            i14 = 0;
                            i15 = 0;
                            while (i14 < i13) {
                                int i71 = i13;
                                if ((a0Var.f28038g & (1 << i14)) == 0) {
                                    if (i15 > 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(lVar.b(i14));
                                    i15++;
                                }
                                i14++;
                                i13 = i71;
                            }
                            String string3 = sb2.toString();
                            sbP = l.c.p(string3, "StringBuilder().apply(builderAction).toString()");
                            i16 = 0;
                            i17 = 0;
                            while (i16 < i11) {
                                int i72 = i11;
                                if (((1 << i16) & a0Var.f28039h) == 0) {
                                    if (i15 > 0) {
                                        sbP.append(", ");
                                    }
                                    sbP.append(lVar.c(i16));
                                    i17++;
                                }
                                i16++;
                                i11 = i72;
                            }
                            String string4 = sbP.toString();
                            kotlin.jvm.internal.m.e(string4, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb5 = new StringBuilder("Error while pushing ");
                            sb5.append(lVar);
                            sb5.append(". Not all arguments were provided. Missing ");
                            l.c.u(sb5, i15, " int arguments (", string3, ") and ");
                            throw new IllegalStateException(l.c.l(sb5, i17, " object arguments (", string4, ").").toString());
                        }
                        oVar2 = this;
                    } else {
                        i10 = i59;
                    }
                    a0Var = (m0.a0) aVar.f28022b.f35910b;
                    lVar = m0.l.f28054c;
                    i11 = lVar.f28069b;
                    a0Var.h(lVar);
                    a.a.l(a0Var, 0, cVar);
                    a.a.l(a0Var, 1, t1Var);
                    i12 = a0Var.f28038g;
                    i13 = lVar.f28068a;
                    if (i12 == m0.a0.a(a0Var, i13)) {
                    }
                    sb2 = new StringBuilder();
                    i14 = 0;
                    i15 = 0;
                    while (i14 < i13) {
                        int i73 = i13;
                        if ((a0Var.f28038g & (1 << i14)) == 0) {
                            if (i15 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(lVar.b(i14));
                            i15++;
                        }
                        i14++;
                        i13 = i73;
                    }
                    String string5 = sb2.toString();
                    sbP = l.c.p(string5, "StringBuilder().apply(builderAction).toString()");
                    i16 = 0;
                    i17 = 0;
                    while (i16 < i11) {
                        int i74 = i11;
                        if (((1 << i16) & a0Var.f28039h) == 0) {
                            if (i15 > 0) {
                                sbP.append(", ");
                            }
                            sbP.append(lVar.c(i16));
                            i17++;
                        }
                        i16++;
                        i11 = i74;
                    }
                    String string6 = sbP.toString();
                    kotlin.jvm.internal.m.e(string6, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb6 = new StringBuilder("Error while pushing ");
                    sb6.append(lVar);
                    sb6.append(". Not all arguments were provided. Missing ");
                    l.c.u(sb6, i15, " int arguments (", string5, ") and ");
                    throw new IllegalStateException(l.c.l(sb6, i17, " object arguments (", string6, ").").toString());
                }
                i10 = i59;
                t1 t1Var2 = this.G;
                m0.b bVar2 = this.N;
                aVar.b();
                aVar.d(false);
                lc lcVar2 = aVar.f28024d;
                s1 s1Var7 = aVar.f28021a.F;
                if (s1Var7.f26413c > 0) {
                    int i75 = s1Var7.f26419i;
                    int i76 = lcVar2.f10087b;
                    if ((i76 > 0 ? lcVar2.f10086a[i76 - 1] : -2) != i75) {
                        if (!aVar.f28023c && aVar.f28025e) {
                            aVar.d(false);
                            ((m0.a0) aVar.f28022b.f35910b).g(m0.j.f28049c);
                            aVar.f28023c = true;
                        }
                        if (i75 > 0) {
                            c cVarA2 = s1Var7.a(i75);
                            lcVar2.b(i75);
                            aVar.d(false);
                            m0.a0 a0Var5 = (m0.a0) aVar.f28022b.f35910b;
                            m0.i iVar2 = m0.i.f28048c;
                            int i77 = iVar2.f28069b;
                            a0Var5.h(iVar2);
                            a.a.l(a0Var5, 0, cVarA2);
                            int i78 = a0Var5.f28038g;
                            int i79 = iVar2.f28068a;
                            if (i78 != m0.a0.a(a0Var5, i79) || a0Var5.f28039h != m0.a0.a(a0Var5, i77)) {
                                int i80 = 1;
                                StringBuilder sb7 = new StringBuilder();
                                int i81 = 0;
                                int i82 = 0;
                                while (i81 < i79) {
                                    if (((i80 << i81) & a0Var5.f28038g) != 0) {
                                        if (i82 > 0) {
                                            sb7.append(", ");
                                        }
                                        sb7.append(iVar2.b(i81));
                                        i82++;
                                    }
                                    i81++;
                                    i80 = 1;
                                }
                                String string7 = sb7.toString();
                                StringBuilder sbP3 = l.c.p(string7, "StringBuilder().apply(builderAction).toString()");
                                int i83 = 0;
                                int i84 = 0;
                                while (i84 < i77) {
                                    int i85 = i77;
                                    if (((1 << i84) & a0Var5.f28039h) != 0) {
                                        if (i82 > 0) {
                                            sbP3.append(", ");
                                        }
                                        sbP3.append(iVar2.c(i84));
                                        i83++;
                                    }
                                    i84++;
                                    i77 = i85;
                                }
                                String string8 = sbP3.toString();
                                kotlin.jvm.internal.m.e(string8, "StringBuilder().apply(builderAction).toString()");
                                StringBuilder sb8 = new StringBuilder("Error while pushing ");
                                sb8.append(iVar2);
                                sb8.append(". Not all arguments were provided. Missing ");
                                l.c.u(sb8, i82, " int arguments (", string7, ") and ");
                                throw new IllegalStateException(l.c.l(sb8, i83, " object arguments (", string8, ").").toString());
                            }
                            aVar.f28023c = true;
                        }
                    } else {
                        bVar2 = bVar2;
                    }
                } else {
                    bVar2 = bVar2;
                }
                m0.a0 a0Var6 = (m0.a0) aVar.f28022b.f35910b;
                m0.m mVar = m0.m.f28055c;
                int i86 = mVar.f28069b;
                a0Var6.h(mVar);
                a.a.l(a0Var6, 0, cVar);
                a.a.l(a0Var6, 1, t1Var2);
                a.a.l(a0Var6, 2, bVar2);
                int i87 = a0Var6.f28038g;
                int i88 = mVar.f28068a;
                if (i87 != m0.a0.a(a0Var6, i88) || a0Var6.f28039h != m0.a0.a(a0Var6, i86)) {
                    StringBuilder sb9 = new StringBuilder();
                    int i89 = 0;
                    int i90 = 0;
                    while (i89 < i88) {
                        int i91 = i88;
                        if (((1 << i89) & a0Var6.f28038g) != 0) {
                            if (i90 > 0) {
                                sb9.append(", ");
                            }
                            sb9.append(mVar.b(i89));
                            i90++;
                        }
                        i89++;
                        i88 = i91;
                    }
                    String string9 = sb9.toString();
                    StringBuilder sbP4 = l.c.p(string9, "StringBuilder().apply(builderAction).toString()");
                    int i92 = 0;
                    int i93 = 0;
                    while (i92 < i86) {
                        int i94 = i86;
                        if (((1 << i92) & a0Var6.f28039h) != 0) {
                            if (i90 > 0) {
                                sbP4.append(", ");
                            }
                            sbP4.append(mVar.c(i92));
                            i93++;
                        }
                        i92++;
                        i86 = i94;
                    }
                    String string10 = sbP4.toString();
                    kotlin.jvm.internal.m.e(string10, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb10 = new StringBuilder("Error while pushing ");
                    sb10.append(mVar);
                    sb10.append(". Not all arguments were provided. Missing ");
                    l.c.u(sb10, i90, " int arguments (", string9, ") and ");
                    throw new IllegalStateException(l.c.l(sb10, i93, " object arguments (", string10, ").").toString());
                }
                oVar2 = this;
                oVar2.N = new m0.b();
                oVar2.O = false;
                if (oVar2.f26366c.f26429b == 0) {
                    i33 = i33;
                } else {
                    int i95 = i10;
                    oVar2.f0(i95, 0);
                    i33 = i33;
                    oVar2.g0(i95, i33);
                }
            }
            oVar = oVar2;
        } else {
            z8 = z8;
            if (z2) {
                aVar.a();
            }
            int i96 = aVar.f28021a.F.f26419i;
            lc lcVar3 = aVar.f28024d;
            int i97 = lcVar3.f10087b;
            if ((i97 > 0 ? lcVar3.f10086a[i97 - 1] : -1) > i96) {
                p.z("Missed recording an endGroup");
                throw th2;
            }
            if ((i97 > 0 ? lcVar3.f10086a[i97 - 1] : -1) == i96) {
                aVar.d(false);
                lcVar3.a();
                ((m0.a0) aVar.f28022b.f35910b).g(m0.g.f28046c);
            }
            oVar = this;
            int i98 = oVar.F.f26419i;
            if (i33 != oVar.k0(i98)) {
                oVar.g0(i98, i33);
            }
            if (z2) {
                i33 = 1;
            }
            oVar.F.d();
            aVar.c();
        }
        ArrayList arrayList5 = oVar.f26371h.f22978a;
        d1 d1Var3 = (d1) arrayList5.remove(arrayList5.size() - 1);
        if (d1Var3 != null && !z8) {
            d1Var3.f26248c++;
        }
        oVar.f26372i = d1Var3;
        oVar.j = oVar.f26373k.a() + i33;
        oVar.f26374l = oVar.f26375m.a() + i33;
    }

    public final void t() throws Throwable {
        s(false);
        i1 i1VarB = B();
        if (i1VarB != null) {
            int i4 = i1VarB.f26293a;
            if ((i4 & 1) != 0) {
                i1VarB.f26293a = i4 | 2;
            }
        }
    }

    public final void u() throws Throwable {
        s(true);
    }

    public final void v() throws Throwable {
        s(false);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0084 A[LOOP:0: B:19:0x0041->B:31:0x0084, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0088 A[EDGE_INSN: B:32:0x0088->B:33:0x0089 BREAK  A[LOOP:0: B:19:0x0041->B:31:0x0084]] */
    /* JADX WARN: Code duplicated, block: B:75:0x0169  */
    /* JADX WARN: Code duplicated, block: B:80:0x0088 A[SYNTHETIC] */
    public final i1 w() throws Throwable {
        i1 i1Var;
        i1 i1Var2;
        c cVarA;
        d0.n1 n1Var;
        h1.g gVar = this.D;
        if (gVar.f22978a.isEmpty()) {
            i1Var = null;
        } else {
            ArrayList arrayList = gVar.f22978a;
            i1Var = (i1) arrayList.remove(arrayList.size() - 1);
        }
        if (i1Var != null) {
            i1Var.f26293a &= -9;
        }
        if (i1Var != null) {
            int i4 = this.A;
            q.o oVar = i1Var.f26298f;
            if (oVar == null || (i1Var.f26293a & 16) != 0) {
                n1Var = null;
                break;
            }
            Object[] objArr = oVar.f30098b;
            int[] iArr = oVar.f30099c;
            long[] jArr = oVar.f30097a;
            int length = jArr.length - 2;
            if (length < 0) {
                n1Var = null;
                break;
            }
            int i10 = 0;
            loop0: while (true) {
                long j = jArr[i10];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((j & 255) < 128) {
                            int i13 = (i10 << 3) + i12;
                            Object obj = objArr[i13];
                            if (iArr[i13] != i4) {
                                n1Var = new d0.n1(i1Var, i4, 1, oVar);
                                break loop0;
                            }
                        }
                        j >>= 8;
                    }
                    if (i11 == 8) {
                        if (i10 == length) {
                            i10++;
                        }
                    }
                    n1Var = null;
                    break;
                }
                if (i10 == length) {
                    n1Var = null;
                    break;
                }
                i10++;
            }
            if (n1Var != null) {
                m0.a0 a0Var = (m0.a0) this.L.f28022b.f35910b;
                m0.f fVar = m0.f.f28045c;
                int i14 = fVar.f28069b;
                a0Var.h(fVar);
                a.a.l(a0Var, 0, n1Var);
                a.a.l(a0Var, 1, this.f26370g);
                int i15 = a0Var.f28038g;
                int i16 = fVar.f28068a;
                if (i15 != m0.a0.a(a0Var, i16) || a0Var.f28039h != m0.a0.a(a0Var, i14)) {
                    StringBuilder sb2 = new StringBuilder();
                    int i17 = 0;
                    for (int i18 = 0; i18 < i16; i18++) {
                        if (((1 << i18) & a0Var.f28038g) != 0) {
                            if (i17 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(fVar.b(i18));
                            i17++;
                        }
                    }
                    String string = sb2.toString();
                    StringBuilder sbP = l.c.p(string, "StringBuilder().apply(builderAction).toString()");
                    int i19 = 0;
                    for (int i20 = 0; i20 < i14; i20++) {
                        if (((1 << i20) & a0Var.f28039h) != 0) {
                            if (i17 > 0) {
                                sbP.append(", ");
                            }
                            sbP.append(fVar.c(i20));
                            i19++;
                        }
                    }
                    String string2 = sbP.toString();
                    kotlin.jvm.internal.m.e(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                    sb3.append(fVar);
                    sb3.append(". Not all arguments were provided. Missing ");
                    l.c.u(sb3, i17, " int arguments (", string, ") and ");
                    throw new IllegalStateException(l.c.l(sb3, i19, " object arguments (", string2, ").").toString());
                }
            }
        }
        if (i1Var != null) {
            int i21 = i1Var.f26293a;
            if ((i21 & 16) == 0 && ((i21 & 1) != 0 || this.f26378p)) {
                if (i1Var.f26295c == null) {
                    if (this.O) {
                        w1 w1Var = this.H;
                        cVarA = w1Var.b(w1Var.f26466t);
                    } else {
                        s1 s1Var = this.F;
                        cVarA = s1Var.a(s1Var.f26419i);
                    }
                    i1Var.f26295c = cVarA;
                }
                i1Var.f26293a &= -5;
                i1Var2 = i1Var;
            } else {
                i1Var2 = null;
            }
        } else {
            i1Var2 = null;
        }
        s(false);
        return i1Var2;
    }

    public final void x() throws Throwable {
        if (this.f26386x && this.F.f26419i == this.f26387y) {
            this.f26387y = -1;
            this.f26386x = false;
        }
        s(false);
    }

    public final void y() throws Throwable {
        s(false);
        this.f26365b.b();
        s(false);
        m0.a aVar = this.L;
        if (aVar.f28023c) {
            aVar.d(false);
            aVar.d(false);
            ((m0.a0) aVar.f28022b.f35910b).g(m0.g.f28046c);
            aVar.f28023c = false;
        }
        aVar.b();
        if (aVar.f28024d.f10087b != 0) {
            p.z("Missed recording an endGroup()");
            throw null;
        }
        if (!this.f26371h.f22978a.isEmpty()) {
            p.z("Start/end imbalance");
            throw null;
        }
        j();
        this.F.c();
    }

    public final void z(boolean z2, d1 d1Var) {
        this.f26371h.f22978a.add(this.f26372i);
        this.f26372i = d1Var;
        this.f26373k.b(this.j);
        if (z2) {
            this.j = 0;
        }
        this.f26375m.b(this.f26374l);
        this.f26374l = 0;
    }
}
