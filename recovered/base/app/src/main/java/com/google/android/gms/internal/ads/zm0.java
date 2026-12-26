package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zm0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f15707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f15710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f15711f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f15712g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f15713h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f15714i;
    public final boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f15715k;

    public zm0(int i4, boolean z2, boolean z8, int i10, int i11, int i12, int i13, int i14, float f10, boolean z10, boolean z11) {
        this.f15706a = i4;
        this.f15707b = z2;
        this.f15708c = z8;
        this.f15709d = i10;
        this.f15710e = i11;
        this.f15711f = i12;
        this.f15712g = i13;
        this.f15713h = i14;
        this.f15714i = f10;
        this.j = z10;
        this.f15715k = z11;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final void zza(Object obj) {
        Bundle bundle = (Bundle) obj;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Mc)).booleanValue()) {
            bundle.putInt("muv_min", this.f15710e);
            bundle.putInt("muv_max", this.f15711f);
        }
        bundle.putFloat("android_app_volume", this.f15714i);
        bundle.putBoolean("android_app_muted", this.j);
        if (this.f15715k) {
            return;
        }
        bundle.putInt("am", this.f15706a);
        bundle.putBoolean("ma", this.f15707b);
        bundle.putBoolean("sp", this.f15708c);
        bundle.putInt("muv", this.f15709d);
        bundle.putInt("rm", this.f15712g);
        bundle.putInt("riv", this.f15713h);
    }
}
