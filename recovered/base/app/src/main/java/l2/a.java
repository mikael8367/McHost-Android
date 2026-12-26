package l2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f26499a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return Float.compare(this.f26499a, ((a) obj).f26499a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f26499a);
    }

    public final String toString() {
        return "BaselineShift(multiplier=" + this.f26499a + ')';
    }
}
