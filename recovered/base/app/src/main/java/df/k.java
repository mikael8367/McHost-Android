package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f19962a;

    public k(m mVar) {
        this.f19962a = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && kotlin.jvm.internal.m.a(this.f19962a, ((k) obj).f19962a);
    }

    public final int hashCode() {
        return this.f19962a.hashCode();
    }

    public final String toString() {
        return "Success(mapping=" + this.f19962a + ')';
    }
}
