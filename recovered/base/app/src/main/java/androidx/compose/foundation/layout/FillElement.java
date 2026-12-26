package androidx.compose.foundation.layout;

import s1.s0;
import t.f;
import x.z;
import x0.n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class FillElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1130b;

    public FillElement(int i4, float f10) {
        this.f1129a = i4;
        this.f1130b = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FillElement)) {
            return false;
        }
        FillElement fillElement = (FillElement) obj;
        return this.f1129a == fillElement.f1129a && this.f1130b == fillElement.f1130b;
    }

    @Override // s1.s0
    public final n f() {
        z zVar = new z();
        zVar.J = this.f1129a;
        zVar.K = this.f1130b;
        return zVar;
    }

    @Override // s1.s0
    public final int hashCode() {
        return Float.hashCode(this.f1130b) + (f.d(this.f1129a) * 31);
    }

    @Override // s1.s0
    public final void m(n nVar) {
        z zVar = (z) nVar;
        zVar.J = this.f1129a;
        zVar.K = this.f1130b;
    }
}
