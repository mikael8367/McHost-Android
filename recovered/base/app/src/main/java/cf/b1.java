package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3268a;

    public b1(int i4) {
        this.f3268a = i4;
    }

    public final int a() {
        return this.f3268a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b1) && this.f3268a == ((b1) obj).f3268a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + com.google.android.recaptcha.internal.a.u(this.f3268a, -1869121762, 31);
    }

    public final String toString() {
        return l.c.f(this.f3268a, ", originalJarsUnchanged=true)", new StringBuilder("Evidence(recipe=reviewed-completeconfig-250-server-checkbox-field, bridgeSha256=48f8f909302b55998dd8086391163a24fe2e54ac20c9409f47b28d6d6b770ac8, originalJarCount="));
    }
}
