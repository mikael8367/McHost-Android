package ug;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f33585a;

    public o0(y yVar) {
        this.f33585a = yVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) throws l0 {
        y yVar = this.f33585a;
        ag.i iVar = ag.i.f965a;
        if (zg.b.j(yVar, iVar)) {
            zg.b.i(yVar, iVar, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.f33585a.toString();
    }
}
