package t1;

import cf.sj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o1 implements x0.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0.w0 f32631a = l0.p.J(1.0f);

    @Override // ag.h
    public final Object fold(Object obj, kg.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // ag.h
    public final ag.f get(ag.g gVar) {
        return sj.h(this, gVar);
    }

    @Override // x0.p
    public final float k() {
        return this.f32631a.h();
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
