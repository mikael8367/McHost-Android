package m2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f28096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f28097b;

    public c(float f10, float f11) {
        this.f28096a = f10;
        this.f28097b = f11;
    }

    @Override // m2.b
    public final float b() {
        return this.f28096a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f28096a, cVar.f28096a) == 0 && Float.compare(this.f28097b, cVar.f28097b) == 0;
    }

    @Override // m2.b
    public final float getFontScale() {
        return this.f28097b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f28097b) + (Float.hashCode(this.f28096a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DensityImpl(density=");
        sb2.append(this.f28096a);
        sb2.append(", fontScale=");
        return l.c.k(sb2, this.f28097b, ')');
    }
}
