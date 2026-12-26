package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d91 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d91 f7206d = new d91();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f7207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f7208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d91 f7209c;

    public d91() {
        this.f7207a = null;
        this.f7208b = null;
    }

    public d91(Runnable runnable, Executor executor) {
        this.f7207a = runnable;
        this.f7208b = executor;
    }
}
