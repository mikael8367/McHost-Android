package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class mj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4355a;

    public mj(int i4) {
        this.f4355a = i4;
    }

    public final int a() {
        return this.f4355a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mj) && this.f4355a == ((mj) obj).f4355a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + com.google.android.recaptcha.internal.a.u(this.f4355a, -1822852056, 31);
    }

    public final String toString() {
        return l.c.f(this.f4355a, ", originalJarsUnchanged=true)", new StringBuilder("Evidence(recipe=reviewed-skeletal-133-server-render-role, bridgeSha256=15c346895352b5a7670954f1f6cd3287dff1662ce50c7c1be40adda9b5742dfe, originalJarCount="));
    }
}
