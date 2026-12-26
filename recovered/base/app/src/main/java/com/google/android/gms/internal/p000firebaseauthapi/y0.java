package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import cf.g1;
import l.c;
import org.json.JSONException;
import org.json.JSONObject;
import w8.z;
import x8.a;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y0 extends a implements x {
    public static final Parcelable.Creator<y0> CREATOR = new r0(2);
    public String C;
    public String D;
    public boolean F;
    public String G;
    public String H;
    public String I;
    public String J;
    public boolean K;
    public String L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f16960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f16961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f16962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f16963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f16964f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16959a = "http://localhost";
    public boolean E = true;

    public y0(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.f16961c = str;
        this.f16962d = str2;
        this.D = str4;
        this.G = str5;
        this.J = str6;
        this.L = str7;
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str5)) {
            throw new IllegalArgumentException("idToken, accessToken and authCode cannot all be null");
        }
        z.e(str3);
        this.f16963e = str3;
        this.f16964f = null;
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb2.append("id_token=");
            sb2.append(str);
            sb2.append("&");
        }
        if (!TextUtils.isEmpty(str2)) {
            sb2.append("access_token=");
            sb2.append(str2);
            sb2.append("&");
        }
        if (!TextUtils.isEmpty(null)) {
            sb2.append("identifier=null&");
        }
        if (!TextUtils.isEmpty(str4)) {
            sb2.append("oauth_token_secret=");
            sb2.append(str4);
            sb2.append("&");
        }
        if (!TextUtils.isEmpty(str5)) {
            sb2.append("code=");
            sb2.append(str5);
            sb2.append("&");
        }
        if (!TextUtils.isEmpty(str8)) {
            sb2.append("nonce=");
            sb2.append(str8);
            sb2.append("&");
        }
        this.C = c.n(sb2, "providerId=", str3);
        this.F = true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 2, this.f16959a);
        g1.D(parcel, 3, this.f16960b);
        g1.D(parcel, 4, this.f16961c);
        g1.D(parcel, 5, this.f16962d);
        g1.D(parcel, 6, this.f16963e);
        g1.D(parcel, 7, this.f16964f);
        g1.D(parcel, 8, this.C);
        g1.D(parcel, 9, this.D);
        boolean z2 = this.E;
        g1.J(parcel, 10, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z8 = this.F;
        g1.J(parcel, 11, 4);
        parcel.writeInt(z8 ? 1 : 0);
        g1.D(parcel, 12, this.G);
        g1.D(parcel, 13, this.H);
        g1.D(parcel, 14, this.I);
        g1.D(parcel, 15, this.J);
        boolean z10 = this.K;
        g1.J(parcel, 16, 4);
        parcel.writeInt(z10 ? 1 : 0);
        g1.D(parcel, 17, this.L);
        g1.L(parcel, iK);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.x
    public final String zza() throws JSONException {
        String str = this.I;
        String str2 = this.H;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("autoCreate", this.F);
        jSONObject.put("returnSecureToken", this.E);
        String str3 = this.f16960b;
        if (str3 != null) {
            jSONObject.put("idToken", str3);
        }
        String str4 = this.C;
        if (str4 != null) {
            jSONObject.put("postBody", str4);
        }
        String str5 = this.J;
        if (str5 != null) {
            jSONObject.put("tenantId", str5);
        }
        String str6 = this.L;
        if (str6 != null) {
            jSONObject.put("pendingToken", str6);
        }
        if (!TextUtils.isEmpty(str2)) {
            jSONObject.put("sessionId", str2);
        }
        if (TextUtils.isEmpty(str)) {
            String str7 = this.f16959a;
            if (str7 != null) {
                jSONObject.put("requestUri", str7);
            }
        } else {
            jSONObject.put("requestUri", str);
        }
        jSONObject.put("returnIdpCredential", this.K);
        return jSONObject.toString();
    }
}
