package com.google.android.gms.internal.ads;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ko0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f9883f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f9884g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f9885h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f9886i;
    public final ArrayList j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f9887k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f9888l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f9889m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f9890n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f9891o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f9892p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f9893q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f9894r;

    public ko0(boolean z2, boolean z8, String str, boolean z10, boolean z11, boolean z12, String str2, ArrayList arrayList, String str3, String str4, boolean z13, long j, boolean z14, String str5, int i4, String str6, String str7, String str8) {
        String str9 = Build.FINGERPRINT;
        String str10 = Build.MODEL;
        this.f9878a = z2;
        this.f9879b = z8;
        this.f9880c = str;
        this.f9881d = z10;
        this.f9882e = z11;
        this.f9883f = z12;
        this.f9884g = str2;
        this.f9885h = str6;
        this.j = arrayList;
        this.f9887k = str3;
        this.f9888l = str4;
        this.f9889m = z13;
        this.f9890n = j;
        this.f9891o = z14;
        this.f9892p = str5;
        this.f9893q = i4;
        this.f9894r = str8;
        this.f9886i = str7;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final void zza(Object obj) {
        String str;
        Bundle bundle = (Bundle) obj;
        bundle.putBoolean("cog", this.f9878a);
        bundle.putBoolean("coh", this.f9879b);
        bundle.putString("gl", this.f9880c);
        bundle.putBoolean("simulator", this.f9881d);
        bundle.putBoolean("is_latchsky", this.f9882e);
        bundle.putInt("build_api_level", this.f9893q);
        ul ulVar = yl.Qc;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (!((Boolean) wlVar.a(ulVar)).booleanValue()) {
            bundle.putBoolean("is_sidewinder", this.f9883f);
        }
        bundle.putString("hl", this.f9884g);
        if (((Boolean) wlVar2.a(yl.f15288xf)).booleanValue() || ((Boolean) wlVar2.a(yl.f15305yf)).booleanValue()) {
            bundle.putString("dlc", this.f9885h);
        }
        ArrayList<String> arrayList = this.j;
        if (!arrayList.isEmpty()) {
            bundle.putStringArrayList("hl_list", arrayList);
        }
        String str2 = this.f9886i;
        if (str2 != null) {
            bundle.putString("dgl", str2);
        }
        bundle.putString("mv", this.f9887k);
        bundle.putString("submodel", Build.MODEL);
        Bundle bundleC = tt.c(bundle, "device");
        bundle.putBundle("device", bundleC);
        bundleC.putString("build", Build.FINGERPRINT);
        bundleC.putLong("remaining_data_partition_space", this.f9890n);
        Bundle bundleC2 = tt.c(bundleC, "browser");
        bundleC.putBundle("browser", bundleC2);
        bundleC2.putBoolean("is_browser_custom_tabs_capable", this.f9889m);
        String str3 = this.f9888l;
        if (!TextUtils.isEmpty(str3)) {
            Bundle bundleC3 = tt.c(bundleC, "play_store");
            bundleC.putBundle("play_store", bundleC3);
            bundleC3.putString("package_version", str3);
        }
        if (((Boolean) wlVar2.a(yl.f15007gd)).booleanValue()) {
            bundle.putBoolean("is_bstar", this.f9891o);
        }
        String str4 = this.f9892p;
        if (!TextUtils.isEmpty(str4)) {
            bundle.putString("v_unity", str4);
        }
        if (((Boolean) wlVar2.a(yl.f14902ad)).booleanValue()) {
            tt.A(bundle, "gotmt_l", true, ((Boolean) wlVar2.a(yl.Xc)).booleanValue());
            tt.A(bundle, "gotmt_i", true, ((Boolean) wlVar2.a(yl.Wc)).booleanValue());
        }
        if (!((Boolean) wlVar2.a(yl.f15124ng)).booleanValue() || (str = this.f9894r) == null) {
            return;
        }
        bundle.putString("sdk_i_s", str);
    }
}
