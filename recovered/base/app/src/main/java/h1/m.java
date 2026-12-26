package h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23030c;

    public m(float f10) {
        super(3);
        this.f23030c = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && Float.compare(this.f23030c, ((m) obj).f23030c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23030c);
    }

    public final String toString() {
        return l.c.k(new StringBuilder("HorizontalTo(x="), this.f23030c, ')');
    }
}
