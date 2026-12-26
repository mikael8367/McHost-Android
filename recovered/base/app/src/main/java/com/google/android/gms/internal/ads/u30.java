package com.google.android.gms.internal.ads;

import com.unity3d.ads.gatewayclient.CommonGatewayClient;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u30 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f13455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f13456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f13457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f13459g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f13460h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i30 f13461i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13462k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f13463l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f13464m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f13465n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f13466o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f13467p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public double f13468q;

    public u30(int i4, int i10, float f10, float f11, int i11, boolean z2) {
        this.f13453a = i4;
        this.f13454b = i10;
        this.f13455c = f10;
        this.f13456d = f11;
        this.f13457e = i4 / i11;
        this.f13458f = i4 / CommonGatewayClient.CODE_400;
        int i12 = i4 / 65;
        this.f13459g = i12;
        this.f13460h = i12 + i12;
        this.f13461i = z2 ? new z20(this) : new l30(this);
    }

    public final void a(int i4, int i10) {
        i30 i30Var = this.f13461i;
        i30Var.c(i10);
        Object objZzr = i30Var.zzr();
        Object objA = i30Var.a();
        int i11 = this.f13462k;
        int i12 = this.f13454b;
        System.arraycopy(objZzr, i4 * i12, objA, i11 * i12, i10 * i12);
        this.f13462k += i10;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:51:0x0104  */
    /* JADX WARN: Code duplicated, block: B:53:0x0110  */
    /* JADX WARN: Code duplicated, block: B:54:0x0126  */
    public final void b() {
        int i4;
        float f10;
        int iK;
        int i10;
        int i11;
        double d10;
        int i12;
        double d11;
        int i13;
        double d12;
        int i14;
        double d13;
        int i15;
        int iRound;
        float f11;
        int i16;
        int i17;
        long j;
        long j10;
        float f12 = this.f13455c;
        float f13 = this.f13456d;
        double d14 = f12 / f13;
        int i18 = this.f13462k;
        int i19 = this.f13453a;
        int i20 = this.f13454b;
        i30 i30Var = this.f13461i;
        int i21 = 1;
        if (d14 > 1.0000100135803223d || d14 < 0.9999899864196777d) {
            int i22 = this.j;
            int i23 = this.f13460h;
            if (i22 >= i23) {
                int i24 = 0;
                while (true) {
                    int i25 = this.f13466o;
                    if (i25 > 0) {
                        int iMin = Math.min(i23, i25);
                        a(i24, iMin);
                        this.f13466o -= iMin;
                        i24 += iMin;
                        f10 = f13;
                        d11 = d14;
                        i13 = i23;
                    } else {
                        int i26 = i19 > 4000 ? i19 / 4000 : i21;
                        int i27 = this.f13459g;
                        int i28 = this.f13458f;
                        if (i20 == i21) {
                            if (i26 == i21) {
                                iK = i30Var.d(i24, i28, i27);
                                f10 = f13;
                                i4 = i21;
                            } else {
                                i4 = i21;
                            }
                            if (i30Var.zzc()) {
                                i10 = this.f13467p;
                            } else {
                                i10 = iK;
                            }
                            i11 = i24 + i10;
                            i30Var.zzi();
                            this.f13467p = iK;
                            d10 = i10;
                            if (d14 > 1.0d) {
                                d13 = d14 - 1.0d;
                                if (d14 >= 2.0d) {
                                    d11 = d14;
                                    int i29 = i10;
                                    double d15 = (d10 / d13) + this.f13468q;
                                    iRound = (int) Math.round(d15);
                                    i15 = i29;
                                    this.f13468q = d15 - ((double) iRound);
                                } else {
                                    i15 = i10;
                                    d11 = d14;
                                    double d16 = ((d10 * (2.0d - d11)) / d13) + this.f13468q;
                                    int iRound2 = (int) Math.round(d16);
                                    this.f13466o = iRound2;
                                    this.f13468q = d16 - ((double) iRound2);
                                    iRound = i15;
                                }
                                i30Var.c(iRound);
                                int i30 = i23;
                                int i31 = iRound;
                                i30Var.g(i31, i4, this.f13462k, i24, i11);
                                this.f13462k += i31;
                                i13 = i30;
                                i24 = i15 + i31 + i24;
                            } else {
                                i12 = i10;
                                d11 = d14;
                                i13 = i23;
                                d12 = 1.0d - d11;
                                if (d11 < 0.5d) {
                                    double d17 = ((d10 * d11) / d12) + this.f13468q;
                                    int iRound3 = (int) Math.round(d17);
                                    this.f13468q = d17 - ((double) iRound3);
                                    i14 = iRound3;
                                } else {
                                    double d18 = ((d10 * ((d11 + d11) - 1.0d)) / d12) + this.f13468q;
                                    int iRound4 = (int) Math.round(d18);
                                    this.f13466o = iRound4;
                                    this.f13468q = d18 - ((double) iRound4);
                                    i14 = i12;
                                }
                                int i32 = i12 + i14;
                                i30Var.c(i32);
                                System.arraycopy(i30Var.zzr(), i24 * i4, i30Var.a(), this.f13462k * i4, i12 * i4);
                                int i33 = i24;
                                i30Var.g(i14, i4, this.f13462k + i12, i11, i33);
                                this.f13462k += i32;
                                i24 = i33 + i14;
                            }
                        } else {
                            i4 = i20;
                        }
                        i30Var.h(i24, i26);
                        f10 = f13;
                        int iK2 = i30Var.k(i28 / i26, i27 / i26);
                        if (i26 != 1) {
                            int i34 = iK2 * i26;
                            int i35 = i26 * 4;
                            int i36 = i34 - i35;
                            if (i36 >= i28) {
                                i28 = i36;
                            }
                            int i37 = i34 + i35;
                            if (i37 <= i27) {
                                i27 = i37;
                            }
                            if (i4 == 1) {
                                iK = i30Var.d(i24, i28, i27);
                            } else {
                                i30Var.h(i24, 1);
                                iK = i30Var.k(i28, i27);
                            }
                        } else {
                            iK = iK2;
                        }
                        if (i30Var.zzc()) {
                            i10 = this.f13467p;
                        } else {
                            i10 = iK;
                        }
                        i11 = i24 + i10;
                        i30Var.zzi();
                        this.f13467p = iK;
                        d10 = i10;
                        if (d14 > 1.0d) {
                            d13 = d14 - 1.0d;
                            if (d14 >= 2.0d) {
                                d11 = d14;
                                int i210 = i10;
                                double d19 = (d10 / d13) + this.f13468q;
                                iRound = (int) Math.round(d19);
                                i15 = i210;
                                this.f13468q = d19 - ((double) iRound);
                            } else {
                                i15 = i10;
                                d11 = d14;
                                double d110 = ((d10 * (2.0d - d11)) / d13) + this.f13468q;
                                int iRound5 = (int) Math.round(d110);
                                this.f13466o = iRound5;
                                this.f13468q = d110 - ((double) iRound5);
                                iRound = i15;
                            }
                            i30Var.c(iRound);
                            int i38 = i23;
                            int i39 = iRound;
                            i30Var.g(i39, i4, this.f13462k, i24, i11);
                            this.f13462k += i39;
                            i13 = i38;
                            i24 = i15 + i39 + i24;
                        } else {
                            i12 = i10;
                            d11 = d14;
                            i13 = i23;
                            d12 = 1.0d - d11;
                            if (d11 < 0.5d) {
                                double d111 = ((d10 * d11) / d12) + this.f13468q;
                                int iRound6 = (int) Math.round(d111);
                                this.f13468q = d111 - ((double) iRound6);
                                i14 = iRound6;
                            } else {
                                double d112 = ((d10 * ((d11 + d11) - 1.0d)) / d12) + this.f13468q;
                                int iRound7 = (int) Math.round(d112);
                                this.f13466o = iRound7;
                                this.f13468q = d112 - ((double) iRound7);
                                i14 = i12;
                            }
                            int i310 = i12 + i14;
                            i30Var.c(i310);
                            System.arraycopy(i30Var.zzr(), i24 * i4, i30Var.a(), this.f13462k * i4, i12 * i4);
                            int i311 = i24;
                            i30Var.g(i14, i4, this.f13462k + i12, i11, i311);
                            this.f13462k += i310;
                            i24 = i311 + i14;
                        }
                    }
                    if (i24 + i13 > i22) {
                        break;
                    }
                    f13 = f10;
                    i23 = i13;
                    d14 = d11;
                    i21 = 1;
                }
                int i40 = this.j - i24;
                System.arraycopy(i30Var.zzr(), i24 * i20, i30Var.zzr(), 0, i40 * i20);
                this.j = i40;
            }
            f11 = this.f13457e * f10;
            if (f11 != 1.0f || this.f13462k == i18) {
            }
            long j11 = (long) (i19 / f11);
            long j12 = i19;
            while (j11 != 0 && j12 != 0 && j11 % 2 == 0 && j12 % 2 == 0) {
                j11 /= 2;
                j12 /= 2;
            }
            int i41 = this.f13462k - i18;
            i30Var.f(i41);
            System.arraycopy(i30Var.a(), i18 * i20, i30Var.zzp(), this.f13463l * i20, i41 * i20);
            this.f13462k = i18;
            this.f13463l += i41;
            int i42 = 0;
            while (true) {
                i16 = this.f13463l - 1;
                if (i42 >= i16) {
                    break;
                }
                while (true) {
                    i17 = this.f13464m + 1;
                    j = i17;
                    long j13 = j * j11;
                    j10 = this.f13465n;
                    if (j13 <= j10 * j12) {
                        break;
                    }
                    i30Var.c(1);
                    i30Var.e(i42, j12, j11);
                    this.f13465n++;
                    this.f13462k++;
                }
                this.f13464m = i17;
                if (j == j12) {
                    this.f13464m = 0;
                    iz.N(j10 == j11);
                    this.f13465n = 0;
                }
                i42++;
            }
            if (i16 != 0) {
                System.arraycopy(i30Var.zzp(), i16 * i20, i30Var.zzp(), 0, (this.f13463l - i16) * i20);
                this.f13463l -= i16;
                return;
            }
            return;
        }
        a(0, this.j);
        this.j = 0;
        f10 = f13;
        f11 = this.f13457e * f10;
        if (f11 != 1.0f) {
        }
    }
}
