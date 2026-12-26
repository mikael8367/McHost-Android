package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jb0 extends kb0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONObject f9343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f9347f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f9348g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final JSONObject f9349h;

    public jb0(hq0 hq0Var, JSONObject jSONObject) {
        super(hq0Var);
        String[] strArr = {"tracking_urls_and_actions", "active_view"};
        JSONObject jSONObjectA = kb.a2.A(jSONObject, strArr);
        this.f9343b = jSONObjectA == null ? null : jSONObjectA.optJSONObject(strArr[1]);
        String[] strArr2 = {"allow_pub_owned_ad_view"};
        JSONObject jSONObjectA2 = kb.a2.A(jSONObject, strArr2);
        this.f9344c = jSONObjectA2 == null ? false : jSONObjectA2.optBoolean(strArr2[0], false);
        String[] strArr3 = {"attribution", "allow_pub_rendering"};
        JSONObject jSONObjectA3 = kb.a2.A(jSONObject, strArr3);
        this.f9345d = jSONObjectA3 == null ? false : jSONObjectA3.optBoolean(strArr3[1], false);
        String[] strArr4 = {"enable_omid"};
        JSONObject jSONObjectA4 = kb.a2.A(jSONObject, strArr4);
        this.f9346e = jSONObjectA4 == null ? false : jSONObjectA4.optBoolean(strArr4[0], false);
        String[] strArr5 = {"watermark_overlay_png_base64"};
        JSONObject jSONObjectA5 = kb.a2.A(jSONObject, strArr5);
        this.f9348g = jSONObjectA5 != null ? jSONObjectA5.optString(strArr5[0], "") : "";
        this.f9347f = jSONObject.optJSONObject("overlay") != null;
        this.f9349h = jSONObject.optJSONObject("omid_settings");
    }

    @Override // com.google.android.gms.internal.ads.kb0
    public final boolean a() {
        return this.f9347f;
    }

    @Override // com.google.android.gms.internal.ads.kb0
    public final boolean b() {
        return this.f9344c;
    }

    @Override // com.google.android.gms.internal.ads.kb0
    public final boolean c() {
        return this.f9346e;
    }

    @Override // com.google.android.gms.internal.ads.kb0
    public final boolean d() {
        return this.f9345d;
    }

    @Override // com.google.android.gms.internal.ads.kb0
    public final String e() {
        return this.f9348g;
    }

    @Override // com.google.android.gms.internal.ads.kb0
    public final sq0 f() {
        JSONObject jSONObject = this.f9349h;
        return jSONObject != null ? new sq0(jSONObject, 0) : this.f9773a.V;
    }
}
