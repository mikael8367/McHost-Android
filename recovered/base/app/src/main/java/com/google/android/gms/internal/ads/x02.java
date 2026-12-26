package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x02 implements uz1, tz1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final uz1 f14378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f14379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f14380c;

    public x02(uz1 uz1Var, long j) {
        this.f14378a = uz1Var;
        this.f14379b = j;
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final void a(long j) {
        this.f14378a.a(j - this.f14379b);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.tz1, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.tz1
    public final void b(uz1 uz1Var) {
        ?? r7 = this.f14380c;
        r7.getClass();
        r7.b(this);
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final void c(tz1 tz1Var, long j) {
        this.f14380c = tz1Var;
        this.f14378a.c(this, j - this.f14379b);
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final long d(s[] sVarArr, boolean[] zArr, s02[] s02VarArr, boolean[] zArr2, long j) {
        s02[] s02VarArr2 = new s02[s02VarArr.length];
        int i4 = 0;
        while (true) {
            s02 s02Var = null;
            if (i4 >= s02VarArr.length) {
                break;
            }
            w02 w02Var = (w02) s02VarArr[i4];
            if (w02Var != null) {
                s02Var = w02Var.f14027a;
            }
            s02VarArr2[i4] = s02Var;
            i4++;
        }
        long j10 = this.f14379b;
        long jD = this.f14378a.d(sVarArr, zArr, s02VarArr2, zArr2, j - j10);
        for (int i10 = 0; i10 < s02VarArr.length; i10++) {
            s02 s02Var2 = s02VarArr2[i10];
            if (s02Var2 == null) {
                s02VarArr[i10] = null;
            } else {
                s02 s02Var3 = s02VarArr[i10];
                if (s02Var3 == null || ((w02) s02Var3).f14027a != s02Var2) {
                    s02VarArr[i10] = new w02(s02Var2, j10);
                }
            }
        }
        return jD + j10;
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final long e(long j) {
        uz1 uz1Var = this.f14378a;
        long j10 = this.f14379b;
        return uz1Var.e(j - j10) + j10;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.gms.internal.ads.tz1, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.tz1
    public final /* bridge */ /* synthetic */ void f(t02 t02Var) {
        ?? r7 = this.f14380c;
        r7.getClass();
        r7.f(this);
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final long g(long j, cw1 cw1Var) {
        uz1 uz1Var = this.f14378a;
        long j10 = this.f14379b;
        return uz1Var.g(j - j10, cw1Var) + j10;
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final boolean h(hv1 hv1Var) {
        long j = hv1Var.f8808a;
        gv1 gv1Var = new gv1();
        gv1Var.f8433b = hv1Var.f8809b;
        gv1Var.f8434c = hv1Var.f8810c;
        gv1Var.f8432a = j - this.f14379b;
        return this.f14378a.h(new hv1(gv1Var));
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final void i(long j) {
        this.f14378a.i(j - this.f14379b);
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final void u() {
        String str = zr0.f15760a;
        this.f14378a.u();
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final long zzb() {
        long jZzb = this.f14378a.zzb();
        if (jZzb == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jZzb + this.f14379b;
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final long zzc() {
        long jZzc = this.f14378a.zzc();
        if (jZzc == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jZzc + this.f14379b;
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final boolean zze() {
        return this.f14378a.zze();
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final void zzm() {
        this.f14378a.zzm();
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final z02 zzn() {
        return this.f14378a.zzn();
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final long zzs() {
        long jZzs = this.f14378a.zzs();
        if (jZzs == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jZzs + this.f14379b;
    }
}
