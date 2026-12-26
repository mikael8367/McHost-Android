package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class es0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final na1 f7709d = na1.f10830b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ra1 f7710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f7711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ds0 f7712c;

    public es0(ra1 ra1Var, ScheduledExecutorService scheduledExecutorService, ds0 ds0Var) {
        this.f7710a = ra1Var;
        this.f7711b = scheduledExecutorService;
        this.f7712c = ds0Var;
    }

    public final fj a(ListenableFuture listenableFuture, Object obj) {
        return new fj(this, obj, null, listenableFuture, Collections.singletonList(listenableFuture), listenableFuture);
    }
}
