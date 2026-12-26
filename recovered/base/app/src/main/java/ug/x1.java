package ug;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x1 extends ag.a implements i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x1 f33620a = new x1(h1.f33558a);

    @Override // ug.i1
    public final p attachChild(r rVar) {
        return y1.f33623a;
    }

    @Override // ug.i1
    public final CancellationException getCancellationException() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // ug.i1
    public final rg.j getChildren() {
        return rg.f.f31604a;
    }

    @Override // ug.i1
    public final r0 invokeOnCompletion(kg.c cVar) {
        return y1.f33623a;
    }

    @Override // ug.i1
    public final boolean isActive() {
        return true;
    }

    @Override // ug.i1
    public final boolean isCancelled() {
        return false;
    }

    @Override // ug.i1
    public final boolean isCompleted() {
        return false;
    }

    @Override // ug.i1
    public final Object join(ag.c cVar) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // ug.i1
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // ug.i1
    public final r0 invokeOnCompletion(boolean z2, boolean z8, kg.c cVar) {
        return y1.f33623a;
    }

    @Override // ug.i1
    public final void cancel(CancellationException cancellationException) {
    }
}
