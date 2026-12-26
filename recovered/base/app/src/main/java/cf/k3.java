package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4117a;

    public k3(int i4) {
        this.f4117a = i4;
    }

    public final int a() {
        return this.f4117a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k3) && this.f4117a == ((k3) obj).f4117a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + com.google.android.recaptcha.internal.a.u(this.f4117a, -1466830095, 31);
    }

    public final String toString() {
        return l.c.f(this.f4117a, ", originalJarsUnchanged=true)", new StringBuilder("Evidence(recipe=reviewed-dh-221-forge-server-listeners, bridgeSha256=7d6d495c901135c5902dab5cd4aeb26b9e1104c8ac4de72ab2d3373c743fcbfd, originalJarCount="));
    }
}
