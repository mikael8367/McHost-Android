package com.google.android.gms.internal.ads;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rz1 extends jz1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ez1 f12575k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f12576l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final zg f12577m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final og f12578n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public pz1 f12579o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public oz1 f12580p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f12581q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f12582r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f12583s;

    public rz1(ez1 ez1Var, boolean z2) {
        boolean z8;
        this.f12575k = ez1Var;
        if (z2) {
            ez1Var.e();
            z8 = true;
        } else {
            z8 = false;
        }
        this.f12576l = z8;
        this.f12577m = new zg();
        this.f12578n = new og();
        ez1Var.d();
        this.f12579o = new pz1(new qz1(ez1Var.f()), zg.f15654m, pz1.f11801e);
    }

    @Override // com.google.android.gms.internal.ads.ez1
    public final void a(x4 x4Var) {
        if (this.f12583s) {
            pz1 pz1Var = this.f12579o;
            oh ohVar = pz1Var.f10727b;
            this.f12579o = new pz1(ohVar instanceof y02 ? new y02(((y02) ohVar).f10727b, x4Var) : new y02(ohVar, x4Var), pz1Var.f11802c, pz1Var.f11803d);
        } else {
            this.f12579o = new pz1(new qz1(x4Var), zg.f15654m, pz1.f11801e);
        }
        this.f12575k.a(x4Var);
    }

    @Override // com.google.android.gms.internal.ads.ez1
    public final void b(uz1 uz1Var) {
        oz1 oz1Var = (oz1) uz1Var;
        uz1 uz1Var2 = oz1Var.f11449e;
        if (uz1Var2 != null) {
            ez1 ez1Var = oz1Var.f11448d;
            ez1Var.getClass();
            ez1Var.b(uz1Var2);
        }
        if (uz1Var == this.f12580p) {
            this.f12580p = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.ez1
    public final void d() {
        this.f12575k.d();
    }

    @Override // com.google.android.gms.internal.ads.ez1
    public final void e() {
        this.f12575k.e();
    }

    @Override // com.google.android.gms.internal.ads.ez1
    public final x4 f() {
        return this.f12575k.f();
    }

    @Override // com.google.android.gms.internal.ads.ez1
    public final void h(wt1 wt1Var) {
        this.j = zr0.p();
        if (this.f12576l) {
            return;
        }
        this.f12581q = true;
        t(null, this.f12575k);
    }

    @Override // com.google.android.gms.internal.ads.jz1, com.google.android.gms.internal.ads.ez1
    public final void j() {
        this.f12582r = false;
        this.f12581q = false;
        super.j();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0067  */
    @Override // com.google.android.gms.internal.ads.jz1
    public final void s(Object obj, ez1 ez1Var, oh ohVar) {
        long j;
        pz1 pz1Var;
        pz1 pz1Var2;
        vz1 vz1VarA = null;
        if (this.f12582r) {
            pz1 pz1Var3 = this.f12579o;
            this.f12579o = new pz1(ohVar, pz1Var3.f11802c, pz1Var3.f11803d);
            oz1 oz1Var = this.f12580p;
            if (oz1Var != null) {
                y(oz1Var.C);
            }
        } else if (ohVar.g()) {
            if (this.f12583s) {
                pz1 pz1Var4 = this.f12579o;
                pz1Var2 = new pz1(ohVar, pz1Var4.f11802c, pz1Var4.f11803d);
            } else {
                pz1Var2 = new pz1(ohVar, zg.f15654m, pz1.f11801e);
            }
            this.f12579o = pz1Var2;
        } else {
            zg zgVar = this.f12577m;
            ohVar.b(0, zgVar, 0L);
            Object obj2 = zgVar.f15656a;
            oz1 oz1Var2 = this.f12580p;
            if (oz1Var2 != null) {
                j = oz1Var2.f11446b;
                this.f12579o.o(oz1Var2.f11445a.f14018a, this.f12578n);
                this.f12579o.b(0, zgVar, 0L);
                if (j == 0) {
                    j = 0;
                }
            } else {
                j = 0;
            }
            Pair pairM = ohVar.m(zgVar, this.f12578n, 0, j);
            Object obj3 = pairM.first;
            long jLongValue = ((Long) pairM.second).longValue();
            if (this.f12583s) {
                pz1 pz1Var5 = this.f12579o;
                pz1Var = new pz1(ohVar, pz1Var5.f11802c, pz1Var5.f11803d);
            } else {
                pz1Var = new pz1(ohVar, obj2, obj3);
            }
            this.f12579o = pz1Var;
            oz1 oz1Var3 = this.f12580p;
            if (oz1Var3 != null && y(jLongValue)) {
                vz1 vz1Var = oz1Var3.f11445a;
                Object obj4 = vz1Var.f14018a;
                if (this.f12579o.f11803d != null && obj4.equals(pz1.f11801e)) {
                    obj4 = this.f12579o.f11803d;
                }
                vz1VarA = vz1Var.a(obj4);
            }
        }
        this.f12583s = true;
        this.f12582r = true;
        k(this.f12579o);
        if (vz1VarA != null) {
            oz1 oz1Var4 = this.f12580p;
            oz1Var4.getClass();
            oz1Var4.j(vz1VarA);
        }
    }

    @Override // com.google.android.gms.internal.ads.jz1
    public final /* bridge */ /* synthetic */ void u(Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.jz1
    public final vz1 v(Object obj, vz1 vz1Var) {
        Object obj2 = this.f12579o.f11803d;
        Object obj3 = vz1Var.f14018a;
        if (obj2 != null && obj2.equals(obj3)) {
            obj3 = pz1.f11801e;
        }
        return vz1Var.a(obj3);
    }

    @Override // com.google.android.gms.internal.ads.jz1
    public final /* synthetic */ void w(long j, Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.ez1
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final oz1 c(vz1 vz1Var, w wVar, long j) {
        oz1 oz1Var = new oz1(vz1Var, wVar, j);
        iz.N(oz1Var.f11448d == null);
        ez1 ez1Var = this.f12575k;
        oz1Var.f11448d = ez1Var;
        if (!this.f12582r) {
            this.f12580p = oz1Var;
            if (!this.f12581q) {
                this.f12581q = true;
                t(null, ez1Var);
            }
            return oz1Var;
        }
        Object obj = vz1Var.f14018a;
        if (this.f12579o.f11803d != null && obj.equals(pz1.f11801e)) {
            obj = this.f12579o.f11803d;
        }
        oz1Var.j(vz1Var.a(obj));
        return oz1Var;
    }

    public final boolean y(long j) {
        oz1 oz1Var = this.f12580p;
        int iE = this.f12579o.e(oz1Var.f11445a.f14018a);
        if (iE == -1) {
            return false;
        }
        pz1 pz1Var = this.f12579o;
        og ogVar = this.f12578n;
        pz1Var.d(iE, ogVar, false);
        long j10 = ogVar.f11312d;
        if (j10 != -9223372036854775807L && j >= j10) {
            j = Math.max(0L, j10 - 1);
        }
        oz1Var.C = j;
        return true;
    }
}
