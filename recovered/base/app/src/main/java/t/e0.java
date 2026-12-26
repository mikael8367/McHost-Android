package t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Float f32370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f32371b;

    public e0(Float f10, t tVar) {
        this.f32370a = f10;
        this.f32371b = tVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return e0Var.f32370a.equals(this.f32370a) && kotlin.jvm.internal.m.a(e0Var.f32371b, this.f32371b);
    }

    public final int hashCode() {
        return this.f32371b.hashCode() + (this.f32370a.hashCode() * 31);
    }
}
