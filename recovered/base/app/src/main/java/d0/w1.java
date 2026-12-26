package d0;

import cf.l3;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u0.m f19233f = androidx.datastore.preferences.protobuf.l1.p(v1.f19231a, k.I);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0.w0 f19234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0.w0 f19235b = l0.p.J(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c1.d f19236c = c1.d.f2941e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f19237d = a2.a0.f50b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l0.a1 f19238e;

    public w1(v.r0 r0Var, float f10) {
        this.f19234a = l0.p.J(f10);
        this.f19238e = l0.p.M(r0Var, l0.o0.f26392e);
    }

    public final void a(v.r0 r0Var, c1.d dVar, int i4, int i10) {
        float f10;
        float f11 = i10 - i4;
        this.f19235b.i(f11);
        float f12 = dVar.f2942a;
        float f13 = dVar.f2943b;
        c1.d dVar2 = this.f19236c;
        float f14 = dVar2.f2942a;
        l0.w0 w0Var = this.f19234a;
        if (f12 != f14 || f13 != dVar2.f2943b) {
            boolean z2 = r0Var == v.r0.f33811a;
            if (z2) {
                f12 = f13;
            }
            float f15 = z2 ? dVar.f2945d : dVar.f2944c;
            float fH = w0Var.h();
            float f16 = i4;
            float f17 = fH + f16;
            if (f15 <= f17 && (f12 >= fH || f15 - f12 <= f16)) {
                f10 = (f12 >= fH || f15 - f12 > f16) ? 0.0f : f12 - fH;
            } else {
                f10 = f15 - f17;
            }
            w0Var.i(w0Var.h() + f10);
            this.f19236c = dVar;
        }
        w0Var.i(l3.m(w0Var.h(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f11));
    }
}
