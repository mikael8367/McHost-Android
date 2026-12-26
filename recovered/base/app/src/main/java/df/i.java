package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends a.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f19914e;

    public i(p pVar) {
        this.f19914e = pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && kotlin.jvm.internal.m.a(this.f19914e, ((i) obj).f19914e);
    }

    public final int hashCode() {
        return this.f19914e.hashCode();
    }

    public final String toString() {
        return "Ok(router=" + this.f19914e + ')';
    }
}
