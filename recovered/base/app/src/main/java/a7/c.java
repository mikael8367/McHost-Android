package a7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f269a;

    public c(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f269a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return this.f269a.equals(((c) obj).f269a);
    }

    public final int hashCode() {
        return this.f269a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return l.c.n(new StringBuilder("Encoding{name=\""), this.f269a, "\"}");
    }
}
