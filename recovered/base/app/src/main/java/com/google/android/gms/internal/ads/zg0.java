package com.google.android.gms.internal.ads;

import android.os.Looper;
import java.util.ArrayDeque;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zg0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Thread f15667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final aq0 f15668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ef0 f15669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArraySet f15670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayDeque f15671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayDeque f15672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f15673g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f15674h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f15675i;

    public zg0(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.f15673g) {
            try {
                if (this.f15674h) {
                    return;
                }
                this.f15670d.add(new qf0(obj));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(Object obj) {
        if (this.f15675i) {
            iz.N(Thread.currentThread() == this.f15667a);
        }
        CopyOnWriteArraySet<qf0> copyOnWriteArraySet = this.f15670d;
        for (qf0 qf0Var : copyOnWriteArraySet) {
            if (qf0Var.f12043a.equals(obj)) {
                qf0Var.f12046d = true;
                ef0 ef0Var = this.f15669c;
                if (ef0Var != null && qf0Var.f12045c) {
                    qf0Var.f12045c = false;
                    ef0Var.e(qf0Var.f12043a, qf0Var.f12044b.o());
                }
                copyOnWriteArraySet.remove(qf0Var);
            }
        }
    }

    public final void c(int i4, ve0 ve0Var) {
        if (this.f15675i) {
            iz.N(Thread.currentThread() == this.f15667a);
        }
        this.f15672f.add(new eg0(new CopyOnWriteArraySet(this.f15670d), i4, 0, ve0Var));
    }

    public final void d() {
        if (this.f15675i) {
            iz.N(Thread.currentThread() == this.f15667a);
        }
        ArrayDeque arrayDeque = this.f15672f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (this.f15669c != null) {
            aq0 aq0Var = this.f15668b;
            aq0Var.getClass();
            if (!aq0Var.f6314a.hasMessages(1)) {
                aq0Var.d(aq0Var.b(1));
            }
        }
        ArrayDeque arrayDeque2 = this.f15671e;
        boolean zIsEmpty = arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (zIsEmpty) {
            while (!arrayDeque2.isEmpty()) {
                ((Runnable) arrayDeque2.peekFirst()).run();
                arrayDeque2.removeFirst();
            }
        }
    }

    public final void e() {
        if (this.f15675i) {
            iz.N(Thread.currentThread() == this.f15667a);
        }
        synchronized (this.f15673g) {
            this.f15674h = true;
        }
        CopyOnWriteArraySet<qf0> copyOnWriteArraySet = this.f15670d;
        for (qf0 qf0Var : copyOnWriteArraySet) {
            ef0 ef0Var = this.f15669c;
            qf0Var.f12046d = true;
            if (ef0Var != null && qf0Var.f12045c) {
                qf0Var.f12045c = false;
                ef0Var.e(qf0Var.f12043a, qf0Var.f12044b.o());
            }
        }
        copyOnWriteArraySet.clear();
    }

    public zg0(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, bc1 bc1Var, ef0 ef0Var, boolean z2) {
        this.f15667a = thread;
        this.f15670d = copyOnWriteArraySet;
        this.f15669c = ef0Var;
        this.f15673g = new Object();
        this.f15671e = new ArrayDeque();
        this.f15672f = new ArrayDeque();
        this.f15668b = (looper == null || bc1Var == null || ef0Var == null) ? null : bc1Var.r(looper, new pg0(this, 0));
        this.f15675i = z2;
    }
}
