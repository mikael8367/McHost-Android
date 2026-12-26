package a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f64a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f65b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f66c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f67d;

    public c(Object obj, int i4, int i10, String str) {
        this.f64a = obj;
        this.f65b = i4;
        this.f66c = i10;
        this.f67d = str;
    }

    public final e a(int i4) {
        int i10 = this.f66c;
        if (i10 != Integer.MIN_VALUE) {
            i4 = i10;
        }
        if (i4 == Integer.MIN_VALUE) {
            throw new IllegalStateException("Item.end should be set first");
        }
        return new e(this.f64a, this.f65b, i4, this.f67d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.m.a(this.f64a, cVar.f64a) && this.f65b == cVar.f65b && this.f66c == cVar.f66c && kotlin.jvm.internal.m.a(this.f67d, cVar.f67d);
    }

    public final int hashCode() {
        Object obj = this.f64a;
        return this.f67d.hashCode() + com.google.android.recaptcha.internal.a.u(this.f66c, com.google.android.recaptcha.internal.a.u(this.f65b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MutableRange(item=");
        sb2.append(this.f64a);
        sb2.append(", start=");
        sb2.append(this.f65b);
        sb2.append(", end=");
        sb2.append(this.f66c);
        sb2.append(", tag=");
        return l.c.m(sb2, this.f67d, ')');
    }

    public /* synthetic */ c(Object obj, int i4, int i10) {
        this(obj, i4, i10, "");
    }
}
