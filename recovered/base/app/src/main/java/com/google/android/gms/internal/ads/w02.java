package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w02 implements s02 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s02 f14027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f14028b;

    public w02(s02 s02Var, long j) {
        this.f14027a = s02Var;
        this.f14028b = j;
    }

    @Override // com.google.android.gms.internal.ads.s02
    public final int a(long j) {
        return this.f14027a.a(j - this.f14028b);
    }

    @Override // com.google.android.gms.internal.ads.s02
    public final int b(u50 u50Var, cu1 cu1Var, int i4) {
        int iB = this.f14027a.b(u50Var, cu1Var, i4);
        if (iB != -4) {
            return iB;
        }
        cu1Var.f7011f += this.f14028b;
        return -4;
    }

    @Override // com.google.android.gms.internal.ads.s02
    public final boolean zzc() {
        return this.f14027a.zzc();
    }

    @Override // com.google.android.gms.internal.ads.s02
    public final void zzd() {
        this.f14027a.zzd();
    }

    @Override // com.google.android.gms.internal.ads.s02
    public final int zzg() {
        return this.f14027a.zzg();
    }
}
