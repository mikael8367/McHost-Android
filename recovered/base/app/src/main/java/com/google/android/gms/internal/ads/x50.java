package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f14443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f14444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f14445c = true;

    public x50(jy jyVar, ScheduledExecutorService scheduledExecutorService, bs0 bs0Var) {
        this.f14443a = jyVar;
        this.f14444b = scheduledExecutorService;
    }
}
