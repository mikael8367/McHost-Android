package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5159a;

    public w5(int i4) {
        this.f5159a = i4;
    }

    public final int a() {
        return this.f5159a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w5) && this.f5159a == ((w5) obj).f5159a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + com.google.android.recaptcha.internal.a.u(this.f5159a, 75615789, 31);
    }

    public final String toString() {
        return l.c.f(this.f5159a, ", originalJarsUnchanged=true)", new StringBuilder("Evidence(recipe=reviewed-minemenu-1123-client-key-reflection, bridgeSha256=aff86eb8c1945703a218303559f22df6f8bfda941ce5e0c4f4b25612bcaef72d, originalJarCount="));
    }
}
