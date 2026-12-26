package j0;

import com.google.android.gms.internal.ads.b70;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b70 f24422b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(b70 b70Var, int i4) {
        super(0);
        this.f24421a = i4;
        this.f24422b = b70Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f24421a) {
            case 0:
                return this.f24422b.d();
            case 1:
                b70 b70Var = this.f24422b;
                return new vf.g(b70Var.d(), ((l0.a0) b70Var.f6493g).getValue());
            case 2:
                b70 b70Var2 = this.f24422b;
                Object value = ((l0.a1) b70Var2.j).getValue();
                if (value != null) {
                    return value;
                }
                float fH = ((l0.w0) b70Var2.f6494h).h();
                l0.a1 a1Var = (l0.a1) b70Var2.f6492f;
                if (Float.isNaN(fH)) {
                    return a1Var.getValue();
                }
                Object value2 = a1Var.getValue();
                y2 y2VarD = b70Var2.d();
                float fD = y2VarD.d(value2);
                if (fD != fH && !Float.isNaN(fD)) {
                    if (fD < fH) {
                        Object objB = y2VarD.b(fH, true);
                        if (objB != null) {
                            return objB;
                        }
                    } else {
                        Object objB2 = y2VarD.b(fH, false);
                        if (objB2 != null) {
                            return objB2;
                        }
                    }
                }
                return value2;
            default:
                b70 b70Var3 = this.f24422b;
                Object value3 = ((l0.a1) b70Var3.j).getValue();
                if (value3 != null) {
                    return value3;
                }
                float fH2 = ((l0.w0) b70Var3.f6494h).h();
                l0.a1 a1Var2 = (l0.a1) b70Var3.f6492f;
                return !Float.isNaN(fH2) ? b70Var3.c(fH2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, a1Var2.getValue()) : a1Var2.getValue();
        }
    }
}
