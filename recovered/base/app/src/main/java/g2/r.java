package g2;

import cf.l3;
import com.google.android.gms.internal.ads.b2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21867b;

    public r(int i4, int i10) {
        this.f21866a = i4;
        this.f21867b = i10;
    }

    @Override // g2.j
    public final void a(b2 b2Var) {
        boolean z2 = b2Var.f6414d != -1;
        bi.b bVar = (bi.b) b2Var.f6416f;
        if (z2) {
            b2Var.f6414d = -1;
            b2Var.f6415e = -1;
        }
        int iN = l3.n(this.f21866a, 0, bVar.c());
        int iN2 = l3.n(this.f21867b, 0, bVar.c());
        if (iN != iN2) {
            if (iN < iN2) {
                b2Var.e(iN, iN2);
            } else {
                b2Var.e(iN2, iN);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f21866a == rVar.f21866a && this.f21867b == rVar.f21867b;
    }

    public final int hashCode() {
        return (this.f21866a * 31) + this.f21867b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SetComposingRegionCommand(start=");
        sb2.append(this.f21866a);
        sb2.append(", end=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f21867b, ')');
    }
}
