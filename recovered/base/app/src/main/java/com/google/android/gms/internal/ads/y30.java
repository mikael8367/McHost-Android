package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y30 implements k70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hq0 f14749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gy f14750b;

    public y30(hq0 hq0Var, gy gyVar) {
        this.f14749a = hq0Var;
        this.f14750b = gyVar;
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void t() {
        if (this.f14749a.f8761r0) {
            gy gyVar = this.f14750b;
            synchronized (gyVar.f8445a) {
                fy fyVar = gyVar.f8448d;
                synchronized (fyVar.f8129f) {
                    fyVar.f8134l++;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void i() {
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void j() {
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void zzf() {
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void y(vv vvVar, String str, String str2) {
    }
}
