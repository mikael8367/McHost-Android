package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements c7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y5 f15943b;

    public /* synthetic */ f(y5 y5Var, int i4) {
        this.f15942a = i4;
        this.f15943b = y5Var;
    }

    @Override // com.google.android.gms.internal.consent_sdk.d7
    public final Object zzb() {
        switch (this.f15942a) {
            case 0:
                return new e((Application) this.f15943b.f16148b);
            case 1:
                return new h((Application) this.f15943b.f16148b);
            default:
                return new z((Application) this.f15943b.f16148b);
        }
    }
}
