package com.google.android.gms.internal.ads;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nm0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f10939b;

    public /* synthetic */ nm0(int i4, Bundle bundle) {
        this.f10938a = i4;
        this.f10939b = bundle;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final void zza(Object obj) {
        switch (this.f10938a) {
            case 0:
                Bundle bundle = (Bundle) obj;
                Bundle bundle2 = this.f10939b;
                if (!bundle2.isEmpty()) {
                    bundle.putBundle("installed_adapter_data", bundle2);
                }
                break;
            case 1:
                Bundle bundle3 = (Bundle) obj;
                Bundle bundleC = tt.c(bundle3, "device");
                bundleC.putBundle("android_mem_info", this.f10939b);
                bundle3.putBundle("device", bundleC);
                break;
            case 2:
                Bundle bundle4 = (Bundle) obj;
                Bundle bundle5 = this.f10939b;
                if (bundle5 != null) {
                    bundle4.putAll(bundle5);
                }
                break;
            case 3:
                Bundle bundle6 = (Bundle) obj;
                Bundle bundle7 = this.f10939b;
                if (!bundle7.isEmpty()) {
                    bundle6.putBundle("shared_pref", bundle7);
                }
                break;
            default:
                JSONObject jSONObject = (JSONObject) obj;
                Bundle bundle8 = this.f10939b;
                if (bundle8 != null) {
                    try {
                        kb.a2.w("play_store", kb.a2.w("device", jSONObject)).put("parental_controls", v7.p.f34156g.f34157a.m(bundle8));
                    } catch (JSONException unused) {
                        z7.z.k("Failed putting parental controls bundle.");
                    }
                }
                break;
        }
    }
}
