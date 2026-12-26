package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Handler f9994b;

    public /* synthetic */ l0(Handler handler, int i4) {
        this.f9993a = i4;
        this.f9994b = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f9993a) {
            case 0:
                this.f9994b.post(runnable);
                break;
            case 1:
                this.f9994b.post(runnable);
                break;
            default:
                this.f9994b.post(runnable);
                break;
        }
    }

    public l0(wy0 wy0Var, Handler handler) {
        this.f9993a = 1;
        this.f9994b = handler;
    }
}
