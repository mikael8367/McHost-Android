package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a02 implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f6076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ii f6077b;

    public a02(s sVar, ii iiVar) {
        this.f6076a = sVar;
        this.f6077b = iiVar;
    }

    public final boolean a(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a02) {
            return this.f6076a.equals(((a02) obj).f6076a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.s
    public final int e(int i4) {
        return this.f6076a.e(i4);
    }

    public final boolean equals(Object obj) {
        if (a(obj) && (obj instanceof a02)) {
            return this.f6077b.equals(((a02) obj).f6077b);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.s
    public final jy1 f(int i4) {
        return this.f6077b.f9064d[this.f6076a.e(i4)];
    }

    public final int hashCode() {
        return this.f6077b.hashCode() + (this.f6076a.hashCode() * 31);
    }

    @Override // com.google.android.gms.internal.ads.s
    public final ii zza() {
        return this.f6077b;
    }

    @Override // com.google.android.gms.internal.ads.s
    public final jy1 zzc() {
        return this.f6077b.f9064d[this.f6076a.zzh()];
    }

    @Override // com.google.android.gms.internal.ads.s
    public final int zze() {
        return this.f6076a.zze();
    }

    @Override // com.google.android.gms.internal.ads.s
    public final int zzg(int i4) {
        return this.f6076a.zzg(i4);
    }

    @Override // com.google.android.gms.internal.ads.s
    public final int zzh() {
        return this.f6076a.zzh();
    }
}
