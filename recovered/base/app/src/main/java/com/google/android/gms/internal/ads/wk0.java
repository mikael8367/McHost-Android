package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wk0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static wk0 f14221f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f14222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f14223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f14224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14226e;

    public wk0(Context context) {
        Executor executorJ = s80.j();
        this.f14222a = executorJ;
        this.f14223b = new CopyOnWriteArrayList();
        this.f14224c = new Object();
        this.f14225d = 0;
        executorJ.execute(new pa.k0(26, this, context));
    }

    public static synchronized wk0 a(Context context) {
        try {
            if (f14221f == null) {
                f14221f = new wk0(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f14221f;
    }

    public final int b() {
        int i4;
        synchronized (this.f14224c) {
            i4 = this.f14225d;
        }
        return i4;
    }

    public final void c(int i4) {
        CopyOnWriteArrayList<lj0> copyOnWriteArrayList = this.f14223b;
        for (lj0 lj0Var : copyOnWriteArrayList) {
            if (lj0Var.f10239a.get() == null) {
                copyOnWriteArrayList.remove(lj0Var);
            }
        }
        synchronized (this.f14224c) {
            try {
                if (this.f14226e && this.f14225d == i4) {
                    return;
                }
                this.f14226e = true;
                this.f14225d = i4;
                for (lj0 lj0Var2 : this.f14223b) {
                    lj0Var2.getClass();
                    lj0Var2.f10240b.execute(new g40(lj0Var2, 19));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
