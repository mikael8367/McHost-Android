package m2;

import cf.g1;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f28098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f28099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n2.a f28100c;

    public d(float f10, float f11, n2.a aVar) {
        this.f28098a = f10;
        this.f28099b = f11;
        this.f28100c = aVar;
    }

    @Override // m2.b
    public final float b() {
        return this.f28098a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f28098a, dVar.f28098a) == 0 && Float.compare(this.f28099b, dVar.f28099b) == 0 && kotlin.jvm.internal.m.a(this.f28100c, dVar.f28100c);
    }

    @Override // m2.b
    public final float getFontScale() {
        return this.f28099b;
    }

    public final int hashCode() {
        return this.f28100c.hashCode() + f0.d(this.f28099b, Float.hashCode(this.f28098a) * 31, 31);
    }

    @Override // m2.b
    public final long n(float f10) {
        return g1.m(this.f28100c.a(f10), 4294967296L);
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.f28098a + ", fontScale=" + this.f28099b + ", converter=" + this.f28100c + ')';
    }

    @Override // m2.b
    public final float w(long j) {
        if (o.a(n.b(j), 4294967296L)) {
            return this.f28100c.b(n.c(j));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }
}
