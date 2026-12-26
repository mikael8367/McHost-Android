package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z20 implements i30 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f15523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f15524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f15525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f15526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f15527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f15528f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f15529g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u30 f15530h;

    public z20(u30 u30Var) {
        this.f15530h = u30Var;
        int i4 = u30Var.f13460h;
        this.f15523a = new float[i4];
        int i10 = i4 * u30Var.f13454b;
        this.f15524b = new float[i10];
        this.f15525c = new float[i10];
        this.f15526d = new float[i10];
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final /* synthetic */ Object a() {
        return this.f15525c;
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final void b(int i4) {
        this.f15524b = n(this.f15524b, this.f15530h.j, i4);
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final void c(int i4) {
        this.f15525c = n(this.f15525c, this.f15530h.f13462k, i4);
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final int d(int i4, int i10, int i11) {
        return m(this.f15524b, i4, i10, i11);
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final void e(int i4, long j, long j10) {
        int i10 = 0;
        while (true) {
            u30 u30Var = this.f15530h;
            int i11 = u30Var.f13454b;
            if (i10 >= i11) {
                return;
            }
            float[] fArr = this.f15525c;
            int i12 = u30Var.f13462k;
            float[] fArr2 = this.f15526d;
            int i13 = (i4 * i11) + i10;
            float f10 = fArr2[i13];
            float f11 = fArr2[i13 + i11];
            long j11 = ((long) u30Var.f13465n) * j;
            int i14 = u30Var.f13464m;
            long j12 = ((long) (i14 + 1)) * j10;
            long j13 = j12 - j11;
            long j14 = j12 - (((long) i14) * j10);
            fArr[(i12 * i11) + i10] = ((j13 * f10) + ((j14 - j13) * f11)) / j14;
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final void f(int i4) {
        this.f15526d = n(this.f15526d, this.f15530h.f13463l, i4);
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final void g(int i4, int i10, int i11, int i12, int i13) {
        float[] fArr = this.f15525c;
        float[] fArr2 = this.f15524b;
        for (int i14 = 0; i14 < i10; i14++) {
            int i15 = (i12 * i10) + i14;
            int i16 = (i13 * i10) + i14;
            int i17 = (i11 * i10) + i14;
            for (int i18 = 0; i18 < i4; i18++) {
                fArr[i17] = ((fArr2[i16] * i18) + (fArr2[i15] * (i4 - i18))) / i4;
                i17 += i10;
                i15 += i10;
                i16 += i10;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final void h(int i4, int i10) {
        int i11;
        int i12 = 0;
        while (true) {
            u30 u30Var = this.f15530h;
            if (i12 >= u30Var.f13460h / i10) {
                return;
            }
            double d10 = 0.0d;
            int i13 = 0;
            while (true) {
                int i14 = u30Var.f13454b;
                i11 = i14 * i10;
                if (i13 < i11) {
                    d10 += (double) this.f15524b[(i11 * i12) + (i14 * i4) + i13];
                    i13++;
                }
            }
            this.f15523a[i12] = (float) (d10 / ((double) i11));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final void i(int i4, ByteBuffer byteBuffer) {
        u30 u30Var = this.f15530h;
        byteBuffer.asFloatBuffer().get(this.f15524b, u30Var.j * u30Var.f13454b, i4 / 4);
        byteBuffer.position(byteBuffer.position() + i4);
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final void j(int i4, int i10) {
        for (int i11 = 0; i11 < this.f15530h.f13454b * i10; i11++) {
            this.f15524b[i4 + i11] = 0.0f;
        }
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final int k(int i4, int i10) {
        return m(this.f15523a, 0, i4, i10);
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final void l(int i4, ByteBuffer byteBuffer) {
        u30 u30Var = this.f15530h;
        byteBuffer.asFloatBuffer().put(this.f15525c, 0, u30Var.f13454b * i4);
        byteBuffer.position((i4 * 4 * u30Var.f13454b) + byteBuffer.position());
    }

    public final int m(float[] fArr, int i4, int i10, int i11) {
        int i12 = 255;
        int i13 = 0;
        double d10 = 0.0d;
        double d11 = 1.0d;
        int i14 = i10;
        while (true) {
            double d12 = i12;
            double d13 = i13;
            if (i14 > i11) {
                this.f15527e = d11 / d13;
                this.f15528f = d10 / d12;
                return i13;
            }
            int i15 = 0;
            double dAbs = 0.0d;
            while (i15 < i14) {
                int i16 = this.f15530h.f13454b * i4;
                dAbs += (double) Math.abs(fArr[i16 + i15] - fArr[(i16 + i14) + i15]);
                i15++;
                i12 = i12;
            }
            int i17 = i12;
            double d14 = d13 * dAbs;
            double d15 = i14;
            double d16 = d11 * d15;
            if (d14 < d16) {
                d11 = dAbs;
            }
            if (d14 < d16) {
                i13 = i14;
            }
            double d17 = d12 * dAbs;
            double d18 = d15 * d10;
            if (d17 > d18) {
                d10 = dAbs;
            }
            i12 = d17 > d18 ? i14 : i17;
            i14++;
        }
    }

    public final float[] n(float[] fArr, int i4, int i10) {
        int length = fArr.length;
        int i11 = this.f15530h.f13454b;
        int i12 = length / i11;
        return i4 + i10 <= i12 ? fArr : Arrays.copyOf(fArr, (((i12 * 3) / 2) + i10) * i11);
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final int zza() {
        return 4;
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final boolean zzc() {
        double d10 = this.f15527e;
        return d10 != 0.0d && this.f15530h.f13467p != 0 && this.f15528f <= d10 * 3.0d && d10 + d10 > this.f15529g * 3.0d;
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final void zzg() {
        this.f15529g = 0.0d;
        this.f15527e = 0.0d;
        this.f15528f = 0.0d;
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final void zzi() {
        this.f15529g = this.f15527e;
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final /* synthetic */ Object zzp() {
        return this.f15526d;
    }

    @Override // com.google.android.gms.internal.ads.i30
    public final /* synthetic */ Object zzr() {
        return this.f15524b;
    }
}
