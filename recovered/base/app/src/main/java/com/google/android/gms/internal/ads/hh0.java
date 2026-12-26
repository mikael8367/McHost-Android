package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class hh0 implements w8.b, w8.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final my f8656a = new my();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8657b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8658c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8659d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public qv f8660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ij f8661f;

    public static void b(Context context, my myVar, Executor executor) {
        if (((Boolean) wm.j.o()).booleanValue() || ((Boolean) wm.f14252h.o()).booleanValue()) {
            myVar.a(new ka1(0, myVar, new rl(context, 2)), executor);
        }
    }

    public void M(v8.b bVar) {
        int i4 = z7.z.f37050b;
        a8.m.a("Disconnected from remote ad request service.");
        this.f8656a.c(new oh0(1));
    }

    public final void a() {
        synchronized (this.f8657b) {
            try {
                this.f8659d = true;
                if (this.f8661f.q() || this.f8661f.r()) {
                    this.f8661f.e();
                }
                Binder.flushPendingCommands();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // w8.b
    public void m(int i4) {
        int i10 = z7.z.f37050b;
        a8.m.a("Cannot connect to remote service, fallback to local instance.");
    }
}
