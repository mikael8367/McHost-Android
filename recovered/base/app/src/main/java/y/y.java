package y;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f36378a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f36379b = new q(null, 0, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, new w(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, wf.t.f35060a, 0, 0, 0, 0);

    public static final v a(l0.o oVar) {
        oVar.W(1470655220);
        Object[] objArr = new Object[0];
        u0.m mVar = v.A;
        oVar.W(-1648357620);
        boolean zE = oVar.e(0) | oVar.e(0);
        Object objM = oVar.M();
        if (zE || objM == l0.k.f26310a) {
            objM = new x(0);
            oVar.i0(objM);
        }
        oVar.s(false);
        v vVar = (v) we.c.k(objArr, mVar, (kg.a) objM, oVar, 4);
        oVar.s(false);
        return vVar;
    }
}
