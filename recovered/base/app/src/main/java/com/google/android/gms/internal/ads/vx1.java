package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vx1 implements com.google.android.gms.internal.p000firebaseauthapi.x {
    public Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f14000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f14001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f14002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f14003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f14004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f14005f;

    @Override // com.google.android.gms.internal.p000firebaseauthapi.x
    public String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty((String) this.f14004e)) {
            jSONObject.put("sessionInfo", (String) this.f14002c);
            jSONObject.put("code", (String) this.f14003d);
        } else {
            jSONObject.put("phoneNumber", (String) this.f14001b);
            jSONObject.put("temporaryProof", (String) this.f14004e);
        }
        String str = (String) this.f14005f;
        if (str != null) {
            jSONObject.put("idToken", str);
        }
        if (!this.f14000a) {
            jSONObject.put("operation", 2);
        }
        String str2 = (String) this.C;
        if (str2 != null) {
            jSONObject.put("tenantId", str2);
        }
        return jSONObject.toString();
    }
}
