package zg;

import cf.sj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u implements ag.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f37554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadLocal f37555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f37556c;

    public u(Object obj, ThreadLocal threadLocal) {
        this.f37554a = obj;
        this.f37555b = threadLocal;
        this.f37556c = new v(threadLocal);
    }

    public final void a(Object obj) {
        this.f37555b.set(obj);
    }

    public final Object b(ag.h hVar) {
        ThreadLocal threadLocal = this.f37555b;
        Object obj = threadLocal.get();
        threadLocal.set(this.f37554a);
        return obj;
    }

    @Override // ag.h
    public final Object fold(Object obj, kg.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // ag.h
    public final ag.f get(ag.g gVar) {
        if (this.f37556c.equals(gVar)) {
            return this;
        }
        return null;
    }

    @Override // ag.f
    public final ag.g getKey() {
        return this.f37556c;
    }

    @Override // ag.h
    public final ag.h minusKey(ag.g gVar) {
        return this.f37556c.equals(gVar) ? ag.i.f965a : this;
    }

    @Override // ag.h
    public final ag.h plus(ag.h hVar) {
        return sj.q(this, hVar);
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.f37554a + ", threadLocal = " + this.f37555b + ')';
    }
}
