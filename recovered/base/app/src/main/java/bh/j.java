package bh;

import ug.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f2875c;

    public j(Runnable runnable, long j, boolean z2) {
        super(z2, j);
        this.f2875c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2875c.run();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Task[");
        Runnable runnable = this.f2875c;
        sb2.append(runnable.getClass().getSimpleName());
        sb2.append('@');
        sb2.append(e0.t(runnable));
        sb2.append(", ");
        sb2.append(this.f2873a);
        sb2.append(", ");
        return l.c.m(sb2, this.f2874b ? "Blocking" : "Non-blocking", ']');
    }
}
