package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5227a;

    public x(int i4) {
        this.f5227a = i4;
    }

    public final int a() {
        return this.f5227a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && this.f5227a == ((x) obj).f5227a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + com.google.android.recaptcha.internal.a.u(this.f5227a, -820205049, 31);
    }

    public final String toString() {
        return l.c.f(this.f5227a, ", originalJarsUnchanged=true)", new StringBuilder("Evidence(recipe=reviewed-calc-server-role-261, bridgeSha256=9e6308d48a359a8b09a784ea17205e95d8315c595f6b73f7cb72ac4b8f97446d, originalJarCount="));
    }
}
