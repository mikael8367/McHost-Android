package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t extends w implements qg.n {
    @Override // kotlin.jvm.internal.d
    public qg.b computeReflected() {
        d0.f26127a.getClass();
        return this;
    }

    @Override // qg.n
    public Object getDelegate(Object obj) {
        return ((qg.n) getReflected()).getDelegate(obj);
    }

    public /* bridge */ /* synthetic */ qg.j getGetter() {
        mo330getGetter();
        return null;
    }

    @Override // kg.c
    public Object invoke(Object obj) {
        return get(obj);
    }

    @Override // qg.n
    /* JADX INFO: renamed from: getGetter, reason: collision with other method in class */
    public qg.m mo330getGetter() {
        ((qg.n) getReflected()).mo330getGetter();
        return null;
    }
}
