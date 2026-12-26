package p6;

import androidx.lifecycle.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends androidx.lifecycle.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f29659b = new g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f29660c = new f();

    @Override // androidx.lifecycle.p
    public final void a(u uVar) {
        if (!(uVar instanceof androidx.lifecycle.e)) {
            throw new IllegalArgumentException((uVar + " must implement androidx.lifecycle.DefaultLifecycleObserver.").toString());
        }
        androidx.lifecycle.e eVar = (androidx.lifecycle.e) uVar;
        f owner = f29660c;
        kotlin.jvm.internal.m.f(owner, "owner");
        eVar.X(owner);
        eVar.k(owner);
    }

    @Override // androidx.lifecycle.p
    public final androidx.lifecycle.o b() {
        return androidx.lifecycle.o.f1482e;
    }

    public final String toString() {
        return "coil.request.GlobalLifecycle";
    }

    @Override // androidx.lifecycle.p
    public final void c(u uVar) {
    }
}
