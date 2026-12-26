package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3468a;

    public d1(int i4) {
        this.f3468a = i4;
    }

    public final int a() {
        return this.f3468a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d1) && this.f3468a == ((d1) obj).f3468a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + com.google.android.recaptcha.internal.a.u(this.f3468a, -1848557977, 31);
    }

    public final String toString() {
        return l.c.f(this.f3468a, ", originalJarsUnchanged=true)", new StringBuilder("Evidence(recipe=reviewed-skeleton-101-server-config-directory, bridgeSha256=ce080e243cf8b518df5892899354096887d74883eb08bade9c6560123c57470a, originalJarCount="));
    }
}
