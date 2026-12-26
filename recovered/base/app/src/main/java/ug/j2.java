package ug;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j2 extends zg.q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ThreadLocal f33566e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public j2(ag.c cVar, ag.h hVar) {
        k2 k2Var = k2.f33570a;
        super(cVar, hVar.get(k2Var) == null ? hVar.plus(k2Var) : hVar);
        this.f33566e = new ThreadLocal();
        if (cVar.getContext().get(ag.d.f964a) instanceof y) {
            return;
        }
        Object objN = zg.b.n(hVar, null);
        zg.b.g(hVar, objN);
        b0(hVar, objN);
    }

    @Override // zg.q
    public final void Y() {
        a0();
    }

    public final boolean Z() {
        boolean z2 = this.threadLocalIsSet && this.f33566e.get() == null;
        this.f33566e.remove();
        return !z2;
    }

    public final void a0() {
        if (this.threadLocalIsSet) {
            vf.g gVar = (vf.g) this.f33566e.get();
            if (gVar != null) {
                zg.b.g((ag.h) gVar.f34445a, gVar.f34446b);
            }
            this.f33566e.remove();
        }
    }

    public final void b0(ag.h hVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f33566e.set(new vf.g(hVar, obj));
    }

    @Override // zg.q, ug.t1
    public final void l(Object obj) {
        a0();
        Object objG = e0.G(obj);
        ag.c cVar = this.f37549d;
        ag.h context = cVar.getContext();
        Object objN = zg.b.n(context, null);
        j2 j2VarO = objN != zg.b.f37517d ? e0.O(cVar, context, objN) : null;
        try {
            cVar.resumeWith(objG);
        } finally {
            if (j2VarO == null || j2VarO.Z()) {
                zg.b.g(context, objN);
            }
        }
    }
}
