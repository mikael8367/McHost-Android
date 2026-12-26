package x2;

import android.graphics.Insets;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f35313e = new c(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35317d;

    public c(int i4, int i10, int i11, int i12) {
        this.f35314a = i4;
        this.f35315b = i10;
        this.f35316c = i11;
        this.f35317d = i12;
    }

    public static c a(c cVar, c cVar2) {
        return b(Math.max(cVar.f35314a, cVar2.f35314a), Math.max(cVar.f35315b, cVar2.f35315b), Math.max(cVar.f35316c, cVar2.f35316c), Math.max(cVar.f35317d, cVar2.f35317d));
    }

    public static c b(int i4, int i10, int i11, int i12) {
        return (i4 == 0 && i10 == 0 && i11 == 0 && i12 == 0) ? f35313e : new c(i4, i10, i11, i12);
    }

    public static c c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return t2.c.b(this.f35314a, this.f35315b, this.f35316c, this.f35317d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f35317d == cVar.f35317d && this.f35314a == cVar.f35314a && this.f35316c == cVar.f35316c && this.f35315b == cVar.f35315b;
    }

    public final int hashCode() {
        return (((((this.f35314a * 31) + this.f35315b) * 31) + this.f35316c) * 31) + this.f35317d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Insets{left=");
        sb2.append(this.f35314a);
        sb2.append(", top=");
        sb2.append(this.f35315b);
        sb2.append(", right=");
        sb2.append(this.f35316c);
        sb2.append(", bottom=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f35317d, '}');
    }
}
