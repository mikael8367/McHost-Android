package wg;

import cf.kk;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import lf.j5;
import ug.e0;
import ug.j1;
import ug.t1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends ug.a implements u, l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f35115d;

    public t(ag.h hVar, h hVar2) {
        super(hVar, true);
        this.f35115d = hVar2;
    }

    @Override // ug.a
    public final void U(Throwable th2, boolean z2) {
        if (this.f35115d.k(th2, false) || z2) {
            return;
        }
        e0.w(this.f33513c, th2);
    }

    @Override // ug.a
    public final void V(Object obj) {
        this.f35115d.j(null);
    }

    public final boolean Y(Throwable th2) {
        return this.f35115d.k(th2, false);
    }

    public final void Z(j5 j5Var) {
        h hVar = this.f35115d;
        hVar.getClass();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h.F;
        while (!atomicReferenceFieldUpdater.compareAndSet(hVar, null, j5Var)) {
            if (atomicReferenceFieldUpdater.get(hVar) != null) {
                while (true) {
                    Object obj = atomicReferenceFieldUpdater.get(hVar);
                    ea.r rVar = j.f35102q;
                    if (obj != rVar) {
                        if (obj == j.f35103r) {
                            throw new IllegalStateException("Another handler was already registered and successfully invoked");
                        }
                        throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
                    }
                    ea.r rVar2 = j.f35103r;
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(hVar, rVar, rVar2)) {
                            j5Var.invoke(hVar.p());
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(hVar) == rVar);
                }
            }
        }
    }

    @Override // wg.w
    public final Object a(ag.c cVar) {
        return this.f35115d.a(cVar);
    }

    @Override // wg.w
    public final Object b() {
        return this.f35115d.b();
    }

    @Override // ug.t1, ug.i1
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new j1(q(), null, this);
        }
        o(cancellationException);
    }

    @Override // wg.w
    public final Object e(kk kkVar) {
        h hVar = this.f35115d;
        hVar.getClass();
        Object objC = h.C(hVar, kkVar);
        bg.a aVar = bg.a.f2840a;
        return objC;
    }

    @Override // wg.x
    public final Object f(Object obj) {
        return this.f35115d.f(obj);
    }

    @Override // wg.x
    public final Object g(ag.c cVar, Object obj) {
        return this.f35115d.g(cVar, obj);
    }

    @Override // wg.w
    public final c iterator() {
        h hVar = this.f35115d;
        hVar.getClass();
        return new c(hVar);
    }

    @Override // ug.t1
    public final void o(CancellationException cancellationException) {
        CancellationException cancellationExceptionR = t1.R(this, cancellationException);
        this.f35115d.k(cancellationExceptionR, true);
        n(cancellationExceptionR);
    }
}
