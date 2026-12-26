package g2;

import cf.l3;
import com.google.android.gms.internal.ads.b2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21871b;

    public t(int i4, int i10) {
        this.f21870a = i4;
        this.f21871b = i10;
    }

    @Override // g2.j
    public final void a(b2 b2Var) {
        int iN = l3.n(this.f21870a, 0, ((bi.b) b2Var.f6416f).c());
        int iN2 = l3.n(this.f21871b, 0, ((bi.b) b2Var.f6416f).c());
        if (iN < iN2) {
            b2Var.f(iN, iN2);
        } else {
            b2Var.f(iN2, iN);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f21870a == tVar.f21870a && this.f21871b == tVar.f21871b;
    }

    public final int hashCode() {
        return (this.f21870a * 31) + this.f21871b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SetSelectionCommand(start=");
        sb2.append(this.f21870a);
        sb2.append(", end=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f21871b, ')');
    }
}
