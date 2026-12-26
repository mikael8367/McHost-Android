package com.google.android.gms.common.api.internal;

import cf.x5;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6000a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x5 f6001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6002c;

    public h0(x5 x5Var, TaskCompletionSource taskCompletionSource, kj.e eVar) {
        this.f6001b = x5Var;
        this.f6002c = taskCompletionSource;
    }

    public final void a(Status status) {
        com.google.android.gms.common.api.n nVar;
        switch (this.f6000a) {
            case 0:
                ((n) this.f6002c).f6022a.remove((BasePendingResult) this.f6001b);
                return;
            default:
                if (!status.e()) {
                    ((TaskCompletionSource) this.f6002c).setException(w8.z.m(status));
                    return;
                }
                x5 x5Var = this.f6001b;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                BasePendingResult basePendingResult = (BasePendingResult) x5Var;
                w8.z.j("Result has already been consumed.", !basePendingResult.f5966l);
                try {
                    if (!basePendingResult.f5962g.await(0L, timeUnit)) {
                        basePendingResult.q(Status.D);
                    }
                    break;
                } catch (InterruptedException unused) {
                    basePendingResult.q(Status.f5937f);
                }
                w8.z.j("Result is not ready.", basePendingResult.r());
                synchronized (basePendingResult.f5961f) {
                    w8.z.j("Result has already been consumed.", !basePendingResult.f5966l);
                    w8.z.j("Result is not ready.", basePendingResult.r());
                    nVar = basePendingResult.j;
                    basePendingResult.j = null;
                    basePendingResult.f5966l = true;
                    break;
                }
                if (basePendingResult.f5964i.getAndSet(null) != null) {
                    throw new ClassCastException();
                }
                w8.z.h(nVar);
                ((TaskCompletionSource) this.f6002c).setResult(null);
                return;
        }
    }

    public h0(n nVar, BasePendingResult basePendingResult) {
        this.f6001b = basePendingResult;
        Objects.requireNonNull(nVar);
        this.f6002c = nVar;
    }
}
