package androidx.lifecycle;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r0 implements t, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q0 f1498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1499c;

    public r0(String str, q0 q0Var) {
        this.f1497a = str;
        this.f1498b = q0Var;
    }

    public final void l0(p lifecycle, f5.f registry) {
        kotlin.jvm.internal.m.f(registry, "registry");
        kotlin.jvm.internal.m.f(lifecycle, "lifecycle");
        if (this.f1499c) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f1499c = true;
        lifecycle.a(this);
        registry.c(this.f1497a, this.f1498b.f1496e);
    }

    @Override // androidx.lifecycle.t
    public final void onStateChanged(v vVar, n nVar) {
        if (nVar == n.ON_DESTROY) {
            this.f1499c = false;
            vVar.getLifecycle().c(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
