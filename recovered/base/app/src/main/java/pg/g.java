package pg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f29954d = new g(1, 0, 1);

    @Override // pg.e
    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        if (isEmpty() && ((g) obj).isEmpty()) {
            return true;
        }
        g gVar = (g) obj;
        return this.f29947a == gVar.f29947a && this.f29948b == gVar.f29948b;
    }

    @Override // pg.e
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f29947a * 31) + this.f29948b;
    }

    @Override // pg.e
    public final boolean isEmpty() {
        return this.f29947a > this.f29948b;
    }

    @Override // pg.e
    public final String toString() {
        return this.f29947a + ".." + this.f29948b;
    }
}
