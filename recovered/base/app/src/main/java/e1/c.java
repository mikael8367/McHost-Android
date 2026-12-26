package e1;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f20439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20440c;

    public c(String str, long j, int i4) {
        this.f20438a = str;
        this.f20439b = j;
        this.f20440c = i4;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i4 < -1 || i4 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    public abstract float a(int i4);

    public abstract float b(int i4);

    public boolean c() {
        return false;
    }

    public abstract long d(float f10, float f11, float f12);

    public abstract float e(float f10, float f11, float f12);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f20440c == cVar.f20440c && kotlin.jvm.internal.m.a(this.f20438a, cVar.f20438a)) {
            return b.a(this.f20439b, cVar.f20439b);
        }
        return false;
    }

    public abstract long f(float f10, float f11, float f12, float f13, c cVar);

    public int hashCode() {
        int iHashCode = this.f20438a.hashCode() * 31;
        int i4 = b.f20437e;
        return f0.g(iHashCode, this.f20439b, 31) + this.f20440c;
    }

    public final String toString() {
        return this.f20438a + " (id=" + this.f20440c + ", model=" + ((Object) b.b(this.f20439b)) + ')';
    }
}
