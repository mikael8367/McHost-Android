package com.google.android.gms.internal.ads;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class in0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f9106c;

    public /* synthetic */ in0(int i4, Object obj, Object obj2) {
        this.f9104a = i4;
        this.f9105b = obj;
        this.f9106c = obj2;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        switch (this.f9104a) {
            case 0:
                JSONObject jSONObject = (JSONObject) this.f9105b;
                Bundle bundle = (Bundle) obj;
                if (jSONObject != null) {
                    bundle.putString("fwd_cld", jSONObject.toString());
                }
                JSONObject jSONObject2 = (JSONObject) this.f9106c;
                if (jSONObject2 != null) {
                    bundle.putString("fwd_common_cld", jSONObject2.toString());
                }
                break;
            default:
                try {
                    JSONObject jSONObjectW = kb.a2.w("pii", (JSONObject) obj);
                    jSONObjectW.put("doritos", (String) this.f9105b);
                    jSONObjectW.put("doritos_v2", (String) this.f9106c);
                } catch (JSONException unused) {
                    z7.z.k("Failed putting doritos string.");
                }
                break;
        }
    }
}
