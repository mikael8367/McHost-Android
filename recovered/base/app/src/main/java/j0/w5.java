package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24693b;

    public w5(String str, int i4) {
        this.f24692a = str;
        this.f24693b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w5.class != obj.getClass()) {
            return false;
        }
        w5 w5Var = (w5) obj;
        return this.f24692a.equals(w5Var.f24692a) && this.f24693b == w5Var.f24693b;
    }

    public final int hashCode() {
        return t.f.d(this.f24693b) + s.f0.f(this.f24692a.hashCode() * 961, 31, false);
    }
}
