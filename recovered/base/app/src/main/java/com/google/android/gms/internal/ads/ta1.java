package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ta1 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Executor f13195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f13196c;

    public /* synthetic */ ta1(Executor executor, ListenableFuture listenableFuture, int i4) {
        this.f13194a = i4;
        this.f13195b = executor;
        this.f13196c = listenableFuture;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f13194a) {
            case 0:
                Executor executor = this.f13195b;
                fa1 fa1Var = (fa1) this.f13196c;
                try {
                    executor.execute(runnable);
                } catch (RejectedExecutionException e10) {
                    fa1Var.f(e10);
                }
                break;
            default:
                try {
                    this.f13195b.execute(runnable);
                } catch (RejectedExecutionException e11) {
                    ((pa.h0) this.f13196c).o(e11);
                    return;
                }
                break;
        }
    }
}
