package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l30 implements i30 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final short[] f10021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public short[] f10022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public short[] f10023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public short[] f10024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u30 f10028h;

    public l30(u30 u30Var) {
        this.f10028h = u30Var;
        int i4 = u30Var.f13460h;
        this.f10021a = new short[i4];
        int i10 = i4 * u30Var.f13454b;
        this.f10022b = new short[i10];
        this.f10023c = new short[i10];
        this.f10024d = new short[i10];
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final /* synthetic */ Object a() {
        return this.f10023c;
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final void b(int i4) {
        this.f10022b = n(this.f10022b, this.f10028h.j, i4);
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final void c(int i4) {
        this.f10023c = n(this.f10023c, this.f10028h.f13462k, i4);
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final int d(int i4, int i10, int i11) {
        return m(this.f10022b, i4, i10, i11);
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final void e(int i4, long j, long j10) {
        int i10 = 0;
        while (true) {
            u30 u30Var = this.f10028h;
            int i11 = u30Var.f13454b;
            if (i10 >= i11) {
                return;
            }
            short[] sArr = this.f10023c;
            int i12 = u30Var.f13462k;
            short[] sArr2 = this.f10024d;
            int i13 = (i4 * i11) + i10;
            short s3 = sArr2[i13];
            short s10 = sArr2[i13 + i11];
            long j11 = ((long) u30Var.f13465n) * j;
            int i14 = u30Var.f13464m;
            long j12 = ((long) i14) * j10;
            long j13 = ((long) (i14 + 1)) * j10;
            int i15 = i10;
            long j14 = j13 - j12;
            long j15 = j13 - j11;
            sArr[(i12 * i11) + i15] = (short) ((((j14 - j15) * ((long) s10)) + (j15 * ((long) s3))) / j14);
            i10 = i15 + 1;
        }
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final void f(int i4) {
        this.f10024d = n(this.f10024d, this.f10028h.f13463l, i4);
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final void g(int i4, int i10, int i11, int i12, int i13) {
        short[] sArr = this.f10023c;
        short[] sArr2 = this.f10022b;
        for (int i14 = 0; i14 < i10; i14++) {
            int i15 = (i12 * i10) + i14;
            int i16 = (i13 * i10) + i14;
            int i17 = (i11 * i10) + i14;
            for (int i18 = 0; i18 < i4; i18++) {
                sArr[i17] = (short) (((sArr2[i16] * i18) + ((i4 - i18) * sArr2[i15])) / i4);
                i17 += i10;
                i15 += i10;
                i16 += i10;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final void h(int i4, int i10) {
        int i11;
        short[] sArr = this.f10022b;
        int i12 = 0;
        while (true) {
            u30 u30Var = this.f10028h;
            if (i12 >= u30Var.f13460h / i10) {
                return;
            }
            int i13 = 0;
            int i14 = 0;
            while (true) {
                int i15 = u30Var.f13454b;
                i11 = i15 * i10;
                if (i13 < i11) {
                    i14 += sArr[(i11 * i12) + (i15 * i4) + i13];
                    i13++;
                }
            }
            this.f10021a[i12] = (short) (i14 / i11);
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final void i(int i4, ByteBuffer byteBuffer) {
        u30 u30Var = this.f10028h;
        byteBuffer.asShortBuffer().get(this.f10022b, u30Var.j * u30Var.f13454b, i4 / 2);
        byteBuffer.position(byteBuffer.position() + i4);
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final void j(int i4, int i10) {
        for (int i11 = 0; i11 < this.f10028h.f13454b * i10; i11++) {
            this.f10022b[i4 + i11] = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final int k(int i4, int i10) {
        return m(this.f10021a, 0, i4, i10);
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final void l(int i4, ByteBuffer byteBuffer) {
        u30 u30Var = this.f10028h;
        byteBuffer.asShortBuffer().put(this.f10023c, 0, u30Var.f13454b * i4);
        byteBuffer.position(((i4 + i4) * u30Var.f13454b) + byteBuffer.position());
    }

    public final int m(short[] sArr, int i4, int i10, int i11) {
        int i12 = 1;
        int i13 = 255;
        int i14 = 0;
        int i15 = 0;
        while (i10 <= i11) {
            int iAbs = 0;
            for (int i16 = 0; i16 < i10; i16++) {
                int i17 = this.f10028h.f13454b * i4;
                iAbs += Math.abs(sArr[i17 + i16] - sArr[(i17 + i10) + i16]);
            }
            int i18 = iAbs * i14;
            int i19 = i12 * i10;
            if (i18 < i19) {
                i12 = iAbs;
            }
            if (i18 < i19) {
                i14 = i10;
            }
            int i20 = iAbs * i13;
            int i21 = i15 * i10;
            if (i20 > i21) {
                i15 = iAbs;
            }
            if (i20 > i21) {
                i13 = i10;
            }
            i10++;
        }
        this.f10025e = i12 / i14;
        this.f10026f = i15 / i13;
        return i14;
    }

    public final short[] n(short[] sArr, int i4, int i10) {
        int length = sArr.length;
        int i11 = this.f10028h.f13454b;
        int i12 = length / i11;
        return i4 + i10 <= i12 ? sArr : Arrays.copyOf(sArr, (((i12 * 3) / 2) + i10) * i11);
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final int zza() {
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final boolean zzc() {
        int i4 = this.f10025e;
        return i4 != 0 && this.f10028h.f13467p != 0 && this.f10026f <= i4 * 3 && i4 + i4 > this.f10027g * 3;
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final void zzg() {
        this.f10027g = 0;
        this.f10025e = 0;
        this.f10026f = 0;
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final void zzi() {
        this.f10027g = this.f10025e;
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final /* synthetic */ Object zzp() {
        return this.f10024d;
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final /* synthetic */ Object zzr() {
        return this.f10022b;
    }
}
