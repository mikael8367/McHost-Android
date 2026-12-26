package androidx.room;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a1 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f1561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f1562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Runnable f1563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1564e;

    public a1(Executor executor, int i4) {
        this.f1560a = i4;
        switch (i4) {
            case 1:
                this.f1562c = executor;
                this.f1561b = new ArrayDeque();
                this.f1564e = new Object();
                break;
            default:
                kotlin.jvm.internal.m.f(executor, "executor");
                this.f1562c = executor;
                this.f1561b = new ArrayDeque();
                this.f1564e = new Object();
                break;
        }
    }

    public final void a() {
        switch (this.f1560a) {
            case 0:
                synchronized (this.f1564e) {
                    Object objPoll = this.f1561b.poll();
                    Runnable runnable = (Runnable) objPoll;
                    this.f1563d = runnable;
                    if (objPoll != null) {
                        this.f1562c.execute(runnable);
                    }
                    break;
                }
                return;
            default:
                Runnable runnable2 = (Runnable) this.f1561b.poll();
                this.f1563d = runnable2;
                if (runnable2 != null) {
                    this.f1562c.execute(runnable2);
                    return;
                }
                return;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable command) {
        switch (this.f1560a) {
            case 0:
                kotlin.jvm.internal.m.f(command, "command");
                synchronized (this.f1564e) {
                    this.f1561b.offer(new z0(0, command, this));
                    if (this.f1563d == null) {
                        a();
                    }
                    break;
                }
                return;
            default:
                synchronized (this.f1564e) {
                    try {
                        this.f1561b.add(new pa.k0(2, this, command));
                        if (this.f1563d == null) {
                            a();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }
}
