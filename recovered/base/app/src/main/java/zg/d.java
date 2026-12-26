package zg;

import ug.c0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ag.h f37523a;

    public d(ag.h hVar) {
        this.f37523a = hVar;
    }

    @Override // ug.c0
    public final ag.h getCoroutineContext() {
        return this.f37523a;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f37523a + ')';
    }
}
