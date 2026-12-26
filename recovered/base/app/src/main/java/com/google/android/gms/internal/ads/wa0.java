package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wa0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hx f14148b;

    public /* synthetic */ wa0(hx hxVar, int i4) {
        this.f14147a = i4;
        this.f14148b = hxVar;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f14147a) {
            case 0:
                JSONObject jSONObject = (JSONObject) this.f14148b.f8821b;
                nn1.c(jSONObject);
                return jSONObject;
            case 1:
                kd0 kd0Var = (kd0) this.f14148b.f8822c;
                nn1.c(kd0Var);
                return kd0Var;
            case 2:
                return (u7.a) this.f14148b.f8823d;
            default:
                return (bx) this.f14148b.f8824e;
        }
    }
}
