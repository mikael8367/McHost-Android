package t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f32406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f32407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f32408c;

    public k0(float f10, float f11, Object obj) {
        this.f32406a = f10;
        this.f32407b = f11;
        this.f32408c = obj;
    }

    @Override // t.h
    public final e1 a(c1 c1Var) {
        Object obj = this.f32408c;
        return new n6.a(this.f32406a, this.f32407b, obj == null ? null : (n) c1Var.f32354a.invoke(obj));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k0) {
            k0 k0Var = (k0) obj;
            if (k0Var.f32406a == this.f32406a && k0Var.f32407b == this.f32407b && kotlin.jvm.internal.m.a(k0Var.f32408c, this.f32408c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f32408c;
        return Float.hashCode(this.f32407b) + s.f0.d(this.f32406a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    public /* synthetic */ k0(Object obj, int i4) {
        this(1.0f, 1500.0f, (i4 & 4) != 0 ? null : obj);
    }
}
