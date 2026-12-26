package ug;

import cf.hj;
import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v1 extends b2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ag.c f33612d;

    public v1(ag.h hVar, kg.e eVar) {
        super(hVar, false);
        this.f33612d = hj.d(this, this, eVar);
    }

    @Override // ug.t1
    public final void M() throws Throwable {
        try {
            zg.b.h(hj.l(this.f33612d), vf.r.f34459a);
        } catch (Throwable th2) {
            th = th2;
            if (th instanceof l0) {
                th = ((l0) th).f33571a;
            }
            resumeWith(n5.i(th));
            throw th;
        }
    }
}
