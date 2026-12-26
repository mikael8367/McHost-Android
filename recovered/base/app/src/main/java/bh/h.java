package bh;

import java.util.concurrent.Executor;
import ug.a1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h extends a1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f2872b;

    @Override // ug.y
    public final void l0(ag.h hVar, Runnable runnable) {
        c.Q(this.f2872b, runnable, 6);
    }

    @Override // ug.y
    public final void m0(ag.h hVar, Runnable runnable) {
        c.Q(this.f2872b, runnable, 2);
    }

    @Override // ug.a1
    public final Executor p0() {
        return this.f2872b;
    }
}
