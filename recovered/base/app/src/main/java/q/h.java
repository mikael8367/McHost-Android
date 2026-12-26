package q;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f30072a;

    static {
        long[] jArr = s.f30115a;
        int iD = s.d(0);
        int iMax = iD > 0 ? Math.max(7, s.c(iD)) : 0;
        if (iMax != 0) {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            wf.l.F(jArr);
        }
        int i4 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i4] = (jArr[i4] & (~j)) | j;
        int[] iArr = new int[iMax];
        f30072a = new int[0];
    }
}
