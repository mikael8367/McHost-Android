package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rn0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f12464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f12465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12466e;

    public rn0(String str, boolean z2, boolean z8, boolean z10, boolean z11) {
        this.f12462a = str;
        this.f12463b = z2;
        this.f12464c = z8;
        this.f12465d = z10;
        this.f12466e = z11;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final void zza(Object obj) {
        Bundle bundle = (Bundle) obj;
        String str = this.f12462a;
        if (!str.isEmpty()) {
            bundle.putString("inspector_extras", str);
        }
        boolean z2 = this.f12463b;
        bundle.putInt("test_mode", z2 ? 1 : 0);
        boolean z8 = this.f12464c;
        bundle.putInt("linked_device", z8 ? 1 : 0);
        if (z2 || z8) {
            ul ulVar = yl.Sa;
            v7.r rVar = v7.r.f34166e;
            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                bundle.putInt("risd", !this.f12465d ? 1 : 0);
            }
            if (((Boolean) rVar.f34169c.a(yl.Wa)).booleanValue()) {
                bundle.putBoolean("collect_response_logs", this.f12466e);
            }
        }
    }
}
