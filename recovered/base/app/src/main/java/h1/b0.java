package h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f22914c;

    public b0(float f10) {
        super(3);
        this.f22914c = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b0) && Float.compare(this.f22914c, ((b0) obj).f22914c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f22914c);
    }

    public final String toString() {
        return l.c.k(new StringBuilder("VerticalTo(y="), this.f22914c, ')');
    }
}
