package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fs implements y91 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ListenableFuture f8082b;

    public /* synthetic */ fs(int i4, ListenableFuture listenableFuture) {
        this.f8081a = i4;
        this.f8082b = listenableFuture;
    }

    @Override // com.google.android.gms.internal.ads.y91
    public final ListenableFuture zza(Object obj) {
        switch (this.f8081a) {
            case 0:
                return r41.T(this.f8082b, new bs(1, this, obj), ky.f9970h);
            case 1:
                return obj != null ? this.f8082b : r41.z(new mk0(1, "Retrieve required value in native ad response failed."));
            default:
                return this.f8082b;
        }
    }
}
