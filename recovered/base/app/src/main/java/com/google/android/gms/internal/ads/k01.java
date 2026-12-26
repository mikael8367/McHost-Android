package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k01 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l01 f9592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f9593b;

    public /* synthetic */ k01(l01 l01Var, int i4) {
        this.f9592a = l01Var;
        this.f9593b = i4;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        int i4 = this.f9593b - 1;
        l01 l01Var = this.f9592a;
        if (i4 == 1) {
            return (i01) l01Var.f9995a.zzb();
        }
        if (i4 == 2) {
            return (i01) l01Var.f9996b.zzb();
        }
        if (i4 == 3) {
            return (i01) l01Var.f9997c.zzb();
        }
        if (i4 == 4) {
            return (i01) l01Var.f9998d.zzb();
        }
        l01Var.getClass();
        throw new IllegalArgumentException();
    }
}
