package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h1 extends m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25662a;

    public h1(String str) {
        this.f25662a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m2)) {
            return false;
        }
        return this.f25662a.equals(((h1) ((m2) obj)).f25662a);
    }

    public final int hashCode() {
        return this.f25662a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return l.c.n(new StringBuilder("Log{content="), this.f25662a, "}");
    }
}
