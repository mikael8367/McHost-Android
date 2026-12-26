package wi;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f35118c = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 4, 6, 6, 0, 0, 7, 7, 4, 4, 0, 0, 4, 4, 0, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35120b;

    @Override // wi.b
    public final int a(byte[] bArr, int i4, int i10) {
        char c10;
        int i11;
        switch (this.f35119a) {
            case 0:
                char c11 = 16;
                int i12 = (i4 + i10) - 16;
                int i13 = i4;
                while (i13 <= i12) {
                    int i14 = f35118c[bArr[i13] & 31];
                    int i15 = 5;
                    int i16 = 0;
                    while (i16 < 3) {
                        if (((i14 >>> i16) & 1) == 0) {
                            c10 = c11;
                            i11 = i15;
                        } else {
                            int i17 = i15 >>> 3;
                            int i18 = i15 & 7;
                            c10 = c11;
                            long j = 0;
                            int i19 = 0;
                            while (i19 < 6) {
                                j |= (((long) bArr[(i13 + i17) + i19]) & 255) << (i19 * 8);
                                i19++;
                                i15 = i15;
                            }
                            i11 = i15;
                            long j10 = j >>> i18;
                            if (((j10 >>> 37) & 15) == 5 && ((j10 >>> 9) & 7) == 0) {
                                long j11 = (((((((int) (j10 >>> 36)) & 1) << 20) | ((int) ((j10 >>> 13) & 1048575))) << 4) - ((this.f35120b + i13) - i4)) >>> 4;
                                long j12 = ((((j10 & (-77309403137L)) | ((j11 & 1048575) << 13)) | ((j11 & 1048576) << c10)) << i18) | (((long) ((1 << i18) - 1)) & j);
                                for (int i20 = 0; i20 < 6; i20++) {
                                    bArr[i13 + i17 + i20] = (byte) (j12 >>> (i20 * 8));
                                }
                            }
                        }
                        i16++;
                        i15 = i11 + 41;
                        c11 = c10;
                    }
                    i13 += 16;
                }
                int i21 = i13 - i4;
                this.f35120b += i21;
                return i21;
            case 1:
                int i22 = (i4 + i10) - 4;
                int i23 = i4;
                while (i23 <= i22) {
                    if ((bArr[i23 + 3] & 255) == 235) {
                        int i24 = i23 + 2;
                        int i25 = i23 + 1;
                        int i26 = (((((bArr[i24] & 255) << 16) | ((bArr[i25] & 255) << 8)) | (bArr[i23] & 255)) << 2) - ((this.f35120b + i23) - i4);
                        bArr[i24] = (byte) (i26 >>> 18);
                        bArr[i25] = (byte) (i26 >>> 10);
                        bArr[i23] = (byte) (i26 >>> 2);
                    }
                    i23 += 4;
                }
                int i27 = i23 - i4;
                this.f35120b += i27;
                return i27;
            case 2:
                int i28 = (i4 + i10) - 4;
                int i29 = i4;
                while (i29 <= i28) {
                    int i30 = i29 + 1;
                    int i31 = bArr[i30];
                    if ((i31 & 248) == 240) {
                        int i32 = i29 + 3;
                        int i33 = bArr[i32];
                        if ((i33 & 248) == 248) {
                            int i34 = ((i31 & 7) << 19) | ((bArr[i29] & 255) << 11) | ((i33 & 7) << 8);
                            int i35 = i29 + 2;
                            int i36 = ((i34 | (bArr[i35] & 255)) << 1) - ((this.f35120b + i29) - i4);
                            bArr[i30] = (byte) (240 | ((i36 >>> 20) & 7));
                            bArr[i29] = (byte) (i36 >>> 12);
                            bArr[i32] = (byte) (((i36 >>> 9) & 7) | 248);
                            bArr[i35] = (byte) (i36 >>> 1);
                            i29 = i35;
                        }
                    }
                    i29 += 2;
                }
                int i37 = i29 - i4;
                this.f35120b += i37;
                return i37;
            case 3:
                int i38 = (i4 + i10) - 4;
                int i39 = i4;
                while (i39 <= i38) {
                    int i40 = bArr[i39];
                    if ((i40 & 252) == 72) {
                        int i41 = i39 + 3;
                        int i42 = bArr[i41];
                        if ((i42 & 3) == 1) {
                            int i43 = i39 + 1;
                            int i44 = i39 + 2;
                            int i45 = (((((i40 & 3) << 24) | ((bArr[i43] & 255) << 16)) | ((bArr[i44] & 255) << 8)) | (i42 & 252)) - ((this.f35120b + i39) - i4);
                            bArr[i39] = (byte) (72 | ((i45 >>> 24) & 3));
                            bArr[i43] = (byte) (i45 >>> 16);
                            bArr[i44] = (byte) (i45 >>> 8);
                            bArr[i41] = (byte) (i45 | (bArr[i41] & 3));
                        }
                    }
                    i39 += 4;
                }
                int i46 = i39 - i4;
                this.f35120b += i46;
                return i46;
            default:
                int i47 = (i4 + i10) - 4;
                int i48 = i4;
                while (i48 <= i47) {
                    int i49 = bArr[i48];
                    if ((i49 == 64 && (bArr[i48 + 1] & 192) == 0) || (i49 == 127 && (bArr[i48 + 1] & 192) == 192)) {
                        int i50 = i48 + 1;
                        int i51 = i48 + 2;
                        int i52 = i48 + 3;
                        int i53 = ((((((i49 & 255) << 24) | ((bArr[i50] & 255) << 16)) | ((bArr[i51] & 255) << 8)) | (bArr[i52] & 255)) << 2) - ((this.f35120b + i48) - i4);
                        int i54 = (((0 - ((i53 >>> 24) & 1)) << 22) & 1073741823) | ((i53 >>> 2) & 4194303) | 1073741824;
                        bArr[i48] = (byte) (i54 >>> 24);
                        bArr[i50] = (byte) (i54 >>> 16);
                        bArr[i51] = (byte) (i54 >>> 8);
                        bArr[i52] = (byte) i54;
                    }
                    i48 += 4;
                }
                int i55 = i48 - i4;
                this.f35120b += i55;
                return i55;
        }
    }
}
