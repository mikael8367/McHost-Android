package g2;

import com.google.android.gms.internal.ads.b2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21853b;

    public i(int i4, int i10) {
        this.f21852a = i4;
        this.f21853b = i10;
        if (i4 < 0 || i10 < 0) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.i(i4, i10, "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were ", " and ", " respectively.").toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    @Override // g2.j
    public final void a(b2 b2Var) {
        int i4 = 0;
        for (int i10 = 0; i10 < this.f21852a; i10++) {
            int i11 = i4 + 1;
            int i12 = b2Var.f6412b;
            if (i12 > i11) {
                char cB = b2Var.b((i12 - i11) - 1);
                char cB2 = b2Var.b(b2Var.f6412b - i11);
                if (Character.isHighSurrogate(cB) && Character.isLowSurrogate(cB2)) {
                    i4 += 2;
                } else {
                    i4 = i11;
                }
            } else {
                i4 = i11;
            }
            if (i4 == b2Var.f6412b) {
                break;
            }
        }
        int i13 = 0;
        for (int i14 = 0; i14 < this.f21853b; i14++) {
            int i15 = i13 + 1;
            int i16 = b2Var.f6413c;
            bi.b bVar = (bi.b) b2Var.f6416f;
            if (i16 + i15 < bVar.c()) {
                char cB3 = b2Var.b((b2Var.f6413c + i15) - 1);
                char cB4 = b2Var.b(b2Var.f6413c + i15);
                if (Character.isHighSurrogate(cB3) && Character.isLowSurrogate(cB4)) {
                    i13 += 2;
                } else {
                    i13 = i15;
                }
            } else {
                i13 = i15;
            }
            if (b2Var.f6413c + i13 == bVar.c()) {
                break;
            }
        }
        int i17 = b2Var.f6413c;
        b2Var.a(i17, i13 + i17);
        int i18 = b2Var.f6412b;
        b2Var.a(i18 - i4, i18);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f21852a == iVar.f21852a && this.f21853b == iVar.f21853b;
    }

    public final int hashCode() {
        return (this.f21852a * 31) + this.f21853b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb2.append(this.f21852a);
        sb2.append(", lengthAfterCursor=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f21853b, ')');
    }
}
