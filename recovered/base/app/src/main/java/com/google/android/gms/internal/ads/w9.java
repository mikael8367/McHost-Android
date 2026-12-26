package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w9 implements ha {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h9 f14135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gl0 f14136b = new gl0(new byte[10], 10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14137c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public xq0 f14139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14141g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f14142h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14143i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f14144k;

    public w9(h9 h9Var) {
        this.f14135a = h9Var;
    }

    @Override // com.google.android.gms.internal.ads.ha
    public final void a(int i4, bn0 bn0Var) {
        int i10;
        int i11;
        int i12;
        int i13;
        long jC;
        this.f14139e.getClass();
        int i14 = i4 & 1;
        h9 h9Var = this.f14135a;
        int i15 = 0;
        int i16 = -1;
        int i17 = 2;
        int i18 = 1;
        if (i14 != 0) {
            int i19 = this.f14137c;
            if (i19 != 0 && i19 != 1) {
                if (i19 != 2) {
                    int i20 = this.j;
                    if (i20 != -1) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i20).length() + 48);
                        sb2.append("Unexpected start indicator: expected ");
                        sb2.append(i20);
                        sb2.append(" more bytes");
                        yv0.A("PesReader", sb2.toString());
                    }
                    h9Var.zzf();
                } else {
                    yv0.A("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            if (bn0Var.f6619c == 0) {
                h9Var.zzm();
            }
            this.f14137c = 1;
            this.f14138d = 0;
        }
        int i21 = i4;
        while (bn0Var.B() > 0) {
            int i22 = this.f14137c;
            if (i22 != 0) {
                gl0 gl0Var = this.f14136b;
                if (i22 != i18) {
                    if (i22 != i17) {
                        int iB = bn0Var.B();
                        int i23 = this.j;
                        int i24 = i23 == i16 ? i15 : iB - i23;
                        if (i24 > 0) {
                            iB -= i24;
                            bn0Var.C(bn0Var.f6618b + iB);
                        }
                        h9Var.c(bn0Var);
                        int i25 = this.j;
                        if (i25 != i16) {
                            int i26 = i25 - iB;
                            this.j = i26;
                            if (i26 == 0) {
                                h9Var.zzf();
                                this.f14137c = i18;
                                this.f14138d = i15;
                            }
                        }
                    } else {
                        if (c(bn0Var, gl0Var.f8314a, Math.min(10, this.f14143i)) && c(bn0Var, null, this.f14143i)) {
                            gl0Var.d(i15);
                            if (this.f14140f) {
                                gl0Var.f(4);
                                long jH = gl0Var.h(3);
                                gl0Var.f(i18);
                                int iH = gl0Var.h(15) << 15;
                                gl0Var.f(i18);
                                long jH2 = gl0Var.h(15);
                                gl0Var.f(i18);
                                if (!this.f14142h && this.f14141g) {
                                    gl0Var.f(4);
                                    long jH3 = ((long) gl0Var.h(3)) << 30;
                                    gl0Var.f(i18);
                                    int iH2 = gl0Var.h(15) << 15;
                                    gl0Var.f(i18);
                                    long jH4 = gl0Var.h(15);
                                    gl0Var.f(i18);
                                    this.f14139e.c(jH3 | ((long) iH2) | jH4);
                                    this.f14142h = true;
                                }
                                jC = this.f14139e.c((jH << 30) | ((long) iH) | jH2);
                            } else {
                                jC = -9223372036854775807L;
                            }
                            i21 |= true != this.f14144k ? 0 : 4;
                            h9Var.b(i21, jC);
                            this.f14137c = 3;
                            i15 = 0;
                            this.f14138d = 0;
                            i16 = -1;
                            i17 = 2;
                            i18 = 1;
                        }
                    }
                    int i27 = i16;
                    i10 = i15;
                    i11 = i27;
                    i12 = i18;
                } else if (c(bn0Var, gl0Var.f8314a, 9)) {
                    gl0Var.d(i15);
                    int iH3 = gl0Var.h(24);
                    i12 = 1;
                    if (iH3 != 1) {
                        a4.a.s(new StringBuilder(String.valueOf(iH3).length() + 30), "Unexpected start code prefix: ", iH3, "PesReader");
                        i11 = -1;
                        this.j = -1;
                        i13 = 0;
                        i17 = 2;
                    } else {
                        gl0Var.f(8);
                        int iH4 = gl0Var.h(16);
                        gl0Var.f(5);
                        this.f14144k = gl0Var.g();
                        i17 = 2;
                        gl0Var.f(2);
                        this.f14140f = gl0Var.g();
                        this.f14141g = gl0Var.g();
                        gl0Var.f(6);
                        int iH5 = gl0Var.h(8);
                        this.f14143i = iH5;
                        if (iH4 == 0) {
                            this.j = -1;
                            i13 = 2;
                            i11 = -1;
                        } else {
                            int i28 = (iH4 - 3) - iH5;
                            this.j = i28;
                            if (i28 < 0) {
                                a4.a.s(new StringBuilder(String.valueOf(i28).length() + 36), "Found negative packet payload size: ", i28, "PesReader");
                                i11 = -1;
                                this.j = -1;
                            } else {
                                i11 = -1;
                            }
                            i13 = 2;
                        }
                    }
                    this.f14137c = i13;
                    i10 = 0;
                    this.f14138d = 0;
                } else {
                    i10 = i15;
                    i11 = -1;
                    i17 = 2;
                    i12 = 1;
                }
            } else {
                int i29 = i16;
                i10 = i15;
                i11 = i29;
                i12 = i18;
                bn0Var.G(bn0Var.B());
            }
            int i30 = i10;
            i16 = i11;
            i15 = i30;
            i18 = i12;
        }
    }

    @Override // com.google.android.gms.internal.ads.ha
    public final void b(xq0 xq0Var, r2 r2Var, ga gaVar) {
        this.f14139e = xq0Var;
        this.f14135a.a(r2Var, gaVar);
    }

    public final boolean c(bn0 bn0Var, byte[] bArr, int i4) {
        int iMin = Math.min(bn0Var.B(), i4 - this.f14138d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            bn0Var.G(iMin);
        } else {
            bn0Var.H(bArr, this.f14138d, iMin);
        }
        int i10 = this.f14138d + iMin;
        this.f14138d = i10;
        return i10 == i4;
    }

    @Override // com.google.android.gms.internal.ads.ha
    public final void zzb() {
        this.f14137c = 0;
        this.f14138d = 0;
        this.f14142h = false;
        this.f14135a.zza();
    }
}
