package cf;

import com.mcdroid.data.db.AppDatabase_Impl;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class kj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final we.m f4173a;

    public kj(we.m mVar) {
        this.f4173a = mVar;
    }

    public final Object a(xe.g gVar, cg.c cVar) throws Throwable {
        we.m mVar = this.f4173a;
        Object objJ = th.J(cVar, (AppDatabase_Impl) mVar.f35031a, new we.k(mVar, gVar, 2), false, true);
        return objJ == bg.a.f2840a ? objJ : vf.r.f34459a;
    }

    public final b5.l b() {
        we.m mVar = this.f4173a;
        return rc.i((AppDatabase_Impl) mVar.f35031a, new String[]{"servers"}, new ue.u(mVar, 3));
    }

    public final Object c(xe.g gVar, cg.c cVar) throws Throwable {
        we.m mVar = this.f4173a;
        Object objI = th.I((AppDatabase_Impl) mVar.f35031a, new we.k(mVar, gVar, 3), cVar);
        return objI == bg.a.f2840a ? objI : vf.r.f34459a;
    }

    public final Object d(xe.g gVar, int i4, gf.q0 q0Var) throws Throwable {
        we.m mVar = this.f4173a;
        Object objI = th.I((AppDatabase_Impl) mVar.f35031a, new ue.y(mVar, gVar, i4, 1), q0Var);
        return objI == bg.a.f2840a ? objI : vf.r.f34459a;
    }

    public final Object e(xe.g gVar, ag.c cVar) throws Throwable {
        we.m mVar = this.f4173a;
        Object objI = th.I((AppDatabase_Impl) mVar.f35031a, new we.k(mVar, gVar, 0), cVar);
        return objI == bg.a.f2840a ? objI : vf.r.f34459a;
    }
}
