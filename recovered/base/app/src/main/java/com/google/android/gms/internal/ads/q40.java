package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q40 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y50 f11893b;

    public /* synthetic */ q40(y50 y50Var, int i4) {
        this.f11892a = i4;
        this.f11893b = y50Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final /* bridge */ /* synthetic */ Object zzb() {
        switch (this.f11892a) {
            case 0:
                try {
                    return new JSONObject(this.f11893b.a().f8776z);
                } catch (JSONException unused) {
                    return null;
                }
            default:
                return new kb0(this.f11893b.a());
        }
    }
}
