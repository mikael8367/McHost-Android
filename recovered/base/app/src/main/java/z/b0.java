package z;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y.d f36808b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(y.d dVar, int i4) {
        super(0);
        this.f36807a = i4;
        this.f36808b = dVar;
    }

    @Override // kg.a
    public final Object invoke() {
        float fH;
        switch (this.f36807a) {
            case 0:
                y.v vVar = this.f36808b.f36279a;
                return Float.valueOf((vVar.h() * UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE) + vVar.i());
            default:
                y.d dVar = this.f36808b;
                y.v vVar2 = dVar.f36279a;
                y.v vVar3 = dVar.f36279a;
                if (vVar2.c()) {
                    fH = (vVar3.h() * UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE) + vVar3.i() + 100;
                } else {
                    fH = (vVar3.h() * UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE) + vVar3.i();
                }
                return Float.valueOf(fH);
        }
    }
}
