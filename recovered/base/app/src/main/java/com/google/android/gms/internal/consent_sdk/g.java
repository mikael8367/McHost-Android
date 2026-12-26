package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g implements c7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y5 f15948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b7 f15949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b7 f15950c;

    public g(y5 y5Var, b7 b7Var, b7 b7Var2) {
        this.f15948a = y5Var;
        this.f15949b = b7Var;
        this.f15950c = b7Var2;
    }

    @Override // com.google.android.gms.internal.consent_sdk.d7
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final we.m zzb() {
        Application application = (Application) this.f15948a.f16148b;
        h hVar = (h) this.f15949b.zzb();
        t3 t3Var = (t3) this.f15950c.zzb();
        e0 e0Var = f0.f15945b;
        h0.c(e0Var);
        return new we.m(application, hVar, t3Var, e0Var);
    }
}
