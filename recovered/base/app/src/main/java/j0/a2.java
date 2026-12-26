package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f23914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t0.a f23915b;

    public a2(v5 v5Var, t0.a aVar) {
        this.f23914a = v5Var;
        this.f23915b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a2)) {
            return false;
        }
        a2 a2Var = (a2) obj;
        return kotlin.jvm.internal.m.a(this.f23914a, a2Var.f23914a) && this.f23915b.equals(a2Var.f23915b);
    }

    public final int hashCode() {
        Object obj = this.f23914a;
        return this.f23915b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "FadeInFadeOutAnimationItem(key=" + this.f23914a + ", transition=" + this.f23915b + ')';
    }
}
