package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class hi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3912a;

    public hi(int i4) {
        this.f3912a = i4;
    }

    public final int a() {
        return this.f3912a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hi) && this.f3912a == ((hi) obj).f3912a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + com.google.android.recaptcha.internal.a.u(this.f3912a, -1594336286, 31);
    }

    public final String toString() {
        return l.c.f(this.f3912a, ", originalJarsUnchanged=true)", new StringBuilder("Evidence(recipe=reviewed-ryo-023-unreachable-client-signatures, bridgeSha256=426c777b6611313e94253c5857fc9c68a105aa6246db2fe558a3dd30f083070f, originalJarCount="));
    }
}
