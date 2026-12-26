package androidx.compose.foundation.layout;

import com.unity3d.services.UnityAdsConstants;
import s1.s0;
import x.j;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class AspectRatioElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1126a;

    public AspectRatioElement(float f10) {
        this.f1126a = f10;
        if (f10 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            throw new IllegalArgumentException(l.c.g("aspectRatio ", f10, " must be > 0").toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        AspectRatioElement aspectRatioElement = obj instanceof AspectRatioElement ? (AspectRatioElement) obj : null;
        if (aspectRatioElement == null || this.f1126a != aspectRatioElement.f1126a) {
            return false;
        }
        ((AspectRatioElement) obj).getClass();
        return true;
    }

    @Override // s1.s0
    public final n f() {
        j jVar = new j();
        jVar.J = this.f1126a;
        return jVar;
    }

    @Override // s1.s0
    public final int hashCode() {
        return Boolean.hashCode(false) + (Float.hashCode(this.f1126a) * 31);
    }

    @Override // s1.s0
    public final void m(n nVar) {
        ((j) nVar).J = this.f1126a;
    }
}
