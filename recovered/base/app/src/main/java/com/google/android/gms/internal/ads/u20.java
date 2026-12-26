package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u20 extends yv0 {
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
    public final mn0 L0;
    public final mt1 M0;
    public final mt1 N0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final hx f13427o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final zq0 f13428p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final q20 f13429q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final v20 f13430r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final mt1 f13431s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final mt1 f13432t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final mt1 f13433u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final mt1 f13434v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final mt1 f13435w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final mt1 f13436x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final mt1 f13437y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final mt1 f13438z0;

    public u20(q20 q20Var, v20 v20Var, zq0 zq0Var, hx hxVar) {
        super(19);
        this.f13429q0 = q20Var;
        this.f13430r0 = v20Var;
        this.f13427o0 = hxVar;
        this.f13428p0 = zq0Var;
        y50 y50Var = new y50(zq0Var, 0);
        a50 a50Var = new a50(hxVar, 3);
        y50 y50Var2 = new y50(zq0Var, 3);
        mt1 mt1Var = v20Var.j;
        hi hiVar = q20Var.I0;
        mt1 mt1Var2 = q20Var.f11845f;
        mt1 mt1VarA = mt1.a(new y60(mt1Var, y50Var, a50Var, y50Var2, mt1Var2, q20Var.f11856m, q20Var.R));
        mt1 mt1VarA2 = mt1.a(new m60(mt1VarA, 8));
        mt1 mt1VarA3 = mt1.a(new j30(q20Var.J0, 12));
        mt1 mt1VarA4 = mt1.a(new q40(y50Var, 0));
        k20 k20Var = q20Var.f11848h;
        hi hiVar2 = bp1.f6649d;
        mt1 mt1VarA5 = mt1.a(new fx(k20Var, mt1VarA4, hiVar2, 1));
        e20 e20Var = q20Var.f11847g;
        mt1 mt1VarA6 = mt1.a(new o40(mt1VarA3, mt1.a(new k40(e20Var, mt1VarA5, 0)), q20Var.f11839c, mt1.a(new x10(mt1VarA5, mt1VarA3, 3)), mt1Var2));
        this.f13431s0 = mt1VarA6;
        mt1 mt1VarA7 = mt1.a(new x10(mt1VarA6, mt1VarA4, 5));
        q30 q30Var = new q30(new q30(a50Var, 14), 15);
        int i4 = st1.f12923c;
        ArrayList arrayList = new ArrayList(2);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList2.add(v20Var.f13774u);
        arrayList2.add(v20Var.f13775v);
        arrayList.add(mt1VarA2);
        arrayList2.add(mt1VarA7);
        arrayList.add(q30Var);
        mt1 mt1VarA8 = mt1.a(new j70(new st1(arrayList, arrayList2), 3));
        this.f13432t0 = mt1VarA8;
        mt1 mt1VarA9 = mt1.a(s80.f12723e);
        this.f13433u0 = mt1VarA9;
        mt1 mt1Var3 = q20Var.f11839c;
        mt1 mt1VarA10 = mt1.a(new k40(mt1VarA9, (rt1) mt1Var3, 4));
        y50 y50Var3 = new y50(zq0Var, 2);
        e20 e20Var2 = q20Var.f11847g;
        mt1 mt1VarA11 = mt1.a(new j30(e20Var2, 24));
        mt1 mt1VarA12 = mt1.a(r41.G);
        mt1 mt1VarA13 = mt1.a(new x30(e20Var2, q20Var.G, mt1VarA11, mt1VarA12, q20Var.G0, q20Var.f11841d));
        mt1 mt1VarA14 = mt1.a(new x30(q20Var.O, q20Var.N, y50Var, y50Var3, mt1VarA13, v20Var.f13765l));
        a50 a50Var2 = new a50(hxVar, 0);
        mt1 mt1VarA15 = mt1.a(new k40(mt1VarA9, (rt1) mt1Var3, 9));
        ArrayList arrayList3 = new ArrayList(1);
        ArrayList arrayList4 = new ArrayList(1);
        arrayList4.add(v20Var.A);
        arrayList3.add(mt1VarA15);
        mt1 mt1VarA16 = mt1.a(new fx(new st1(arrayList3, arrayList4), y50Var, y50Var2, 5));
        mt1 mt1VarA17 = mt1.a(new q30(y50Var2, 8));
        this.f13434v0 = mt1VarA17;
        mt1 mt1VarA18 = mt1.a(new f40(q20Var.f11847g, q20Var.f11839c, q20Var.f11841d, y50Var2, y50Var, v20Var.f13769p, mt1VarA14, a50Var2, a50Var, q20Var.K, v20Var.f13770q, v20Var.f13765l, v20Var.f13779z, mt1VarA16, mt1VarA17, v20Var.f13764k));
        this.f13435w0 = mt1VarA18;
        h20 h20Var = new h20(mt1VarA18, 24);
        m60 m60Var = new m60(mt1.a(new z30(y50Var, q20Var.f11838b0, 0)), 12);
        ArrayList arrayList5 = new ArrayList(4);
        ArrayList arrayList6 = new ArrayList(2);
        arrayList5.add(v20Var.f13776w);
        arrayList6.add(v20Var.f13777x);
        arrayList6.add(v20Var.f13778y);
        arrayList5.add(mt1VarA10);
        arrayList5.add(h20Var);
        arrayList5.add(m60Var);
        mt1 mt1VarA19 = mt1.a(new j70(new st1(arrayList5, arrayList6), 4));
        this.f13436x0 = mt1VarA19;
        mt1 mt1VarA20 = mt1.a(new y60(q20Var.f11847g, q20Var.F0, q20Var.f11856m, y50Var2, y50Var, q20Var.M, hiVar2));
        mt1 mt1VarA21 = mt1.a(new m60(mt1VarA20, 5));
        mt1 mt1VarA22 = mt1.a(new k40(mt1VarA9, (rt1) mt1Var3, 3));
        mt1 mt1Var4 = q20Var.B0;
        g70 g70Var = v20Var.f13758f;
        mt1 mt1VarA23 = mt1.a(new m60(mt1.a(new d50(mt1Var4, g70Var, 1)), 3));
        h20 h20Var2 = new h20(mt1VarA18, 23);
        ArrayList arrayList7 = new ArrayList(5);
        ArrayList arrayList8 = new ArrayList(3);
        arrayList7.add(v20Var.B);
        arrayList7.add(v20Var.C);
        arrayList8.add(v20Var.D);
        arrayList8.add(v20Var.E);
        arrayList7.add(mt1VarA21);
        arrayList7.add(mt1VarA22);
        arrayList8.add(mt1VarA23);
        arrayList7.add(h20Var2);
        mt1 mt1VarA24 = mt1.a(new j70(new st1(arrayList7, arrayList8), 0));
        this.f13437y0 = mt1VarA24;
        e20 e20Var3 = q20Var.f11847g;
        k20 k20Var2 = q20Var.f11848h;
        mt1 mt1Var5 = q20Var.f11856m;
        mt1 mt1VarA25 = mt1.a(new j50(e20Var3, k20Var2, y50Var, a50Var, mt1Var5));
        this.f13438z0 = mt1VarA25;
        mt1 mt1VarA26 = mt1.a(new j50((rt1) e20Var3, (nt1) a50Var, (nt1) y50Var, (rt1) k20Var2, (rt1) mt1VarA25, 0));
        this.A0 = mt1VarA26;
        int i10 = 7;
        h20 h20Var3 = new h20(mt1VarA26, i10);
        q30 q30Var2 = new q30(new fx(a50Var, mt1Var5, y50Var, 2), 3);
        mt1 mt1VarA27 = mt1.a(new m60(mt1VarA20, 6));
        mt1 mt1VarA28 = mt1.a(new m60(mt1VarA, i10));
        mt1 mt1VarA29 = mt1.a(new k40(mt1VarA9, (rt1) mt1Var3, 6));
        mt1 mt1VarA30 = mt1.a(new j30(v20Var.f13767n, 14));
        h20 h20Var4 = new h20(mt1VarA16, 12);
        h20 h20Var5 = new h20(mt1VarA18, 26);
        mt1 mt1VarA31 = mt1.a(new x10(mt1VarA6, mt1VarA4, 4));
        ArrayList arrayList9 = new ArrayList(10);
        ArrayList arrayList10 = new ArrayList(3);
        arrayList9.add(v20Var.F);
        arrayList9.add(v20Var.G);
        arrayList10.add(v20Var.H);
        arrayList10.add(v20Var.I);
        arrayList9.add(h20Var3);
        arrayList9.add(q30Var2);
        arrayList9.add(mt1VarA27);
        arrayList9.add(mt1VarA28);
        arrayList9.add(mt1VarA29);
        arrayList9.add(mt1VarA30);
        arrayList9.add(h20Var4);
        arrayList9.add(h20Var5);
        arrayList10.add(mt1VarA31);
        mt1 mt1VarA32 = mt1.a(new j70(new st1(arrayList9, arrayList10), 2));
        this.B0 = mt1VarA32;
        h20 h20Var6 = new h20(mt1VarA18, 29);
        ArrayList arrayList11 = new ArrayList(1);
        ArrayList arrayList12 = new ArrayList(1);
        arrayList12.add(v20Var.J);
        arrayList11.add(h20Var6);
        mt1 mt1VarA33 = mt1.a(new j70(new st1(arrayList11, arrayList12), 19));
        this.C0 = mt1VarA33;
        h20 h20Var7 = new h20(mt1.a(new z30(y50Var, q20Var.O, 1)), 22);
        ArrayList arrayList13 = new ArrayList(1);
        ArrayList arrayList14 = new ArrayList(1);
        arrayList14.add(v20Var.K);
        arrayList13.add(h20Var7);
        mt1 mt1VarA34 = mt1.a(new j70(new st1(arrayList13, arrayList14), 21));
        this.D0 = mt1VarA34;
        mt1 mt1VarA35 = mt1.a(new k40(mt1VarA9, (rt1) mt1Var3, 10));
        ArrayList arrayList15 = new ArrayList(1);
        ArrayList arrayList16 = new ArrayList(1);
        arrayList16.add(v20Var.L);
        arrayList15.add(mt1VarA35);
        mt1 mt1VarA36 = mt1.a(new j70(new st1(arrayList15, arrayList16), 20));
        this.E0 = mt1VarA36;
        mt1 mt1VarA37 = mt1.a(new k40(mt1VarA9, (rt1) mt1Var3, 7));
        h20 h20Var8 = new h20(mt1VarA16, 13);
        ArrayList arrayList17 = new ArrayList(2);
        ArrayList arrayList18 = new ArrayList(1);
        arrayList18.add(v20Var.S);
        arrayList17.add(mt1VarA37);
        arrayList17.add(h20Var8);
        mt1 mt1VarA38 = mt1.a(new j70(new st1(arrayList17, arrayList18), 8));
        mt1 mt1VarA39 = mt1.a(new m60(mt1VarA20, 2));
        h20 h20Var9 = new h20(mt1VarA18, 28);
        ArrayList arrayList19 = new ArrayList(2);
        ArrayList arrayList20 = new ArrayList(1);
        arrayList20.add(v20Var.T);
        arrayList19.add(mt1VarA39);
        arrayList19.add(h20Var9);
        mt1 mt1VarA40 = mt1.a(new mm(y50Var, mt1VarA32, mt1VarA38, mt1.a(new j70(new st1(arrayList19, arrayList20), 10))));
        this.F0 = mt1VarA40;
        mt1 mt1VarA41 = mt1.a(new m60(mt1VarA, 9));
        this.G0 = mt1VarA41;
        m60 m60Var2 = new m60(mt1.a(new h20(mt1VarA19, 11)), 1);
        mt1 mt1VarA42 = mt1.a(new k40(mt1VarA9, (rt1) mt1Var3, 8));
        ArrayList arrayList21 = new ArrayList(2);
        ArrayList arrayList22 = new ArrayList(1);
        arrayList22.add(v20Var.V);
        arrayList21.add(m60Var2);
        arrayList21.add(mt1VarA42);
        mt1 mt1VarA43 = mt1.a(new j70(new st1(arrayList21, arrayList22), 9));
        this.H0 = mt1VarA43;
        List list = Collections.EMPTY_LIST;
        ArrayList arrayList23 = new ArrayList(1);
        arrayList23.add(v20Var.W);
        this.I0 = mt1.a(new j70(new st1(list, arrayList23), 24));
        h20 h20Var10 = new h20(mt1VarA40, 5);
        mt1 mt1VarA44 = mt1.a(new m60(mt1VarA20, 4));
        ArrayList arrayList24 = new ArrayList(1);
        ArrayList arrayList25 = new ArrayList(1);
        arrayList25.add(h20Var10);
        arrayList24.add(mt1VarA44);
        this.J0 = mt1.a(new j70(new st1(arrayList24, arrayList25), 13));
        mt1 mt1VarA45 = mt1.a(new k40(mt1VarA9, (rt1) mt1Var3, 5));
        h20 h20Var11 = new h20(mt1VarA18, 25);
        ArrayList arrayList26 = new ArrayList(2);
        ArrayList arrayList27 = new ArrayList(1);
        arrayList27.add(v20Var.X);
        arrayList26.add(mt1VarA45);
        arrayList26.add(h20Var11);
        j70 j70Var = new j70(new st1(arrayList26, arrayList27), 1);
        mt1 mt1VarA46 = mt1.a(new m60(mt1VarA20, 0));
        ArrayList arrayList28 = new ArrayList(1);
        List list2 = Collections.EMPTY_LIST;
        arrayList28.add(mt1VarA46);
        this.K0 = mt1.a(new fx(j70Var, new st1(arrayList28, list2), q20Var.f11841d, 4));
        h20 h20Var12 = new h20(hxVar, mt1VarA40, 6);
        h20 h20Var13 = new h20(hxVar, mt1VarA26, 8);
        c50 c50Var = new c50(hxVar, v20Var.j, q20Var.f11848h, y50Var, v20Var.f13758f);
        h20 h20Var14 = new h20(mt1VarA18, 27);
        ArrayList arrayList29 = new ArrayList(9);
        ArrayList arrayList30 = new ArrayList(5);
        arrayList29.add(v20Var.M);
        arrayList30.add(v20Var.N);
        arrayList29.add(v20Var.O);
        arrayList29.add(v20Var.P);
        arrayList30.add(v20Var.Z);
        arrayList30.add(v20Var.f13749a0);
        arrayList30.add(v20Var.f13751b0);
        arrayList29.add(v20Var.Q);
        arrayList29.add(v20Var.R);
        arrayList30.add(h20Var12);
        arrayList29.add(h20Var13);
        arrayList29.add(c50Var);
        arrayList29.add(mt1VarA41);
        arrayList29.add(h20Var14);
        int i11 = 2;
        ox oxVar = new ox(hxVar, new st1(arrayList29, arrayList30), i11);
        j50 j50Var = new j50(y50Var, new y50(zq0Var, 1), v20Var.f13768o, y50Var3, v20Var.f13760g);
        ArrayList arrayList31 = new ArrayList(1);
        ArrayList arrayList32 = new ArrayList(1);
        arrayList32.add(v20Var.f13755d0);
        arrayList31.add(v20Var.f13757e0);
        d60 d60Var = new d60(y50Var2, y50Var, mt1VarA8, oxVar, v20Var.f13753c0, j50Var, mt1VarA9, new j70(new st1(arrayList31, arrayList32), 6), mt1VarA33, mt1VarA17, q20Var.f11865q0);
        a50 a50Var3 = new a50(hxVar, 1);
        a50 a50Var4 = new a50(hxVar, i11);
        mn0 mn0Var = new mn0();
        this.L0 = mn0Var;
        mt1 mt1Var6 = v20Var.j;
        mn0.a(mn0Var, new j50((rt1) mt1Var6, (rt1) v20Var.Y, (nt1) v20Var.f13758f, (nt1) new q30(new x40(d60Var, mt1Var6, a50Var3, a50Var2, a50Var, a50Var4, v20Var.f13759f0, mt1VarA34, mn0Var, q20Var.f11839c), 2), (rt1) q20Var.f11856m, 13));
        h20 h20Var15 = new h20(mt1VarA40, 9);
        int i12 = 6;
        h20 h20Var16 = new h20(mt1.a(new q30(new d50(e20Var, g70Var, 0), 6)), 10);
        q30 q30Var3 = new q30(new ox(a50Var, mt1Var3, 7), 4);
        mt1 mt1VarA47 = mt1.a(new x10(mt1VarA6, mt1VarA4, i12));
        ArrayList arrayList33 = new ArrayList(1);
        ArrayList arrayList34 = new ArrayList(4);
        arrayList34.add(v20Var.h0);
        arrayList34.add(h20Var15);
        arrayList33.add(h20Var16);
        arrayList34.add(q30Var3);
        arrayList34.add(mt1VarA47);
        st1 st1Var = new st1(arrayList33, arrayList34);
        mt1 mt1Var7 = v20Var.j;
        mt1 mt1VarA48 = mt1.a(new fx(mt1Var7, st1Var, y50Var, i12));
        this.M0 = mt1VarA48;
        mt1 mt1VarA49 = mt1.a(new fx(mt1Var7, k20Var, y50Var, 3));
        mt1 mt1VarA50 = mt1.a(new k40((rt1) mt1Var7, mt1VarA49, i11));
        j30 j30Var = new j30(v20Var.f13771r, 13);
        ArrayList arrayList35 = new ArrayList(1);
        ArrayList arrayList36 = new ArrayList(1);
        arrayList36.add(v20Var.f13763i0);
        arrayList35.add(j30Var);
        mt1 mt1VarA51 = mt1.a(new j70(new st1(arrayList35, arrayList36), 12));
        mt1 mt1Var8 = q20Var.f11845f;
        mt1 mt1Var9 = q20Var.f11856m;
        mt1 mt1Var10 = q20Var.f11841d;
        mt1 mt1Var11 = q20Var.O;
        this.N0 = mt1.a(new zd0(mt1VarA24, mt1VarA19, v20Var.g0, mt1VarA43, v20Var.U, q20Var.f11839c, mt1VarA48, mt1VarA6, mt1VarA50, mt1VarA49, q20Var.K, mt1VarA51, q20Var.M, mt1Var11, mt1Var9, mt1VarA36, mt1VarA13, mt1VarA12, q20Var.f11865q0, mt1.a(new x30(y50Var2, y50Var, mt1Var8, mt1Var9, mt1Var10, mt1Var11)), mt1VarA17, q20Var.R));
    }

    public final a80 T() {
        a71 a71VarM = b71.m(14);
        v20 v20Var = this.f13430r0;
        a71VarM.f(v20Var.M.zzb());
        a71VarM.g((Iterable) v20Var.N.zzb());
        a71VarM.f(v20Var.O.zzb());
        a71VarM.f(v20Var.P.zzb());
        bf0 bf0Var = (bf0) v20Var.f13761h.zzb();
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        Set setJ = o90.j(bf0Var, jyVar);
        nn1.c(setJ);
        a71VarM.g(setJ);
        a71VarM.g(v20Var.f13748a.f8226f);
        Set set = Collections.EMPTY_SET;
        nn1.c(set);
        a71VarM.g(set);
        a71VarM.f(v20Var.Q.zzb());
        a71VarM.f(v20Var.R.zzb());
        k50 k50Var = (k50) this.F0.zzb();
        jy jyVar2 = ky.f9970h;
        Set setSingleton = Collections.singleton(new s90(k50Var, jyVar2));
        nn1.c(setSingleton);
        a71VarM.g(setSingleton);
        a71VarM.f(new s90((i50) this.A0.zzb(), ky.f9968f));
        Context context = (Context) v20Var.j.zzb();
        d70 d70Var = v20Var.f13750b;
        a8.a aVar = this.f13429q0.f11835a.f6099a;
        nn1.c(aVar);
        hq0 hq0Var = (hq0) this.f13428p0.f15753c;
        nn1.c(hq0Var);
        rq0 rq0Var = d70Var.f7173b;
        nn1.c(rq0Var);
        a71VarM.f(new s90(new z40(context, aVar, hq0Var, rq0Var, 0), jyVar2));
        a71VarM.f(this.G0.zzb());
        a71VarM.f(new s90((e40) this.f13435w0.zzb(), jyVar));
        return this.f13427o0.r(a71VarM.h());
    }

    public final w40 U() {
        zq0 zq0Var = this.f13428p0;
        nq0 nq0Var = (nq0) zq0Var.f15752b;
        nn1.c(nq0Var);
        hq0 hq0Var = (hq0) zq0Var.f15753c;
        nn1.c(hq0Var);
        w70 w70Var = (w70) this.f13432t0.zzb();
        a80 a80VarT = T();
        v20 v20Var = this.f13430r0;
        bp0 bp0Var = v20Var.f13748a.f8234o;
        h70 h70Var = new h70(hq0Var, (String) zq0Var.f15754d, (aj0) v20Var.f13768o.zzb(), zq0Var.t(), (String) v20Var.f13760g.zzb());
        t80 t80Var = (t80) this.f13433u0.zzb();
        g90 g90Var = v20Var.f13748a;
        a71 a71VarM = b71.m(2);
        a71VarM.g(g90Var.f8227g);
        yf0 yf0Var = (yf0) v20Var.f13762i.zzb();
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        a71VarM.f(new s90(yf0Var, jyVar));
        c80 c80Var = new c80(a71VarM.h());
        q90 q90Var = (q90) this.C0.zzb();
        u60 u60Var = (u60) this.f13434v0.zzb();
        q20 q20Var = this.f13429q0;
        ib ibVar = new ib(nq0Var, hq0Var, w70Var, a80VarT, bp0Var, h70Var, t80Var, c80Var, q90Var, u60Var, (df0) q20Var.f11865q0.zzb());
        Context context = (Context) v20Var.j.zzb();
        hx hxVar = this.f13427o0;
        iq0 iq0Var = (iq0) hxVar.f8823d;
        nn1.c(iq0Var);
        View view = (View) hxVar.f8822c;
        nn1.c(view);
        u00 u00Var = (u00) hxVar.f8824e;
        p50 p50Var = (p50) hxVar.f8821b;
        mb0 mb0Var = (mb0) v20Var.f13752c.f11258b;
        nn1.c(mb0Var);
        return new w40(ibVar, context, iq0Var, view, u00Var, p50Var, mb0Var, (w90) this.D0.zzb(), mt1.b(this.L0), (Executor) q20Var.f11839c.zzb());
    }
}
