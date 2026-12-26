package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class um0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13635c;

    public /* synthetic */ um0(String str, int i4, int i10) {
        this.f13633a = i10;
        this.f13634b = str;
        this.f13635c = i4;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final void zza(Object obj) {
        int i4;
        int i10;
        switch (this.f13633a) {
            case 0:
                Bundle bundle = (Bundle) obj;
                String str = this.f13634b;
                if (!TextUtils.isEmpty(str) && (i4 = this.f13635c) != -1) {
                    Bundle bundleC = tt.c(bundle, "pii");
                    bundle.putBundle("pii", bundleC);
                    bundleC.putString("pvid", str);
                    bundleC.putInt("pvid_s", i4);
                    break;
                }
                break;
            case 1:
                Bundle bundle2 = (Bundle) obj;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15006gc)).booleanValue()) {
                    String str2 = this.f13634b;
                    if (!TextUtils.isEmpty(str2)) {
                        bundle2.putString("topics", str2);
                    }
                    int i11 = this.f13635c;
                    if (i11 != -1) {
                        bundle2.putInt("atps", i11);
                    }
                }
                break;
            default:
                JSONObject jSONObject = (JSONObject) obj;
                String str3 = this.f13634b;
                if (!TextUtils.isEmpty(str3) && (i10 = this.f13635c) != -1) {
                    try {
                        JSONObject jSONObjectW = kb.a2.w("pii", jSONObject);
                        jSONObjectW.put("pvid", str3);
                        jSONObjectW.put("pvid_s", i10);
                    } catch (JSONException e10) {
                        z7.z.l("Failed putting gms core app set ID info.", e10);
                    }
                    break;
                }
                break;
        }
    }
}
