package q6;

import cf.t5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends t5 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f30352h;

    public a(int i4) {
        this.f30352h = i4;
        if (i4 <= 0) {
            throw new IllegalArgumentException("px must be > 0.");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f30352h == ((a) obj).f30352h;
        }
        return false;
    }

    public final int hashCode() {
        return this.f30352h;
    }

    public final String toString() {
        return String.valueOf(this.f30352h);
    }
}
