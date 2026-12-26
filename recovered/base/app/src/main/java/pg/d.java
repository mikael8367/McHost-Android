package pg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f29945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f29946b;

    public d(float f10, float f11) {
        this.f29945a = f10;
        this.f29946b = f11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean b(Comparable comparable, Comparable comparable2) {
        return ((Number) comparable).floatValue() <= ((Number) comparable2).floatValue();
    }

    public final boolean a() {
        return this.f29945a > this.f29946b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        if (a() && ((d) obj).a()) {
            return true;
        }
        d dVar = (d) obj;
        return this.f29945a == dVar.f29945a && this.f29946b == dVar.f29946b;
    }

    public final int hashCode() {
        if (a()) {
            return -1;
        }
        return Float.hashCode(this.f29946b) + (Float.hashCode(this.f29945a) * 31);
    }

    public final String toString() {
        return this.f29945a + ".." + this.f29946b;
    }
}
