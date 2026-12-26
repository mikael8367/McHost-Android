package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class gj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3825a;

    public gj(int i4) {
        this.f3825a = i4;
    }

    public final int a() {
        return this.f3825a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gj) && this.f3825a == ((gj) obj).f3825a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + com.google.android.recaptcha.internal.a.u(this.f3825a, 1807683742, 31);
    }

    public final String toString() {
        return l.c.f(this.f3825a, ", originalJarsUnchanged=true)", new StringBuilder("Evidence(recipe=reviewed-server-player-selector153, bridgeSha256=0f20fb35a35ff390d8863e2bc4b9903c88135a23417bb8ff67e60a170fb87784, originalJarCount="));
    }
}
