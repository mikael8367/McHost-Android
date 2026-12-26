package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class tn0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13289b;

    public /* synthetic */ tn0(Object obj, int i4) {
        this.f13288a = i4;
        this.f13289b = obj;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final void zza(Object obj) {
        boolean z2;
        boolean z8;
        switch (this.f13288a) {
            case 0:
                Bundle bundle = (Bundle) obj;
                gq0 gq0Var = (gq0) this.f13289b;
                if (gq0Var != null) {
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.Nd)).booleanValue()) {
                        return;
                    }
                    synchronized (gq0Var.f8345c) {
                        gq0Var.b();
                        z2 = gq0Var.f8347e == 2;
                        break;
                    }
                    bundle.putBoolean("render_in_browser", z2);
                    synchronized (gq0Var.f8345c) {
                        gq0Var.b();
                        z8 = gq0Var.f8347e == 3;
                        break;
                    }
                    bundle.putBoolean("disable_ml", z8);
                    return;
                }
                return;
            case 1:
                try {
                    ((JSONObject) obj).put("cache_state", (JSONObject) this.f13289b);
                    return;
                } catch (JSONException unused) {
                    z7.z.k("Unable to get cache_state");
                    return;
                }
            case 2:
                try {
                    ((JSONObject) obj).put("gms_sdk_env", ((so0) this.f13289b).f12871a);
                    return;
                } catch (JSONException unused2) {
                    z7.z.k("Failed putting version constants.");
                    return;
                }
            default:
                try {
                    ((JSONObject) obj).put("eid", TextUtils.join(",", (List) this.f13289b));
                    return;
                } catch (JSONException unused3) {
                    z7.z.k("Failed putting experiment ids.");
                    return;
                }
        }
    }
}
