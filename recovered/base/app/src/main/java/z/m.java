package z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36844b;

    public m(int i4, int i10) {
        this.f36843a = i4;
        this.f36844b = i10;
        if (i4 < 0) {
            throw new IllegalArgumentException("negative start index");
        }
        if (i10 < i4) {
            throw new IllegalArgumentException("end index greater than start");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f36843a == mVar.f36843a && this.f36844b == mVar.f36844b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f36844b) + (Integer.hashCode(this.f36843a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Interval(start=");
        sb2.append(this.f36843a);
        sb2.append(", end=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f36844b, ')');
    }
}
