package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4308a;

    public m5(int i4) {
        this.f4308a = i4;
    }

    public final int a() {
        return this.f4308a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m5) && this.f4308a == ((m5) obj).f4308a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + com.google.android.recaptcha.internal.a.u(this.f4308a, 1568123426, 31);
    }

    public final String toString() {
        return l.c.f(this.f4308a, ", originalJarsUnchanged=true)", new StringBuilder("Evidence(recipe=reviewed-lan-176-client-method-linkage, bridgeSha256=6a928b49f58b434b69f01806260fa5a4579685310bc0280e9f6bd2f0292deeaa, originalJarCount="));
    }
}
