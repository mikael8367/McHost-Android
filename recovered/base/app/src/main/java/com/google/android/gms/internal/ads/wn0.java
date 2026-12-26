package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wn0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f14263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f14265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f14266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f14267f;

    public wn0(String str, Integer num, String str2, String str3, String str4, String str5) {
        this.f14262a = str;
        this.f14263b = num;
        this.f14264c = str2;
        this.f14265d = str3;
        this.f14266e = str4;
        this.f14267f = str5;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final void zza(Object obj) {
        Bundle bundle = (Bundle) obj;
        tt.D("pn", bundle, this.f14262a);
        Integer num = this.f14263b;
        if (num != null) {
            bundle.putInt("vc", num.intValue());
        }
        tt.D("vnm", bundle, this.f14264c);
        tt.D("dl", bundle, this.f14265d);
        tt.D("ins_pn", bundle, this.f14266e);
        tt.D("ini_pn", bundle, this.f14267f);
    }
}
