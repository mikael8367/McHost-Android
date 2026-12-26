package u;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a1 implements r0, d1.m0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a1 f33046b = new a1(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33047a;

    public /* synthetic */ a1(int i4) {
        this.f33047a = i4;
    }

    @Override // u.r0
    public void d(s1.h0 h0Var) {
        h0Var.a();
    }

    @Override // d1.m0
    public d1.h0 e(long j, m2.l lVar, m2.b bVar) {
        switch (this.f33047a) {
            case 1:
                float fD0 = bVar.d0(w.f33175a);
                return new d1.e0(new c1.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -fD0, c1.f.d(j), c1.f.b(j) + fD0));
            default:
                float fD1 = bVar.d0(w.f33175a);
                return new d1.e0(new c1.d(-fD1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c1.f.d(j) + fD1, c1.f.b(j)));
        }
    }
}
