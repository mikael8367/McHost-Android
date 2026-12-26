package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ia implements ja {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f8957m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f8958n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r2 f8959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l3 f8960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ma f8961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f8963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final bn0 f8964f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8965g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final jy1 f8966h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8967i;
    public long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8968k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f8969l;

    public ia(r2 r2Var, l3 l3Var, ma maVar) throws ra {
        this.f8959a = r2Var;
        this.f8960b = l3Var;
        this.f8961c = maVar;
        int i4 = maVar.f10521b;
        int iMax = Math.max(1, i4 / 10);
        this.f8965g = iMax;
        bn0 bn0Var = new bn0((byte[]) maVar.f10525f);
        bn0Var.M();
        int iM = bn0Var.M();
        this.f8962d = iM;
        int i10 = maVar.f10520a;
        int i11 = maVar.f10522c;
        int i12 = (((i11 - (i10 * 4)) * 8) / (maVar.f10523d * i10)) + 1;
        if (iM != i12) {
            throw ra.a(null, x8.b.b(new StringBuilder(String.valueOf(i12).length() + 34 + String.valueOf(iM).length()), "Expected frames per block: ", i12, "; got: ", iM));
        }
        String str = zr0.f15760a;
        int i13 = ((iMax + iM) - 1) / iM;
        this.f8963e = new byte[i13 * i11];
        this.f8964f = new bn0((iM + iM) * i10 * i13);
        int i14 = ((i11 * i4) * 8) / iM;
        nx1 nx1Var = new nx1();
        nx1Var.e("audio/raw");
        nx1Var.f11032h = i14;
        nx1Var.f11033i = i14;
        nx1Var.f11038o = (iMax + iMax) * i10;
        nx1Var.G = i10;
        int i15 = maVar.f10524e;
        nx1Var.H = i15 != 0 ? i15 << 2 : -1;
        nx1Var.I = i4;
        nx1Var.J = 2;
        this.f8966h = new jy1(nx1Var);
    }

    @Override // com.google.android.gms.internal.ads.ja
    public final void a(long j) {
        this.f8967i = 0;
        this.j = j;
        this.f8968k = 0;
        this.f8969l = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:25:0x009b  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:37:0x0135  */
    /* JADX WARN: Code duplicated, block: B:39:0x013a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0142  */
    /* JADX WARN: Code duplicated, block: B:43:0x0045 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x010d A[EDGE_INSN: B:47:0x010d->B:35:0x010d BREAK  A[LOOP:1: B:17:0x004b->B:34:0x0105], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003c -> B:4:0x0021). Please report as a decompilation issue!!! */
    @Override // com.google.android.gms.internal.ads.ja
    public final boolean b(q2 q2Var, long j) {
        byte[] bArr;
        int i4;
        int i10;
        int i11;
        bn0 bn0Var;
        int i12;
        int i13;
        int i14;
        int i15;
        byte[] bArr2;
        int i16;
        int i17;
        int iMin;
        int[] iArr;
        int i18;
        int iMax;
        int i19;
        int i20;
        byte b10;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int iF;
        int i26 = this.f8968k;
        ma maVar = this.f8961c;
        int i27 = maVar.f10520a;
        int i28 = i26 / (i27 + i27);
        int i29 = this.f8965g;
        String str = zr0.f15760a;
        int i30 = this.f8962d;
        int i31 = maVar.f10522c;
        int i32 = ((((i29 - i28) + i30) - 1) / i30) * i31;
        boolean z2 = j == 0;
        while (true) {
            bArr = this.f8963e;
            if (z2 && (i25 = this.f8967i) < i32) {
                iF = q2Var.f(bArr, this.f8967i, (int) Math.min(i32 - i25, j));
                if (iF == -1) {
                    break;
                }
                this.f8967i += iF;
                bArr = this.f8963e;
                if (z2) {
                }
            }
            i4 = this.f8967i / i31;
            if (i4 > 0) {
                i11 = 0;
                while (true) {
                    bn0Var = this.f8964f;
                    if (i11 < i4) {
                        break;
                    }
                    i14 = 0;
                    while (true) {
                        i15 = maVar.f10520a;
                        if (i14 < i15) {
                            bArr2 = bn0Var.f6617a;
                            i16 = (i31 / i15) - 4;
                            i17 = (i14 * 4) + (i11 * i31);
                            int i33 = bArr[i17 + 1] & 255;
                            int i34 = bArr[i17] & 255;
                            int i35 = i4;
                            iMin = Math.min(bArr[i17 + 2] & 255, 88);
                            iArr = f8958n;
                            i18 = iArr[iMin];
                            int i36 = (i11 * i30 * i15) + i14;
                            iMax = (short) (i34 | (i33 << 8));
                            i19 = i36 + i36;
                            bArr2[i19] = (byte) (iMax & 255);
                            bArr2[i19 + 1] = (byte) (iMax >> 8);
                            i20 = 0;
                            while (i20 < i16 + i16) {
                                b10 = bArr[((i20 / 8) * i15 * 4) + (i15 * 4) + i17 + ((i20 / 2) % 4)];
                                i21 = i20;
                                i22 = b10 & 255;
                                if (i21 % 2 == 0) {
                                    i23 = b10 & 15;
                                } else {
                                    i23 = i22 >> 4;
                                }
                                int i37 = i23 & 7;
                                i24 = (((i37 + i37) + 1) * i18) >> 3;
                                if ((i23 & 8) != 0) {
                                    i24 = -i24;
                                }
                                iMax = Math.max(-32768, Math.min(iMax + i24, 32767));
                                i19 = i15 + i15 + i19;
                                bArr2[i19] = (byte) (iMax & 255);
                                bArr2[i19 + 1] = (byte) (iMax >> 8);
                                iMin = Math.max(0, Math.min(iMin + f8957m[i23], 88));
                                i18 = iArr[iMin];
                                i20 = i21 + 1;
                            }
                            i14++;
                            i4 = i35;
                        }
                    }
                    i11++;
                }
                int i38 = i4;
                int i39 = i30 * i38;
                int i40 = (i39 + i39) * maVar.f10520a;
                bn0Var.E(0);
                bn0Var.C(i40);
                this.f8967i -= i38 * i31;
                int i41 = bn0Var.f6619c;
                this.f8960b.a(i41, bn0Var);
                i12 = this.f8968k + i41;
                this.f8968k = i12;
                i13 = maVar.f10520a;
                if (i12 / (i13 + i13) >= i29) {
                    d(i29);
                }
            }
            if (z2) {
                int i42 = this.f8968k;
                int i43 = maVar.f10520a;
                i10 = i42 / (i43 + i43);
                if (i10 > 0) {
                    d(i10);
                }
            }
            return z2;
        }
        while (true) {
            bArr = this.f8963e;
            if (z2) {
            }
            i4 = this.f8967i / i31;
            if (i4 > 0) {
                i11 = 0;
                while (true) {
                    bn0Var = this.f8964f;
                    if (i11 < i4) {
                        break;
                        break;
                    }
                    i14 = 0;
                    while (true) {
                        i15 = maVar.f10520a;
                        if (i14 < i15) {
                            bArr2 = bn0Var.f6617a;
                            i16 = (i31 / i15) - 4;
                            i17 = (i14 * 4) + (i11 * i31);
                            int i310 = bArr[i17 + 1] & 255;
                            int i311 = bArr[i17] & 255;
                            int i312 = i4;
                            iMin = Math.min(bArr[i17 + 2] & 255, 88);
                            iArr = f8958n;
                            i18 = iArr[iMin];
                            int i313 = (i11 * i30 * i15) + i14;
                            iMax = (short) (i311 | (i310 << 8));
                            i19 = i313 + i313;
                            bArr2[i19] = (byte) (iMax & 255);
                            bArr2[i19 + 1] = (byte) (iMax >> 8);
                            i20 = 0;
                            while (i20 < i16 + i16) {
                                b10 = bArr[((i20 / 8) * i15 * 4) + (i15 * 4) + i17 + ((i20 / 2) % 4)];
                                i21 = i20;
                                i22 = b10 & 255;
                                if (i21 % 2 == 0) {
                                    i23 = b10 & 15;
                                } else {
                                    i23 = i22 >> 4;
                                }
                                int i314 = i23 & 7;
                                i24 = (((i314 + i314) + 1) * i18) >> 3;
                                if ((i23 & 8) != 0) {
                                    i24 = -i24;
                                }
                                iMax = Math.max(-32768, Math.min(iMax + i24, 32767));
                                i19 = i15 + i15 + i19;
                                bArr2[i19] = (byte) (iMax & 255);
                                bArr2[i19 + 1] = (byte) (iMax >> 8);
                                iMin = Math.max(0, Math.min(iMin + f8957m[i23], 88));
                                i18 = iArr[iMin];
                                i20 = i21 + 1;
                            }
                            i14++;
                            i4 = i312;
                        }
                    }
                    i11++;
                }
                int i315 = i4;
                int i316 = i30 * i315;
                int i44 = (i316 + i316) * maVar.f10520a;
                bn0Var.E(0);
                bn0Var.C(i44);
                this.f8967i -= i315 * i31;
                int i45 = bn0Var.f6619c;
                this.f8960b.a(i45, bn0Var);
                i12 = this.f8968k + i45;
                this.f8968k = i12;
                i13 = maVar.f10520a;
                if (i12 / (i13 + i13) >= i29) {
                    d(i29);
                }
            }
            if (z2) {
                int i46 = this.f8968k;
                int i47 = maVar.f10520a;
                i10 = i46 / (i47 + i47);
                if (i10 > 0) {
                    d(i10);
                }
            }
            return z2;
            this.f8967i += iF;
        }
    }

    @Override // com.google.android.gms.internal.ads.ja
    public final void c(int i4, long j) {
        this.f8959a.A(new na(this.f8961c, this.f8962d, i4, j));
        this.f8960b.b(this.f8966h);
    }

    public final void d(int i4) {
        ma maVar = this.f8961c;
        long jW = this.j + zr0.w(this.f8969l, 1000000L, maVar.f10521b, RoundingMode.DOWN);
        int i10 = (i4 + i4) * maVar.f10520a;
        this.f8960b.e(jW, 1, i10, this.f8968k - i10, null);
        this.f8969l += (long) i4;
        this.f8968k -= i10;
    }
}
