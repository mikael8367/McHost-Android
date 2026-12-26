package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3967a;

    public i5(int i4) {
        this.f3967a = i4;
    }

    public final int a() {
        return this.f3967a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i5) && this.f3967a == ((i5) obj).f3967a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + com.google.android.recaptcha.internal.a.u(this.f3967a, -956656036, 31);
    }

    public final String toString() {
        return l.c.f(this.f3967a, ", originalJarsUnchanged=true)", new StringBuilder("Evidence(recipe=reviewed-jamlib-107-server-menu-linkage, bridgeSha256=ce81c92df3c695c2ec12da477700acbdd182979171bcdcba760801076738d594, originalJarCount="));
    }
}
