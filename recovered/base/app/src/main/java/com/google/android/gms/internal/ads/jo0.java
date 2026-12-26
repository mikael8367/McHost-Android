package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jo0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9455b;

    public jo0(int i4, int i10) {
        this.f9454a = i4;
        this.f9455b = i10;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final void zza(Object obj) {
        int i4;
        Bundle bundle = (Bundle) obj;
        int i10 = this.f9454a;
        if (i10 == -1 || (i4 = this.f9455b) == -1) {
            return;
        }
        bundle.putInt("sessions_without_flags", i10);
        bundle.putInt("crashes_without_flags", i4);
        v7.p pVar = v7.p.f34156g;
        if (v7.r.f34166e.f34169c.j) {
            bundle.putBoolean("did_reset", true);
        }
    }
}
