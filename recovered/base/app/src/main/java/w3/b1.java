package w3;

import cf.sj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b1 implements ag.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b1 f34539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f34540b;

    public b1(b1 b1Var, x xVar) {
        this.f34539a = b1Var;
        this.f34540b = xVar;
    }

    public final void a(x xVar) {
        if (this.f34540b == xVar) {
            throw new IllegalStateException("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
        }
        b1 b1Var = this.f34539a;
        if (b1Var != null) {
            b1Var.a(xVar);
        }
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
        return h.f34570a;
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
