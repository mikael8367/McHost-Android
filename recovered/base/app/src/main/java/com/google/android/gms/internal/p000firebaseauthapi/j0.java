package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j0 implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f16519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f16521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f16522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f16523f;

    @Override // com.google.android.gms.internal.p000firebaseauthapi.y
    public final y zza(String str) throws j {
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.optString("localId", null);
            jSONObject.optString("email", null);
            this.f16518a = jSONObject.optString("idToken", null);
            this.f16519b = jSONObject.optString("refreshToken", null);
            this.f16520c = jSONObject.optBoolean("isNewUser", false);
            this.f16521d = jSONObject.optLong("expiresIn", 0L);
            this.f16522e = t0.a(jSONObject.optJSONArray("mfaInfo"));
            this.f16523f = jSONObject.optString("mfaPendingCredential", null);
            return this;
        } catch (NullPointerException | JSONException e10) {
            throw b8.h(e10, "j0", str);
        }
    }
}
