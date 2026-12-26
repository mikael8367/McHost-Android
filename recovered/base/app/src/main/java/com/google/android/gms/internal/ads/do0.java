package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class do0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f7347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f7350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f7354h;

    public do0(boolean z2, boolean z8, String str, boolean z10, int i4, int i10, int i11, String str2) {
        this.f7347a = z2;
        this.f7348b = z8;
        this.f7349c = str;
        this.f7350d = z10;
        this.f7351e = i4;
        this.f7352f = i10;
        this.f7353g = i11;
        this.f7354h = str2;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final void zza(Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.putString("js", this.f7349c);
        bundle.putBoolean("is_nonagon", true);
        ul ulVar = yl.S4;
        v7.r rVar = v7.r.f34166e;
        bundle.putString("extra_caps", (String) rVar.f34169c.a(ulVar));
        bundle.putInt("target_api", this.f7351e);
        bundle.putInt("dv", this.f7352f);
        bundle.putInt("lv", this.f7353g);
        if (((Boolean) rVar.f34169c.a(yl.f15001g7)).booleanValue()) {
            String str = this.f7354h;
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("ev", str);
            }
        }
        Bundle bundleC = tt.c(bundle, "sdk_env");
        bundleC.putBoolean("mf", ((Boolean) cn.f6932g.o()).booleanValue());
        bundleC.putBoolean("instant_app", this.f7347a);
        bundleC.putBoolean("lite", this.f7348b);
        bundleC.putBoolean("is_privileged_process", this.f7350d);
        bundle.putBundle("sdk_env", bundleC);
        Bundle bundleC2 = tt.c(bundleC, "build_meta");
        bundleC2.putString("cl", "982601081");
        bundleC2.putString("rapid_rc", "dev");
        bundleC2.putString("rapid_rollup", "HEAD");
        bundleC.putBundle("build_meta", bundleC2);
    }
}
