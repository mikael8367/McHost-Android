package com.google.android.gms.internal.p000firebaseauthapi;

import android.util.Log;
import org.json.JSONException;
import org.json.JSONObject;
import w8.z;
import za.b;
import za.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i0 implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f16490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f16491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f16492e;

    static {
        String simpleName = i0.class.getSimpleName();
        Object[] objArr = {simpleName, 23};
        if (!(simpleName.length() <= 23)) {
            throw new IllegalArgumentException(String.format("tag \"%s\" is longer than the %d character maximum", objArr));
        }
        for (int i4 = 2; i4 <= 7 && !Log.isLoggable(simpleName, i4); i4++) {
        }
    }

    public i0(c cVar, String str, String str2) {
        z.h(cVar);
        this.f16490c = cVar;
        String str3 = cVar.f37068a;
        z.e(str3);
        this.f16488a = str3;
        String str4 = cVar.f37070c;
        z.e(str4);
        this.f16489b = str4;
        this.f16491d = str;
        this.f16492e = str2;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.x
    public final String zza() throws JSONException {
        b bVar;
        int i4 = b.f37063c;
        String str = this.f16489b;
        z.e(str);
        try {
            bVar = new b(str);
        } catch (IllegalArgumentException unused) {
            bVar = null;
        }
        String str2 = bVar != null ? bVar.f37064a : null;
        String str3 = bVar != null ? bVar.f37065b : null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("email", this.f16488a);
        if (str2 != null) {
            jSONObject.put("oobCode", str2);
        }
        if (str3 != null) {
            jSONObject.put("tenantId", str3);
        }
        String str4 = this.f16491d;
        if (str4 != null) {
            jSONObject.put("idToken", str4);
        }
        String str5 = this.f16492e;
        if (str5 != null) {
            b8.J(jSONObject, "captchaResp", str5);
        } else {
            jSONObject.put("clientType", "CLIENT_TYPE_ANDROID");
        }
        return jSONObject.toString();
    }
}
