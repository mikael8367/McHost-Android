package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q extends r implements qg.i {
    public q(String str, String str2) {
        super(d.NO_RECEIVER, y1.s.class, str, str2, 1);
    }

    @Override // kotlin.jvm.internal.d
    public final qg.b computeReflected() {
        d0.f26127a.getClass();
        return this;
    }

    @Override // qg.n
    public final Object get(Object obj) {
        mo330getGetter();
        throw null;
    }

    @Override // qg.n
    public final Object getDelegate(Object obj) {
        return ((q) ((qg.i) getReflected())).getDelegate(obj);
    }

    @Override // qg.n
    /* JADX INFO: renamed from: getGetter */
    public final qg.m mo330getGetter() {
        ((q) ((qg.i) getReflected())).mo330getGetter();
        return null;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        mo330getGetter();
        throw null;
    }
}
