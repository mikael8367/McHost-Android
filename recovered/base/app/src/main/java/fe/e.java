package fe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[][] f21717c = {new int[]{21522, 0}, new int[]{20773, 1}, new int[]{24188, 2}, new int[]{23371, 3}, new int[]{17913, 4}, new int[]{16590, 5}, new int[]{20375, 6}, new int[]{19104, 7}, new int[]{30660, 8}, new int[]{29427, 9}, new int[]{32170, 10}, new int[]{30877, 11}, new int[]{26159, 12}, new int[]{25368, 13}, new int[]{27713, 14}, new int[]{26998, 15}, new int[]{5769, 16}, new int[]{5054, 17}, new int[]{7399, 18}, new int[]{6608, 19}, new int[]{1890, 20}, new int[]{597, 21}, new int[]{3340, 22}, new int[]{2107, 23}, new int[]{13663, 24}, new int[]{12392, 25}, new int[]{16177, 26}, new int[]{14854, 27}, new int[]{9396, 28}, new int[]{8579, 29}, new int[]{11994, 30}, new int[]{11245, 31}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f21719b;

    public e(int i4) {
        int i10 = (i4 >> 3) & 3;
        if (i10 < 0 || i10 >= 4) {
            throw new IllegalArgumentException();
        }
        this.f21718a = d.f21716a[i10];
        this.f21719b = (byte) (i4 & 7);
    }

    public static e a(int i4, int i10) {
        int iBitCount;
        int i11 = Integer.MAX_VALUE;
        int i12 = 0;
        for (int i13 = 0; i13 < 32; i13++) {
            int[] iArr = f21717c[i13];
            int i14 = iArr[0];
            if (i14 == i4 || i14 == i10) {
                return new e(iArr[1]);
            }
            int iBitCount2 = Integer.bitCount(i4 ^ i14);
            if (iBitCount2 < i11) {
                i12 = iArr[1];
                i11 = iBitCount2;
            }
            if (i4 != i10 && (iBitCount = Integer.bitCount(i14 ^ i10)) < i11) {
                i12 = iArr[1];
                i11 = iBitCount;
            }
        }
        if (i11 <= 3) {
            return new e(i12);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f21718a == eVar.f21718a && this.f21719b == eVar.f21719b;
    }

    public final int hashCode() {
        return (t.f.d(this.f21718a) << 3) | this.f21719b;
    }
}
