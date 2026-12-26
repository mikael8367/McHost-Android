package l0;

import android.view.Choreographer;
import cf.hj;
import cf.sj;
import com.google.android.gms.internal.ads.fy0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f26474a = new y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Choreographer f26475b;

    static {
        bh.e eVar = ug.p0.f33590a;
        f26475b = (Choreographer) ug.e0.I(zg.n.f37547a.f34468e, new fy0(2, null, 3));
    }

    @Override // l0.p0
    public final Object X(kg.c cVar, cg.c cVar2) {
        ug.m mVar = new ug.m(1, hj.l(cVar2));
        mVar.s();
        x xVar = new x(cVar, mVar);
        f26475b.postFrameCallback(xVar);
        mVar.u(new b0.d(xVar, 10));
        Object objR = mVar.r();
        bg.a aVar = bg.a.f2840a;
        return objR;
    }

    @Override // ag.h
    public final Object fold(Object obj, kg.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // ag.h
    public final ag.f get(ag.g gVar) {
        return sj.h(this, gVar);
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
