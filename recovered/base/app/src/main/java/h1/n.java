package h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f23032d;

    public n(float f10, float f11) {
        super(3);
        this.f23031c = f10;
        this.f23032d = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Float.compare(this.f23031c, nVar.f23031c) == 0 && Float.compare(this.f23032d, nVar.f23032d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23032d) + (Float.hashCode(this.f23031c) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LineTo(x=");
        sb2.append(this.f23031c);
        sb2.append(", y=");
        return l.c.k(sb2, this.f23032d, ')');
    }
}
