package ng;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f28467a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f28468b;

    static {
        Integer num = gg.a.f22902a;
        f28468b = (num == null || num.intValue() >= 34) ? new og.a() : new b();
    }

    public abstract int a(int i4);

    public float b() {
        return a(24) / 1.6777216E7f;
    }

    public abstract int c();

    public long d() {
        return (((long) c()) << 32) + ((long) c());
    }

    public long e(long j, long j10) {
        long jD;
        long j11;
        long jA;
        int iC;
        if (j10 <= j) {
            throw new IllegalArgumentException(("Random range is empty: [" + Long.valueOf(j) + ", " + Long.valueOf(j10) + ").").toString());
        }
        long j12 = j10 - j;
        if (j12 > 0) {
            if (((-j12) & j12) == j12) {
                int i4 = (int) j12;
                int i10 = (int) (j12 >>> 32);
                if (i4 != 0) {
                    iC = a(31 - Integer.numberOfLeadingZeros(i4));
                } else if (i10 == 1) {
                    iC = c();
                } else {
                    jA = (((long) a(31 - Integer.numberOfLeadingZeros(i10))) << 32) + (((long) c()) & 4294967295L);
                }
                jA = ((long) iC) & 4294967295L;
            } else {
                do {
                    jD = d() >>> 1;
                    j11 = jD % j12;
                } while ((j12 - 1) + (jD - j11) < 0);
                jA = j11;
            }
            return j + jA;
        }
        while (true) {
            long jD2 = d();
            if (j <= jD2 && jD2 < j10) {
                return jD2;
            }
        }
    }
}
