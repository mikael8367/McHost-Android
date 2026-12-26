package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class co0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f6947e;

    public co0(String str, String str2, String str3, String str4, Long l10) {
        this.f6943a = str;
        this.f6944b = str2;
        this.f6945c = str3;
        this.f6946d = str4;
        this.f6947e = l10;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        Bundle bundle = (Bundle) obj;
        tt.D("gmp_app_id", bundle, this.f6943a);
        tt.D("fbs_aiid", bundle, this.f6944b);
        tt.D("fbs_aeid", bundle, this.f6945c);
        tt.D("apm_id_origin", bundle, this.f6946d);
        Long l10 = this.f6947e;
        if (l10 != null) {
            bundle.putLong("sai_timeout", l10.longValue());
        }
    }
}
