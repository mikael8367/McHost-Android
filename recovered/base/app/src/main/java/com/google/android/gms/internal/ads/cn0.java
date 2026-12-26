package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cn0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f6941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6942b;

    public cn0(double d10, boolean z2) {
        this.f6941a = d10;
        this.f6942b = z2;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        Bundle bundle = (Bundle) obj;
        Bundle bundleC = tt.c(bundle, "device");
        bundle.putBundle("device", bundleC);
        Bundle bundleC2 = tt.c(bundleC, "battery");
        bundleC.putBundle("battery", bundleC2);
        bundleC2.putBoolean("is_charging", this.f6942b);
        bundleC2.putDouble("battery_level", this.f6941a);
    }
}
