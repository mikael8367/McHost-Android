package f2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f21540a;

    public e(x xVar) {
        this.f21540a = xVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && kotlin.jvm.internal.m.a(this.f21540a, ((e) obj).f21540a);
    }

    public final int hashCode() {
        return this.f21540a.hashCode() * 31;
    }

    public final String toString() {
        return "Key(font=" + this.f21540a + ", loaderKey=null)";
    }
}
