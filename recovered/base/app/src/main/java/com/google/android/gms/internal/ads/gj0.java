package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gj0 implements ja0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ yi0 f8303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ hq0 f8304c;

    public /* synthetic */ gj0(bj0 bj0Var, yi0 yi0Var, hq0 hq0Var, int i4) {
        this.f8302a = i4;
        this.f8303b = yi0Var;
        this.f8304c = hq0Var;
    }

    @Override // com.google.android.gms.internal.ads.ja0
    public final void i(boolean z2, Context context, q70 q70Var) throws ia0 {
        switch (this.f8302a) {
            case 0:
                try {
                    ar0 ar0Var = (ar0) this.f8303b.f14877b;
                    ar0Var.b(z2);
                    try {
                        ar0Var.f6316a.N1(new e9.b(context));
                        return;
                    } catch (Throwable th2) {
                        throw new uq0(th2);
                    }
                } catch (uq0 e10) {
                    throw new ia0(e10.getCause());
                }
            default:
                try {
                    ar0 ar0Var2 = (ar0) this.f8303b.f14877b;
                    ar0Var2.b(z2);
                    try {
                        ar0Var2.f6316a.E1(new e9.b(context));
                        return;
                    } catch (Throwable th3) {
                        throw new uq0(th3);
                    }
                } catch (uq0 e11) {
                    throw new ia0(e11.getCause());
                }
        }
    }

    @Override // com.google.android.gms.internal.ads.ja0
    public final hq0 zzb() {
        switch (this.f8302a) {
            case 0:
                break;
        }
        return this.f8304c;
    }
}
