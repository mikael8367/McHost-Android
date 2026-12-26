package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w5 f24655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ug.m f24656b;

    public v5(w5 w5Var, ug.m mVar) {
        this.f24655a = w5Var;
        this.f24656b = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v5.class != obj.getClass()) {
            return false;
        }
        v5 v5Var = (v5) obj;
        return kotlin.jvm.internal.m.a(this.f24655a, v5Var.f24655a) && this.f24656b.equals(v5Var.f24656b);
    }

    public final int hashCode() {
        return this.f24656b.hashCode() + (this.f24655a.hashCode() * 31);
    }
}
