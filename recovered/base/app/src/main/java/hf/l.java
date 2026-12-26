package hf;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23424b;

    public l(int i4, long j) {
        this.f23423a = i4;
        this.f23424b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f23423a == lVar.f23423a && this.f23424b == lVar.f23424b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f23424b) + (Integer.hashCode(this.f23423a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Asked(count=");
        sb2.append(this.f23423a);
        sb2.append(", lastAt=");
        return f0.p(sb2, this.f23424b, ')');
    }
}
