package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19939a;

    public j(String reason) {
        kotlin.jvm.internal.m.f(reason, "reason");
        this.f19939a = reason;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && kotlin.jvm.internal.m.a(this.f19939a, ((j) obj).f19939a);
    }

    public final int hashCode() {
        return this.f19939a.hashCode();
    }

    public final String toString() {
        return l.c.m(new StringBuilder("Failure(reason="), this.f19939a, ')');
    }
}
