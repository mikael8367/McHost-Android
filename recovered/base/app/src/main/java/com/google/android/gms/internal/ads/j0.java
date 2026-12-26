package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9232b;

    public /* synthetic */ j0(Object obj, int i4) {
        this.f9231a = i4;
        this.f9232b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f9231a) {
            case 0:
                ((Executor) this.f9232b).execute(runnable);
                return;
            case 1:
                if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                    ((z7.a0) this.f9232b).post(runnable);
                    return;
                }
                try {
                    runnable.run();
                    return;
                } catch (Throwable th2) {
                    z7.d0 d0Var = u7.k.C.f33309c;
                    Context context = u7.k.C.f33314h.f7768e;
                    if (context != null) {
                        try {
                            if (((Boolean) mn.f10651b.o()).booleanValue()) {
                                b9.b.a(context, th2);
                            }
                        } catch (IllegalStateException unused) {
                        }
                    }
                    throw th2;
                }
            default:
                ((aq0) this.f9232b).g(runnable);
                return;
        }
    }

    public j0() {
        this.f9231a = 1;
        this.f9232b = new z7.a0(Looper.getMainLooper(), 0);
    }
}
