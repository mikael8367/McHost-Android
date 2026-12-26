package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zz0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jt1 f15870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jt1 f15871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ExecutorService f15872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final jt1 f15873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r91 f15874e = null;

    public zz0(jt1 jt1Var, jt1 jt1Var2, ExecutorService executorService, jt1 jt1Var3) {
        this.f15870a = jt1Var;
        this.f15871b = jt1Var2;
        this.f15872c = executorService;
        this.f15873d = jt1Var3;
    }

    public final synchronized ListenableFuture a() {
        r91 r91Var;
        r91Var = this.f15874e;
        if (r91Var == null) {
            throw null;
        }
        return r91Var;
    }
}
