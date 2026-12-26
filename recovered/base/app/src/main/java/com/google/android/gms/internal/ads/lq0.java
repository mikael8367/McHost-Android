package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lq0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JSONObject f10303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JSONObject f10304d;

    public lq0(JsonReader jsonReader) {
        JSONObject jSONObjectS = kb.a2.s(jsonReader);
        this.f10304d = jSONObjectS;
        this.f10301a = jSONObjectS.optString("ad_html", null);
        this.f10302b = jSONObjectS.optString("ad_base_url", null);
        this.f10303c = jSONObjectS.optJSONObject("ad_json");
    }
}
