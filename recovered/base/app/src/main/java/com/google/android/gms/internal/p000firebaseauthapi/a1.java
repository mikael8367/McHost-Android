package com.google.android.gms.internal.p000firebaseauthapi;

import b9.c;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a1 implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f16184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f16185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f16186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f16187e;

    @Override // com.google.android.gms.internal.p000firebaseauthapi.y
    public final y zza(String str) throws j {
        try {
            JSONObject jSONObject = new JSONObject(str);
            c.a(jSONObject.optString("localId", null));
            c.a(jSONObject.optString("email", null));
            c.a(jSONObject.optString("displayName", null));
            this.f16183a = c.a(jSONObject.optString("idToken", null));
            c.a(jSONObject.optString("photoUrl", null));
            this.f16184b = c.a(jSONObject.optString("refreshToken", null));
            this.f16185c = jSONObject.optLong("expiresIn", 0L);
            this.f16186d = t0.a(jSONObject.optJSONArray("mfaInfo"));
            this.f16187e = jSONObject.optString("mfaPendingCredential", null);
            return this;
        } catch (NullPointerException | JSONException e10) {
            throw b8.h(e10, "a1", str);
        }
    }
}
