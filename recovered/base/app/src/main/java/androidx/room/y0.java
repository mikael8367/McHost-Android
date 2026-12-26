package androidx.room;

import cf.sj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y0 implements ag.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x0 f1765b = new x0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ag.e f1766a;

    public y0(ag.e eVar) {
        this.f1766a = eVar;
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
        return f1765b;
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
