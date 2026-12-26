package m2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m implements n2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f28121a;

    public m(float f10) {
        this.f28121a = f10;
    }

    @Override // n2.a
    public final float a(float f10) {
        return f10 / this.f28121a;
    }

    @Override // n2.a
    public final float b(float f10) {
        return f10 * this.f28121a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && Float.compare(this.f28121a, ((m) obj).f28121a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f28121a);
    }

    public final String toString() {
        return l.c.k(new StringBuilder("LinearFontScaleConverter(fontScale="), this.f28121a, ')');
    }
}
