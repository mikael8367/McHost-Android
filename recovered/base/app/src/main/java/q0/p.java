package q0;

import h1.g0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g0 f30161d;

    public p(g0 g0Var) {
        this.f30161d = g0Var;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i4 = this.f30159c;
        this.f30159c = i4 + 2;
        Object[] objArr = this.f30157a;
        return new b(this.f30161d, objArr[i4], objArr[i4 + 1]);
    }
}
