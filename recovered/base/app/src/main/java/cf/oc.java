package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class oc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4512a;

    public oc(int i4) {
        this.f4512a = i4;
    }

    public final int a() {
        return this.f4512a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof oc) && this.f4512a == ((oc) obj).f4512a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + com.google.android.recaptcha.internal.a.u(this.f4512a, -1539675240, 31);
    }

    public final String toString() {
        return l.c.f(this.f4512a, ", originalJarsUnchanged=true)", new StringBuilder("Evidence(recipe=reviewed-original-armor-name-contract, bridgeSha256=2801cf034884046d501f490d891e692032ee910324950df373ef749c78019ecb, originalJarCount="));
    }
}
