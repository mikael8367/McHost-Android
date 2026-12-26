package lf;

import cf.uc;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o0 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ uc f27257b;

    public /* synthetic */ o0(uc ucVar, int i4) {
        this.f27256a = i4;
        this.f27257b = ucVar;
    }

    @Override // kg.a
    public final Object invoke() {
        float fM;
        switch (this.f27256a) {
            case 0:
                uc ucVar = this.f27257b;
                fM = cf.l3.m(ucVar.f5015c / ucVar.f5016d, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
                break;
            default:
                uc ucVar2 = this.f27257b;
                fM = cf.l3.m(ucVar2.f5015c / ucVar2.f5016d, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
                break;
        }
        return Float.valueOf(fM);
    }
}
