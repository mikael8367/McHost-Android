package of;

import android.graphics.Bitmap;
import cf.c1;
import cf.e1;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p extends g1.b {
    public d1.m C;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d1.f f28754f;

    public p(d1.f fVar) {
        this.f28754f = fVar;
    }

    @Override // g1.b
    public final void c(d1.m mVar) {
        this.C = mVar;
    }

    @Override // g1.b
    public final long h() {
        int i4 = c1.f.f2956d;
        return c1.f.f2955c;
    }

    @Override // g1.b
    public final void i(s1.h0 h0Var) {
        f1.b bVar = h0Var.f31833a;
        float fMin = Math.min(c1.f.d(bVar.f()), c1.f.b(bVar.f()));
        d1.f fVar = this.f28754f;
        Bitmap bitmap = fVar.f19301a;
        int width = (int) (fMin / bitmap.getWidth());
        if (width < 1) {
            width = 1;
        }
        int width2 = bitmap.getWidth() * width;
        float f10 = width2;
        float f11 = 2;
        f1.d.I(h0Var, fVar, m2.i.f28110b, e1.a(fVar.f19301a.getWidth(), bitmap.getHeight()), c1.a((int) ((c1.f.d(bVar.f()) - f10) / f11), (int) ((c1.f.b(bVar.f()) - f10) / f11)), e1.a(width2, width2), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.C, 0, 352);
    }
}
