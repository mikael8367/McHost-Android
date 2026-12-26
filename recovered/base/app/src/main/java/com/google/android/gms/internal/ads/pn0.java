package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pn0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f11715b;

    public /* synthetic */ pn0(Boolean bool, int i4) {
        this.f11714a = i4;
        this.f11715b = bool;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        switch (this.f11714a) {
            case 0:
                Bundle bundle = (Bundle) obj;
                Boolean bool = this.f11715b;
                if (bool != null) {
                    bundle.putBoolean("hw_accel", bool.booleanValue());
                }
                break;
            default:
                Bundle bundle2 = (Bundle) obj;
                Boolean bool2 = this.f11715b;
                if (bool2 == null) {
                    bundle2.putInt("lft", -1);
                } else if (!bool2.booleanValue()) {
                    bundle2.putInt("lft", 0);
                } else {
                    bundle2.putInt("lft", 1);
                }
                break;
        }
    }
}
