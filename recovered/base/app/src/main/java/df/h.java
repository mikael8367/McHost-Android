package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends a.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f19894e;

    public h(String reason) {
        kotlin.jvm.internal.m.f(reason, "reason");
        this.f19894e = reason;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && kotlin.jvm.internal.m.a(this.f19894e, ((h) obj).f19894e);
    }

    public final int hashCode() {
        return this.f19894e.hashCode();
    }

    public final String toString() {
        return l.c.m(new StringBuilder("Fail(reason="), this.f19894e, ')');
    }
}
