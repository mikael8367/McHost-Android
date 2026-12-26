package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e21 implements y91 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i21 f7524b;

    public /* synthetic */ e21(i21 i21Var, int i4) {
        this.f7523a = i4;
        this.f7524b = i21Var;
    }

    @Override // com.google.android.gms.internal.ads.y91
    public final /* synthetic */ ListenableFuture zza(Object obj) {
        switch (this.f7523a) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                i21 i21Var = this.f7524b;
                if (zBooleanValue) {
                    return i21Var.b(0);
                }
                i21Var.f8888d.b(1003);
                return r41.f(h21.f8514b);
            default:
                f01 f01Var = (f01) obj;
                d31 d31Var = this.f7524b.f8887c;
                if (f01Var.G() == 2) {
                    return d31Var.b(f01Var.z(), f01Var.A().a());
                }
                if (f01Var.G() == 3) {
                    return d31Var.a(f01Var.z(), f01Var.B().a(), f01Var.A().a());
                }
                throw new AssertionError("Unreachable");
        }
    }
}
