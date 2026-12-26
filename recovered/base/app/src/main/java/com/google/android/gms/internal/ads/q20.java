package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q20 {
    public static q20 R0;
    public final mt1 A;
    public final mt1 A0;
    public final mt1 B;
    public final mt1 B0;
    public final g20 C;
    public final mt1 C0;
    public final mt1 D;
    public final mt1 D0;
    public final mt1 E;
    public final h30 E0;
    public final mt1 F;
    public final mt1 F0;
    public final b20 G;
    public final mt1 G0;
    public final mt1 H;
    public final mt1 H0;
    public final mt1 I;
    public final hi I0;
    public final ot1 J;
    public final mt1 J0;
    public final mt1 K;
    public final v40 K0;
    public final d30 L;
    public final mt1 L0;
    public final mt1 M;
    public final mt1 M0;
    public final mt1 N;
    public final mt1 N0;
    public final mt1 O;
    public final mt1 O0;
    public final mt1 P;
    public final mt1 P0;
    public final mt1 Q;
    public final mt1 Q0;
    public final rt1 R;
    public final mt1 S;
    public final mt1 T;
    public final mt1 U;
    public final mt1 V;
    public final mt1 W;
    public final mt1 X;
    public final j20 Y;
    public final m20 Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a20 f11835a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final mt1 f11836a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q20 f11837b = this;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final l20 f11838b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mt1 f11839c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final mt1 f11840c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mt1 f11841d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final mt1 f11842d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final mt1 f11843e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final mt1 f11844e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final mt1 f11845f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final xn0 f11846f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e20 f11847g;
    public final mt1 g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k20 f11848h;
    public final mt1 h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mt1 f11849i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final an0 f11850i0;
    public final mt1 j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final mt1 f11851j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final mt1 f11852k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final eo0 f11853k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final mt1 f11854l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final mt1 f11855l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final mt1 f11856m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final mo0 f11857m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final mt1 f11858n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final mt1 f11859n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final mt1 f11860o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final mt1 f11861o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final mt1 f11862p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final mt1 f11863p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final mt1 f11864q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final mt1 f11865q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final mt1 f11866r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final mt1 f11867r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final mt1 f11868s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final sm0 f11869s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final mt1 f11870t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final mt1 f11871t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final mt1 f11872u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final cm0 f11873u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final mt1 f11874v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final mt1 f11875v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final mt1 f11876w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final ym0 f11877w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final mt1 f11878x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final mt1 f11879x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final mt1 f11880y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final mt1 f11881y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final mt1 f11882z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final qn0 f11883z0;

    public q20(a20 a20Var, mr mrVar) {
        this.f11835a = a20Var;
        mt1 mt1VarA = mt1.a(iz.f9218o);
        this.f11839c = mt1VarA;
        mt1 mt1VarA2 = mt1.a(new af0(mt1.a(hf1.I), 13));
        this.f11841d = mt1VarA2;
        this.f11843e = mt1.a(s80.F);
        mt1 mt1VarA3 = mt1.a(new sn0(6));
        this.f11845f = mt1VarA3;
        e20 e20Var = new e20(a20Var);
        this.f11847g = e20Var;
        int i4 = 1;
        rt1 rt1VarA = tt1.a(new i20(e20Var, mt1.a(new c20(a20Var, 5)), i4));
        k20 k20Var = new k20(a20Var);
        this.f11848h = k20Var;
        int i10 = 0;
        mt1 mt1VarA4 = mt1.a(new d20(e20Var, i10));
        this.f11849i = mt1VarA4;
        mt1 mt1VarA5 = mt1.a(new i20(e20Var, mt1VarA4, i10));
        this.j = mt1VarA5;
        mt1 mt1VarA6 = mt1.a(new d20(e20Var, i4));
        mt1 mt1VarA7 = mt1.a(new g8.e(e20Var, i10));
        this.f11852k = mt1VarA7;
        mt1 mt1VarA8 = mt1.a(new fx(rt1VarA, new i8.a(e20Var, k20Var, mt1VarA5, mt1VarA6, mt1VarA7), e20Var, 11));
        this.f11854l = mt1VarA8;
        mt1 mt1VarA9 = mt1.a(new xa0(mt1VarA8, 20));
        this.f11856m = mt1VarA9;
        mt1 mt1VarA10 = mt1.a(tt.f13310e);
        this.f11858n = mt1VarA10;
        this.f11860o = mt1.a(new x10(mt1VarA10, mt1VarA9, i10));
        mt1 mt1VarA11 = mt1.a(new hg0(e20Var, k20Var, i4));
        this.f11862p = mt1VarA11;
        d20 d20Var = new d20(e20Var, 3);
        mt1 mt1VarA12 = mt1.a(hf1.C);
        this.f11864q = mt1VarA12;
        mt1 mt1VarA13 = mt1.a(new ox(d20Var, mt1VarA12, 19));
        this.f11866r = mt1VarA13;
        mt1 mt1VarA14 = mt1.a(new h20(mt1VarA13, 2));
        this.f11868s = mt1VarA14;
        mt1 mt1VarA15 = mt1.a(new ha0(24));
        this.f11870t = mt1VarA15;
        c20 c20Var = new c20(a20Var, 2);
        mt1 mt1VarA16 = mt1.a(new hi(5));
        this.f11872u = mt1VarA16;
        mt1 mt1VarA17 = mt1.a(new x10(mt1VarA16, mt1VarA8, 9));
        mt1 mt1VarA18 = mt1.a(iz.f9216m);
        this.f11874v = mt1VarA18;
        mt1 mt1VarA19 = mt1.a(new h20(mt1VarA18, 0));
        int i11 = st1.f12923c;
        List list = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(mt1VarA19);
        j70 j70Var = new j70(new st1(list, arrayList), 17);
        mt1 mt1VarA20 = mt1.a(new x10(mt1VarA10, mt1VarA2, 1));
        this.f11876w = mt1VarA20;
        mt1 mt1VarA21 = mt1.a(new mm(e20Var, k20Var, mt1VarA12, mt1VarA20));
        this.f11878x = mt1VarA21;
        mt1 mt1VarA22 = mt1.a(new tf0(mt1VarA, e20Var, c20Var, mt1VarA13, mt1VarA2, mt1VarA17, k20Var, j70Var, mt1VarA21));
        this.f11880y = mt1VarA22;
        mt1 mt1VarA23 = mt1.a(new hi(10));
        this.f11882z = mt1VarA23;
        mt1 mt1VarA24 = mt1.a(new ha0(11));
        this.A = mt1VarA24;
        mt1 mt1VarA25 = mt1.a(new hg0(e20Var, k20Var, 0));
        mt1 mt1VarA26 = mt1.a(new d20(e20Var, 5));
        mt1 mt1VarA27 = mt1.a(new d20(e20Var, 4));
        mt1 mt1VarA28 = mt1.a(new x10(mt1VarA22, mt1VarA12, 10));
        mt1 mt1VarA29 = mt1.a(new fx(e20Var, c20Var, mt1VarA25, 12));
        this.B = mt1VarA29;
        g20 g20Var = new g20(e20Var);
        this.C = g20Var;
        mt1 mt1VarA30 = mt1.a(new sb0(mt1VarA25, mt1VarA26, mt1VarA27, e20Var, k20Var, mt1VarA28, mt1VarA29, g20Var));
        this.D = mt1VarA30;
        c20 c20Var2 = new c20(a20Var, 3);
        mt1 mt1VarA31 = mt1.a(new l60(e20Var, mt1VarA21, k20Var));
        this.E = mt1VarA31;
        mt1 mt1VarA32 = mt1.a(new d20(e20Var, 6));
        mt1 mt1VarA33 = mt1.a(new hi(2));
        this.F = mt1VarA33;
        b20 b20Var = new b20(mt1VarA33);
        this.G = b20Var;
        this.H = mt1.a(new g30(e20Var, k20Var, mt1VarA13, mt1VarA14, mt1VarA15, mt1VarA22, mt1VarA23, mt1VarA24, mt1VarA30, c20Var2, mt1VarA21, d20Var, mt1VarA31, mt1VarA9, mt1.a(new mm(mt1VarA32, mt1VarA9, e20Var, b20Var, 11))));
        int i12 = 14;
        mt1 mt1VarA34 = mt1.a(new af0(mt1VarA2, i12));
        i20 i20Var = new i20(e20Var, mt1VarA9);
        mt1 mt1VarA35 = mt1.a(new mm((nt1) b20Var, mt1VarA2, (rt1) i20Var, mt1VarA3, 1));
        mt1 mt1VarA36 = mt1.a(new sb0(e20Var, k20Var, mt1VarA2, mt1VarA34, d20Var, mt1VarA3, mt1VarA35, i20Var));
        this.I = mt1.a(new x10(mt1.a(new mm(mt1VarA36, i20Var, e20Var, mt1VarA3)), mt1.a(new x30(mt1VarA36, i20Var, e20Var, mt1VarA3, mt1VarA35, b20Var)), i12));
        ot1 ot1VarA = ot1.a(this);
        this.J = ot1VarA;
        mt1 mt1VarA37 = mt1.a(new x10(mt1.a(new c20(a20Var, 4)), mt1.a(new c20(a20Var, 0)), 2));
        this.K = mt1VarA37;
        d30 d30Var = new d30(mrVar);
        this.L = d30Var;
        mt1 mt1VarA38 = mt1.a(new d20(e20Var, 7));
        this.M = mt1VarA38;
        mt1 mt1VarA39 = mt1.a(yv0.f15405j0);
        int i13 = 15;
        mt1 mt1VarA40 = mt1.a(new af0(mt1VarA38, i13));
        this.N = mt1VarA40;
        mt1 mt1VarA41 = mt1.a(new x30(e20Var, mt1VarA39, rt1VarA, mt1VarA40, mt1VarA21, mt1VarA20));
        this.O = mt1VarA41;
        mt1 mt1VarA42 = mt1.a(new mm((nt1) e20Var, mt1VarA38, rt1VarA, mt1VarA9, 12));
        this.P = mt1VarA42;
        mt1 mt1VarA43 = mt1.a(new af0(mt1VarA37, 11));
        this.Q = mt1VarA43;
        rt1 rt1VarA2 = tt1.a(iz.j);
        this.R = rt1VarA2;
        int i14 = 3;
        mt1 mt1VarA44 = mt1.a(new h20(mt1.a(new x40(e20Var, mt1VarA, mt1VarA37, k20Var, d30Var, mt1VarA38, mt1VarA41, mt1VarA9, mt1VarA42, mt1VarA43, rt1VarA2)), i14));
        this.S = mt1VarA44;
        mt1 mt1VarA45 = mt1.a(new i20(e20Var, mt1VarA8, i14));
        mt1 mt1VarA46 = mt1.a(new hg0(e20Var, k20Var, 2));
        this.T = mt1.a(new ok0(ot1VarA, e20Var, mt1VarA37, mt1VarA44, mt1VarA2, mt1VarA8, mt1VarA41, k20Var, new mm(mt1VarA2, mt1VarA45, mt1VarA46, mt1VarA8, 0), mt1VarA43, mt1VarA45, mt1VarA46));
        int i15 = 1;
        this.U = mt1.a(new h8.k(mt1VarA8, i15));
        this.V = mt1.a(yv0.f15404i0);
        this.W = mt1.a(new g8.e(e20Var, i15));
        int i16 = 8;
        this.X = mt1.a(new q30(new x10(mt1.a(new q30(new c20(a20Var, i15), 22)), mt1.a(new xa0(mt1VarA9, i16)), i13), 16));
        this.Y = new j20(ot1VarA);
        this.Z = new m20(e20Var, mt1VarA21);
        this.f11836a0 = mt1.a(iz.f9213i);
        this.f11838b0 = new l20(mt1VarA33);
        int i17 = 21;
        this.f11840c0 = mt1.a(new xa0(mt1VarA3, i17));
        this.f11842d0 = mt1.a(new fx(new fx(e20Var, mt1VarA11, mt1VarA6, 27), mt1VarA3, mt1VarA9, 17));
        this.f11844e0 = mt1.a(bp1.D);
        xn0 xn0Var = new xn0(mt1VarA4, mt1VarA5, e20Var);
        this.f11846f0 = xn0Var;
        this.g0 = mt1.a(new fx(xn0Var, mt1VarA3, mt1VarA9, 23));
        this.h0 = mt1.a(tt.F);
        an0 an0Var = new an0(e20Var);
        this.f11850i0 = an0Var;
        this.f11851j0 = mt1.a(new fx(an0Var, mt1VarA3, mt1VarA9, i17));
        eo0 eo0Var = new eo0(e20Var, k20Var, g20Var);
        this.f11853k0 = eo0Var;
        this.f11855l0 = mt1.a(new fx(eo0Var, mt1VarA3, mt1VarA9, 24));
        mo0 mo0Var = new mo0(e20Var);
        this.f11857m0 = mo0Var;
        this.f11859n0 = mt1.a(new fx(mo0Var, mt1VarA3, mt1VarA9, 25));
        this.f11861o0 = mt1.a(new fx(new d20(e20Var, i16), mt1VarA3, mt1VarA9, i13));
        this.f11863p0 = mt1.a(new x10(mt1VarA3, mt1VarA9, 12));
        this.f11865q0 = mt1.a(tt.E);
        this.f11867r0 = mt1.a(new x10(mt1VarA3, mt1VarA9, 13));
        sm0 sm0Var = new sm0(mt1VarA33);
        this.f11869s0 = sm0Var;
        this.f11871t0 = mt1.a(new fx(sm0Var, mt1VarA3, mt1VarA9, 19));
        cm0 cm0Var = new cm0(e20Var);
        this.f11873u0 = cm0Var;
        this.f11875v0 = mt1.a(new fx(cm0Var, mt1VarA3, mt1VarA9, 18));
        ym0 ym0Var = new ym0(k20Var);
        this.f11877w0 = ym0Var;
        this.f11879x0 = mt1.a(new fx(ym0Var, mt1VarA3, mt1VarA9, 20));
        mt1 mt1VarA47 = mt1.a(new hi(4));
        this.f11881y0 = mt1VarA47;
        qn0 qn0Var = new qn0(e20Var, mt1VarA47);
        this.f11883z0 = qn0Var;
        this.A0 = mt1.a(new fx(qn0Var, mt1VarA3, mt1VarA9, 22));
        this.B0 = mt1.a(tt.f13311f);
        this.C0 = mt1.a(new c20(a20Var, 6));
        this.D0 = mt1.a(new fx(new d20(e20Var, 9), mt1VarA3, mt1VarA9, 16));
        this.E0 = new h30(e20Var);
        this.F0 = mt1.a(r41.J);
        this.G0 = mt1.a(r41.K);
        this.H0 = mt1.a(new h20(mt1VarA13, 1));
        this.I0 = new hi(i16);
        this.J0 = mt1.a(new l60(e20Var, k20Var, mt1VarA21));
        this.K0 = new v40(mt1VarA2, mt1VarA3, mt1VarA9);
        this.L0 = mt1.a(bp1.E);
        this.M0 = mt1.a(tt.G);
        this.N0 = mt1.a(new d20(e20Var, 2));
        this.O0 = mt1.a(new xa0(mt1VarA9, 4));
        this.P0 = mt1.a(iz.f9212h);
        this.Q0 = mt1.a(new d20(e20Var, 10));
    }

    public static q20 a(Context context, ks ksVar, int i4) {
        v7.n2 liteSdkVersion;
        ra1 ra1Var;
        SharedPreferences sharedPreferences;
        synchronized (q20.class) {
            try {
                q20 q20Var = R0;
                if (q20Var != null) {
                    return q20Var;
                }
                u7.k kVar = u7.k.C;
                kVar.f33316k.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                yl.a(context);
                if (((Boolean) wm.f14249e.o()).booleanValue() && (sharedPreferences = context.getSharedPreferences("admob", 0)) != null) {
                    sharedPreferences.edit().putInt("init_without_write", iz.J(context, "init_without_write") + 1).commit();
                }
                zq0 zq0VarN = zq0.n(context);
                boolean zF = z7.d0.f((Context) zq0VarN.f15752b);
                a8.a aVar = new a8.a(ModuleDescriptor.MODULE_VERSION, i4, 0, true, zF);
                g8.a aVar2 = null;
                if (((Boolean) dn.f7336c.o()).booleanValue()) {
                    v7.d1 d1Var = (v7.d1) zq0VarN.f15753c;
                    if (d1Var != null) {
                        try {
                            liteSdkVersion = d1Var.getLiteSdkVersion();
                        } catch (RemoteException unused) {
                            liteSdkVersion = null;
                        }
                    } else {
                        liteSdkVersion = null;
                    }
                    if (liteSdkVersion != null) {
                        aVar = new a8.a(ModuleDescriptor.MODULE_VERSION, liteSdkVersion.f34150b, 0, true, zF);
                    }
                }
                zq0VarN.u(ksVar);
                a20 a20Var = new a20();
                a20Var.f6099a = aVar;
                a20Var.f6102d = new WeakReference(context);
                a20Var.f6100b = context.getApplicationContext() != null ? context.getApplicationContext() : context;
                a20Var.f6101c = jCurrentTimeMillis;
                a20 a20Var2 = new a20();
                a20Var2.f6099a = a20Var.f6099a;
                a20Var2.f6100b = a20Var.f6100b;
                a20Var2.f6102d = a20Var.f6102d;
                a20Var2.f6101c = a20Var.f6101c;
                q20 q20Var2 = new q20(a20Var2, new mr(23));
                ul ulVar = yl.Of;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    hy hyVar = kVar.f33311e;
                    jy jyVar = ky.f9963a;
                    nn1.c(jyVar);
                    hyVar.a(jyVar, (se0) q20Var2.f11856m.zzb(), context);
                    hy hyVar2 = kVar.f33311e;
                    if (hyVar2.f8835d.get() && hyVar2.f8837f >= 0 && hyVar2.f8838g >= 0 && hyVar2.f8836e.compareAndSet(false, true) && (ra1Var = hyVar2.f8832a) != null) {
                        ((jy) ra1Var).k(new g(hyVar2, 19));
                    }
                }
                ((tg0) q20Var2.f11862p.zzb()).a();
                ((w10) q20Var2.f11860o.zzb()).a(context, aVar);
                kVar.f33314h.b(context, aVar, (se0) q20Var2.f11856m.zzb());
                kVar.j.c(context);
                kVar.f33309c.C(context);
                kVar.f33309c.D(context);
                af.x2.r(context);
                kVar.f33313g.e(context);
                kVar.f33331z.a(context);
                if (((Boolean) rVar.f34169c.a(yl.f15074kg)).booleanValue()) {
                    String str = (String) rVar.f34169c.a(yl.f15092lg);
                    if (!str.isEmpty()) {
                        if (Arrays.asList(str.split(",")).contains(context.getPackageName())) {
                            ((ce0) q20Var2.X.zzb()).a(kVar.f33313g);
                        }
                    }
                } else if (((Boolean) rVar.f34169c.a(yl.jg)).booleanValue()) {
                    ((ce0) q20Var2.X.zzb()).a(kVar.f33313g);
                }
                if (((Boolean) rVar.f34169c.a(yl.f15240ug)).booleanValue()) {
                    g8.d dVar = (g8.d) q20Var2.f11852k.zzb();
                    AtomicBoolean atomicBoolean = dVar.f22127b;
                    if (!atomicBoolean.get()) {
                        int i10 = dVar.f22126a.getSharedPreferences("admob", 0).getInt("advertised_memory_tier", 0);
                        for (g8.a aVar3 : g8.a.values()) {
                            if (aVar3.f22119a == i10) {
                                aVar2 = aVar3;
                                break;
                            }
                        }
                        if (aVar2 != null) {
                            dVar.f22128c.set(aVar2);
                        }
                        atomicBoolean.set(true);
                    }
                }
                ((z7.w) q20Var2.W.zzb()).a();
                hx.m(context);
                kVar.f33330y.f9949e = (se0) q20Var2.f11856m.zzb();
                if (((Boolean) rVar.f34169c.a(yl.f15231u7)).booleanValue()) {
                    if (!((Boolean) rVar.f34169c.a(yl.f15144p1)).booleanValue()) {
                        pj pjVar = new pj(new b1.p(context, 4));
                        bc0 bc0Var = new bc0(4, new bi0(context), (ra1) q20Var2.f11843e.zzb());
                        try {
                            bc0Var.n(new ab.g(3, new zq0(context, aVar, pjVar, bc0Var), kVar.f33314h.g().t()));
                        } catch (Exception e10) {
                            String strValueOf = String.valueOf(e10.getMessage());
                            int i11 = z7.z.f37050b;
                            a8.m.c("Error in offline signals database startup: ".concat(strValueOf));
                        }
                    }
                }
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14959dg)).booleanValue()) {
                    Context context2 = q20Var2.f11835a.f6100b;
                    nn1.c(context2);
                    jy jyVar2 = ky.f9963a;
                    nn1.c(jyVar2);
                    jyVar2.execute(new g40(new zq0(q20Var2, context2, jyVar2), 16));
                }
                R0 = q20Var2;
                return q20Var2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Executor b() {
        return (Executor) this.f11839c.zzb();
    }

    public final rs0 c() {
        return (rs0) this.f11878x.zzb();
    }
}
