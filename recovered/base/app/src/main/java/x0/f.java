package x0;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f35292a;

    public f(float f10) {
        this.f35292a = f10;
    }

    public final int a(int i4, int i10) {
        return f0.c(1, this.f35292a, (i10 - i4) / 2.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Float.compare(this.f35292a, ((f) obj).f35292a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f35292a);
    }

    public final String toString() {
        return l.c.k(new StringBuilder("Vertical(bias="), this.f35292a, ')');
    }
}
