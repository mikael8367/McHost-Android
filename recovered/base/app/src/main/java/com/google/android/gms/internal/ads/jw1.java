package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jw1 implements fe, zz1, hy1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bc1 f9517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final og f9518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zg f9519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final fj f9520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray f9521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public zg0 f9522f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dw1 f9523g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public aq0 f9524h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9525i;

    public jw1(bc1 bc1Var) {
        bc1Var.getClass();
        this.f9517a = bc1Var;
        String str = zr0.f15760a;
        Looper looperMyLooper = Looper.myLooper();
        this.f9522f = new zg0((looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper).getThread());
        og ogVar = new og();
        this.f9518b = ogVar;
        this.f9519c = new zg();
        fj fjVar = new fj();
        fjVar.f8021a = ogVar;
        s61 s61Var = v61.f13811b;
        fjVar.f8022b = r71.f12346e;
        fjVar.f8023c = w71.f14129d;
        this.f9520d = fjVar;
        this.f9521e = new SparseArray();
    }

    @Override // com.google.android.gms.internal.ads.fe
    public final void G(int i4) {
        fw1 fw1VarI = i();
        h(fw1VarI, 4, new r9(fw1VarI, i4));
    }

    @Override // com.google.android.gms.internal.ads.fe
    public final void H(sr srVar) {
        fw1 fw1VarL = l();
        h(fw1VarL, 25, new tk0(fw1VarL, srVar, 17));
    }

    @Override // com.google.android.gms.internal.ads.fe
    public final void I(ku1 ku1Var) {
        vz1 vz1Var;
        h((ku1Var == null || (vz1Var = ku1Var.D) == null) ? i() : k(vz1Var), 10, new hw1(13));
    }

    @Override // com.google.android.gms.internal.ads.fe
    public final void J(we weVar, we weVar2, int i4) {
        if (i4 == 1) {
            this.f9525i = false;
            i4 = 1;
        }
        dw1 dw1Var = this.f9523g;
        dw1Var.getClass();
        fj fjVar = this.f9520d;
        fjVar.f8024d = fj.t(dw1Var, (v61) fjVar.f8022b, (vz1) fjVar.f8025e, (og) fjVar.f8021a);
        fw1 fw1VarI = i();
        h(fw1VarI, 11, new r9(fw1VarI, i4, weVar, weVar2));
    }

    @Override // com.google.android.gms.internal.ads.fe
    public final void K(ku1 ku1Var) {
        vz1 vz1Var;
        fw1 fw1VarI = (ku1Var == null || (vz1Var = ku1Var.D) == null) ? i() : k(vz1Var);
        h(fw1VarI, 10, new sq0(fw1VarI, ku1Var));
    }

    @Override // com.google.android.gms.internal.ads.fe
    public final void a() {
        h(l(), 21, new hw1(17));
    }

    @Override // com.google.android.gms.internal.ads.zz1
    public final void b(int i4, vz1 vz1Var, nz1 nz1Var, sz1 sz1Var, int i10) {
        h(m(i4, vz1Var), 1000, new en1(29, (byte) 0));
    }

    @Override // com.google.android.gms.internal.ads.zz1
    public final void c(int i4, vz1 vz1Var, nz1 nz1Var, sz1 sz1Var) {
        h(m(i4, vz1Var), 1001, new hw1(0));
    }

    @Override // com.google.android.gms.internal.ads.zz1
    public final void d(int i4, vz1 vz1Var, sz1 sz1Var) {
        fw1 fw1VarM = m(i4, vz1Var);
        h(fw1VarM, 1004, new u50(24, (Object) fw1VarM, (Object) sz1Var, false));
    }

    @Override // com.google.android.gms.internal.ads.zz1
    public final void e(int i4, vz1 vz1Var, nz1 nz1Var, sz1 sz1Var) {
        h(m(i4, vz1Var), 1002, new hw1(1));
    }

    @Override // com.google.android.gms.internal.ads.zz1
    public final void f(int i4, vz1 vz1Var, nz1 nz1Var, sz1 sz1Var, IOException iOException, boolean z2) {
        fw1 fw1VarM = m(i4, vz1Var);
        h(fw1VarM, 1003, new fl0(fw1VarM, nz1Var, sz1Var, iOException, z2));
    }

    @Override // com.google.android.gms.internal.ads.fe
    public final void g() {
        h(l(), 24, new en1(28, (byte) 0));
    }

    public final void h(fw1 fw1Var, int i4, ve0 ve0Var) {
        this.f9521e.put(i4, fw1Var);
        zg0 zg0Var = this.f9522f;
        zg0Var.c(i4, ve0Var);
        zg0Var.d();
    }

    public final fw1 i() {
        return k((vz1) this.f9520d.f8024d);
    }

    public final fw1 j(oh ohVar, int i4, vz1 vz1Var) {
        vz1 vz1Var2 = true == ohVar.g() ? null : vz1Var;
        this.f9517a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z2 = false;
        if (ohVar.equals(this.f9523g.p1()) && i4 == this.f9523g.t1()) {
            z2 = true;
        }
        long jT = 0;
        if (vz1Var2 == null || !vz1Var2.b()) {
            if (z2) {
                dw1 dw1Var = this.f9523g;
                dw1Var.f7445c.b();
                wu1 wu1Var = dw1Var.f7444b;
                wu1Var.Q1();
                jT = wu1Var.G1(wu1Var.f14324s0);
            } else if (!ohVar.g()) {
                ohVar.b(i4, this.f9519c, 0L).getClass();
                jT = zr0.t(0L);
            }
        } else if (z2 && this.f9523g.b0() == vz1Var2.f14019b && this.f9523g.F1() == vz1Var2.f14020c) {
            jT = this.f9523g.C1();
        }
        long j = jT;
        vz1 vz1Var3 = (vz1) this.f9520d.f8024d;
        oh ohVarP1 = this.f9523g.p1();
        int iT1 = this.f9523g.t1();
        long jC1 = this.f9523g.C1();
        dw1 dw1Var2 = this.f9523g;
        dw1Var2.f7445c.b();
        return new fw1(jElapsedRealtime, ohVar, i4, vz1Var2, j, ohVarP1, iT1, vz1Var3, jC1, dw1Var2.f7444b.Y1());
    }

    public final fw1 k(vz1 vz1Var) {
        this.f9523g.getClass();
        oh ohVar = vz1Var == null ? null : (oh) ((w71) this.f9520d.f8023c).get(vz1Var);
        if (vz1Var != null && ohVar != null) {
            return j(ohVar, ohVar.o(vz1Var.f14018a, this.f9518b).f11311c, vz1Var);
        }
        int iT1 = this.f9523g.t1();
        oh ohVarP1 = this.f9523g.p1();
        if (iT1 >= ohVarP1.a()) {
            ohVarP1 = oh.f11325a;
        }
        return j(ohVarP1, iT1, null);
    }

    public final fw1 l() {
        return k((vz1) this.f9520d.f8026f);
    }

    public final fw1 m(int i4, vz1 vz1Var) {
        dw1 dw1Var = this.f9523g;
        dw1Var.getClass();
        if (vz1Var != null) {
            return ((oh) ((w71) this.f9520d.f8023c).get(vz1Var)) != null ? k(vz1Var) : j(oh.f11325a, i4, vz1Var);
        }
        oh ohVarP1 = dw1Var.p1();
        if (i4 >= ohVarP1.a()) {
            ohVarP1 = oh.f11325a;
        }
        return j(ohVarP1, i4, null);
    }

    public final void n(dw1 dw1Var, Looper looper) {
        boolean z2 = true;
        if (this.f9523g != null && !((v61) this.f9520d.f8022b).isEmpty()) {
            z2 = false;
        }
        iz.N(z2);
        this.f9523g = dw1Var;
        bc1 bc1Var = this.f9517a;
        this.f9524h = bc1Var.r(looper, null);
        zg0 zg0Var = this.f9522f;
        bc0 bc0Var = new bc0(21, this, dw1Var);
        zg0Var.getClass();
        this.f9522f = new zg0(zg0Var.f15670d, looper, looper.getThread(), bc1Var, bc0Var, zg0Var.f15675i);
    }

    @Override // com.google.android.gms.internal.ads.fe
    public final void zzb() {
        dw1 dw1Var = this.f9523g;
        dw1Var.getClass();
        fj fjVar = this.f9520d;
        fjVar.f8024d = fj.t(dw1Var, (v61) fjVar.f8022b, (vz1) fjVar.f8025e, (og) fjVar.f8021a);
        fjVar.r(dw1Var.p1());
        h(i(), 0, new hw1(3));
    }

    @Override // com.google.android.gms.internal.ads.fe
    public final void zzc() {
        h(i(), 1, new hw1(4));
    }

    @Override // com.google.android.gms.internal.ads.fe
    public final void zzd() {
        h(i(), 2, new hw1(5));
    }

    @Override // com.google.android.gms.internal.ads.fe
    public final void zze() {
        h(i(), 14, new hw1(15));
    }

    @Override // com.google.android.gms.internal.ads.fe
    public final void zzf() {
        h(i(), 3, new hw1(6));
    }

    @Override // com.google.android.gms.internal.ads.fe
    public final void zzg() {
        h(i(), 13, new hw1(7));
    }

    @Override // com.google.android.gms.internal.ads.fe
    public final void zzh() {
        h(i(), -1, new hw1(8));
    }

    @Override // com.google.android.gms.internal.ads.fe
    public final void zzj() {
        h(i(), 5, new hw1(9));
    }

    @Override // com.google.android.gms.internal.ads.fe
    public final void zzk() {
        h(i(), 6, new hw1(10));
    }

    @Override // com.google.android.gms.internal.ads.fe
    public final void zzl() {
        h(i(), 7, new hw1(12));
    }

    @Override // com.google.android.gms.internal.ads.fe
    public final void zzp() {
        h(i(), 12, new hw1(14));
    }

    @Override // com.google.android.gms.internal.ads.fe
    public final void zzr() {
        h(l(), 22, new en1(20, (byte) 0));
    }

    @Override // com.google.android.gms.internal.ads.fe
    public final void zzs() {
        h(l(), 23, new hw1(16));
    }

    @Override // com.google.android.gms.internal.ads.fe
    public final void zza() {
    }
}
