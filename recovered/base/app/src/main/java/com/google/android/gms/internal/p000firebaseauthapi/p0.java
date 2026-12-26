package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import b9.c;
import cf.g1;
import org.json.JSONException;
import org.json.JSONObject;
import x8.a;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p0 extends a implements y {
    public static final Parcelable.Creator<p0> CREATOR = new r0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f16705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f16706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f16707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f16708e;

    public p0() {
        this.f16708e = Long.valueOf(System.currentTimeMillis());
    }

    public static p0 e(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            p0 p0Var = new p0();
            p0Var.f16704a = jSONObject.optString("refresh_token", null);
            p0Var.f16705b = jSONObject.optString("access_token", null);
            p0Var.f16706c = Long.valueOf(jSONObject.optLong("expires_in"));
            p0Var.f16707d = jSONObject.optString("token_type", null);
            p0Var.f16708e = Long.valueOf(jSONObject.optLong("issued_at"));
            return p0Var;
        } catch (JSONException e10) {
            Log.d("p0", "Failed to read GetTokenResponse from JSONObject");
            throw new e(e10);
        }
    }

    public final String f() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("refresh_token", this.f16704a);
            jSONObject.put("access_token", this.f16705b);
            jSONObject.put("expires_in", this.f16706c);
            jSONObject.put("token_type", this.f16707d);
            jSONObject.put("issued_at", this.f16708e);
            return jSONObject.toString();
        } catch (JSONException e10) {
            Log.d("p0", "Failed to convert GetTokenResponse to JSON");
            throw new e(e10);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 2, this.f16704a);
        g1.D(parcel, 3, this.f16705b);
        Long l10 = this.f16706c;
        g1.B(parcel, 4, Long.valueOf(l10 == null ? 0L : l10.longValue()));
        g1.D(parcel, 5, this.f16707d);
        Long l11 = this.f16708e;
        l11.getClass();
        g1.B(parcel, 6, l11);
        g1.L(parcel, iK);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.y
    public final y zza(String str) throws j {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f16704a = c.a(jSONObject.optString("refresh_token"));
            this.f16705b = c.a(jSONObject.optString("access_token"));
            this.f16706c = Long.valueOf(jSONObject.optLong("expires_in", 0L));
            this.f16707d = c.a(jSONObject.optString("token_type"));
            this.f16708e = Long.valueOf(System.currentTimeMillis());
            return this;
        } catch (NullPointerException | JSONException e10) {
            throw b8.h(e10, "p0", str);
        }
    }

    public final boolean zzg() {
        return System.currentTimeMillis() + 300000 < (this.f16706c.longValue() * 1000) + this.f16708e.longValue();
    }

    public p0(String str, String str2, Long l10, String str3, Long l11) {
        this.f16704a = str;
        this.f16705b = str2;
        this.f16706c = l10;
        this.f16707d = str3;
        this.f16708e = l11;
    }

    public p0(String str, String str2, Long l10, String str3) {
        this(str, str2, l10, str3, Long.valueOf(System.currentTimeMillis()));
    }
}
