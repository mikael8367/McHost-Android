package wg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f35107a;

    public m(Throwable th2) {
        this.f35107a = th2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            return kotlin.jvm.internal.m.a(this.f35107a, ((m) obj).f35107a);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th2 = this.f35107a;
        if (th2 != null) {
            return th2.hashCode();
        }
        return 0;
    }

    @Override // wg.n
    public final String toString() {
        return "Closed(" + this.f35107a + ')';
    }
}
