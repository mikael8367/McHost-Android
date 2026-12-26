package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3557a;

    public e0(int i4) {
        this.f3557a = i4;
    }

    public final int a() {
        return this.f3557a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e0) && this.f3557a == ((e0) obj).f3557a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + com.google.android.recaptcha.internal.a.u(this.f3557a, 169704127, 31);
    }

    public final String toString() {
        return l.c.f(this.f3557a, ", originalJarsUnchanged=true)", new StringBuilder("Evidence(recipe=reviewed-cbc-510-server-visual-linkage, bridgeSha256=5cdcab040c361b2b444b791c1b65b1ee1c384b8c13b670a6a5406787ca1f8aab, originalJarCount="));
    }
}
