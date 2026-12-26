package x0;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f35290a;

    public d(float f10) {
        this.f35290a = f10;
    }

    @Override // x0.c
    public final int a(int i4, int i10, m2.l lVar) {
        return f0.c(1, this.f35290a, (i10 - i4) / 2.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Float.compare(this.f35290a, ((d) obj).f35290a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f35290a);
    }

    public final String toString() {
        return l.c.k(new StringBuilder("Horizontal(bias="), this.f35290a, ')');
    }
}
