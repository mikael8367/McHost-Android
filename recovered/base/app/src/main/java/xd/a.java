package xd;

import wd.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f35912b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f35915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f35916f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f35911a = new int[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f35913c = new float[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f35914d = new float[4];

    public a() {
        int[] iArr = new int[8];
        this.f35912b = iArr;
        this.f35915e = new int[iArr.length / 2];
        this.f35916f = new int[iArr.length / 2];
    }

    public static void g(int[] iArr, float[] fArr) {
        int i4 = 0;
        float f10 = fArr[0];
        for (int i10 = 1; i10 < iArr.length; i10++) {
            float f11 = fArr[i10];
            if (f11 < f10) {
                i4 = i10;
                f10 = f11;
            }
        }
        iArr[i4] = iArr[i4] - 1;
    }

    public static void h(int[] iArr, float[] fArr) {
        int i4 = 0;
        float f10 = fArr[0];
        for (int i10 = 1; i10 < iArr.length; i10++) {
            float f11 = fArr[i10];
            if (f11 > f10) {
                i4 = i10;
                f10 = f11;
            }
        }
        iArr[i4] = iArr[i4] + 1;
    }

    public static boolean i(int[] iArr) {
        int i4 = iArr[0] + iArr[1];
        float f10 = i4 / ((iArr[2] + i4) + iArr[3]);
        if (f10 >= 0.7916667f && f10 <= 0.89285713f) {
            int i10 = Integer.MAX_VALUE;
            int i11 = Integer.MIN_VALUE;
            for (int i12 : iArr) {
                if (i12 > i11) {
                    i11 = i12;
                }
                if (i12 < i10) {
                    i10 = i12;
                }
            }
            if (i11 < i10 * 10) {
                return true;
            }
        }
        return false;
    }
}
