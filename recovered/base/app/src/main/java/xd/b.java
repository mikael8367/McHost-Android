package xd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35918b;

    public b(int i4, int i10) {
        this.f35917a = i4;
        this.f35918b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f35917a == bVar.f35917a && this.f35918b == bVar.f35918b;
    }

    public final int hashCode() {
        return this.f35917a ^ this.f35918b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f35917a);
        sb2.append("(");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f35918b, ')');
    }
}
