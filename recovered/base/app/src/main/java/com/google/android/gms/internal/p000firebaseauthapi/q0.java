package com.google.android.gms.internal.p000firebaseauthapi;

import b9.c;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q0 implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y2 f16739b;

    public final boolean a() {
        z.e("EMAIL_PASSWORD_PROVIDER");
        y2 y2Var = this.f16739b;
        String str = null;
        if (y2Var != null && !y2Var.isEmpty()) {
            y2 y2Var2 = this.f16739b;
            int i4 = y2Var2.f16970d;
            int i10 = 0;
            while (i10 < i4) {
                Object obj = y2Var2.get(i10);
                i10++;
                g0 g0Var = (g0) obj;
                String str2 = g0Var.f16439b;
                String str3 = g0Var.f16438a;
                if (str2 != null && str3 != null && str3.equals("EMAIL_PASSWORD_PROVIDER")) {
                    str = str2;
                    break;
                }
            }
        }
        return str != null && (str.equals("ENFORCE") || str.equals("AUDIT"));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.y
    public final y zza(String str) throws j {
        y2 y2Var;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f16738a = c.a(jSONObject.optString("recaptchaKey"));
            if (jSONObject.has("recaptchaEnforcementState")) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("recaptchaEnforcementState");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                    w0 w0Var = h0.f16465b;
                    y2Var = y2.f16968e;
                } else {
                    w0 w0Var2 = h0.f16465b;
                    Object[] objArrCopyOf = new Object[4];
                    int i4 = 0;
                    int i10 = 0;
                    boolean z2 = false;
                    while (i4 < jSONArrayOptJSONArray.length()) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i4);
                        g0 g0Var = jSONObject2 == null ? new g0(null, null) : new g0(c.a(jSONObject2.optString("provider")), c.a(jSONObject2.optString("enforcementState")));
                        int iC = g3.c(objArrCopyOf.length, i10 + 1);
                        if (iC > objArrCopyOf.length || z2) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
                            z2 = false;
                        }
                        objArrCopyOf[i10] = g0Var;
                        i4++;
                        i10++;
                    }
                    y2Var = i10 == 0 ? y2.f16968e : new y2(objArrCopyOf, i10);
                }
                this.f16739b = y2Var;
            }
            return this;
        } catch (NullPointerException e10) {
            e = e10;
            throw b8.h(e, "q0", str);
        } catch (JSONException e11) {
            e = e11;
            throw b8.h(e, "q0", str);
        }
    }
}
