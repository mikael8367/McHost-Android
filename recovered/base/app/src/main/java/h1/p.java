package h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f23036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f23037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f23038f;

    public p(float f10, float f11, float f12, float f13) {
        super(1);
        this.f23035c = f10;
        this.f23036d = f11;
        this.f23037e = f12;
        this.f23038f = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Float.compare(this.f23035c, pVar.f23035c) == 0 && Float.compare(this.f23036d, pVar.f23036d) == 0 && Float.compare(this.f23037e, pVar.f23037e) == 0 && Float.compare(this.f23038f, pVar.f23038f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23038f) + s.f0.d(this.f23037e, s.f0.d(this.f23036d, Float.hashCode(this.f23035c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("QuadTo(x1=");
        sb2.append(this.f23035c);
        sb2.append(", y1=");
        sb2.append(this.f23036d);
        sb2.append(", x2=");
        sb2.append(this.f23037e);
        sb2.append(", y2=");
        return l.c.k(sb2, this.f23038f, ')');
    }
}
