package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fo0 implements ho0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8053a;

    public fo0(tp0 tp0Var) {
        this.f8053a = tp0Var != null;
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final ListenableFuture zza() {
        return r41.f(new bm0(3, this.f8053a));
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final int zzb() {
        return 36;
    }
}
