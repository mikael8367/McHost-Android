package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class im0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9085b;

    public /* synthetic */ im0(String str, int i4) {
        this.f9084a = i4;
        this.f9085b = str;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        int i4 = this.f9084a;
        String str = this.f9085b;
        switch (i4) {
            case 0:
                Bundle bundle = (Bundle) obj;
                if (str != null) {
                    bundle.putString("arek", str);
                }
                break;
            case 1:
                ((Bundle) obj).putString("ms", str);
                break;
            case 2:
                tt.D("key_schema", (Bundle) obj, str);
                break;
            case 3:
                tt.D("omid_v", (Bundle) obj, str);
                break;
            case 4:
                ((Bundle) obj).putString("request_id", str);
                break;
            case 5:
                try {
                    ((JSONObject) obj).put("ms", str);
                } catch (JSONException e10) {
                    z7.z.l("Failed putting Ad ID.", e10);
                    return;
                }
                break;
            default:
                JSONObject jSONObject = (JSONObject) obj;
                try {
                    if (!TextUtils.isEmpty(str)) {
                        kb.a2.w("pii", jSONObject).put("adsid", str);
                    }
                } catch (JSONException e11) {
                    int i10 = z7.z.f37050b;
                    a8.m.g("Failed putting trustless token.", e11);
                }
                break;
        }
    }
}
