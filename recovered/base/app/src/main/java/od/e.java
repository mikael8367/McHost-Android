package od;

import id.i;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f28618e = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final id.g f28619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f28620b = f28618e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f28621c = new int[32];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f28622d;

    public e(id.g gVar) {
        this.f28619a = gVar;
    }

    public static int a(int[] iArr) throws i {
        int length = iArr.length;
        int i4 = 0;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = iArr[i12];
            if (i13 > i4) {
                i11 = i12;
                i4 = i13;
            }
            if (i13 > i10) {
                i10 = i13;
            }
        }
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < length; i16++) {
            int i17 = i16 - i11;
            int i18 = iArr[i16] * i17 * i17;
            if (i18 > i15) {
                i14 = i16;
                i15 = i18;
            }
        }
        if (i11 <= i14) {
            int i19 = i11;
            i11 = i14;
            i14 = i19;
        }
        if (i11 - i14 <= length / 16) {
            throw i.f23856c;
        }
        int i20 = i11 - 1;
        int i21 = -1;
        int i22 = i20;
        while (i20 > i14) {
            int i23 = i20 - i14;
            int i24 = (i10 - iArr[i20]) * (i11 - i20) * i23 * i23;
            if (i24 > i21) {
                i22 = i20;
                i21 = i24;
            }
            i20--;
        }
        return i22 << 3;
    }
}
