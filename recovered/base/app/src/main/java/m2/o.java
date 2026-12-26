package m2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f28125a;

    public static final boolean a(long j, long j10) {
        return j == j10;
    }

    public static String b(long j) {
        if (a(j, 0L)) {
            return "Unspecified";
        }
        if (a(j, 4294967296L)) {
            return "Sp";
        }
        return a(j, 8589934592L) ? "Em" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f28125a == ((o) obj).f28125a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f28125a);
    }

    public final String toString() {
        return b(this.f28125a);
    }
}
