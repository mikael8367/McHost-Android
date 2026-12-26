package t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v0 implements u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f32465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32466b;

    public v0(Object obj, Object obj2) {
        this.f32465a = obj;
        this.f32466b = obj2;
    }

    @Override // t.u0
    public final Object a() {
        return this.f32465a;
    }

    @Override // t.u0
    public final Object c() {
        return this.f32466b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return kotlin.jvm.internal.m.a(this.f32465a, u0Var.a()) && kotlin.jvm.internal.m.a(this.f32466b, u0Var.c());
    }

    public final int hashCode() {
        Object obj = this.f32465a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f32466b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }
}
