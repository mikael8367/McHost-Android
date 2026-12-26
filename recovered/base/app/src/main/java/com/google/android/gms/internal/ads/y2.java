package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f14707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f14711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f14712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f14713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f14714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f14715i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f14716k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f14717l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f14718m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f14719n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final hx f14720o;

    public y2(List list, int i4, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, float f10, int i19, String str, hx hxVar) {
        this.f14707a = list;
        this.f14708b = i4;
        this.f14709c = i10;
        this.f14710d = i11;
        this.f14711e = i12;
        this.f14712f = i13;
        this.f14713g = i14;
        this.f14714h = i15;
        this.f14715i = i16;
        this.j = i17;
        this.f14716k = i18;
        this.f14717l = f10;
        this.f14718m = i19;
        this.f14719n = str;
        this.f14720o = hxVar;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0278  */
    /* JADX WARN: Code duplicated, block: B:120:0x027b  */
    public static y2 a(bn0 bn0Var, boolean z2, hx hxVar) throws ra {
        boolean z8;
        boolean z10;
        String str;
        int i4;
        char c10;
        r9 r9Var;
        int i10;
        int i11;
        int i12 = 4;
        boolean z11 = true;
        if (z2) {
            try {
                bn0Var.G(4);
            } catch (ArrayIndexOutOfBoundsException e10) {
                e = e10;
                z10 = true;
                if (z10 != z2) {
                    str = "HEVC config";
                } else {
                    str = "L-HEVC config";
                }
                throw ra.a(e, "Error parsing".concat(str));
            }
        } else {
            try {
                bn0Var.G(21);
            } catch (ArrayIndexOutOfBoundsException e11) {
                e = e11;
                z8 = z11;
                z10 = z8;
                if (z10 != z2) {
                    str = "HEVC config";
                } else {
                    str = "L-HEVC config";
                }
                throw ra.a(e, "Error parsing".concat(str));
            }
        }
        int iK = bn0Var.K() & 3;
        int iK2 = bn0Var.K();
        int i13 = bn0Var.f6618b;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < iK2; i16++) {
            bn0Var.G(1);
            int iL = bn0Var.L();
            for (int i17 = 0; i17 < iL; i17++) {
                int iL2 = bn0Var.L();
                i15 += iL2 + 4;
                bn0Var.G(iL2);
            }
        }
        bn0Var.E(i13);
        byte[] bArr = new byte[i15];
        hx hxVar2 = hxVar;
        int i18 = 0;
        float f10 = 1.0f;
        int i19 = -1;
        int i20 = -1;
        int i21 = -1;
        int i22 = -1;
        int i23 = -1;
        int i24 = -1;
        int i25 = -1;
        int i26 = -1;
        int i27 = -1;
        int i28 = -1;
        String strA = null;
        int i29 = 0;
        while (i29 < iK2) {
            int iK3 = bn0Var.K() & 63;
            int iL3 = bn0Var.L();
            z8 = z11;
            int i30 = i14;
            hx hxVarK = hxVar2;
            while (i30 < iL3) {
                try {
                    int iL4 = bn0Var.L();
                    int i31 = i30;
                    System.arraycopy(iz.f9220q, i14, bArr, i18, i12);
                    int i32 = i18 + 4;
                    System.arraycopy(bn0Var.f6617a, bn0Var.f6618b, bArr, i32, iL4);
                    int i33 = 32;
                    if (iK3 == 32) {
                        if (i31 == 0) {
                            hxVarK = iz.K(bArr, i32, i32 + iL4);
                            i4 = iK;
                            i11 = 0;
                            i10 = 0;
                        }
                        c10 = '?';
                        i18 = i32 + iL4;
                        bn0Var.G(iL4);
                        i30 = i11 + 1;
                        i12 = 4;
                        i14 = i10;
                        iK = i4;
                    } else {
                        i33 = iK3;
                    }
                    i4 = iK;
                    if (i33 != 33) {
                        i32 = i32;
                        int i34 = 8;
                        if (i33 == 39 && i31 == 0) {
                            int i35 = i18 + 6;
                            int i36 = (i32 + iL4) - 1;
                            while (true) {
                                byte b10 = bArr[i36];
                                if (b10 != 0) {
                                    if (b10 == 0) {
                                        c10 = '?';
                                        r9Var = null;
                                        break;
                                    }
                                    if (i36 > i35) {
                                        b2 b2Var = new b2(bArr, i35, i36 + 1);
                                        while (true) {
                                            if (b2Var.m(16)) {
                                                int i37 = i34;
                                                int iO = b2Var.o(i37);
                                                int i38 = 0;
                                                while (iO == 255) {
                                                    i38 += 255;
                                                    iO = b2Var.o(i37);
                                                }
                                                int i39 = i38 + iO;
                                                int iO2 = b2Var.o(i37);
                                                int i40 = 0;
                                                while (iO2 == 255) {
                                                    i40 += 255;
                                                    iO2 = b2Var.o(8);
                                                }
                                                i34 = 8;
                                                int i41 = i40 + iO2;
                                                if (i41 != 0) {
                                                    if (b2Var.m(i41)) {
                                                        if (i39 == 176) {
                                                            int iQ = b2Var.q();
                                                            boolean zN = b2Var.n();
                                                            int iQ2 = zN ? b2Var.q() : 0;
                                                            int iQ3 = b2Var.q();
                                                            int i42 = -1;
                                                            int i43 = 0;
                                                            while (true) {
                                                                if (i43 > iQ3) {
                                                                    c10 = '?';
                                                                    r9Var = new r9(i42, 5);
                                                                    break;
                                                                }
                                                                int iQ4 = b2Var.q();
                                                                b2Var.q();
                                                                int i44 = i43;
                                                                int iO3 = b2Var.o(6);
                                                                if (iO3 == 63) {
                                                                    c10 = '?';
                                                                } else {
                                                                    b2Var.o(iO3 == 0 ? Math.max(0, iQ - 30) : Math.max(0, (iO3 + iQ) - 31));
                                                                    if (zN) {
                                                                        int iO4 = b2Var.o(6);
                                                                        if (iO4 == 63) {
                                                                            c10 = '?';
                                                                        } else {
                                                                            b2Var.o(iO4 == 0 ? Math.max(0, iQ2 - 30) : Math.max(0, (iO4 + iQ2) - 31));
                                                                        }
                                                                    }
                                                                    if (b2Var.n()) {
                                                                        b2Var.l(10);
                                                                    }
                                                                    i43 = i44 + 1;
                                                                    i42 = iQ4;
                                                                }
                                                                r9Var = null;
                                                                break;
                                                            }
                                                        }
                                                        b2Var.l(i41 * 8);
                                                    }
                                                }
                                            }
                                            c10 = '?';
                                            r9Var = null;
                                            break;
                                        }
                                    }
                                } else if (i36 > i35) {
                                    i36--;
                                }
                                r9Var = null;
                                c10 = '?';
                                break;
                            }
                            if (r9Var == null || hxVarK == null) {
                                i10 = 0;
                            } else {
                                i10 = 0;
                                if (r9Var.f12355b == ((yz0) ((v61) hxVarK.f8821b).get(0)).f15473b) {
                                    i11 = i31;
                                    i27 = 4;
                                } else {
                                    i27 = 5;
                                }
                                i18 = i32 + iL4;
                                bn0Var.G(iL4);
                                i30 = i11 + 1;
                                i12 = 4;
                                i14 = i10;
                                iK = i4;
                            }
                        }
                        i11 = i31;
                        i18 = i32 + iL4;
                        bn0Var.G(iL4);
                        i30 = i11 + 1;
                        i12 = 4;
                        i14 = i10;
                        iK = i4;
                    } else if (i31 == 0) {
                        r21 r21VarM = iz.M(bArr, i32, i32 + iL4, hxVarK);
                        int i45 = r21VarM.f12263a + 1;
                        int i46 = r21VarM.f12269g;
                        int i47 = r21VarM.f12270h;
                        int i48 = r21VarM.f12265c + 8;
                        int i49 = r21VarM.f12266d + 8;
                        int i50 = r21VarM.f12272k;
                        int i51 = r21VarM.f12273l;
                        int i52 = r21VarM.f12274m;
                        float f11 = r21VarM.f12271i;
                        int i53 = r21VarM.j;
                        y01 y01Var = r21VarM.f12264b;
                        if (y01Var != null) {
                            strA = eb0.a(y01Var.f14692a, y01Var.f14693b, y01Var.f14694c, y01Var.f14695d, y01Var.f14696e, y01Var.f14697f);
                        }
                        i26 = i52;
                        f10 = f11;
                        i28 = i53;
                        i11 = i31;
                        i23 = i49;
                        i24 = i50;
                        i25 = i51;
                        i22 = i48;
                        i20 = i46;
                        i21 = i47;
                        i10 = 0;
                        i19 = i45;
                        c10 = '?';
                        i18 = i32 + iL4;
                        bn0Var.G(iL4);
                        i30 = i11 + 1;
                        i12 = 4;
                        i14 = i10;
                        iK = i4;
                    } else {
                        i32 = i32;
                    }
                    i10 = 0;
                    c10 = '?';
                    i11 = i31;
                    i18 = i32 + iL4;
                    bn0Var.G(iL4);
                    i30 = i11 + 1;
                    i12 = 4;
                    i14 = i10;
                    iK = i4;
                } catch (ArrayIndexOutOfBoundsException e12) {
                    e = e12;
                    z10 = z8;
                    if (z10 != z2) {
                        str = "HEVC config";
                    } else {
                        str = "L-HEVC config";
                    }
                    throw ra.a(e, "Error parsing".concat(str));
                }
            }
            i29++;
            hxVar2 = hxVarK;
            z11 = z8;
            iK = iK;
            i12 = 4;
        }
        z8 = z11;
        return new y2(i15 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iK + 1, i19, i20, i21, i22, i23, i24, i25, i26, i27, f10, i28, strA, hxVar2);
    }
}
