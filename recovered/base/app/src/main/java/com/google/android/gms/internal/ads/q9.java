package com.google.android.gms.internal.ads;

import com.unity3d.services.core.device.MimeTypes;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q9 implements h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ca f11954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l3 f11956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p9 f11957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11958e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f11964l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f11959f = new boolean[3];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v9 f11960g = new v9(32);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v9 f11961h = new v9(33);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v9 f11962i = new v9(34);
    public final v9 j = new v9(39);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final v9 f11963k = new v9(40);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f11965m = -9223372036854775807L;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final bn0 f11966n = new bn0();

    public q9(ca caVar) {
        this.f11954a = caVar;
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void a(r2 r2Var, ga gaVar) {
        gaVar.a();
        gaVar.b();
        this.f11955b = gaVar.f8240e;
        gaVar.b();
        l3 l3VarB = r2Var.b(gaVar.f8239d, 2);
        this.f11956c = l3VarB;
        this.f11957d = new p9(l3VarB);
        this.f11954a.a(r2Var, gaVar);
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void b(int i4, long j) {
        this.f11965m = j;
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void c(bn0 bn0Var) {
        this.f11956c.getClass();
        String str = zr0.f15760a;
        while (bn0Var.B() > 0) {
            int i4 = bn0Var.f6618b;
            int i10 = bn0Var.f6619c;
            byte[] bArr = bn0Var.f6617a;
            this.f11964l += (long) bn0Var.B();
            this.f11956c.a(bn0Var.B(), bn0Var);
            while (i4 < i10) {
                int iO = iz.O(bArr, i4, i10, this.f11959f);
                if (iO == i10) {
                    e(bArr, i4, i10);
                    return;
                }
                int i11 = bArr[iO + 3] & 126;
                int i12 = 3;
                if (iO > 0) {
                    int i13 = iO - 1;
                    if (bArr[i13] == 0) {
                        i12 = 4;
                        iO = i13;
                    }
                }
                int i14 = iO - i4;
                if (i14 > 0) {
                    e(bArr, i4, iO);
                }
                int i15 = i10 - iO;
                long j = this.f11964l - ((long) i15);
                f(i15, i14 < 0 ? -i14 : 0, j, this.f11965m);
                d(i15, i11 >> 1, j, this.f11965m);
                i4 = iO + i12;
            }
        }
    }

    public final void d(int i4, int i10, long j, long j10) {
        p9 p9Var = this.f11957d;
        boolean z2 = this.f11958e;
        p9Var.f11568g = false;
        p9Var.f11569h = false;
        p9Var.f11566e = j10;
        p9Var.f11565d = 0;
        p9Var.f11563b = j;
        if (i10 >= 32 && i10 != 40) {
            if (p9Var.f11570i && !p9Var.j) {
                if (z2) {
                    p9Var.a(i4);
                }
                p9Var.f11570i = false;
            }
            if (i10 <= 35 || i10 == 39) {
                p9Var.f11569h = !p9Var.j;
                p9Var.j = true;
            }
        }
        boolean z8 = i10 >= 16 && i10 <= 21;
        p9Var.f11564c = z8;
        p9Var.f11567f = z8 || i10 <= 9;
        if (!this.f11958e) {
            this.f11960g.c(i10);
            this.f11961h.c(i10);
            this.f11962i.c(i10);
        }
        this.j.c(i10);
        this.f11963k.c(i10);
    }

    public final void e(byte[] bArr, int i4, int i10) {
        p9 p9Var = this.f11957d;
        if (p9Var.f11567f) {
            int i11 = p9Var.f11565d;
            int i12 = (i4 + 2) - i11;
            if (i12 < i10) {
                p9Var.f11568g = (bArr[i12] & 128) != 0;
                p9Var.f11567f = false;
            } else {
                p9Var.f11565d = (i10 - i4) + i11;
            }
        }
        if (!this.f11958e) {
            this.f11960g.d(bArr, i4, i10);
            this.f11961h.d(bArr, i4, i10);
            this.f11962i.d(bArr, i4, i10);
        }
        this.j.d(bArr, i4, i10);
        this.f11963k.d(bArr, i4, i10);
    }

    public final void f(int i4, int i10, long j, long j10) {
        ba0 ba0Var = this.f11954a.f6841d;
        p9 p9Var = this.f11957d;
        boolean z2 = this.f11958e;
        if (p9Var.j && p9Var.f11568g) {
            p9Var.f11573m = p9Var.f11564c;
            p9Var.j = false;
        } else if (p9Var.f11569h || p9Var.f11568g) {
            if (z2 && p9Var.f11570i) {
                p9Var.a(i4 + ((int) (j - p9Var.f11563b)));
            }
            p9Var.f11571k = p9Var.f11563b;
            p9Var.f11572l = p9Var.f11566e;
            p9Var.f11573m = p9Var.f11564c;
            p9Var.f11570i = true;
        }
        if (!this.f11958e) {
            v9 v9Var = this.f11960g;
            v9Var.e(i10);
            v9 v9Var2 = this.f11961h;
            v9Var2.e(i10);
            v9 v9Var3 = this.f11962i;
            v9Var3.e(i10);
            if (v9Var.f13830c && v9Var2.f13830c && v9Var3.f13830c) {
                String str = this.f11955b;
                int i11 = v9Var.f13831d;
                byte[] bArr = new byte[v9Var2.f13831d + i11 + v9Var3.f13831d];
                System.arraycopy((byte[]) v9Var.f13832e, 0, bArr, 0, i11);
                System.arraycopy((byte[]) v9Var2.f13832e, 0, bArr, v9Var.f13831d, v9Var2.f13831d);
                System.arraycopy((byte[]) v9Var3.f13832e, 0, bArr, v9Var.f13831d + v9Var2.f13831d, v9Var3.f13831d);
                String strA = null;
                r21 r21VarM = iz.M((byte[]) v9Var2.f13832e, 3, v9Var2.f13831d, null);
                y01 y01Var = r21VarM.f12264b;
                if (y01Var != null) {
                    int i12 = y01Var.f14697f;
                    int[] iArr = y01Var.f14696e;
                    int i13 = y01Var.f14695d;
                    strA = eb0.a(y01Var.f14692a, y01Var.f14693b, y01Var.f14694c, i13, iArr, i12);
                }
                nx1 nx1Var = new nx1();
                nx1Var.f11025a = str;
                nx1Var.d("video/mp2t");
                nx1Var.e(MimeTypes.VIDEO_H265);
                nx1Var.j = strA;
                nx1Var.f11044u = r21VarM.f12267e;
                nx1Var.f11045v = r21VarM.f12268f;
                nx1Var.f11046w = r21VarM.f12269g;
                nx1Var.f11047x = r21VarM.f12270h;
                nx1Var.E = new bm1(r21VarM.f12272k, r21VarM.f12273l, r21VarM.f12274m, null, r21VarM.f12265c + 8, r21VarM.f12266d + 8);
                nx1Var.B = r21VarM.f12271i;
                nx1Var.f11039p = r21VarM.j;
                nx1Var.F = r21VarM.f12263a + 1;
                nx1Var.f11040q = Collections.singletonList(bArr);
                jy1 jy1Var = new jy1(nx1Var);
                this.f11956c.b(jy1Var);
                int i14 = jy1Var.f9562q;
                iz.N(i14 != -1);
                ba0Var.t(i14);
                this.f11958e = true;
            }
        }
        v9 v9Var4 = this.j;
        boolean zE = v9Var4.e(i10);
        bn0 bn0Var = this.f11966n;
        if (zE) {
            bn0Var.z(iz.c(v9Var4.f13831d, (byte[]) v9Var4.f13832e), (byte[]) v9Var4.f13832e);
            bn0Var.G(5);
            ba0Var.u(j10, bn0Var);
        }
        v9 v9Var5 = this.f11963k;
        if (v9Var5.e(i10)) {
            bn0Var.z(iz.c(v9Var5.f13831d, (byte[]) v9Var5.f13832e), (byte[]) v9Var5.f13832e);
            bn0Var.G(5);
            ba0Var.u(j10, bn0Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void zza() {
        this.f11964l = 0L;
        this.f11965m = -9223372036854775807L;
        iz.R(this.f11959f);
        this.f11960g.a();
        this.f11961h.a();
        this.f11962i.a();
        this.j.a();
        this.f11963k.a();
        this.f11954a.f6841d.v(0);
        p9 p9Var = this.f11957d;
        if (p9Var != null) {
            p9Var.f11567f = false;
            p9Var.f11568g = false;
            p9Var.f11569h = false;
            p9Var.f11570i = false;
            p9Var.j = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void zzm() {
        this.f11956c.getClass();
        String str = zr0.f15760a;
        this.f11954a.f6841d.v(0);
        f(0, 0, this.f11964l, this.f11965m);
        d(0, 48, this.f11964l, this.f11965m);
    }
}
