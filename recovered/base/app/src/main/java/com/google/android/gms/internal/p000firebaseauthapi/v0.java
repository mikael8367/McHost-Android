package com.google.android.gms.internal.p000firebaseauthapi;

import b9.c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v0 implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f16889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f16890c;

    @Override // com.google.android.gms.internal.p000firebaseauthapi.y
    public final y zza(String str) throws j {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f16888a = c.a(jSONObject.optString("idToken", null));
            c.a(jSONObject.optString("displayName", null));
            c.a(jSONObject.optString("email", null));
            this.f16889b = c.a(jSONObject.optString("refreshToken", null));
            this.f16890c = jSONObject.optLong("expiresIn", 0L);
            return this;
        } catch (NullPointerException | JSONException e10) {
            throw b8.h(e10, "v0", str);
        }
    }
}
