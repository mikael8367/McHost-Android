package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k7 extends j7 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public hx f9727n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f9728o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f9729p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public a3 f9730q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public fl0 f9731r;

    @Override // com.google.android.gms.internal.ads.j7
    public final void a(boolean z2) {
        super.a(z2);
        if (z2) {
            this.f9727n = null;
            this.f9730q = null;
            this.f9731r = null;
        }
        this.f9728o = 0;
        this.f9729p = false;
    }

    @Override // com.google.android.gms.internal.ads.j7
    public final long b(bn0 bn0Var) {
        if ((bn0Var.f6617a[0] & 1) == 1) {
            return -1L;
        }
        hx hxVar = this.f9727n;
        hxVar.getClass();
        byte b10 = bn0Var.f6617a[0];
        a3 a3Var = (a3) hxVar.f8821b;
        p6[] p6VarArr = (p6[]) hxVar.f8824e;
        int i4 = p6VarArr[(b10 >> 1) & (255 >>> (8 - yv0.l(p6VarArr.length + (-1))))].f11534b ? a3Var.f6115f : a3Var.f6114e;
        int i10 = this.f9729p ? (this.f9728o + i4) / 4 : 0;
        byte[] bArr = bn0Var.f6617a;
        int length = bArr.length;
        int i11 = bn0Var.f6619c;
        if (length < i11 + 4) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i11 + 4);
            bn0Var.z(bArrCopyOf.length, bArrCopyOf);
        } else {
            bn0Var.C(i11 + 4);
        }
        long j = i10;
        byte[] bArr2 = bn0Var.f6617a;
        int i12 = bn0Var.f6619c;
        bArr2[i12 - 4] = (byte) (j & 255);
        bArr2[i12 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i12 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i12 - 1] = (byte) ((j >>> 24) & 255);
        this.f9729p = true;
        this.f9728o = i4;
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:158:0x03d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:160:0x03db  */
    @Override // com.google.android.gms.internal.ads.j7
    public final boolean c(bn0 bn0Var, long j, zu zuVar) throws ra {
        hx hxVar;
        int i4;
        if (this.f9727n != null) {
            ((jy1) zuVar.f15778a).getClass();
            return false;
        }
        a3 a3Var = this.f9730q;
        int i10 = 4;
        if (a3Var != null) {
            fl0 fl0Var = this.f9731r;
            if (fl0Var == null) {
                this.f9731r = yv0.s(bn0Var, true, true);
            } else {
                int i11 = bn0Var.f6619c;
                byte[] bArr = new byte[i11];
                System.arraycopy(bn0Var.f6617a, 0, bArr, 0, i11);
                int i12 = a3Var.f6110a;
                int i13 = 5;
                yv0.C(5, bn0Var, false);
                int iK = bn0Var.K() + 1;
                yb1 yb1Var = new yb1(bn0Var.f6617a);
                int i14 = 8;
                yb1Var.g(bn0Var.f6618b * 8);
                int i15 = 0;
                while (true) {
                    int i16 = 2;
                    int i17 = i14;
                    int i18 = 16;
                    if (i15 >= iK) {
                        a3 a3Var2 = a3Var;
                        int i19 = 6;
                        int iF = yb1Var.f(6) + 1;
                        for (int i20 = 0; i20 < iF; i20++) {
                            if (yb1Var.f(16) != 0) {
                                throw ra.a(null, "placeholder of time domain transforms not zeroed out");
                            }
                        }
                        int i21 = 1;
                        int iF2 = yb1Var.f(6) + 1;
                        int i22 = 0;
                        while (true) {
                            int i23 = 3;
                            if (i22 >= iF2) {
                                int iF3 = yb1Var.f(i19) + 1;
                                int i24 = 0;
                                while (i24 < iF3) {
                                    if (yb1Var.f(16) > 2) {
                                        throw ra.a(null, "residueType greater than 2 is not decodable");
                                    }
                                    yb1Var.g(24);
                                    yb1Var.g(24);
                                    yb1Var.g(24);
                                    int iF4 = yb1Var.f(i19) + 1;
                                    int i25 = 8;
                                    yb1Var.g(8);
                                    int[] iArr = new int[iF4];
                                    for (int i26 = 0; i26 < iF4; i26++) {
                                        iArr[i26] = ((yb1Var.e() ? yb1Var.f(5) : 0) * 8) + yb1Var.f(3);
                                    }
                                    int i27 = 0;
                                    while (i27 < iF4) {
                                        int i28 = 0;
                                        while (i28 < i25) {
                                            if ((iArr[i27] & (1 << i28)) != 0) {
                                                yb1Var.g(i25);
                                            }
                                            i28++;
                                            i25 = 8;
                                        }
                                        i27++;
                                        i25 = 8;
                                    }
                                    i24++;
                                    i19 = 6;
                                }
                                int iF5 = yb1Var.f(i19) + 1;
                                for (int i29 = 0; i29 < iF5; i29++) {
                                    int iF6 = yb1Var.f(16);
                                    if (iF6 != 0) {
                                        StringBuilder sb2 = new StringBuilder(s.f0.e(iF6, 41));
                                        sb2.append("mapping type other than 0 not supported: ");
                                        sb2.append(iF6);
                                        yv0.H("VorbisUtil", sb2.toString());
                                    } else {
                                        int iF7 = yb1Var.e() ? yb1Var.f(4) + 1 : 1;
                                        if (yb1Var.e()) {
                                            int iF8 = yb1Var.f(8) + 1;
                                            for (int i30 = 0; i30 < iF8; i30++) {
                                                int i31 = i12 - 1;
                                                yb1Var.g(yv0.l(i31));
                                                yb1Var.g(yv0.l(i31));
                                            }
                                        }
                                        if (yb1Var.f(2) != 0) {
                                            throw ra.a(null, "to reserved bits must be zero after mapping coupling steps");
                                        }
                                        if (iF7 > 1) {
                                            for (int i32 = 0; i32 < i12; i32++) {
                                                yb1Var.g(4);
                                            }
                                        }
                                        for (int i33 = 0; i33 < iF7; i33++) {
                                            yb1Var.g(8);
                                            yb1Var.g(8);
                                            yb1Var.g(8);
                                        }
                                    }
                                }
                                int iF9 = yb1Var.f(6) + 1;
                                p6[] p6VarArr = new p6[iF9];
                                for (int i34 = 0; i34 < iF9; i34++) {
                                    boolean zE = yb1Var.e();
                                    yb1Var.f(16);
                                    yb1Var.f(16);
                                    yb1Var.f(8);
                                    p6VarArr[i34] = new p6(6, zE);
                                }
                                if (!yb1Var.e()) {
                                    throw ra.a(null, "framing bit after modes not set as expected");
                                }
                                hxVar = new hx(a3Var2, fl0Var, bArr, p6VarArr, 2);
                                break;
                            }
                            int iF10 = yb1Var.f(i18);
                            if (iF10 == 0) {
                                int i35 = i17;
                                yb1Var.g(i35);
                                yb1Var.g(16);
                                yb1Var.g(16);
                                yb1Var.g(6);
                                yb1Var.g(i35);
                                int iF11 = yb1Var.f(4) + 1;
                                int i36 = 0;
                                while (i36 < iF11) {
                                    yb1Var.g(i35);
                                    i36++;
                                    i35 = 8;
                                }
                            } else {
                                if (iF10 != i21) {
                                    StringBuilder sb3 = new StringBuilder(s.f0.e(iF10, 41));
                                    sb3.append("floor type greater than 1 not decodable: ");
                                    sb3.append(iF10);
                                    throw ra.a(null, sb3.toString());
                                }
                                int iF12 = yb1Var.f(i13);
                                int[] iArr2 = new int[iF12];
                                int i37 = -1;
                                for (int i38 = 0; i38 < iF12; i38++) {
                                    int iF13 = yb1Var.f(4);
                                    iArr2[i38] = iF13;
                                    if (iF13 > i37) {
                                        i37 = iF13;
                                    }
                                }
                                int i39 = i37 + 1;
                                int[] iArr3 = new int[i39];
                                int i40 = 0;
                                while (i40 < i39) {
                                    iArr3[i40] = yb1Var.f(i23) + 1;
                                    int iF14 = yb1Var.f(i16);
                                    if (iF14 > 0) {
                                        i4 = i17;
                                        yb1Var.g(i4);
                                    } else {
                                        i4 = i17;
                                    }
                                    int[] iArr4 = iArr3;
                                    int i41 = 0;
                                    for (int i42 = 1; i41 < (i42 << iF14); i42 = 1) {
                                        yb1Var.g(i4);
                                        i41++;
                                        i4 = 8;
                                    }
                                    i40++;
                                    iArr3 = iArr4;
                                    i17 = 8;
                                    i16 = 2;
                                    i23 = 3;
                                }
                                int[] iArr5 = iArr3;
                                yb1Var.g(i16);
                                int iF15 = yb1Var.f(4);
                                int i43 = 0;
                                int i44 = 0;
                                for (int i45 = 0; i45 < iF12; i45++) {
                                    i43 += iArr5[iArr2[i45]];
                                    while (i44 < i43) {
                                        yb1Var.g(iF15);
                                        i44++;
                                    }
                                }
                            }
                            i22++;
                            i17 = 8;
                            i19 = 6;
                            i16 = 2;
                            i21 = 1;
                            i13 = 5;
                            i18 = 16;
                        }
                    } else {
                        if (yb1Var.f(24) != 5653314) {
                            int i46 = (yb1Var.f14828b * 8) + yb1Var.f14830d;
                            StringBuilder sb4 = new StringBuilder(String.valueOf(i46).length() + 55);
                            sb4.append("expected code book to start with [0x56, 0x43, 0x42] at ");
                            sb4.append(i46);
                            throw ra.a(null, sb4.toString());
                        }
                        int iF16 = yb1Var.f(16);
                        int iF17 = yb1Var.f(24);
                        if (yb1Var.e()) {
                            yb1Var.g(5);
                            for (int iF18 = 0; iF18 < iF17; iF18 += yb1Var.f(yv0.l(iF17 - iF18))) {
                            }
                        } else {
                            boolean zE2 = yb1Var.e();
                            for (int i47 = 0; i47 < iF17; i47++) {
                                if (!zE2) {
                                    yb1Var.g(5);
                                } else if (yb1Var.e()) {
                                    yb1Var.g(5);
                                }
                            }
                        }
                        int iF19 = yb1Var.f(i10);
                        if (iF19 > 2) {
                            StringBuilder sb5 = new StringBuilder(String.valueOf(iF19).length() + 42);
                            sb5.append("lookup type greater than 2 not decodable: ");
                            sb5.append(iF19);
                            throw ra.a(null, sb5.toString());
                        }
                        if (iF19 != 1) {
                            if (iF19 != 2) {
                                a3Var = a3Var;
                            }
                            i15++;
                            i14 = i17;
                            a3Var = a3Var;
                            i10 = 4;
                        } else {
                            i16 = iF19;
                        }
                        yb1Var.g(32);
                        yb1Var.g(32);
                        int iF20 = yb1Var.f(i10) + 1;
                        yb1Var.g(1);
                        yb1Var.g((int) ((i16 == 1 ? iF16 != 0 ? (long) Math.floor(Math.pow(iF17, 1.0d / ((double) iF16))) : 0L : ((long) iF17) * ((long) iF16)) * ((long) iF20)));
                        i15++;
                        i14 = i17;
                        a3Var = a3Var;
                        i10 = 4;
                    }
                }
            }
            this.f9727n = hxVar;
            if (hxVar == null) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            a3 a3Var3 = (a3) hxVar.f8821b;
            arrayList.add((byte[]) a3Var3.f6116g);
            arrayList.add((byte[]) hxVar.f8823d);
            d8 d8VarA = n3.a(v61.o((String[]) ((fl0) hxVar.f8822c).f8039b));
            nx1 nx1Var = new nx1();
            nx1Var.d("audio/ogg");
            nx1Var.e("audio/vorbis");
            nx1Var.f11032h = a3Var3.f6113d;
            nx1Var.f11033i = a3Var3.f6112c;
            nx1Var.G = a3Var3.f6110a;
            nx1Var.I = a3Var3.f6111b;
            nx1Var.f11040q = arrayList;
            nx1Var.f11034k = d8VarA;
            zuVar.f15778a = new jy1(nx1Var);
            return true;
        }
        yv0.C(1, bn0Var, false);
        bn0Var.i();
        int iK2 = bn0Var.K();
        int i48 = bn0Var.i();
        int iC = bn0Var.c();
        if (iC <= 0) {
            iC = -1;
        }
        int iC2 = bn0Var.c();
        int i49 = iC2 <= 0 ? -1 : iC2;
        bn0Var.c();
        int iK3 = bn0Var.K();
        int iPow = (int) Math.pow(2.0d, iK3 & 15);
        int iPow2 = (int) Math.pow(2.0d, (iK3 & 240) >> 4);
        bn0Var.K();
        byte[] bArrCopyOf = Arrays.copyOf(bn0Var.f6617a, bn0Var.f6619c);
        a3 a3Var4 = new a3();
        a3Var4.f6110a = iK2;
        a3Var4.f6111b = i48;
        a3Var4.f6112c = iC;
        a3Var4.f6113d = i49;
        a3Var4.f6114e = iPow;
        a3Var4.f6115f = iPow2;
        a3Var4.f6116g = bArrCopyOf;
        this.f9730q = a3Var4;
        hxVar = null;
        this.f9727n = hxVar;
        if (hxVar == null) {
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        a3 a3Var5 = (a3) hxVar.f8821b;
        arrayList2.add((byte[]) a3Var5.f6116g);
        arrayList2.add((byte[]) hxVar.f8823d);
        d8 d8VarA2 = n3.a(v61.o((String[]) ((fl0) hxVar.f8822c).f8039b));
        nx1 nx1Var2 = new nx1();
        nx1Var2.d("audio/ogg");
        nx1Var2.e("audio/vorbis");
        nx1Var2.f11032h = a3Var5.f6113d;
        nx1Var2.f11033i = a3Var5.f6112c;
        nx1Var2.G = a3Var5.f6110a;
        nx1Var2.I = a3Var5.f6111b;
        nx1Var2.f11040q = arrayList2;
        nx1Var2.f11034k = d8VarA2;
        zuVar.f15778a = new jy1(nx1Var2);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.j7
    public final void d(long j) {
        this.f9304g = j;
        this.f9729p = j != 0;
        a3 a3Var = this.f9730q;
        this.f9728o = a3Var != null ? a3Var.f6114e : 0;
    }
}
