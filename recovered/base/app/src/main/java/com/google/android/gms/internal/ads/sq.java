package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.initialization.AdapterStatus;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sq implements AdapterStatus {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AdapterStatus.State f12905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12907c;

    public sq(AdapterStatus.State state, String str, int i4) {
        this.f12905a = state;
        this.f12906b = str;
        this.f12907c = i4;
    }

    @Override // com.google.android.gms.ads.initialization.AdapterStatus
    public final String getDescription() {
        return this.f12906b;
    }

    @Override // com.google.android.gms.ads.initialization.AdapterStatus
    public final AdapterStatus.State getInitializationState() {
        return this.f12905a;
    }

    @Override // com.google.android.gms.ads.initialization.AdapterStatus
    public final int getLatency() {
        return this.f12907c;
    }
}
