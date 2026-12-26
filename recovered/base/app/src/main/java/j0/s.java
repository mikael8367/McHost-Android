package j0;

import com.google.android.gms.internal.ads.b70;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s implements v.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24539b;

    public /* synthetic */ s(Object obj, int i4) {
        this.f24538a = i4;
        this.f24539b = obj;
    }

    @Override // v.b0
    public final void a(float f10) {
        switch (this.f24538a) {
            case 0:
                b70 b70Var = (b70) this.f24539b;
                q qVar = (q) b70Var.f6497l;
                float fE = b70Var.e(f10);
                b70 b70Var2 = qVar.f24471a;
                ((l0.w0) b70Var2.f6494h).i(fE);
                ((l0.w0) b70Var2.f6495i).i(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                break;
            default:
                ((r5) this.f24539b).a(f10);
                break;
        }
    }
}
