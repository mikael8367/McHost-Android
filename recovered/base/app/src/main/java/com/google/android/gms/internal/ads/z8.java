package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z8 implements p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a9 f15591a = new a9(null, 0, 0, "audio/ac3");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bn0 f15592b = new bn0(2786);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15593c;

    static {
        int i4 = s80.J;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final boolean c(q2 q2Var) throws EOFException, InterruptedIOException {
        k2 k2Var;
        int I;
        bn0 bn0Var = new bn0(10);
        int i4 = 0;
        while (true) {
            k2Var = (k2) q2Var;
            k2Var.l(bn0Var.f6617a, 0, 10, false);
            bn0Var.E(0);
            if (bn0Var.O() != 4801587) {
                break;
            }
            bn0Var.G(3);
            int iG = bn0Var.g();
            i4 += iG + 10;
            k2Var.b(iG, false);
        }
        k2Var.f9650f = 0;
        k2Var.b(i4, false);
        int i10 = 0;
        int i11 = i4;
        while (true) {
            k2Var.l(bn0Var.f6617a, 0, 6, false);
            bn0Var.E(0);
            if (bn0Var.L() != 2935) {
                k2Var.f9650f = 0;
                i11++;
                if (i11 - i4 >= 8192) {
                    break;
                }
                k2Var.b(i11, false);
                i10 = 0;
            } else {
                i10++;
                if (i10 >= 4) {
                    return true;
                }
                byte[] bArr = bn0Var.f6617a;
                if (bArr.length < 6) {
                    I = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    int i12 = (((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1;
                    I = i12 + i12;
                } else {
                    byte b10 = bArr[4];
                    I = iz.I((b10 & 192) >> 6, b10 & 63);
                }
                if (I == -1) {
                    break;
                }
                k2Var.b(I - 6, false);
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void d(r2 r2Var) {
        this.f15591a.a(r2Var, new ga(Integer.MIN_VALUE, 0, 1));
        r2Var.z();
        r2Var.A(new t2(-9223372036854775807L, 0L));
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void e(long j, long j10) {
        this.f15593c = false;
        this.f15591a.zza();
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final int f(q2 q2Var, cf.e4 e4Var) {
        bn0 bn0Var = this.f15592b;
        int iF = q2Var.f(bn0Var.f6617a, 0, 2786);
        if (iF == -1) {
            return -1;
        }
        bn0Var.E(0);
        bn0Var.C(iF);
        boolean z2 = this.f15593c;
        a9 a9Var = this.f15591a;
        if (!z2) {
            a9Var.f6187o = 0L;
            this.f15593c = true;
        }
        a9Var.c(bn0Var);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void zzf() {
    }
}
