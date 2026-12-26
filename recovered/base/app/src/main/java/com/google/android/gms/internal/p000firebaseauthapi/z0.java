package com.google.android.gms.internal.p000firebaseauthapi;

import android.text.TextUtils;
import b9.c;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import za.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z0 implements y {
    public String C;
    public boolean D;
    public String E;
    public String F;
    public String G;
    public String H;
    public String I;
    public String J;
    public ArrayList K;
    public String L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f17003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f17004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f17006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f17008f;

    public final z a() {
        if (TextUtils.isEmpty(this.E) && TextUtils.isEmpty(this.F)) {
            return null;
        }
        String str = this.f17008f;
        String str2 = this.F;
        String str3 = this.E;
        String str4 = this.I;
        String str5 = this.G;
        w8.z.f(str, "Must specify a non-empty providerId");
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Must specify an idToken or an accessToken.");
        }
        return new z(str, str2, str3, null, str4, str5, null);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.y
    public final y zza(String str) throws j {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f17003a = jSONObject.optBoolean("needConfirmation", false);
            jSONObject.optBoolean("needEmail", false);
            this.f17004b = c.a(jSONObject.optString("idToken", null));
            this.f17005c = c.a(jSONObject.optString("refreshToken", null));
            this.f17006d = jSONObject.optLong("expiresIn", 0L);
            c.a(jSONObject.optString("localId", null));
            this.f17007e = c.a(jSONObject.optString("email", null));
            c.a(jSONObject.optString("displayName", null));
            c.a(jSONObject.optString("photoUrl", null));
            this.f17008f = c.a(jSONObject.optString("providerId", null));
            this.C = c.a(jSONObject.optString("rawUserInfo", null));
            this.D = jSONObject.optBoolean("isNewUser", false);
            this.E = jSONObject.optString("oauthAccessToken", null);
            this.F = jSONObject.optString("oauthIdToken", null);
            this.H = c.a(jSONObject.optString("errorMessage", null));
            this.I = c.a(jSONObject.optString("pendingToken", null));
            this.J = c.a(jSONObject.optString("tenantId", null));
            this.K = t0.a(jSONObject.optJSONArray("mfaInfo"));
            this.L = c.a(jSONObject.optString("mfaPendingCredential", null));
            this.G = c.a(jSONObject.optString("oauthTokenSecret", null));
            return this;
        } catch (NullPointerException | JSONException e10) {
            throw b8.h(e10, "z0", str);
        }
    }
}
