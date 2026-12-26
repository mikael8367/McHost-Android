package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rg extends ih {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f17618d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicLong f17619c = new AtomicLong(-1);

    static {
        new og(1);
    }

    @Override // com.google.android.gms.internal.measurement.ih
    public final void a() {
        AtomicLong atomicLong = this.f17619c;
        atomicLong.set(Math.max(-atomicLong.get(), 0L));
    }
}
