package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r20 extends yv0 {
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

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final zq0 f12251o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final oa0 f12252p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final r9 f12253q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final q20 f12254r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final t20 f12255s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final mt1 f12256t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final mt1 f12257u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final mt1 f12258v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final mt1 f12259w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final mt1 f12260x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final mt1 f12261y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final mt1 f12262z0;

    public r20(q20 q20Var, t20 t20Var, zq0 zq0Var, oa0 oa0Var, r9 r9Var) {
        super(19);
        this.f12254r0 = q20Var;
        this.f12255s0 = t20Var;
        this.f12251o0 = zq0Var;
        this.f12252p0 = oa0Var;
        this.f12253q0 = r9Var;
        y50 y50Var = new y50(zq0Var, 0);
        fa0 fa0Var = new fa0(oa0Var, 2);
        y50 y50Var2 = new y50(zq0Var, 3);
        mt1 mt1Var = t20Var.j;
        hi hiVar = q20Var.I0;
        mt1 mt1Var2 = q20Var.f11845f;
        mt1 mt1VarA = mt1.a(new y60(mt1Var, y50Var, fa0Var, y50Var2, mt1Var2, q20Var.f11856m, q20Var.R));
        mt1 mt1VarA2 = mt1.a(new m60(mt1VarA, 8));
        mt1 mt1VarA3 = mt1.a(new j30(q20Var.J0, 12));
        mt1 mt1VarA4 = mt1.a(new q40(y50Var, 0));
        k20 k20Var = q20Var.f11848h;
        hi hiVar2 = r41.E;
        mt1 mt1VarA5 = mt1.a(new fx(k20Var, mt1VarA4, hiVar2, 1));
        e20 e20Var = q20Var.f11847g;
        mt1 mt1VarA6 = mt1.a(new o40(mt1VarA3, mt1.a(new k40(e20Var, mt1VarA5, 0)), q20Var.f11839c, mt1.a(new x10(mt1VarA5, mt1VarA3, 3)), mt1Var2));
        mt1 mt1VarA7 = mt1.a(new x10(mt1VarA6, mt1VarA4, 5));
        int i4 = st1.f12923c;
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList2.add(t20Var.f13055q);
        arrayList2.add(t20Var.f13056r);
        arrayList.add(mt1VarA2);
        arrayList2.add(mt1VarA7);
        mt1 mt1VarA8 = mt1.a(new j70(new st1(arrayList, arrayList2), 3));
        this.f12256t0 = mt1VarA8;
        mt1 mt1VarA9 = mt1.a(s80.f12723e);
        this.f12257u0 = mt1VarA9;
        mt1 mt1Var3 = q20Var.f11839c;
        mt1 mt1VarA10 = mt1.a(new k40(mt1VarA9, (rt1) mt1Var3, 4));
        y50 y50Var3 = new y50(zq0Var, 2);
        e20 e20Var2 = q20Var.f11847g;
        mt1 mt1VarA11 = mt1.a(new j30(e20Var2, 24));
        mt1 mt1VarA12 = mt1.a(r41.G);
        mt1 mt1VarA13 = mt1.a(new x30(e20Var2, q20Var.G, mt1VarA11, mt1VarA12, q20Var.G0, q20Var.f11841d));
        mt1 mt1VarA14 = mt1.a(new x30(q20Var.O, q20Var.N, y50Var, y50Var3, mt1VarA13, t20Var.f13045f));
        fa0 fa0Var2 = new fa0(oa0Var, 1);
        mt1 mt1VarA15 = mt1.a(new k40(mt1VarA9, (rt1) mt1Var3, 9));
        ArrayList arrayList3 = new ArrayList(1);
        ArrayList arrayList4 = new ArrayList(1);
        arrayList4.add(t20Var.f13061w);
        arrayList3.add(mt1VarA15);
        mt1 mt1VarA16 = mt1.a(new fx(new st1(arrayList3, arrayList4), y50Var, y50Var2, 5));
        mt1 mt1VarA17 = mt1.a(new q30(y50Var2, 8));
        this.f12258v0 = mt1VarA17;
        e20 e20Var3 = q20Var.f11847g;
        mt1 mt1Var4 = q20Var.f11839c;
        mt1 mt1VarA18 = mt1.a(new f40(e20Var3, mt1Var4, q20Var.f11841d, y50Var2, y50Var, t20Var.f13052n, mt1VarA14, fa0Var2, fa0Var, q20Var.K, t20Var.f13053o, t20Var.f13045f, t20Var.f13060v, mt1VarA16, mt1VarA17, t20Var.f13050l));
        h20 h20Var = new h20(mt1VarA18, 24);
        m60 m60Var = new m60(mt1.a(new z30(y50Var, q20Var.f11838b0, 0)), 12);
        mt1 mt1Var5 = q20Var.F0;
        mt1 mt1Var6 = q20Var.f11856m;
        mt1 mt1VarA19 = mt1.a(new y60(e20Var3, mt1Var5, mt1Var6, y50Var2, y50Var, q20Var.M, hiVar2));
        int i10 = 6;
        mt1 mt1VarA20 = mt1.a(new m60(mt1VarA19, i10));
        mt1 mt1VarA21 = mt1.a(new m60(mt1VarA, 7));
        mt1 mt1VarA22 = mt1.a(new k40(mt1VarA9, (rt1) mt1Var4, i10));
        mt1 mt1VarA23 = mt1.a(new j30(t20Var.f13048i, 14));
        h20 h20Var2 = new h20(mt1VarA16, 12);
        h20 h20Var3 = new h20(mt1VarA18, 26);
        mt1 mt1VarA24 = mt1.a(new x10(mt1VarA6, mt1VarA4, 4));
        k20 k20Var2 = q20Var.f11848h;
        mt1 mt1VarA25 = mt1.a(new j50(e20Var3, k20Var2, y50Var, fa0Var, mt1Var6));
        this.f12259w0 = mt1VarA25;
        mt1 mt1VarA26 = mt1.a(new j50((rt1) e20Var3, (nt1) fa0Var, (nt1) y50Var, (rt1) k20Var2, (rt1) mt1VarA25, 3));
        m60 m60Var2 = new m60(mt1VarA26, 20);
        ArrayList arrayList5 = new ArrayList(9);
        ArrayList arrayList6 = new ArrayList(3);
        arrayList5.add(t20Var.f13062x);
        arrayList5.add(t20Var.f13063y);
        arrayList6.add(t20Var.f13064z);
        arrayList6.add(t20Var.A);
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
        this.f12260x0 = mt1VarA27;
        y50 y50Var4 = new y50(zq0Var, 1);
        mt1 mt1VarA28 = mt1.a(new m60(mt1VarA19, i11));
        h20 h20Var4 = new h20(mt1VarA18, 28);
        ArrayList arrayList7 = new ArrayList(2);
        ArrayList arrayList8 = new ArrayList(1);
        arrayList8.add(t20Var.B);
        arrayList7.add(mt1VarA28);
        arrayList7.add(h20Var4);
        mt1 mt1VarA29 = mt1.a(new j50(mt1VarA27, y50Var, q20Var.f11841d, y50Var4, mt1.a(new j70(new st1(arrayList7, arrayList8), 10))));
        this.f12261y0 = mt1VarA29;
        ox oxVar = new ox(oa0Var, mt1VarA29, 12);
        e20 e20Var4 = q20Var.f11847g;
        g70 g70Var = t20Var.f13044e;
        mt1 mt1VarA30 = mt1.a(new x30(new d50(e20Var4, g70Var, i11), e20Var4, q20Var.f11882z, new fa0(oa0Var, 0), yv0.f15399d0, y50Var));
        this.f12262z0 = mt1VarA30;
        m60 m60Var3 = new m60(mt1VarA30, 26);
        ArrayList arrayList9 = new ArrayList(5);
        ArrayList arrayList10 = new ArrayList(3);
        arrayList9.add(t20Var.f13057s);
        arrayList10.add(t20Var.f13058t);
        arrayList10.add(t20Var.f13059u);
        arrayList9.add(mt1VarA10);
        arrayList9.add(h20Var);
        arrayList9.add(m60Var);
        arrayList10.add(oxVar);
        arrayList9.add(m60Var3);
        mt1 mt1VarA31 = mt1.a(new j70(new st1(arrayList9, arrayList10), 4));
        this.A0 = mt1VarA31;
        mt1 mt1VarA32 = mt1.a(new m60(mt1VarA19, 5));
        mt1 mt1VarA33 = mt1.a(new k40(mt1VarA9, (rt1) mt1Var3, 3));
        mt1 mt1VarA34 = mt1.a(new m60(mt1.a(new d50(q20Var.B0, g70Var, 1)), 3));
        h20 h20Var5 = new h20(mt1VarA18, 23);
        mt1 mt1VarA35 = mt1.a(new ox(q20Var.X, y50Var3, 11));
        m60 m60Var4 = new m60(mt1VarA35, 18);
        ArrayList arrayList11 = new ArrayList(6);
        ArrayList arrayList12 = new ArrayList(3);
        arrayList11.add(t20Var.C);
        arrayList11.add(t20Var.D);
        arrayList12.add(t20Var.E);
        arrayList12.add(t20Var.F);
        arrayList11.add(mt1VarA32);
        arrayList11.add(mt1VarA33);
        arrayList12.add(mt1VarA34);
        arrayList11.add(h20Var5);
        arrayList11.add(m60Var4);
        mt1 mt1VarA36 = mt1.a(new j70(new st1(arrayList11, arrayList12), 0));
        this.B0 = mt1VarA36;
        h20 h20Var6 = new h20(mt1VarA18, 29);
        ArrayList arrayList13 = new ArrayList(1);
        ArrayList arrayList14 = new ArrayList(1);
        arrayList14.add(t20Var.G);
        arrayList13.add(h20Var6);
        this.C0 = mt1.a(new j70(new st1(arrayList13, arrayList14), 19));
        h20 h20Var7 = new h20(mt1.a(new z30(y50Var, q20Var.O, 1)), 22);
        ArrayList arrayList15 = new ArrayList(1);
        new ArrayList(1).add(t20Var.H);
        arrayList15.add(h20Var7);
        mt1 mt1VarA37 = mt1.a(new k40(mt1VarA9, (rt1) mt1Var3, 10));
        ArrayList arrayList16 = new ArrayList(1);
        ArrayList arrayList17 = new ArrayList(1);
        arrayList17.add(t20Var.I);
        arrayList16.add(mt1VarA37);
        mt1 mt1VarA38 = mt1.a(new j70(new st1(arrayList16, arrayList17), 20));
        this.D0 = mt1VarA38;
        mt1 mt1VarA39 = mt1.a(new m60(mt1VarA, 9));
        h20 h20Var8 = new h20(mt1VarA18, 27);
        m60 m60Var5 = new m60(mt1VarA26, 21);
        mt1 mt1Var7 = t20Var.j;
        c50 c50Var = new c50(mt1Var7, k20Var, y50Var, g70Var);
        ArrayList arrayList18 = new ArrayList(9);
        ArrayList arrayList19 = new ArrayList(4);
        arrayList18.add(t20Var.J);
        arrayList19.add(t20Var.K);
        arrayList18.add(t20Var.L);
        arrayList18.add(t20Var.M);
        arrayList19.add(t20Var.N);
        arrayList19.add(t20Var.O);
        arrayList19.add(t20Var.P);
        arrayList18.add(t20Var.Q);
        arrayList18.add(t20Var.R);
        arrayList18.add(mt1VarA39);
        arrayList18.add(h20Var8);
        arrayList18.add(m60Var5);
        arrayList18.add(c50Var);
        int i12 = 5;
        this.E0 = mt1.a(new j70(new st1(arrayList18, arrayList19), i12));
        m60 m60Var6 = new m60(mt1.a(new h20(mt1VarA31, 11)), 1);
        mt1 mt1VarA40 = mt1.a(new k40(mt1VarA9, (rt1) mt1Var3, 8));
        m60 m60Var7 = new m60(mt1VarA26, 22);
        m60 m60Var8 = new m60(mt1VarA35, 19);
        mt1 mt1VarA41 = mt1.a(new x30(y50Var2, y50Var, q20Var.f11845f, q20Var.f11856m, q20Var.f11841d, q20Var.O));
        int i13 = 25;
        m60 m60Var9 = new m60(mt1VarA41, i13);
        ArrayList arrayList20 = new ArrayList(5);
        ArrayList arrayList21 = new ArrayList(1);
        arrayList21.add(t20Var.T);
        arrayList20.add(m60Var6);
        arrayList20.add(mt1VarA40);
        arrayList20.add(m60Var7);
        arrayList20.add(m60Var8);
        arrayList20.add(m60Var9);
        mt1 mt1VarA42 = mt1.a(new j70(new st1(arrayList20, arrayList21), 9));
        this.F0 = mt1VarA42;
        List list = Collections.EMPTY_LIST;
        ArrayList arrayList22 = new ArrayList(1);
        arrayList22.add(t20Var.U);
        this.G0 = mt1.a(new j70(new st1(list, arrayList22), 24));
        mt1 mt1VarA43 = mt1.a(new m60(mt1VarA19, 4));
        m60 m60Var10 = new m60(mt1VarA29, 17);
        ArrayList arrayList23 = new ArrayList(1);
        ArrayList arrayList24 = new ArrayList(1);
        arrayList23.add(mt1VarA43);
        arrayList24.add(m60Var10);
        this.H0 = mt1.a(new j70(new st1(arrayList23, arrayList24), 13));
        mt1 mt1VarA44 = mt1.a(new k40(mt1VarA9, (rt1) mt1Var3, i12));
        h20 h20Var9 = new h20(mt1VarA18, i13);
        m60 m60Var11 = new m60(mt1VarA29, 14);
        mt1 mt1VarA45 = mt1.a(new d50(e20Var, t20Var.f13045f, 12));
        this.I0 = mt1VarA45;
        m60 m60Var12 = new m60(mt1VarA45, 15);
        ArrayList arrayList25 = new ArrayList(3);
        ArrayList arrayList26 = new ArrayList(2);
        arrayList26.add(t20Var.V);
        arrayList25.add(mt1VarA44);
        arrayList25.add(h20Var9);
        arrayList26.add(m60Var11);
        arrayList25.add(m60Var12);
        j70 j70Var = new j70(new st1(arrayList25, arrayList26), 1);
        mt1 mt1VarA46 = mt1.a(new m60(mt1VarA19, 0));
        ArrayList arrayList27 = new ArrayList(1);
        List list2 = Collections.EMPTY_LIST;
        arrayList27.add(mt1VarA46);
        this.J0 = mt1.a(new fx(j70Var, new st1(arrayList27, list2), q20Var.f11841d, 4));
        mt1 mt1VarA47 = mt1.a(new x10(mt1VarA6, mt1VarA4, 6));
        m60 m60Var13 = new m60(mt1VarA29, 24);
        List list3 = Collections.EMPTY_LIST;
        ArrayList arrayList28 = new ArrayList(3);
        arrayList28.add(t20Var.X);
        arrayList28.add(mt1VarA47);
        arrayList28.add(m60Var13);
        mt1 mt1VarA48 = mt1.a(new fx(mt1Var7, new st1(list3, arrayList28), y50Var, 6));
        mt1 mt1VarA49 = mt1.a(new fx(mt1Var7, k20Var, y50Var, 3));
        mt1 mt1VarA50 = mt1.a(new k40((rt1) mt1Var7, mt1VarA49, 2));
        ox oxVar2 = new ox(oa0Var, mt1Var3, 13);
        ArrayList arrayList29 = new ArrayList(1);
        ArrayList arrayList30 = new ArrayList(1);
        arrayList30.add(t20Var.Y);
        arrayList29.add(oxVar2);
        this.K0 = mt1.a(new zd0(mt1VarA36, mt1VarA31, t20Var.W, mt1VarA42, t20Var.S, q20Var.f11839c, mt1VarA48, mt1VarA6, mt1VarA50, mt1VarA49, q20Var.K, mt1.a(new j70(new st1(arrayList29, arrayList30), 12)), q20Var.M, q20Var.O, q20Var.f11856m, mt1VarA38, mt1VarA13, mt1VarA12, q20Var.f11865q0, mt1VarA41, mt1VarA17, q20Var.R));
        m60 m60Var14 = new m60(mt1.a(new m60(mt1VarA8, 29)), 27);
        m60 m60Var15 = new m60(mt1VarA45, 16);
        ArrayList arrayList31 = new ArrayList(1);
        ArrayList arrayList32 = new ArrayList(1);
        arrayList32.add(m60Var14);
        arrayList31.add(m60Var15);
        this.L0 = mt1.a(new x10(mt1VarA42, mt1.a(new j70(new st1(arrayList31, arrayList32), 18)), 8));
    }

    public final t40 T() {
        zq0 zq0Var = this.f12251o0;
        nq0 nq0Var = (nq0) zq0Var.f15752b;
        nn1.c(nq0Var);
        hq0 hq0Var = (hq0) zq0Var.f15753c;
        nn1.c(hq0Var);
        w70 w70Var = (w70) this.f12256t0.zzb();
        a80 a80Var = (a80) this.E0.zzb();
        t20 t20Var = this.f12255s0;
        bp0 bp0Var = t20Var.f13041b.f8234o;
        h70 h70Var = new h70(hq0Var, (String) zq0Var.f15754d, (aj0) t20Var.f13049k.zzb(), zq0Var.t(), (String) t20Var.f13046g.zzb());
        t80 t80Var = (t80) this.f12257u0.zzb();
        g90 g90Var = t20Var.f13041b;
        a71 a71VarM = b71.m(2);
        a71VarM.g(g90Var.f8227g);
        yf0 yf0Var = (yf0) t20Var.f13047h.zzb();
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        a71VarM.f(new s90(yf0Var, jyVar));
        c80 c80Var = new c80(a71VarM.h());
        q90 q90Var = (q90) this.C0.zzb();
        u60 u60Var = (u60) this.f12258v0.zzb();
        q20 q20Var = this.f12254r0;
        ib ibVar = new ib(nq0Var, hq0Var, w70Var, a80Var, bp0Var, h70Var, t80Var, c80Var, q90Var, u60Var, (df0) q20Var.f11865q0.zzb());
        Context context = (Context) t20Var.j.zzb();
        oa0 oa0Var = this.f12252p0;
        u00 u00Var = (u00) oa0Var.f11259c;
        int i4 = this.f12253q0.f12355b;
        mt1 mt1Var = q20Var.f11856m;
        se0 se0Var = (se0) mt1Var.zzb();
        nn1.c(nq0Var);
        oa0 oa0Var2 = new oa0(26, se0Var, nq0Var);
        ja0 ja0Var = (ja0) oa0Var.f11258b;
        a71 a71VarM2 = b71.m(3);
        Set setB = oa0Var.B((s60) this.f12261y0.zzb());
        nn1.c(setB);
        a71VarM2.g(setB);
        ma0 ma0Var = (ma0) this.f12262z0.zzb();
        jy jyVar2 = ky.f9970h;
        a71VarM2.f(new s90(ma0Var, jyVar2));
        a71VarM2.f(new s90((hs0) this.I0.zzb(), jyVar2));
        return new t40(ibVar, context, u00Var, i4, oa0Var2, ja0Var, new ds0(a71VarM2.h()), (q70) this.J0.zzb(), ((ey) q20Var.F.zzb()).f7766c, (se0) mt1Var.zzb());
    }
}
