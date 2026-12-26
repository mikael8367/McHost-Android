package androidx.compose.foundation.layout;

import s1.s0;
import x.k;
import x0.g;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class BoxChildDataElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f1127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1128b;

    public BoxChildDataElement(g gVar, boolean z2) {
        this.f1127a = gVar;
        this.f1128b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        BoxChildDataElement boxChildDataElement = obj instanceof BoxChildDataElement ? (BoxChildDataElement) obj : null;
        return boxChildDataElement != null && this.f1127a.equals(boxChildDataElement.f1127a) && this.f1128b == boxChildDataElement.f1128b;
    }

    @Override // s1.s0
    public final n f() {
        k kVar = new k();
        kVar.J = this.f1127a;
        kVar.K = this.f1128b;
        return kVar;
    }

    @Override // s1.s0
    public final int hashCode() {
        return Boolean.hashCode(this.f1128b) + (this.f1127a.hashCode() * 31);
    }

    @Override // s1.s0
    public final void m(n nVar) {
        k kVar = (k) nVar;
        kVar.J = this.f1127a;
        kVar.K = this.f1128b;
    }
}
