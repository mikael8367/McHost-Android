package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m9 implements h9 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f10509l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ca f10510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bn0 f10511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean[] f10512c = new boolean[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k9 f10513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v9 f10514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l9 f10515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f10516g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f10517h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l3 f10518i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f10519k;

    public m9(ca caVar) {
        this.f10510a = caVar;
        k9 k9Var = new k9();
        k9Var.f9755e = new byte[128];
        this.f10513d = k9Var;
        this.f10519k = -9223372036854775807L;
        this.f10514e = new v9(178);
        this.f10511b = new bn0();
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void a(r2 r2Var, ga gaVar) {
        gaVar.a();
        gaVar.b();
        this.f10517h = gaVar.f8240e;
        gaVar.b();
        l3 l3VarB = r2Var.b(gaVar.f8239d, 2);
        this.f10518i = l3VarB;
        this.f10515f = new l9(l3VarB);
        this.f10510a.a(r2Var, gaVar);
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void b(int i4, long j) {
        this.f10519k = j;
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void c(bn0 bn0Var) {
        v9 v9Var;
        k9 k9Var;
        int i4;
        int i10;
        boolean z2;
        boolean z8;
        int i11;
        int i12;
        float f10;
        this.f10515f.getClass();
        this.f10518i.getClass();
        int i13 = bn0Var.f6618b;
        int i14 = bn0Var.f6619c;
        byte[] bArr = bn0Var.f6617a;
        this.f10516g += (long) bn0Var.B();
        this.f10518i.a(bn0Var.B(), bn0Var);
        while (true) {
            int iO = iz.O(bArr, i13, i14, this.f10512c);
            v9Var = this.f10514e;
            k9Var = this.f10513d;
            if (iO == i14) {
                break;
            }
            int i15 = iO + 3;
            byte b10 = bn0Var.f6617a[i15];
            int i16 = b10 & 255;
            int i17 = iO - i13;
            if (this.j) {
                i4 = i14;
            } else {
                if (i17 > 0) {
                    k9Var.a(bArr, i13, iO);
                }
                int i18 = i17 < 0 ? -i17 : 0;
                int i19 = k9Var.f9752b;
                if (i19 != 0) {
                    i4 = i14;
                    if (i19 == 1) {
                        i12 = 0;
                        if (i16 != 181) {
                            yv0.A("H263Reader", "Unexpected start code value");
                            k9Var.f9751a = false;
                            k9Var.f9753c = 0;
                            k9Var.f9752b = 0;
                        } else {
                            k9Var.f9752b = 2;
                        }
                    } else if (i19 == 2) {
                        i12 = 0;
                        if (i16 > 31) {
                            yv0.A("H263Reader", "Unexpected start code value");
                            k9Var.f9751a = false;
                            k9Var.f9753c = 0;
                            k9Var.f9752b = 0;
                        } else {
                            k9Var.f9752b = 3;
                        }
                    } else if (i19 != 3) {
                        if (i16 == 179 || i16 == 181) {
                            k9Var.f9753c -= i18;
                            k9Var.f9751a = false;
                            l3 l3Var = this.f10518i;
                            int i20 = k9Var.f9754d;
                            String str = this.f10517h;
                            str.getClass();
                            byte[] bArrCopyOf = Arrays.copyOf(k9Var.f9755e, k9Var.f9753c);
                            gl0 gl0Var = new gl0(bArrCopyOf, bArrCopyOf.length);
                            gl0Var.l(i20);
                            gl0Var.l(4);
                            gl0Var.e();
                            gl0Var.f(8);
                            if (gl0Var.g()) {
                                gl0Var.f(4);
                                gl0Var.f(3);
                            }
                            int iH = gl0Var.h(4);
                            if (iH == 15) {
                                int iH2 = gl0Var.h(8);
                                int iH3 = gl0Var.h(8);
                                if (iH3 == 0) {
                                    yv0.A("H263Reader", "Invalid aspect ratio");
                                    f10 = 1.0f;
                                } else {
                                    f10 = iH2 / iH3;
                                }
                            } else if (iH < 7) {
                                f10 = f10509l[iH];
                            } else {
                                yv0.A("H263Reader", "Invalid aspect ratio");
                                f10 = 1.0f;
                            }
                            if (gl0Var.g()) {
                                gl0Var.f(2);
                                gl0Var.f(1);
                                if (gl0Var.g()) {
                                    gl0Var.f(15);
                                    gl0Var.e();
                                    gl0Var.f(15);
                                    gl0Var.e();
                                    gl0Var.f(15);
                                    gl0Var.e();
                                    gl0Var.f(3);
                                    gl0Var.f(11);
                                    gl0Var.e();
                                    gl0Var.f(15);
                                    gl0Var.e();
                                }
                            }
                            if (gl0Var.h(2) != 0) {
                                yv0.A("H263Reader", "Unhandled video object layer shape");
                            }
                            gl0Var.e();
                            int iH4 = gl0Var.h(16);
                            gl0Var.e();
                            if (gl0Var.g()) {
                                if (iH4 == 0) {
                                    yv0.A("H263Reader", "Invalid vop_increment_time_resolution");
                                } else {
                                    int i21 = iH4 - 1;
                                    int i22 = 0;
                                    while (i21 > 0) {
                                        i21 >>= 1;
                                        i22++;
                                    }
                                    gl0Var.f(i22);
                                }
                            }
                            gl0Var.e();
                            int iH5 = gl0Var.h(13);
                            gl0Var.e();
                            int iH6 = gl0Var.h(13);
                            gl0Var.e();
                            gl0Var.e();
                            nx1 nx1Var = new nx1();
                            nx1Var.f11025a = str;
                            nx1Var.d("video/mp2t");
                            nx1Var.e("video/mp4v-es");
                            nx1Var.f11044u = iH5;
                            nx1Var.f11045v = iH6;
                            nx1Var.B = f10;
                            nx1Var.f11040q = Collections.singletonList(bArrCopyOf);
                            l3Var.b(new jy1(nx1Var));
                            this.j = true;
                        } else {
                            i12 = 0;
                        }
                    } else if ((b10 & 240) != 32) {
                        yv0.A("H263Reader", "Unexpected start code value");
                        i12 = 0;
                        k9Var.f9751a = false;
                        k9Var.f9753c = 0;
                        k9Var.f9752b = 0;
                    } else {
                        i12 = 0;
                        k9Var.f9754d = k9Var.f9753c;
                        k9Var.f9752b = 4;
                    }
                } else {
                    i4 = i14;
                    i12 = 0;
                    if (i16 == 176) {
                        k9Var.f9752b = 1;
                        k9Var.f9751a = true;
                    }
                }
                k9Var.a(k9.f9750f, i12, 3);
            }
            this.f10515f.a(bArr, i13, iO);
            if (i17 > 0) {
                v9Var.d(bArr, i13, iO);
                i10 = 0;
            } else {
                i10 = -i17;
            }
            if (v9Var.e(i10)) {
                int iC = iz.c(v9Var.f13831d, (byte[]) v9Var.f13832e);
                String str2 = zr0.f15760a;
                byte[] bArr2 = (byte[]) v9Var.f13832e;
                bn0 bn0Var2 = this.f10511b;
                bn0Var2.z(iC, bArr2);
                this.f10510a.b(this.f10519k, bn0Var2);
            }
            if (i16 == 178) {
                z2 = true;
                if (bn0Var.f6617a[iO + 2] == 1) {
                    v9Var.c(178);
                }
                i16 = 178;
            } else {
                z2 = true;
            }
            int i23 = i4 - iO;
            this.f10515f.b(i23, this.f10516g - ((long) i23), this.j);
            l9 l9Var = this.f10515f;
            long j = this.f10519k;
            l9Var.f10071e = i16;
            l9Var.f10070d = false;
            if (i16 == 182) {
                z8 = z2;
                i11 = i16;
            } else if (i16 == 179) {
                z8 = z2;
                i11 = 179;
            } else {
                i11 = i16;
                z8 = false;
            }
            l9Var.f10068b = z8;
            l9Var.f10069c = i11 == 182 ? z2 : false;
            l9Var.f10072f = 0;
            l9Var.f10074h = j;
            i13 = i15;
            i14 = i4;
        }
        if (!this.j) {
            k9Var.a(bArr, i13, i14);
        }
        this.f10515f.a(bArr, i13, i14);
        v9Var.d(bArr, i13, i14);
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void zza() {
        iz.R(this.f10512c);
        k9 k9Var = this.f10513d;
        k9Var.f9751a = false;
        k9Var.f9753c = 0;
        k9Var.f9752b = 0;
        l9 l9Var = this.f10515f;
        if (l9Var != null) {
            l9Var.f10068b = false;
            l9Var.f10069c = false;
            l9Var.f10070d = false;
            l9Var.f10071e = -1;
        }
        this.f10514e.a();
        this.f10516g = 0L;
        this.f10519k = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void zzm() {
        l9 l9Var = this.f10515f;
        l9Var.getClass();
        l9Var.b(0, this.f10516g, this.j);
        l9 l9Var2 = this.f10515f;
        l9Var2.f10068b = false;
        l9Var2.f10069c = false;
        l9Var2.f10070d = false;
        l9Var2.f10071e = -1;
    }
}
