package com.google.android.gms.internal.p000firebaseauthapi;

import b9.c;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import za.y;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l0 f16559a;

    @Override // com.google.android.gms.internal.p000firebaseauthapi.y
    public final y zza(String str) throws j {
        l0 l0Var;
        m0 m0Var;
        ArrayList arrayList;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("users")) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("users");
                boolean z2 = false;
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                    l0Var = new l0(0, new ArrayList());
                } else {
                    ArrayList arrayList2 = new ArrayList(jSONArrayOptJSONArray.length());
                    int i4 = 0;
                    while (i4 < jSONArrayOptJSONArray.length()) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i4);
                        if (jSONObject2 == null) {
                            m0Var = new m0();
                            m0Var.f16629f = new l0();
                            w0 w0Var = h0.f16465b;
                            m0Var.f16635m = y2.f16968e;
                            arrayList = arrayList2;
                        } else {
                            String strA = c.a(jSONObject2.optString("localId", null));
                            String strA2 = c.a(jSONObject2.optString("email", null));
                            boolean zOptBoolean = jSONObject2.optBoolean("emailVerified", z2);
                            String strA3 = c.a(jSONObject2.optString("displayName", null));
                            String strA4 = c.a(jSONObject2.optString("photoUrl", null));
                            l0 l0VarA = l0.a(jSONObject2.optJSONArray("providerUserInfo"));
                            c.a(jSONObject2.optString("rawPassword", null));
                            m0Var = new m0(strA, strA2, zOptBoolean, strA3, strA4, l0VarA, c.a(jSONObject2.optString("phoneNumber", null)), jSONObject2.optLong("createdAt", 0L), jSONObject2.optLong("lastLoginAt", 0L), t0.a(jSONObject2.optJSONArray("mfaInfo")), y.e(jSONObject2.optJSONArray("passkeyInfo")));
                            arrayList = arrayList2;
                        }
                        arrayList.add(m0Var);
                        i4++;
                        arrayList2 = arrayList;
                        jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                        z2 = false;
                    }
                    l0Var = new l0(0, arrayList2);
                }
            } else {
                l0Var = new l0();
                l0Var.f16586a = new ArrayList();
            }
            this.f16559a = l0Var;
            return this;
        } catch (NullPointerException e10) {
            e = e10;
            throw b8.h(e, "k0", str);
        } catch (JSONException e11) {
            e = e11;
            throw b8.h(e, "k0", str);
        }
    }
}
