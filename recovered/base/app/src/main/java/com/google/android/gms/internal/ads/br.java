package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface br extends gr, ar {
    @Override // com.google.android.gms.internal.ads.ar
    default void c(String str, Map map) {
        try {
            e("openIntentAsync", v7.p.f34156g.f34157a.k(map));
        } catch (JSONException unused) {
            int i4 = z7.z.f37050b;
            a8.m.f("Could not convert parameters to JSON.");
        }
    }

    @Override // com.google.android.gms.internal.ads.ar
    default void e(String str, JSONObject jSONObject) {
        StringBuilder sbO = com.google.android.recaptcha.internal.a.o("(window.AFMA_ReceiveMessage || function() {})('openIntentAsync',", jSONObject.toString(), ");");
        String string = sbO.toString();
        int i4 = z7.z.f37050b;
        a8.m.a("Dispatching AFMA event: ".concat(string));
        zza(sbO.toString());
    }

    @Override // com.google.android.gms.internal.ads.gr
    void zza(String str);

    @Override // com.google.android.gms.internal.ads.gr
    default void zzc(String str, String str2) {
        zza(s.f0.q(new StringBuilder(a4.a.c(1, String.valueOf(str2).length(), str) + 2), str, "(", str2, ");"));
    }
}
