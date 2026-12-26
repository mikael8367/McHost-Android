package b2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1864c;

    public g(int i4, int i10, boolean z2) {
        this.f1862a = i4;
        this.f1863b = i10;
        this.f1864c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f1862a == gVar.f1862a && this.f1863b == gVar.f1863b && this.f1864c == gVar.f1864c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f1864c) + com.google.android.recaptcha.internal.a.u(this.f1863b, Integer.hashCode(this.f1862a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BidiRun(start=");
        sb2.append(this.f1862a);
        sb2.append(", end=");
        sb2.append(this.f1863b);
        sb2.append(", isRtl=");
        return l.c.o(sb2, this.f1864c, ')');
    }
}
