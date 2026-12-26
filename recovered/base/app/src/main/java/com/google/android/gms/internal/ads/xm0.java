package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xm0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f14597b;

    public /* synthetic */ xm0(Integer num, int i4) {
        this.f14596a = i4;
        this.f14597b = num;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        switch (this.f14596a) {
            case 0:
                Bundle bundle = (Bundle) obj;
                Integer num = this.f14597b;
                if (num != null) {
                    bundle.putInt("aos", num.intValue());
                }
                break;
            default:
                Bundle bundle2 = (Bundle) obj;
                Integer num2 = this.f14597b;
                if (num2 != null) {
                    bundle2.putInt("dspct", Math.min(num2.intValue(), 20));
                }
                break;
        }
    }
}
