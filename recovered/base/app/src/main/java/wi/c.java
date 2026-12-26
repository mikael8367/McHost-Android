package wi;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean[] f35121c = {true, true, true, false, true, false, false, false};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f35122d = {0, 1, 2, 2, 3, 3, 3, 3};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35124b;

    @Override // wi.b
    public final int a(byte[] bArr, int i4, int i10) {
        int i11;
        int i12;
        int i13;
        int i14 = i4 - 1;
        int i15 = (i10 + i4) - 5;
        int i16 = i4;
        while (true) {
            if (i16 > i15) {
                break;
            }
            if ((bArr[i16] & 254) == 232) {
                int i17 = i16 - i14;
                int i18 = i17 & (-4);
                int[] iArr = f35122d;
                if (i18 != 0) {
                    this.f35124b = 0;
                } else {
                    int i19 = (this.f35124b << (i17 - 1)) & 7;
                    this.f35124b = i19;
                    if (i19 != 0 && (!f35121c[i19] || (i12 = bArr[(i16 + 4) - iArr[i19]] & 255) == 0 || i12 == 255)) {
                        i11 = i19 << 1;
                    }
                    this.f35124b = i11 | 1;
                    i14 = i16;
                }
                int i20 = i16 + 4;
                int i21 = bArr[i20];
                int i22 = i21 & 255;
                if (i22 == 0 || i22 == 255) {
                    int i23 = i16 + 1;
                    int i24 = i16 + 2;
                    int i25 = i16 + 3;
                    int i26 = ((i21 & 255) << 24) | (bArr[i23] & 255) | ((bArr[i24] & 255) << 8) | ((bArr[i25] & 255) << 16);
                    while (true) {
                        i13 = i26 - ((this.f35123a + i16) - i4);
                        int i27 = this.f35124b;
                        if (i27 != 0) {
                            int i28 = iArr[i27] * 8;
                            int i29 = ((byte) (i13 >>> (24 - i28))) & 255;
                            if (i29 != 0 && i29 != 255) {
                                break;
                            }
                            i26 = i13 ^ ((1 << (32 - i28)) - 1);
                        } else {
                            break;
                        }
                    }
                    bArr[i23] = (byte) i13;
                    bArr[i24] = (byte) (i13 >>> 8);
                    bArr[i25] = (byte) (i13 >>> 16);
                    bArr[i20] = (byte) (~(((i13 >>> 24) & 1) - 1));
                    i14 = i16;
                    i16 = i20;
                } else {
                    i11 = this.f35124b << 1;
                    this.f35124b = i11 | 1;
                    i14 = i16;
                }
            }
            i16++;
        }
        int i30 = i16 - i14;
        this.f35124b = (i30 & (-4)) == 0 ? this.f35124b << (i30 - 1) : 0;
        int i31 = i16 - i4;
        this.f35123a += i31;
        return i31;
    }
}
