package xg;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i1 extends yg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f36101a = new AtomicReference(null);

    @Override // yg.d
    public final boolean a(yg.b bVar) {
        AtomicReference atomicReference = this.f36101a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(k.f36118c);
        return true;
    }

    @Override // yg.d
    public final ag.c[] b(yg.b bVar) {
        this.f36101a.set(null);
        return yg.c.f36619a;
    }
}
