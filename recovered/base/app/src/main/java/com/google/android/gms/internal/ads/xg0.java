package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xg0 implements y91 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ qv f14571b;

    public /* synthetic */ xg0(qv qvVar, int i4) {
        this.f14570a = i4;
        this.f14571b = qvVar;
    }

    @Override // com.google.android.gms.internal.ads.y91
    public final /* synthetic */ ListenableFuture zza(Object obj) {
        InputStream inputStream = (InputStream) obj;
        switch (this.f14570a) {
            case 0:
                return r41.f(new ph0(inputStream, this.f14571b));
            case 1:
                return r41.f(new ph0(inputStream, this.f14571b));
            default:
                String str = new String(l81.a(inputStream), StandardCharsets.UTF_8);
                qv qvVar = this.f14571b;
                qvVar.F = str;
                return r41.f(qvVar);
        }
    }
}
