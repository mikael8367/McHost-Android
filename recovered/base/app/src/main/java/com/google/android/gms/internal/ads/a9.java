package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a9 implements h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gl0 f6175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bn0 f6176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f6179f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f6180g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l3 f6181h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6182i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6183k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f6184l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public jy1 f6185m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f6186n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f6187o;

    public a9(String str, int i4, int i10, String str2) {
        this.f6174a = i10;
        switch (i10) {
            case 1:
                gl0 gl0Var = new gl0(new byte[16], 16);
                this.f6175b = gl0Var;
                this.f6176c = new bn0(gl0Var.f8314a);
                this.f6182i = 0;
                this.j = 0;
                this.f6183k = false;
                this.f6187o = -9223372036854775807L;
                this.f6177d = str;
                this.f6178e = i4;
                this.f6179f = str2;
                break;
            default:
                gl0 gl0Var2 = new gl0(new byte[128], 128);
                this.f6175b = gl0Var2;
                this.f6176c = new bn0(gl0Var2.f8314a);
                this.f6182i = 0;
                this.f6187o = -9223372036854775807L;
                this.f6177d = str;
                this.f6178e = i4;
                this.f6179f = str2;
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void a(r2 r2Var, ga gaVar) {
        switch (this.f6174a) {
            case 0:
                gaVar.a();
                gaVar.b();
                this.f6180g = gaVar.f8240e;
                gaVar.b();
                this.f6181h = r2Var.b(gaVar.f8239d, 1);
                break;
            default:
                gaVar.a();
                gaVar.b();
                this.f6180g = gaVar.f8240e;
                gaVar.b();
                this.f6181h = r2Var.b(gaVar.f8239d, 1);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void b(int i4, long j) {
        switch (this.f6174a) {
            case 0:
                this.f6187o = j;
                break;
            default:
                this.f6187o = j;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:173:0x032e  */
    /* JADX WARN: Code duplicated, block: B:195:0x0372  */
    /* JADX WARN: Code duplicated, block: B:52:0x0121  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.h9
    public final void c(bn0 bn0Var) {
        int i4;
        int i10;
        int i11;
        int i12;
        String str;
        int i13;
        int i14;
        byte b10;
        int iH;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        switch (this.f6174a) {
            case 0:
                this.f6181h.getClass();
                while (bn0Var.B() > 0) {
                    int i24 = this.f6182i;
                    bn0 bn0Var2 = this.f6176c;
                    if (i24 == 0) {
                        while (bn0Var.B() > 0) {
                            if (this.f6183k) {
                                int iK = bn0Var.K();
                                if (iK == 119) {
                                    this.f6183k = false;
                                    this.f6182i = 1;
                                    byte[] bArr = bn0Var2.f6617a;
                                    bArr[0] = 11;
                                    bArr[1] = 119;
                                    this.j = 2;
                                }
                                this.f6183k = iK == 11;
                            } else {
                                this.f6183k = bn0Var.K() == 11;
                            }
                            break;
                        }
                    } else if (i24 != 1) {
                        int iMin = Math.min(bn0Var.B(), this.f6186n - this.j);
                        this.f6181h.a(iMin, bn0Var);
                        int i25 = this.j + iMin;
                        this.j = i25;
                        if (i25 == this.f6186n) {
                            iz.N(this.f6187o != -9223372036854775807L);
                            this.f6181h.e(this.f6187o, 1, this.f6186n, 0, null);
                            this.f6187o += this.f6184l;
                            this.f6182i = 0;
                        }
                    } else {
                        byte[] bArr2 = bn0Var2.f6617a;
                        int iMin2 = Math.min(bn0Var.B(), 128 - this.j);
                        bn0Var.H(bArr2, this.j, iMin2);
                        int i26 = this.j + iMin2;
                        this.j = i26;
                        if (i26 == 128) {
                            gl0 gl0Var = this.f6175b;
                            gl0Var.d(0);
                            int[] iArr = iz.f9209e;
                            int[] iArr2 = iz.f9207c;
                            int i27 = (gl0Var.f8315b * 8) + gl0Var.f8316c;
                            gl0Var.f(40);
                            int iH2 = gl0Var.h(5);
                            gl0Var.d(i27);
                            if (iH2 > 10) {
                                gl0Var.f(16);
                                int iH3 = gl0Var.h(2);
                                if (iH3 == 0) {
                                    b10 = 0;
                                } else if (iH3 != 1) {
                                    b10 = iH3 != 2 ? (byte) -1 : (byte) 2;
                                } else {
                                    b10 = 1;
                                }
                                gl0Var.f(3);
                                int iH4 = gl0Var.h(11) + 1;
                                int iH5 = gl0Var.h(2);
                                if (iH5 == 3) {
                                    i14 = iz.f9208d[gl0Var.h(2)];
                                    iH = 3;
                                    i15 = 6;
                                } else {
                                    iH = gl0Var.h(2);
                                    int i28 = iz.f9206b[iH];
                                    i14 = iArr2[iH5];
                                    i15 = i28;
                                }
                                i13 = iH4 + iH4;
                                int i29 = (i13 * i14) / (i15 * 32);
                                int iH6 = gl0Var.h(3);
                                boolean zG = gl0Var.g();
                                i11 = iArr[iH6] + (zG ? 1 : 0);
                                gl0Var.f(10);
                                if (gl0Var.g()) {
                                    gl0Var.f(8);
                                }
                                if (iH6 == 0) {
                                    gl0Var.f(5);
                                    if (gl0Var.g()) {
                                        gl0Var.f(8);
                                    }
                                    i16 = 0;
                                    iH6 = 0;
                                } else {
                                    i16 = iH6;
                                }
                                if (b10 == 1) {
                                    if (gl0Var.g()) {
                                        gl0Var.f(16);
                                    }
                                    b10 = 1;
                                }
                                if (gl0Var.g()) {
                                    if (i16 > 2) {
                                        gl0Var.f(2);
                                    }
                                    if ((i16 & 1) == 0 || i16 <= 2) {
                                        i20 = 6;
                                    } else {
                                        i20 = 6;
                                        gl0Var.f(6);
                                    }
                                    if ((i16 & 4) != 0) {
                                        gl0Var.f(i20);
                                    }
                                    if (zG && gl0Var.g()) {
                                        gl0Var.f(5);
                                    }
                                    if (b10 == 0) {
                                        if (gl0Var.g()) {
                                            i21 = 6;
                                            gl0Var.f(6);
                                        } else {
                                            i21 = 6;
                                        }
                                        if (i16 == 0 && gl0Var.g()) {
                                            gl0Var.f(i21);
                                        }
                                        if (gl0Var.g()) {
                                            gl0Var.f(i21);
                                        }
                                        int iH7 = gl0Var.h(2);
                                        if (iH7 == 1) {
                                            gl0Var.f(5);
                                            i22 = 2;
                                        } else {
                                            if (iH7 == 2) {
                                                gl0Var.f(12);
                                            } else if (iH7 == 3) {
                                                int iH8 = gl0Var.h(5);
                                                if (gl0Var.g()) {
                                                    gl0Var.f(5);
                                                    if (gl0Var.g()) {
                                                        i23 = 4;
                                                        gl0Var.f(4);
                                                    } else {
                                                        i23 = 4;
                                                    }
                                                    if (gl0Var.g()) {
                                                        gl0Var.f(i23);
                                                    }
                                                    if (gl0Var.g()) {
                                                        gl0Var.f(i23);
                                                    }
                                                    if (gl0Var.g()) {
                                                        gl0Var.f(i23);
                                                    }
                                                    if (gl0Var.g()) {
                                                        gl0Var.f(i23);
                                                    }
                                                    if (gl0Var.g()) {
                                                        gl0Var.f(i23);
                                                    }
                                                    if (gl0Var.g()) {
                                                        gl0Var.f(i23);
                                                    }
                                                    if (gl0Var.g()) {
                                                        if (gl0Var.g()) {
                                                            gl0Var.f(i23);
                                                        }
                                                        if (gl0Var.g()) {
                                                            gl0Var.f(i23);
                                                        }
                                                    }
                                                }
                                                if (gl0Var.g()) {
                                                    gl0Var.f(5);
                                                    if (gl0Var.g()) {
                                                        gl0Var.f(7);
                                                        if (gl0Var.g()) {
                                                            gl0Var.f(8);
                                                            i22 = 2;
                                                        } else {
                                                            i22 = 2;
                                                        }
                                                    } else {
                                                        i22 = 2;
                                                    }
                                                } else {
                                                    i22 = 2;
                                                }
                                                gl0Var.f((iH8 + i22) * 8);
                                                gl0Var.k();
                                            }
                                            i22 = 2;
                                        }
                                        if (i16 < i22) {
                                            if (gl0Var.g()) {
                                                gl0Var.f(14);
                                            }
                                            if (iH6 == 0 && gl0Var.g()) {
                                                gl0Var.f(14);
                                            }
                                        }
                                        if (!gl0Var.g()) {
                                            i17 = iH;
                                        } else if (iH == 0) {
                                            gl0Var.f(5);
                                            i17 = 0;
                                        } else {
                                            for (int i30 = 0; i30 < i15; i30++) {
                                                if (gl0Var.g()) {
                                                    gl0Var.f(5);
                                                }
                                            }
                                            i17 = iH;
                                        }
                                        b10 = 0;
                                    } else {
                                        i17 = iH;
                                    }
                                } else {
                                    i17 = iH;
                                }
                                if (gl0Var.g()) {
                                    gl0Var.f(5);
                                    if (i16 == 2) {
                                        gl0Var.f(4);
                                        i16 = 2;
                                    }
                                    if (i16 >= 6) {
                                        gl0Var.f(2);
                                    }
                                    if (gl0Var.g()) {
                                        i19 = 8;
                                        gl0Var.f(8);
                                    } else {
                                        i19 = 8;
                                    }
                                    if (i16 == 0 && gl0Var.g()) {
                                        gl0Var.f(i19);
                                    }
                                    if (iH5 < 3) {
                                        gl0Var.e();
                                    }
                                }
                                if (b10 == 0 && i17 != 3) {
                                    gl0Var.e();
                                }
                                if (b10 == 2 && (i17 == 3 || gl0Var.g())) {
                                    i18 = 6;
                                    gl0Var.f(6);
                                } else {
                                    i18 = 6;
                                }
                                str = (gl0Var.g() && gl0Var.h(i18) == 1 && gl0Var.h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
                                i12 = i15 * 256;
                                i4 = i29;
                            } else {
                                gl0Var.f(32);
                                int iH9 = gl0Var.h(2);
                                String str2 = iH9 == 3 ? null : "audio/ac3";
                                int iH10 = gl0Var.h(6);
                                i4 = iz.f9210f[iH10 / 2] * 1000;
                                int I = iz.I(iH9, iH10);
                                gl0Var.f(8);
                                int iH11 = gl0Var.h(3);
                                if ((iH11 & 1) == 0 || iH11 == 1) {
                                    i10 = 2;
                                } else {
                                    i10 = 2;
                                    gl0Var.f(2);
                                }
                                if ((iH11 & 4) != 0) {
                                    gl0Var.f(i10);
                                }
                                if (iH11 == i10) {
                                    gl0Var.f(i10);
                                }
                                int i31 = iH9 < 3 ? iArr2[iH9] : -1;
                                i11 = iArr[iH11] + (gl0Var.g() ? 1 : 0);
                                i12 = 1536;
                                str = str2;
                                i13 = I;
                                i14 = i31;
                            }
                            jy1 jy1Var = this.f6185m;
                            if (jy1Var == null || i11 != jy1Var.H || i14 != jy1Var.J || !Objects.equals(str, jy1Var.f9560o)) {
                                nx1 nx1Var = new nx1();
                                nx1Var.f11025a = this.f6180g;
                                nx1Var.d(this.f6179f);
                                nx1Var.e(str);
                                nx1Var.G = i11;
                                nx1Var.I = i14;
                                nx1Var.f11028d = this.f6177d;
                                nx1Var.f11030f = this.f6178e;
                                nx1Var.f11033i = i4;
                                if ("audio/ac3".equals(str)) {
                                    nx1Var.f11032h = i4;
                                }
                                jy1 jy1Var2 = new jy1(nx1Var);
                                this.f6185m = jy1Var2;
                                this.f6181h.b(jy1Var2);
                            }
                            this.f6186n = i13;
                            this.f6184l = (((long) i12) * 1000000) / ((long) this.f6185m.J);
                            bn0Var2.E(0);
                            this.f6181h.a(128, bn0Var2);
                            this.f6182i = 2;
                        }
                    }
                }
                break;
            default:
                this.f6181h.getClass();
                while (bn0Var.B() > 0) {
                    int i32 = this.f6182i;
                    bn0 bn0Var3 = this.f6176c;
                    if (i32 == 0) {
                        while (true) {
                            if (bn0Var.B() > 0) {
                                if (this.f6183k) {
                                    int iK2 = bn0Var.K();
                                    this.f6183k = iK2 == 172;
                                    if (iK2 == 64) {
                                        Object[] objArr = iK2 == 65;
                                        this.f6182i = 1;
                                        byte[] bArr3 = bn0Var3.f6617a;
                                        bArr3[0] = -84;
                                        bArr3[1] = true == objArr ? (byte) 65 : (byte) 64;
                                        this.j = 2;
                                    } else if (iK2 == 65) {
                                    }
                                    this.f6182i = 1;
                                    byte[] bArr4 = bn0Var3.f6617a;
                                    bArr4[0] = -84;
                                    bArr4[1] = true == objArr ? (byte) 65 : (byte) 64;
                                    this.j = 2;
                                } else {
                                    this.f6183k = bn0Var.K() == 172;
                                }
                            }
                        }
                    } else if (i32 != 1) {
                        int iMin3 = Math.min(bn0Var.B(), this.f6186n - this.j);
                        this.f6181h.a(iMin3, bn0Var);
                        int i33 = this.j + iMin3;
                        this.j = i33;
                        if (i33 == this.f6186n) {
                            iz.N(this.f6187o != -9223372036854775807L);
                            this.f6181h.e(this.f6187o, 1, this.f6186n, 0, null);
                            this.f6187o += this.f6184l;
                            this.f6182i = 0;
                        }
                    } else {
                        byte[] bArr5 = bn0Var3.f6617a;
                        int iMin4 = Math.min(bn0Var.B(), 16 - this.j);
                        bn0Var.H(bArr5, this.j, iMin4);
                        int i34 = this.j + iMin4;
                        this.j = i34;
                        if (i34 == 16) {
                            gl0 gl0Var2 = this.f6175b;
                            gl0Var2.d(0);
                            y0 y0VarT = s80.t(gl0Var2);
                            int i35 = y0VarT.f14685a;
                            jy1 jy1Var3 = this.f6185m;
                            if (jy1Var3 == null || jy1Var3.H != 2 || i35 != jy1Var3.J || !"audio/ac4".equals(jy1Var3.f9560o)) {
                                nx1 nx1Var2 = new nx1();
                                nx1Var2.f11025a = this.f6180g;
                                nx1Var2.d(this.f6179f);
                                nx1Var2.e("audio/ac4");
                                nx1Var2.G = 2;
                                nx1Var2.I = i35;
                                nx1Var2.f11028d = this.f6177d;
                                nx1Var2.f11030f = this.f6178e;
                                jy1 jy1Var4 = new jy1(nx1Var2);
                                this.f6185m = jy1Var4;
                                this.f6181h.b(jy1Var4);
                            }
                            this.f6186n = y0VarT.f14686b;
                            this.f6184l = (((long) y0VarT.f14687c) * 1000000) / ((long) this.f6185m.J);
                            bn0Var3.E(0);
                            this.f6181h.a(16, bn0Var3);
                            this.f6182i = 2;
                        }
                    }
                }
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void zza() {
        switch (this.f6174a) {
            case 0:
                this.f6182i = 0;
                this.j = 0;
                this.f6183k = false;
                this.f6187o = -9223372036854775807L;
                break;
            default:
                this.f6182i = 0;
                this.j = 0;
                this.f6183k = false;
                this.f6187o = -9223372036854775807L;
                break;
        }
    }
}
