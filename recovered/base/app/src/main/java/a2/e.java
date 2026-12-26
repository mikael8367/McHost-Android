package a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f72a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f73b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f74c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f75d;

    public e(Object obj, int i4, int i10, String str) {
        this.f72a = obj;
        this.f73b = i4;
        this.f74c = i10;
        this.f75d = str;
        if (i4 > i10) {
            throw new IllegalArgumentException("Reversed range is not supported");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.m.a(this.f72a, eVar.f72a) && this.f73b == eVar.f73b && this.f74c == eVar.f74c && kotlin.jvm.internal.m.a(this.f75d, eVar.f75d);
    }

    public final int hashCode() {
        Object obj = this.f72a;
        return this.f75d.hashCode() + com.google.android.recaptcha.internal.a.u(this.f74c, com.google.android.recaptcha.internal.a.u(this.f73b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Range(item=");
        sb2.append(this.f72a);
        sb2.append(", start=");
        sb2.append(this.f73b);
        sb2.append(", end=");
        sb2.append(this.f74c);
        sb2.append(", tag=");
        return l.c.m(sb2, this.f75d, ')');
    }

    public e(Object obj, int i4, int i10) {
        this(obj, i4, i10, "");
    }
}
