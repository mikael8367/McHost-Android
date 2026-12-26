package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u0 implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f35252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f35253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f35254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f35255d;

    public u0(float f10, float f11, float f12, float f13) {
        this.f35252a = f10;
        this.f35253b = f11;
        this.f35254c = f12;
        this.f35255d = f13;
    }

    @Override // x.t0
    public final float a() {
        return this.f35255d;
    }

    @Override // x.t0
    public final float b(m2.l lVar) {
        return lVar == m2.l.f28118a ? this.f35252a : this.f35254c;
    }

    @Override // x.t0
    public final float c(m2.l lVar) {
        return lVar == m2.l.f28118a ? this.f35254c : this.f35252a;
    }

    @Override // x.t0
    public final float d() {
        return this.f35253b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return m2.e.a(this.f35252a, u0Var.f35252a) && m2.e.a(this.f35253b, u0Var.f35253b) && m2.e.a(this.f35254c, u0Var.f35254c) && m2.e.a(this.f35255d, u0Var.f35255d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f35255d) + s.f0.d(this.f35254c, s.f0.d(this.f35253b, Float.hashCode(this.f35252a) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) m2.e.b(this.f35252a)) + ", top=" + ((Object) m2.e.b(this.f35253b)) + ", end=" + ((Object) m2.e.b(this.f35254c)) + ", bottom=" + ((Object) m2.e.b(this.f35255d)) + ')';
    }
}
