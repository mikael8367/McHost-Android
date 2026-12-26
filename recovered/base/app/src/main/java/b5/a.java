package b5;

import cf.sj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ag.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ag.g f2013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f2014b;

    public a(ag.g gVar, d0 connectionWrapper) {
        kotlin.jvm.internal.m.f(connectionWrapper, "connectionWrapper");
        this.f2013a = gVar;
        this.f2014b = connectionWrapper;
    }

    @Override // ag.h
    public final Object fold(Object obj, kg.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // ag.h
    public final ag.f get(ag.g gVar) {
        return sj.h(this, gVar);
    }

    @Override // ag.f
    public final ag.g getKey() {
        return this.f2013a;
    }

    @Override // ag.h
    public final ag.h minusKey(ag.g gVar) {
        return sj.m(this, gVar);
    }

    @Override // ag.h
    public final ag.h plus(ag.h hVar) {
        return sj.q(this, hVar);
    }
}
