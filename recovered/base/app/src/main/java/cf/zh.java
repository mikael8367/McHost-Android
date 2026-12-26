package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class zh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5451c;

    public zh(long j, String str, String str2) {
        this.f5449a = str;
        this.f5450b = j;
        this.f5451c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zh)) {
            return false;
        }
        zh zhVar = (zh) obj;
        return kotlin.jvm.internal.m.a(this.f5449a, zhVar.f5449a) && this.f5450b == zhVar.f5450b && kotlin.jvm.internal.m.a(this.f5451c, zhVar.f5451c);
    }

    public final int hashCode() {
        return this.f5451c.hashCode() + s.f0.g(this.f5449a.hashCode() * 31, this.f5450b, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Part(url=");
        sb2.append(this.f5449a);
        sb2.append(", bytes=");
        sb2.append(this.f5450b);
        sb2.append(", sha256=");
        return l.c.m(sb2, this.f5451c, ')');
    }
}
