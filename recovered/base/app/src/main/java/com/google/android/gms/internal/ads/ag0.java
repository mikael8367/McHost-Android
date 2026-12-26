package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ag0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f6220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6222g;

    public ag0(String str, String str2, String str3, int i4, String str4, int i10, boolean z2) {
        this.f6216a = str;
        this.f6217b = str2;
        this.f6218c = str3;
        this.f6219d = i4;
        this.f6220e = str4;
        this.f6221f = i10;
        this.f6222g = z2;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("adapterClassName", this.f6216a);
        jSONObject.put("version", this.f6218c);
        ul ulVar = yl.Ya;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            jSONObject.put("sdkVersion", this.f6217b);
        }
        jSONObject.put("status", this.f6219d);
        jSONObject.put("description", this.f6220e);
        jSONObject.put("initializationLatencyMillis", this.f6221f);
        if (((Boolean) rVar.f34169c.a(yl.Za)).booleanValue()) {
            jSONObject.put("supportsInitialization", this.f6222g);
        }
        return jSONObject;
    }
}
