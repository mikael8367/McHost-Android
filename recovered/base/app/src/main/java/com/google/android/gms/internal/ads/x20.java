package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x20 extends yv0 {
    public final mt1 A0;
    public final mt1 B0;
    public final mt1 C0;
    public final mt1 D0;
    public final mt1 E0;
    public final mt1 F0;
    public final mt1 G0;
    public final mt1 H0;
    public final mt1 I0;
    public final mt1 J0;
    public final mt1 K0;
    public final mt1 L0;
    public final mt1 M0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final zq0 f14393o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final oa0 f14394p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final q20 f14395q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final y20 f14396r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final mt1 f14397s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final mt1 f14398t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final mt1 f14399u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final mt1 f14400v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final mt1 f14401w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final mt1 f14402x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final mt1 f14403y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final mt1 f14404z0;

    public x20(q20 q20Var, y20 y20Var, zq0 zq0Var, oa0 oa0Var) {
        super(19);
        this.f14395q0 = q20Var;
        this.f14396r0 = y20Var;
        this.f14393o0 = zq0Var;
        this.f14394p0 = oa0Var;
        y50 y50Var = new y50(zq0Var, 0);
        fa0 fa0Var = new fa0(oa0Var, 2);
        y50 y50Var2 = new y50(zq0Var, 3);
        mt1 mt1Var = y20Var.f14727g;
        hi hiVar = q20Var.I0;
        mt1 mt1Var2 = q20Var.f11845f;
        mt1 mt1VarA = mt1.a(new y60(mt1Var, y50Var, fa0Var, y50Var2, mt1Var2, q20Var.f11856m, q20Var.R));
        mt1 mt1VarA2 = mt1.a(new m60(mt1VarA, 8));
        mt1 mt1VarA3 = mt1.a(new j30(q20Var.J0, 12));
        mt1 mt1VarA4 = mt1.a(new q40(y50Var, 0));
        k20 k20Var = q20Var.f11848h;
        ha0 ha0Var = bp1.f6650e;
        mt1 mt1VarA5 = mt1.a(new fx(k20Var, mt1VarA4, ha0Var, 1));
        e20 e20Var = q20Var.f11847g;
        mt1 mt1VarA6 = mt1.a(new o40(mt1VarA3, mt1.a(new k40(e20Var, mt1VarA5, 0)), q20Var.f11839c, mt1.a(new x10(mt1VarA5, mt1VarA3, 3)), mt1Var2));
        mt1 mt1VarA7 = mt1.a(new x10(mt1VarA6, mt1VarA4, 5));
        q30 q30Var = new q30(new q30(fa0Var, 14), 15);
        int i4 = st1.f12923c;
        ArrayList arrayList = new ArrayList(2);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList2.add(y20Var.f14735p);
        arrayList2.add(y20Var.f14736q);
        arrayList.add(mt1VarA2);
        arrayList2.add(mt1VarA7);
        arrayList.add(q30Var);
        mt1 mt1VarA8 = mt1.a(new j70(new st1(arrayList, arrayList2), 3));
        this.f14397s0 = mt1VarA8;
        mt1 mt1VarA9 = mt1.a(s80.f12723e);
        this.f14398t0 = mt1VarA9;
        mt1 mt1Var3 = q20Var.f11839c;
        mt1 mt1VarA10 = mt1.a(new k40(mt1VarA9, (rt1) mt1Var3, 4));
        y50 y50Var3 = new y50(zq0Var, 2);
        e20 e20Var2 = q20Var.f11847g;
        mt1 mt1VarA11 = mt1.a(new j30(e20Var2, 24));
        mt1 mt1VarA12 = mt1.a(r41.G);
        mt1 mt1VarA13 = mt1.a(new x30(e20Var2, q20Var.G, mt1VarA11, mt1VarA12, q20Var.G0, q20Var.f11841d));
        mt1 mt1VarA14 = mt1.a(new x30(q20Var.O, q20Var.N, y50Var, y50Var3, mt1VarA13, y20Var.f14729i));
        fa0 fa0Var2 = new fa0(oa0Var, 1);
        mt1 mt1VarA15 = mt1.a(new k40(mt1VarA9, (rt1) mt1Var3, 9));
        ArrayList arrayList3 = new ArrayList(1);
        ArrayList arrayList4 = new ArrayList(1);
        arrayList4.add(y20Var.f14742w);
        arrayList3.add(mt1VarA15);
        mt1 mt1VarA16 = mt1.a(new fx(new st1(arrayList3, arrayList4), y50Var, y50Var2, 5));
        mt1 mt1VarA17 = mt1.a(new q30(y50Var2, 8));
        this.f14399u0 = mt1VarA17;
        e20 e20Var3 = q20Var.f11847g;
        mt1 mt1Var4 = q20Var.f11839c;
        mt1 mt1VarA18 = mt1.a(new f40(e20Var3, mt1Var4, q20Var.f11841d, y50Var2, y50Var, y20Var.f14732m, mt1VarA14, fa0Var2, fa0Var, q20Var.K, y20Var.f14733n, y20Var.f14729i, y20Var.f14741v, mt1VarA16, mt1VarA17, y20Var.f14728h));
        h20 h20Var = new h20(mt1VarA18, 24);
        m60 m60Var = new m60(mt1.a(new z30(y50Var, q20Var.f11838b0, 0)), 12);
        mt1 mt1Var5 = q20Var.F0;
        mt1 mt1Var6 = q20Var.f11856m;
        mt1 mt1VarA19 = mt1.a(new y60(e20Var3, mt1Var5, mt1Var6, y50Var2, y50Var, q20Var.M, ha0Var));
        int i10 = 6;
        mt1 mt1VarA20 = mt1.a(new m60(mt1VarA19, i10));
        mt1 mt1VarA21 = mt1.a(new m60(mt1VarA, 7));
        mt1 mt1VarA22 = mt1.a(new k40(mt1VarA9, (rt1) mt1Var4, i10));
        mt1 mt1VarA23 = mt1.a(new j30(y20Var.f14730k, 14));
        h20 h20Var2 = new h20(mt1VarA16, 12);
        h20 h20Var3 = new h20(mt1VarA18, 26);
        mt1 mt1VarA24 = mt1.a(new x10(mt1VarA6, mt1VarA4, 4));
        k20 k20Var2 = q20Var.f11848h;
        mt1 mt1VarA25 = mt1.a(new j50(e20Var3, k20Var2, y50Var, fa0Var, mt1Var6));
        this.f14400v0 = mt1VarA25;
        mt1 mt1VarA26 = mt1.a(new j50((rt1) e20Var3, (nt1) fa0Var, (nt1) y50Var, (rt1) k20Var2, (rt1) mt1VarA25, 3));
        m60 m60Var2 = new m60(mt1VarA26, 20);
        ArrayList arrayList5 = new ArrayList(9);
        ArrayList arrayList6 = new ArrayList(3);
        arrayList5.add(y20Var.f14743x);
        arrayList5.add(y20Var.f14744y);
        arrayList6.add(y20Var.f14745z);
        arrayList6.add(y20Var.A);
        arrayList5.add(mt1VarA20);
        arrayList5.add(mt1VarA21);
        arrayList5.add(mt1VarA22);
        arrayList5.add(mt1VarA23);
        arrayList5.add(h20Var2);
        arrayList5.add(h20Var3);
        arrayList6.add(mt1VarA24);
        arrayList5.add(m60Var2);
        int i11 = 2;
        mt1 mt1VarA27 = mt1.a(new j70(new st1(arrayList5, arrayList6), i11));
        this.f14401w0 = mt1VarA27;
        y50 y50Var4 = new y50(zq0Var, 1);
        mt1 mt1VarA28 = mt1.a(new m60(mt1VarA19, i11));
        h20 h20Var4 = new h20(mt1VarA18, 28);
        ArrayList arrayList7 = new ArrayList(2);
        ArrayList arrayList8 = new ArrayList(1);
        arrayList8.add(y20Var.B);
        arrayList7.add(mt1VarA28);
        arrayList7.add(h20Var4);
        mt1 mt1VarA29 = mt1.a(new j50(mt1VarA27, y50Var, q20Var.f11841d, y50Var4, mt1.a(new j70(new st1(arrayList7, arrayList8), 10))));
        this.f14402x0 = mt1VarA29;
        ox oxVar = new ox(oa0Var, mt1VarA29, 12);
        e20 e20Var4 = q20Var.f11847g;
        g70 g70Var = y20Var.f14724d;
        mt1 mt1VarA30 = mt1.a(new x30(new d50(e20Var4, g70Var, i11), e20Var4, q20Var.f11882z, new fa0(oa0Var, 0), hf1.f8635f, y50Var));
        this.f14403y0 = mt1VarA30;
        m60 m60Var3 = new m60(mt1VarA30, 26);
        ArrayList arrayList9 = new ArrayList(6);
        ArrayList arrayList10 = new ArrayList(3);
        arrayList9.add(y20Var.f14737r);
        arrayList10.add(y20Var.f14738s);
        arrayList10.add(y20Var.f14739t);
        arrayList9.add(y20Var.f14740u);
        arrayList9.add(mt1VarA10);
        arrayList9.add(h20Var);
        arrayList9.add(m60Var);
        arrayList10.add(oxVar);
        arrayList9.add(m60Var3);
        mt1 mt1VarA31 = mt1.a(new j70(new st1(arrayList9, arrayList10), 4));
        this.f14404z0 = mt1VarA31;
        mt1 mt1VarA32 = mt1.a(new m60(mt1VarA19, 5));
        mt1 mt1VarA33 = mt1.a(new k40(mt1VarA9, (rt1) mt1Var3, 3));
        mt1 mt1VarA34 = mt1.a(new m60(mt1.a(new d50(q20Var.B0, g70Var, 1)), 3));
        h20 h20Var5 = new h20(mt1VarA18, 23);
        mt1 mt1VarA35 = mt1.a(new ox(q20Var.X, y50Var3, 11));
        m60 m60Var4 = new m60(mt1VarA35, 18);
        ArrayList arrayList11 = new ArrayList(6);
        ArrayList arrayList12 = new ArrayList(3);
        arrayList11.add(y20Var.C);
        arrayList11.add(y20Var.D);
        arrayList12.add(y20Var.E);
        arrayList12.add(y20Var.F);
        arrayList11.add(mt1VarA32);
        arrayList11.add(mt1VarA33);
        arrayList12.add(mt1VarA34);
        arrayList11.add(h20Var5);
        arrayList11.add(m60Var4);
        mt1 mt1VarA36 = mt1.a(new j70(new st1(arrayList11, arrayList12), 0));
        this.A0 = mt1VarA36;
        h20 h20Var6 = new h20(mt1VarA18, 29);
        ArrayList arrayList13 = new ArrayList(1);
        ArrayList arrayList14 = new ArrayList(1);
        arrayList14.add(y20Var.G);
        arrayList13.add(h20Var6);
        this.B0 = mt1.a(new j70(new st1(arrayList13, arrayList14), 19));
        h20 h20Var7 = new h20(mt1.a(new z30(y50Var, q20Var.O, 1)), 22);
        ArrayList arrayList15 = new ArrayList(1);
        ArrayList arrayList16 = new ArrayList(1);
        arrayList16.add(y20Var.H);
        arrayList15.add(h20Var7);
        this.C0 = mt1.a(new j70(new st1(arrayList15, arrayList16), 21));
        mt1 mt1VarA37 = mt1.a(new k40(mt1VarA9, (rt1) mt1Var3, 10));
        ArrayList arrayList17 = new ArrayList(1);
        ArrayList arrayList18 = new ArrayList(1);
        arrayList18.add(y20Var.I);
        arrayList17.add(mt1VarA37);
        mt1 mt1VarA38 = mt1.a(new j70(new st1(arrayList17, arrayList18), 20));
        this.D0 = mt1VarA38;
        mt1 mt1VarA39 = mt1.a(new m60(mt1VarA, 9));
        h20 h20Var8 = new h20(mt1VarA18, 27);
        m60 m60Var5 = new m60(mt1VarA26, 21);
        mt1 mt1Var7 = y20Var.f14727g;
        c50 c50Var = new c50(mt1Var7, k20Var, y50Var, g70Var);
        ArrayList arrayList19 = new ArrayList(9);
        ArrayList arrayList20 = new ArrayList(4);
        arrayList19.add(y20Var.J);
        arrayList20.add(y20Var.K);
        arrayList19.add(y20Var.L);
        arrayList19.add(y20Var.M);
        arrayList20.add(y20Var.N);
        arrayList20.add(y20Var.O);
        arrayList20.add(y20Var.P);
        arrayList19.add(y20Var.Q);
        arrayList19.add(y20Var.R);
        arrayList19.add(mt1VarA39);
        arrayList19.add(h20Var8);
        arrayList19.add(m60Var5);
        arrayList19.add(c50Var);
        this.E0 = mt1.a(new j70(new st1(arrayList19, arrayList20), 5));
        mt1 mt1VarA40 = mt1.a(new h20(mt1VarA31, 11));
        this.F0 = mt1VarA40;
        m60 m60Var6 = new m60(mt1VarA40, 1);
        mt1 mt1VarA41 = mt1.a(new k40(mt1VarA9, (rt1) mt1Var3, 8));
        mt1 mt1VarA42 = mt1.a(new x10(mt1VarA6, mt1VarA4, 7));
        m60 m60Var7 = new m60(mt1VarA26, 22);
        m60 m60Var8 = new m60(mt1VarA35, 19);
        mt1 mt1VarA43 = mt1.a(new x30(y50Var2, y50Var, q20Var.f11845f, q20Var.f11856m, q20Var.f11841d, q20Var.O));
        m60 m60Var9 = new m60(mt1VarA43, 25);
        ArrayList arrayList21 = new ArrayList(5);
        ArrayList arrayList22 = new ArrayList(2);
        arrayList22.add(y20Var.T);
        arrayList21.add(m60Var6);
        arrayList21.add(mt1VarA41);
        arrayList22.add(mt1VarA42);
        arrayList21.add(m60Var7);
        arrayList21.add(m60Var8);
        arrayList21.add(m60Var9);
        mt1 mt1VarA44 = mt1.a(new j70(new st1(arrayList21, arrayList22), 9));
        this.G0 = mt1VarA44;
        List list = Collections.EMPTY_LIST;
        ArrayList arrayList23 = new ArrayList(1);
        arrayList23.add(y20Var.U);
        this.H0 = mt1.a(new j70(new st1(list, arrayList23), 24));
        mt1 mt1VarA45 = mt1.a(new m60(mt1VarA19, 4));
        m60 m60Var10 = new m60(mt1VarA29, 17);
        ArrayList arrayList24 = new ArrayList(1);
        ArrayList arrayList25 = new ArrayList(1);
        arrayList24.add(mt1VarA45);
        arrayList25.add(m60Var10);
        this.I0 = mt1.a(new j70(new st1(arrayList24, arrayList25), 13));
        mt1 mt1VarA46 = mt1.a(new k40(mt1VarA9, (rt1) mt1Var3, 5));
        h20 h20Var9 = new h20(mt1VarA18, 25);
        m60 m60Var11 = new m60(mt1VarA29, 14);
        mt1 mt1VarA47 = mt1.a(new d50(e20Var, y20Var.f14729i, 12));
        this.J0 = mt1VarA47;
        m60 m60Var12 = new m60(mt1VarA47, 15);
        ArrayList arrayList26 = new ArrayList(3);
        ArrayList arrayList27 = new ArrayList(2);
        arrayList27.add(y20Var.V);
        arrayList26.add(mt1VarA46);
        arrayList26.add(h20Var9);
        arrayList27.add(m60Var11);
        arrayList26.add(m60Var12);
        j70 j70Var = new j70(new st1(arrayList26, arrayList27), 1);
        mt1 mt1VarA48 = mt1.a(new m60(mt1VarA19, 0));
        ArrayList arrayList28 = new ArrayList(1);
        List list2 = Collections.EMPTY_LIST;
        arrayList28.add(mt1VarA48);
        this.K0 = mt1.a(new fx(j70Var, new st1(arrayList28, list2), q20Var.f11841d, 4));
        m60 m60Var13 = new m60(mt1.a(new m60(mt1VarA8, 29)), 27);
        m60 m60Var14 = new m60(mt1VarA47, 16);
        ArrayList arrayList29 = new ArrayList(1);
        ArrayList arrayList30 = new ArrayList(1);
        arrayList30.add(m60Var13);
        arrayList29.add(m60Var14);
        this.L0 = mt1.a(new x10(mt1VarA44, mt1.a(new j70(new st1(arrayList29, arrayList30), 18)), 8));
        int i12 = 6;
        mt1 mt1VarA49 = mt1.a(new x10(mt1VarA6, mt1VarA4, i12));
        m60 m60Var15 = new m60(mt1VarA29, 24);
        List list3 = Collections.EMPTY_LIST;
        ArrayList arrayList31 = new ArrayList(3);
        arrayList31.add(y20Var.X);
        arrayList31.add(mt1VarA49);
        arrayList31.add(m60Var15);
        mt1 mt1VarA50 = mt1.a(new fx(mt1Var7, new st1(list3, arrayList31), y50Var, i12));
        mt1 mt1VarA51 = mt1.a(new fx(mt1Var7, k20Var, y50Var, 3));
        mt1 mt1VarA52 = mt1.a(new k40((rt1) mt1Var7, mt1VarA51, 2));
        ox oxVar2 = new ox(oa0Var, mt1Var3, 13);
        ArrayList arrayList32 = new ArrayList(1);
        ArrayList arrayList33 = new ArrayList(1);
        arrayList33.add(y20Var.Y);
        arrayList32.add(oxVar2);
        this.M0 = mt1.a(new zd0(mt1VarA36, mt1VarA31, y20Var.W, mt1VarA44, y20Var.S, q20Var.f11839c, mt1VarA50, mt1VarA6, mt1VarA52, mt1VarA51, q20Var.K, mt1.a(new j70(new st1(arrayList32, arrayList33), 12)), q20Var.M, q20Var.O, q20Var.f11856m, mt1VarA38, mt1VarA13, mt1VarA12, q20Var.f11865q0, mt1VarA43, mt1VarA17, q20Var.R));
    }

    public final ea0 T() {
        zq0 zq0Var = this.f14393o0;
        nq0 nq0Var = (nq0) zq0Var.f15752b;
        nn1.c(nq0Var);
        hq0 hq0Var = (hq0) zq0Var.f15753c;
        nn1.c(hq0Var);
        w70 w70Var = (w70) this.f14397s0.zzb();
        a80 a80Var = (a80) this.E0.zzb();
        y20 y20Var = this.f14396r0;
        bp0 bp0Var = y20Var.f14721a.f8234o;
        h70 h70Var = new h70(hq0Var, (String) zq0Var.f15754d, (aj0) y20Var.f14731l.zzb(), zq0Var.t(), (String) y20Var.f14725e.zzb());
        t80 t80Var = (t80) this.f14398t0.zzb();
        g90 g90Var = y20Var.f14721a;
        a71 a71VarM = b71.m(2);
        a71VarM.g(g90Var.f8227g);
        yf0 yf0Var = (yf0) y20Var.f14726f.zzb();
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        a71VarM.f(new s90(yf0Var, jyVar));
        c80 c80Var = new c80(a71VarM.h());
        q90 q90Var = (q90) this.B0.zzb();
        u60 u60Var = (u60) this.f14399u0.zzb();
        q20 q20Var = this.f14395q0;
        ib ibVar = new ib(nq0Var, hq0Var, w70Var, a80Var, bp0Var, h70Var, t80Var, c80Var, q90Var, u60Var, (df0) q20Var.f11865q0.zzb());
        Context context = (Context) y20Var.f14727g.zzb();
        oa0 oa0Var = this.f14394p0;
        u00 u00Var = (u00) oa0Var.f11259c;
        a71 a71VarM2 = b71.m(3);
        Set setB = oa0Var.B((s60) this.f14402x0.zzb());
        nn1.c(setB);
        a71VarM2.g(setB);
        ma0 ma0Var = (ma0) this.f14403y0.zzb();
        jy jyVar2 = ky.f9970h;
        a71VarM2.f(new s90(ma0Var, jyVar2));
        a71VarM2.f(new s90((hs0) this.J0.zzb(), jyVar2));
        return new ea0(ibVar, context, u00Var, new ds0(a71VarM2.h()), (ja0) oa0Var.f11258b, (z50) this.F0.zzb(), (pw0) q20Var.N0.zzb(), (q70) this.K0.zzb(), ((ey) q20Var.F.zzb()).f7766c, (se0) q20Var.f11856m.zzb());
    }
}
