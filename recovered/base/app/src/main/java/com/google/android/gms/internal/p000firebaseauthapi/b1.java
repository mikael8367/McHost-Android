package com.google.android.gms.internal.p000firebaseauthapi;

import b9.c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b1 implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f16218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f16219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f16220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f16221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f16222f;

    @Override // com.google.android.gms.internal.p000firebaseauthapi.y
    public final y zza(String str) throws j {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f16217a = c.a(jSONObject.optString("idToken", null));
            this.f16218b = c.a(jSONObject.optString("refreshToken", null));
            this.f16219c = jSONObject.optLong("expiresIn", 0L);
            c.a(jSONObject.optString("localId", null));
            this.f16220d = jSONObject.optBoolean("isNewUser", false);
            this.f16221e = c.a(jSONObject.optString("temporaryProof", null));
            this.f16222f = c.a(jSONObject.optString("phoneNumber", null));
            return this;
        } catch (NullPointerException | JSONException e10) {
            throw b8.h(e10, "b1", str);
        }
    }
}
