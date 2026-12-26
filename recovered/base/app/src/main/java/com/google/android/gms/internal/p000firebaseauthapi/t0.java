package com.google.android.gms.internal.p000firebaseauthapi;

import android.text.TextUtils;
import android.util.Log;
import b9.c;
import java.text.ParseException;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f16825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x0 f16826e;

    public t0(String str, String str2, String str3, long j, x0 x0Var) {
        if (!TextUtils.isEmpty(str) && x0Var != null) {
            Log.e("MfaInfo", "Cannot have both MFA phone_info and totp_info");
            throw new IllegalArgumentException("Cannot have both MFA phone_info and totp_info");
        }
        this.f16822a = str;
        z.e(str2);
        this.f16823b = str2;
        this.f16824c = str3;
        this.f16825d = j;
        this.f16826e = x0Var;
    }

    public static ArrayList a(JSONArray jSONArray) throws JSONException {
        long jV;
        if (jSONArray == null || jSONArray.length() == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < jSONArray.length(); i4++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i4);
            String strA = c.a(jSONObject.optString("phoneInfo"));
            String strA2 = c.a(jSONObject.optString("mfaEnrollmentId"));
            String strA3 = c.a(jSONObject.optString("displayName"));
            String strOptString = jSONObject.optString("enrolledAt", "");
            try {
                o2 o2VarA = x2.a(strOptString);
                x2.b(o2VarA);
                jV = o2VarA.v();
            } catch (ParseException e10) {
                Log.w("MfaInfo", "Could not parse timestamp as ISOString. Invalid ISOString \"" + strOptString + "\"", e10);
                jV = 0;
            }
            t0 t0Var = new t0(strA, strA2, strA3, jV, jSONObject.opt("totpInfo") != null ? new x0() : null);
            jSONObject.optString("unobfuscatedPhoneInfo");
            arrayList.add(t0Var);
        }
        return arrayList;
    }
}
