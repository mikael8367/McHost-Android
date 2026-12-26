package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h4 implements c7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y5 f15959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b7 f15960c;

    public /* synthetic */ h4(y5 y5Var, b7 b7Var, int i4) {
        this.f15958a = i4;
        this.f15959b = y5Var;
        this.f15960c = b7Var;
    }

    public p a() {
        return new p((Application) this.f15959b.f16148b, (h) this.f15960c.zzb());
    }

    @Override // com.google.android.gms.internal.consent_sdk.d7
    public final Object zzb() {
        switch (this.f15958a) {
            case 0:
                return new t3((Application) this.f15959b.f16148b, (e) this.f15960c.zzb());
            default:
                return a();
        }
    }
}
