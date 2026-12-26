package m2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28116d;

    public j(int i4, int i10, int i11, int i12) {
        this.f28113a = i4;
        this.f28114b = i10;
        this.f28115c = i11;
        this.f28116d = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f28113a == jVar.f28113a && this.f28114b == jVar.f28114b && this.f28115c == jVar.f28115c && this.f28116d == jVar.f28116d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f28116d) + com.google.android.recaptcha.internal.a.u(this.f28115c, com.google.android.recaptcha.internal.a.u(this.f28114b, Integer.hashCode(this.f28113a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IntRect.fromLTRB(");
        sb2.append(this.f28113a);
        sb2.append(", ");
        sb2.append(this.f28114b);
        sb2.append(", ");
        sb2.append(this.f28115c);
        sb2.append(", ");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f28116d, ')');
    }
}
