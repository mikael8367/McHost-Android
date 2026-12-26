package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jh extends ih {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final og f17372d = new og(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.common.api.internal.f0 f17373e = new com.google.android.gms.common.api.internal.f0(18);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicInteger f17374c = new AtomicInteger();

    @Override // com.google.android.gms.internal.measurement.ih
    public final void a() {
        this.f17374c.decrementAndGet();
    }
}
