package zg;

import cf.hj;
import ug.e0;
import ug.l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class q extends ug.a implements cg.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ag.c f37549d;

    public q(ag.c cVar, ag.h hVar) {
        super(hVar, true);
        this.f37549d = cVar;
    }

    @Override // ug.t1
    public final boolean F() {
        return true;
    }

    @Override // cg.d
    public final cg.d getCallerFrame() {
        ag.c cVar = this.f37549d;
        if (cVar instanceof cg.d) {
            return (cg.d) cVar;
        }
        return null;
    }

    @Override // ug.t1
    public void j(Object obj) throws l0 {
        b.h(hj.l(this.f37549d), e0.G(obj));
    }

    @Override // ug.t1
    public void l(Object obj) {
        this.f37549d.resumeWith(e0.G(obj));
    }

    public void Y() {
    }
}
