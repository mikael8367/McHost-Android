package h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f23072d;

    public z(float f10, float f11) {
        super(1);
        this.f23071c = f10;
        this.f23072d = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Float.compare(this.f23071c, zVar.f23071c) == 0 && Float.compare(this.f23072d, zVar.f23072d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23072d) + (Float.hashCode(this.f23071c) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelativeReflectiveQuadTo(dx=");
        sb2.append(this.f23071c);
        sb2.append(", dy=");
        return l.c.k(sb2, this.f23072d, ')');
    }
}
