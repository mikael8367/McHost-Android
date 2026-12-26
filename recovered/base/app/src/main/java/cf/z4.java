package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class z4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5412a;

    public z4(int i4) {
        this.f5412a = i4;
    }

    public final int a() {
        return this.f5412a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z4) && this.f5412a == ((z4) obj).f5412a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + com.google.android.recaptcha.internal.a.u(this.f5412a, 621023471, 31);
    }

    public final String toString() {
        return l.c.f(this.f5412a, ", originalJarsUnchanged=true)", new StringBuilder("Evidence(recipe=reviewed-forge-lan-176-client-method-linkage, bridgeSha256=2a62a4e04ec2fce6e8627cb6e5324fcae97cd157c060b5273299ef83ffc32e8f, originalJarCount="));
    }
}
