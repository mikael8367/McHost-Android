package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o extends r implements qg.h {
    @Override // kotlin.jvm.internal.d
    public qg.b computeReflected() {
        d0.f26127a.getClass();
        return this;
    }

    @Override // qg.l
    public Object getDelegate() {
        return ((qg.h) getReflected()).getDelegate();
    }

    public /* bridge */ /* synthetic */ qg.j getGetter() {
        mo328getGetter();
        return null;
    }

    public /* bridge */ /* synthetic */ qg.f getSetter() {
        mo329getSetter();
        return null;
    }

    @Override // kg.a
    public Object invoke() {
        return get();
    }

    @Override // qg.l
    /* JADX INFO: renamed from: getGetter, reason: collision with other method in class */
    public qg.k mo328getGetter() {
        ((qg.h) getReflected()).mo328getGetter();
        return null;
    }

    @Override // qg.h
    /* JADX INFO: renamed from: getSetter, reason: collision with other method in class */
    public qg.g mo329getSetter() {
        ((qg.h) getReflected()).mo329getSetter();
        return null;
    }
}
