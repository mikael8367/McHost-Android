package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lo0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f10295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10296f;

    public lo0(String str, int i4, int i10, int i11, boolean z2, int i12) {
        this.f10291a = str;
        this.f10292b = i4;
        this.f10293c = i10;
        this.f10294d = i11;
        this.f10295e = z2;
        this.f10296f = i12;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        Bundle bundle = (Bundle) obj;
        String str = this.f10291a;
        tt.t(bundle, "carrier", str, !TextUtils.isEmpty(str));
        int i4 = this.f10292b;
        tt.v(bundle, "cnt", i4, i4 != -2);
        bundle.putInt("gnt", this.f10293c);
        bundle.putInt("pt", this.f10294d);
        Bundle bundleC = tt.c(bundle, "device");
        bundle.putBundle("device", bundleC);
        Bundle bundleC2 = tt.c(bundleC, "network");
        bundleC.putBundle("network", bundleC2);
        bundleC2.putInt("active_network_state", this.f10296f);
        bundleC2.putBoolean("active_network_metered", this.f10295e);
    }
}
