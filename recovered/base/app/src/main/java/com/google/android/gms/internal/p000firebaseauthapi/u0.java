package com.google.android.gms.internal.p000firebaseauthapi;

import b9.c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u0 implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l0 f16852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f16853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f16854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f16855d;

    @Override // com.google.android.gms.internal.p000firebaseauthapi.y
    public final y zza(String str) throws j {
        try {
            JSONObject jSONObject = new JSONObject(str);
            c.a(jSONObject.optString("email"));
            c.a(jSONObject.optString("passwordHash"));
            jSONObject.optBoolean("emailVerified", false);
            c.a(jSONObject.optString("displayName"));
            c.a(jSONObject.optString("photoUrl"));
            this.f16852a = l0.a(jSONObject.optJSONArray("providerUserInfo"));
            this.f16853b = c.a(jSONObject.optString("idToken"));
            this.f16854c = c.a(jSONObject.optString("refreshToken"));
            this.f16855d = jSONObject.optLong("expiresIn", 0L);
            return this;
        } catch (NullPointerException | JSONException e10) {
            throw b8.h(e10, "u0", str);
        }
    }
}
