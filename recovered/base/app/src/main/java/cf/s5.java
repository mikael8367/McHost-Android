package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4814a;

    public s5(int i4) {
        this.f4814a = i4;
    }

    public final int a() {
        return this.f4814a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s5) && this.f4814a == ((s5) obj).f4814a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + com.google.android.recaptcha.internal.a.u(this.f4814a, -981064677, 31);
    }

    public final String toString() {
        return l.c.f(this.f4814a, ", originalJarsUnchanged=true)", new StringBuilder("Evidence(recipe=reviewed-mana-103-optional-provider-presence, bridgeSha256=ccd7347003a958d6664cc9eada1dbf631be42c736bd47e2a051840b6990d13b3, originalJarCount="));
    }
}
