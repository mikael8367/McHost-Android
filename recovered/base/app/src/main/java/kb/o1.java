package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o1 extends s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25769a;

    public o1(String str) {
        this.f25769a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s2)) {
            return false;
        }
        return this.f25769a.equals(((o1) ((s2) obj)).f25769a);
    }

    public final int hashCode() {
        return this.f25769a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return l.c.n(new StringBuilder("User{identifier="), this.f25769a, "}");
    }
}
