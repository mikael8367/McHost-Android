package ug;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Thread f33556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z0 f33557e;

    public h(ag.h hVar, Thread thread, z0 z0Var) {
        super(hVar, true);
        this.f33556d = thread;
        this.f33557e = z0Var;
    }

    @Override // ug.t1
    public final void j(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f33556d;
        if (kotlin.jvm.internal.m.a(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
