package g2;

import com.google.android.gms.internal.ads.b2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21851b;

    public h(int i4, int i10) {
        this.f21850a = i4;
        this.f21851b = i10;
        if (i4 < 0 || i10 < 0) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.i(i4, i10, "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were ", " and ", " respectively.").toString());
        }
    }

    @Override // g2.j
    public final void a(b2 b2Var) {
        int i4 = b2Var.f6413c;
        bi.b bVar = (bi.b) b2Var.f6416f;
        int i10 = this.f21851b;
        int iC = i4 + i10;
        if (((i4 ^ iC) & (i10 ^ iC)) < 0) {
            iC = bVar.c();
        }
        b2Var.a(b2Var.f6413c, Math.min(iC, bVar.c()));
        int i11 = b2Var.f6412b;
        int i12 = this.f21850a;
        int i13 = i11 - i12;
        if (((i11 ^ i13) & (i12 ^ i11)) < 0) {
            i13 = 0;
        }
        b2Var.a(Math.max(0, i13), b2Var.f6412b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f21850a == hVar.f21850a && this.f21851b == hVar.f21851b;
    }

    public final int hashCode() {
        return (this.f21850a * 31) + this.f21851b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeleteSurroundingTextCommand(lengthBeforeCursor=");
        sb2.append(this.f21850a);
        sb2.append(", lengthAfterCursor=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f21851b, ')');
    }
}
