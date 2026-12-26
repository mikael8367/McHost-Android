package h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f23060d;

    public v(float f10, float f11) {
        super(3);
        this.f23059c = f10;
        this.f23060d = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Float.compare(this.f23059c, vVar.f23059c) == 0 && Float.compare(this.f23060d, vVar.f23060d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23060d) + (Float.hashCode(this.f23059c) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelativeLineTo(dx=");
        sb2.append(this.f23059c);
        sb2.append(", dy=");
        return l.c.k(sb2, this.f23060d, ')');
    }
}
