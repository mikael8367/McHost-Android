package id;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final od.e f23840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public od.b f23841b;

    public b(od.e eVar) {
        this.f23840a = eVar;
    }

    public final od.b a() throws i {
        if (this.f23841b == null) {
            od.e eVar = this.f23840a;
            int[] iArr = eVar.f28621c;
            od.b bVar = eVar.f28622d;
            if (bVar == null) {
                g gVar = eVar.f28619a;
                int i4 = gVar.f23851a;
                int i10 = gVar.f23852b;
                boolean z2 = true;
                int i11 = 0;
                if (i4 < 40 || i10 < 40) {
                    od.b bVar2 = new od.b(i4, i10);
                    if (eVar.f28620b.length < i4) {
                        eVar.f28620b = new byte[i4];
                    }
                    for (int i12 = 0; i12 < 32; i12++) {
                        iArr[i12] = 0;
                    }
                    for (int i13 = 1; i13 < 5; i13++) {
                        byte[] bArrB = gVar.b((i10 * i13) / 5, eVar.f28620b);
                        int i14 = (i4 << 2) / 5;
                        for (int i15 = i4 / 5; i15 < i14; i15++) {
                            int i16 = (bArrB[i15] & 255) >> 3;
                            iArr[i16] = iArr[i16] + 1;
                        }
                    }
                    int iA = od.e.a(iArr);
                    byte[] bArrA = gVar.a();
                    for (int i17 = 0; i17 < i10; i17++) {
                        int i18 = i17 * i4;
                        for (int i19 = 0; i19 < i4; i19++) {
                            if ((bArrA[i18 + i19] & 255) < iA) {
                                bVar2.g(i19, i17);
                            }
                        }
                    }
                    eVar.f28622d = bVar2;
                } else {
                    byte[] bArrA2 = gVar.a();
                    int i20 = i4 >> 3;
                    if ((i4 & 7) != 0) {
                        i20++;
                    }
                    int i21 = i10 >> 3;
                    if ((i10 & 7) != 0) {
                        i21++;
                    }
                    int i22 = i10 - 8;
                    int i23 = i4 - 8;
                    int i24 = 2;
                    int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i21, i20);
                    int i25 = 0;
                    while (true) {
                        int i26 = 8;
                        if (i25 >= i21) {
                            break;
                        }
                        boolean z8 = z2;
                        int i27 = i25 << 3;
                        if (i27 > i22) {
                            i27 = i22;
                        }
                        int i28 = i11;
                        while (i11 < i20) {
                            int i29 = i24;
                            int i30 = i11 << 3;
                            if (i30 > i23) {
                                i30 = i23;
                            }
                            int i31 = (i27 * i4) + i30;
                            int i32 = i28;
                            int i33 = i32;
                            int i34 = i33;
                            int i35 = 255;
                            while (i32 < i26) {
                                byte[] bArr = bArrA2;
                                int i36 = i27;
                                int i37 = i28;
                                int i38 = i34;
                                int i39 = i35;
                                while (i37 < i26) {
                                    int i40 = i37;
                                    int i41 = bArr[i31 + i37] & 255;
                                    i33 += i41;
                                    if (i41 < i39) {
                                        i39 = i41;
                                    }
                                    if (i41 > i38) {
                                        i38 = i41;
                                    }
                                    i37 = i40 + 1;
                                    i26 = 8;
                                }
                                if (i38 - i39 > 24) {
                                    while (true) {
                                        i32++;
                                        i31 += i4;
                                        if (i32 < 8) {
                                            int i42 = i28;
                                            for (int i43 = 8; i42 < i43; i43 = 8) {
                                                i33 += bArr[i31 + i42] & 255;
                                                i42++;
                                                i39 = i39;
                                            }
                                        }
                                    }
                                }
                                i32++;
                                i31 += i4;
                                i35 = i39;
                                bArrA2 = bArr;
                                i27 = i36;
                                i26 = 8;
                                i34 = i38;
                            }
                            byte[] bArr2 = bArrA2;
                            int i44 = i27;
                            int i45 = i33 >> 6;
                            int i46 = i35;
                            if (i34 - i46 <= 24) {
                                i45 = i46 / 2;
                                if (i25 > 0 && i11 > 0) {
                                    int[] iArr3 = iArr2[i25 - 1];
                                    int i47 = i11 - 1;
                                    int i48 = (((iArr2[i25][i47] * 2) + iArr3[i11]) + iArr3[i47]) / 4;
                                    if (i46 < i48) {
                                        i45 = i48;
                                    }
                                }
                            }
                            iArr2[i25][i11] = i45;
                            i11++;
                            i24 = i29;
                            bArrA2 = bArr2;
                            i27 = i44;
                            i26 = 8;
                        }
                        i25++;
                        z2 = z8;
                        i11 = i28;
                    }
                    byte[] bArr3 = bArrA2;
                    int i49 = i11;
                    int i50 = i24;
                    od.b bVar3 = new od.b(i4, i10);
                    int i51 = i49;
                    while (i51 < i21) {
                        int i52 = i51 << 3;
                        if (i52 > i22) {
                            i52 = i22;
                        }
                        int iMin = i51 < i50 ? 2 : Math.min(i51, i21 - 3);
                        int i53 = i49;
                        while (i53 < i20) {
                            int i54 = i53 << 3;
                            if (i54 > i23) {
                                i54 = i23;
                            }
                            int iMin2 = i53 < 2 ? 2 : Math.min(i53, i20 - 3);
                            int i55 = i20;
                            int i56 = -2;
                            int i57 = i49;
                            for (int i58 = 2; i56 <= i58; i58 = 2) {
                                int[] iArr4 = iArr2[iMin + i56];
                                i57 = iArr4[iMin2 - 2] + iArr4[iMin2 - 1] + iArr4[iMin2] + iArr4[iMin2 + 1] + iArr4[iMin2 + 2] + i57;
                                i56++;
                            }
                            int i59 = i57 / 25;
                            int i60 = (i52 * i4) + i54;
                            int i61 = i51;
                            int i62 = i49;
                            while (true) {
                                if (i62 < 8) {
                                    int i63 = i52;
                                    int i64 = i49;
                                    for (int i65 = 8; i64 < i65; i65 = 8) {
                                        int i66 = i64;
                                        if ((bArr3[i60 + i64] & 255) <= i59) {
                                            bVar3.g(i54 + i66, i63 + i62);
                                        }
                                        i64 = i66 + 1;
                                    }
                                    i62++;
                                    i60 += i4;
                                    i52 = i63;
                                }
                            }
                            i53++;
                            i51 = i61;
                            i20 = i55;
                        }
                        i50 = 2;
                        i51++;
                    }
                    eVar.f28622d = bVar3;
                }
                bVar = eVar.f28622d;
            }
            this.f23841b = bVar;
        }
        return this.f23841b;
    }

    public final od.a b(od.a aVar, int i4) throws i {
        od.e eVar = this.f23840a;
        int[] iArr = eVar.f28621c;
        g gVar = eVar.f28619a;
        int i10 = gVar.f23851a;
        if (aVar.f28605b < i10) {
            aVar = new od.a(i10);
        } else {
            int length = aVar.f28604a.length;
            for (int i11 = 0; i11 < length; i11++) {
                aVar.f28604a[i11] = 0;
            }
        }
        if (eVar.f28620b.length < i10) {
            eVar.f28620b = new byte[i10];
        }
        for (int i12 = 0; i12 < 32; i12++) {
            iArr[i12] = 0;
        }
        byte[] bArrB = gVar.b(i4, eVar.f28620b);
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = (bArrB[i13] & 255) >> 3;
            iArr[i14] = iArr[i14] + 1;
        }
        int iA = od.e.a(iArr);
        if (i10 < 3) {
            for (int i15 = 0; i15 < i10; i15++) {
                if ((bArrB[i15] & 255) < iA) {
                    aVar.l(i15);
                }
            }
        } else {
            int i16 = bArrB[0] & 255;
            int i17 = bArrB[1] & 255;
            int i18 = 1;
            while (i18 < i10 - 1) {
                int i19 = i18 + 1;
                int i20 = bArrB[i19] & 255;
                if ((((i17 << 2) - i16) - i20) / 2 < iA) {
                    aVar.l(i18);
                }
                i16 = i17;
                i18 = i19;
                i17 = i20;
            }
        }
        return aVar;
    }

    public final String toString() {
        try {
            return a().toString();
        } catch (i unused) {
            return "";
        }
    }
}
