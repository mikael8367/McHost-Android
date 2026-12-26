package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hm0 implements ho0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ra1 f8691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rq0 f8692c;

    public /* synthetic */ hm0(ra1 ra1Var, rq0 rq0Var, int i4) {
        this.f8690a = i4;
        this.f8691b = ra1Var;
        this.f8692c = rq0Var;
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final ListenableFuture zza() {
        switch (this.f8690a) {
            case 0:
                return ((jy) this.f8691b).I(new sf(this, 8));
            default:
                return ((jy) this.f8691b).I(new sf(this, 18));
        }
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final int zzb() {
        switch (this.f8690a) {
            case 0:
                return 5;
            default:
                return 21;
        }
    }
}
