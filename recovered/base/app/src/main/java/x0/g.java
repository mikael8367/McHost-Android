package x0;

import af.x2;
import cf.c1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f35293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f35294b;

    public g(float f10, float f11) {
        this.f35293a = f10;
        this.f35294b = f11;
    }

    public final long a(long j, long j10, m2.l lVar) {
        float f10 = (((int) (j10 >> 32)) - ((int) (j >> 32))) / 2.0f;
        float f11 = (((int) (j10 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
        m2.l lVar2 = m2.l.f28118a;
        float f12 = this.f35293a;
        if (lVar != lVar2) {
            f12 *= -1;
        }
        float f13 = 1;
        return c1.a(x2.q((f12 + f13) * f10), x2.q((f13 + this.f35294b) * f11));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Float.compare(this.f35293a, gVar.f35293a) == 0 && Float.compare(this.f35294b, gVar.f35294b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f35294b) + (Float.hashCode(this.f35293a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BiasAlignment(horizontalBias=");
        sb2.append(this.f35293a);
        sb2.append(", verticalBias=");
        return l.c.k(sb2, this.f35294b, ')');
    }
}
