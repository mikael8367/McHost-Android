package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xj0 implements xi0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ge0 f14584a;

    public xj0(ge0 ge0Var) {
        this.f14584a = ge0Var;
    }

    @Override // com.google.android.gms.internal.ads.xi0
    public final yi0 a(String str, JSONObject jSONObject) {
        return new yi0(this.f14584a.a(str, jSONObject), new sj0(), str);
    }
}
