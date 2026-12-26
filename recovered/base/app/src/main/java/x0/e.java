package x0;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f35291a;

    public e(float f10) {
        this.f35291a = f10;
    }

    @Override // x0.c
    public final int a(int i4, int i10, m2.l lVar) {
        float f10 = (i10 - i4) / 2.0f;
        m2.l lVar2 = m2.l.f28118a;
        float f11 = this.f35291a;
        if (lVar != lVar2) {
            f11 *= -1;
        }
        return f0.c(1, f11, f10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Float.compare(this.f35291a, ((e) obj).f35291a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f35291a);
    }

    public final String toString() {
        return l.c.k(new StringBuilder("Horizontal(bias="), this.f35291a, ')');
    }
}
