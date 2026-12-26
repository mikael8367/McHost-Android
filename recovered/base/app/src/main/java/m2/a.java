package m2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f28092b = {18, 20, 17, 15};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f28093c = {65535, 262143, 32767, 8191};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f28094d = {32767, 8191, 65535, 262143};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f28095a;

    public /* synthetic */ a(long j) {
        this.f28095a = j;
    }

    public static long a(long j, int i4, int i10, int i11, int i12, int i13) {
        if ((i13 & 1) != 0) {
            i4 = j(j);
        }
        if ((i13 & 2) != 0) {
            i10 = h(j);
        }
        if ((i13 & 4) != 0) {
            i11 = i(j);
        }
        if ((i13 & 8) != 0) {
            i12 = g(j);
        }
        if (i11 < 0 || i4 < 0) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.i(i11, i4, "minHeight(", ") and minWidth(", ") must be >= 0").toString());
        }
        if (i10 < i4 && i10 != Integer.MAX_VALUE) {
            throw new IllegalArgumentException(("maxWidth(" + i10 + ") must be >= minWidth(" + i4 + ')').toString());
        }
        if (i12 >= i11 || i12 == Integer.MAX_VALUE) {
            return kj.d.f(i4, i10, i11, i12);
        }
        throw new IllegalArgumentException(("maxHeight(" + i12 + ") must be >= minHeight(" + i11 + ')').toString());
    }

    public static final boolean b(long j, long j10) {
        return j == j10;
    }

    public static final boolean c(long j) {
        int i4 = (int) (3 & j);
        return (((int) (j >> (f28092b[i4] + 31))) & f28094d[i4]) != 0;
    }

    public static final boolean d(long j) {
        return (((int) (j >> 33)) & f28093c[(int) (3 & j)]) != 0;
    }

    public static final boolean e(long j) {
        return g(j) == i(j);
    }

    public static final boolean f(long j) {
        return h(j) == j(j);
    }

    public static final int g(long j) {
        int i4 = (int) (3 & j);
        int i10 = ((int) (j >> (f28092b[i4] + 31))) & f28094d[i4];
        if (i10 == 0) {
            return Integer.MAX_VALUE;
        }
        return i10 - 1;
    }

    public static final int h(long j) {
        int i4 = ((int) (j >> 33)) & f28093c[(int) (3 & j)];
        if (i4 == 0) {
            return Integer.MAX_VALUE;
        }
        return i4 - 1;
    }

    public static final int i(long j) {
        int i4 = (int) (3 & j);
        return ((int) (j >> f28092b[i4])) & f28094d[i4];
    }

    public static final int j(long j) {
        return ((int) (j >> 2)) & f28093c[(int) (3 & j)];
    }

    public static String k(long j) {
        int iH = h(j);
        String strValueOf = iH == Integer.MAX_VALUE ? "Infinity" : String.valueOf(iH);
        int iG = g(j);
        String strValueOf2 = iG != Integer.MAX_VALUE ? String.valueOf(iG) : "Infinity";
        StringBuilder sb2 = new StringBuilder("Constraints(minWidth = ");
        sb2.append(j(j));
        sb2.append(", maxWidth = ");
        sb2.append(strValueOf);
        sb2.append(", minHeight = ");
        sb2.append(i(j));
        sb2.append(", maxHeight = ");
        return l.c.m(sb2, strValueOf2, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f28095a == ((a) obj).f28095a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f28095a);
    }

    public final String toString() {
        return k(this.f28095a);
    }
}
