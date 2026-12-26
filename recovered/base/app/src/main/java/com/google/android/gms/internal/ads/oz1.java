package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class oz1 implements uz1, tz1 {
    public long C = -9223372036854775807L;
    public boolean D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vz1 f11445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f11447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ez1 f11448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public uz1 f11449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public tz1 f11450f;

    public oz1(vz1 vz1Var, w wVar, long j) {
        this.f11445a = vz1Var;
        this.f11447c = wVar;
        this.f11446b = j;
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final void a(long j) {
        uz1 uz1Var = this.f11449e;
        String str = zr0.f15760a;
        uz1Var.a(j);
    }

    @Override // com.google.android.gms.internal.ads.tz1
    public final void b(uz1 uz1Var) {
        tz1 tz1Var = this.f11450f;
        String str = zr0.f15760a;
        tz1Var.b(this);
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final void c(tz1 tz1Var, long j) {
        this.f11450f = tz1Var;
        uz1 uz1Var = this.f11449e;
        if (uz1Var != null) {
            long j10 = this.C;
            if (j10 == -9223372036854775807L) {
                j10 = this.f11446b;
            }
            uz1Var.c(this, j10);
        }
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final long d(s[] sVarArr, boolean[] zArr, s02[] s02VarArr, boolean[] zArr2, long j) {
        long j10 = this.C;
        long j11 = (j10 == -9223372036854775807L || j != this.f11446b) ? j : j10;
        this.C = -9223372036854775807L;
        uz1 uz1Var = this.f11449e;
        String str = zr0.f15760a;
        return uz1Var.d(sVarArr, zArr, s02VarArr, zArr2, j11);
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final long e(long j) {
        uz1 uz1Var = this.f11449e;
        String str = zr0.f15760a;
        return uz1Var.e(j);
    }

    @Override // com.google.android.gms.internal.ads.tz1
    public final /* bridge */ /* synthetic */ void f(t02 t02Var) {
        tz1 tz1Var = this.f11450f;
        String str = zr0.f15760a;
        tz1Var.f(this);
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final long g(long j, cw1 cw1Var) {
        uz1 uz1Var = this.f11449e;
        String str = zr0.f15760a;
        return uz1Var.g(j, cw1Var);
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final boolean h(hv1 hv1Var) {
        uz1 uz1Var = this.f11449e;
        return uz1Var != null && uz1Var.h(hv1Var);
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final void i(long j) {
        uz1 uz1Var = this.f11449e;
        String str = zr0.f15760a;
        uz1Var.i(j);
    }

    public final void j(vz1 vz1Var) {
        long j = this.C;
        if (j == -9223372036854775807L) {
            j = this.f11446b;
        }
        ez1 ez1Var = this.f11448d;
        ez1Var.getClass();
        uz1 uz1VarC = ez1Var.c(vz1Var, this.f11447c, j);
        this.f11449e = uz1VarC;
        if (this.D) {
            uz1VarC.u();
        }
        if (this.f11450f != null) {
            this.f11449e.c(this, j);
        }
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final void u() {
        this.D = true;
        uz1 uz1Var = this.f11449e;
        if (uz1Var != null) {
            uz1Var.u();
        }
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final long zzb() {
        uz1 uz1Var = this.f11449e;
        String str = zr0.f15760a;
        return uz1Var.zzb();
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final long zzc() {
        uz1 uz1Var = this.f11449e;
        String str = zr0.f15760a;
        return uz1Var.zzc();
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final boolean zze() {
        uz1 uz1Var = this.f11449e;
        return uz1Var != null && uz1Var.zze();
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final void zzm() {
        uz1 uz1Var = this.f11449e;
        if (uz1Var != null) {
            uz1Var.zzm();
            return;
        }
        ez1 ez1Var = this.f11448d;
        if (ez1Var != null) {
            ez1Var.r();
        }
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final z02 zzn() {
        uz1 uz1Var = this.f11449e;
        String str = zr0.f15760a;
        return uz1Var.zzn();
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final long zzs() {
        uz1 uz1Var = this.f11449e;
        String str = zr0.f15760a;
        return uz1Var.zzs();
    }
}
