package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lm0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v7.e3 f10262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f10265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f10266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f10269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f10270i;
    public final boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final x2.c f10271k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final km0 f10272l;

    public lm0(v7.e3 e3Var, String str, boolean z2, String str2, float f10, int i4, int i10, String str3, int i11, boolean z8, x2.c cVar, km0 km0Var) {
        w8.z.i(e3Var, "the adSize must not be null");
        this.f10262a = e3Var;
        this.f10263b = str;
        this.f10264c = z2;
        this.f10265d = str2;
        this.f10266e = f10;
        this.f10267f = i4;
        this.f10268g = i10;
        this.f10269h = str3;
        this.f10270i = i11;
        this.j = z8;
        this.f10271k = cVar;
        this.f10272l = km0Var;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        Bundle bundle = (Bundle) obj;
        v7.e3 e3Var = this.f10262a;
        int i4 = e3Var.f34069e;
        boolean z2 = e3Var.K;
        tt.t(bundle, "smart_w", "full", i4 == -1);
        int i10 = e3Var.f34066b;
        tt.t(bundle, "smart_h", "auto", i10 == -2);
        tt.A(bundle, "ene", true, e3Var.F);
        tt.t(bundle, "rafmt", "102", e3Var.I);
        tt.t(bundle, "rafmt", "108", e3Var.L);
        tt.t(bundle, "rafmt", "103", e3Var.J);
        tt.t(bundle, "rafmt", "105", z2);
        tt.A(bundle, "inline_adaptive_slot", true, this.j);
        tt.A(bundle, "interscroller_slot", true, z2);
        tt.D("format", bundle, this.f10263b);
        tt.t(bundle, "fluid", "height", this.f10264c);
        String str = this.f10265d;
        tt.t(bundle, "sz", str, !TextUtils.isEmpty(str));
        bundle.putFloat("u_sd", this.f10266e);
        bundle.putInt("sw", this.f10267f);
        bundle.putInt("sh", this.f10268g);
        String str2 = this.f10269h;
        tt.t(bundle, "sc", str2, true ^ TextUtils.isEmpty(str2));
        int i11 = this.f10270i;
        if (i11 != -1) {
            bundle.putInt("u_mso", i11);
        }
        x2.c cVar = this.f10271k;
        if (cVar != null) {
            bundle.putInt("sam_t", cVar.f35315b);
            bundle.putInt("sam_b", cVar.f35317d);
            bundle.putInt("sam_l", cVar.f35314a);
            bundle.putInt("sam_r", cVar.f35316c);
        }
        km0 km0Var = this.f10272l;
        if (km0Var != null) {
            bundle.putInt("rc_tl", km0Var.f9862a);
            bundle.putInt("rc_tr", km0Var.f9863b);
            bundle.putInt("rc_bl", km0Var.f9864c);
            bundle.putInt("rc_br", km0Var.f9865d);
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        v7.e3[] e3VarArr = e3Var.C;
        if (e3VarArr == null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("height", i10);
            bundle2.putInt("width", i4);
            bundle2.putBoolean("is_fluid_height", e3Var.E);
            arrayList.add(bundle2);
        } else {
            for (v7.e3 e3Var2 : e3VarArr) {
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("is_fluid_height", e3Var2.E);
                bundle3.putInt("height", e3Var2.f34066b);
                bundle3.putInt("width", e3Var2.f34069e);
                arrayList.add(bundle3);
            }
        }
        bundle.putParcelableArrayList("valid_ad_sizes", arrayList);
    }
}
