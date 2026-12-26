package q0;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends wf.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f30151a;

    public l(c cVar) {
        this.f30151a = cVar;
    }

    @Override // wf.a
    public final int a() {
        c cVar = this.f30151a;
        cVar.getClass();
        return cVar.f30132b;
    }

    @Override // wf.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f30151a.containsValue(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        m mVar = this.f30151a.f30131a;
        n[] nVarArr = new n[8];
        for (int i4 = 0; i4 < 8; i4++) {
            nVarArr[i4] = new o(2);
        }
        return new k(mVar, nVarArr);
    }
}
