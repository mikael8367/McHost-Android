package e1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f20433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f20434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f20435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f20436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f20437e = 0;

    static {
        long j = 3;
        long j10 = j << 32;
        f20433a = (((long) 0) & 4294967295L) | j10;
        f20434b = (((long) 1) & 4294967295L) | j10;
        f20435c = j10 | (((long) 2) & 4294967295L);
        f20436d = (j & 4294967295L) | (((long) 4) << 32);
    }

    public static final boolean a(long j, long j10) {
        return j == j10;
    }

    public static String b(long j) {
        if (a(j, f20433a)) {
            return "Rgb";
        }
        if (a(j, f20434b)) {
            return "Xyz";
        }
        if (a(j, f20435c)) {
            return "Lab";
        }
        return a(j, f20436d) ? "Cmyk" : "Unknown";
    }
}
