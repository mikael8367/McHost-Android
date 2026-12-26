package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class uf0 implements k90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f13580a = new Bundle();

    @Override // com.google.android.gms.internal.ads.k90
    public final synchronized void zza(String str) {
        this.f13580a.putInt(str, 1);
    }

    @Override // com.google.android.gms.internal.ads.k90
    public final synchronized void zzb(String str) {
        this.f13580a.putInt(str, 2);
    }

    @Override // com.google.android.gms.internal.ads.k90
    public final synchronized void zzc(String str, String str2) {
        this.f13580a.putInt(str, 3);
    }

    @Override // com.google.android.gms.internal.ads.k90
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.ads.k90
    public final void zzf() {
    }

    @Override // com.google.android.gms.internal.ads.k90
    public final void zzd(String str) {
    }
}
