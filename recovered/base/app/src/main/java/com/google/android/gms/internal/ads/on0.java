package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class on0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11375a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f11377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f11378d;

    public on0(String str, Bundle bundle, String str2) {
        this.f11376b = str;
        this.f11377c = bundle;
        this.f11378d = str2;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final void zza(Object obj) {
        switch (this.f11375a) {
            case 0:
                Bundle bundle = (Bundle) obj;
                bundle.putString("consent_string", this.f11376b);
                bundle.putString("fc_consent", this.f11378d);
                Bundle bundle2 = this.f11377c;
                if (bundle2 != null) {
                    bundle.putBundle("iab_consent_info", bundle2);
                }
                break;
            default:
                Bundle bundle3 = (Bundle) obj;
                bundle3.putString("rtb", this.f11376b);
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15197s5)).booleanValue()) {
                    String str = this.f11378d;
                    if (!str.isEmpty()) {
                        bundle3.putString("cld_status", str);
                    }
                }
                Bundle bundle4 = this.f11377c;
                if (!bundle4.isEmpty()) {
                    bundle3.putBundle("adapter_initialization_status", bundle4);
                }
                break;
        }
    }

    public /* synthetic */ on0(String str, String str2, Bundle bundle) {
        this.f11376b = str;
        this.f11378d = str2;
        this.f11377c = bundle;
    }
}
