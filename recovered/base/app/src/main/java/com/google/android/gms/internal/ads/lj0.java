package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lj0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f10239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f10240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ wk0 f10241c;

    public lj0(wk0 wk0Var, b0 b0Var, Executor executor) {
        this.f10241c = wk0Var;
        this.f10239a = new WeakReference(b0Var);
        this.f10240b = executor;
    }
}
