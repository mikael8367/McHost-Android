package af;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d1.f f908c;

    public w3(int i4, int i10, d1.f fVar) {
        this.f906a = i4;
        this.f907b = i10;
        this.f908c = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w3)) {
            return false;
        }
        w3 w3Var = (w3) obj;
        return this.f906a == w3Var.f906a && this.f907b == w3Var.f907b && kotlin.jvm.internal.m.a(this.f908c, w3Var.f908c);
    }

    public final int hashCode() {
        return this.f908c.hashCode() + com.google.android.recaptcha.internal.a.u(this.f907b, Integer.hashCode(this.f906a) * 31, 31);
    }

    public final String toString() {
        return "VisibleMapTile(x=" + this.f906a + ", z=" + this.f907b + ", image=" + this.f908c + ')';
    }
}
