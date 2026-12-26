package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b9 implements p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a9 f6510a = new a9(null, 0, 1, "audio/ac4");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bn0 f6511b = new bn0(16384);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6512c;

    static {
        int i4 = yv0.f15408m0;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final boolean c(q2 q2Var) throws EOFException, InterruptedIOException {
        k2 k2Var;
        int i4;
        bn0 bn0Var = new bn0(10);
        int i10 = 0;
        while (true) {
            k2Var = (k2) q2Var;
            k2Var.l(bn0Var.f6617a, 0, 10, false);
            bn0Var.E(0);
            if (bn0Var.O() != 4801587) {
                break;
            }
            bn0Var.G(3);
            int iG = bn0Var.g();
            i10 += iG + 10;
            k2Var.b(iG, false);
        }
        k2Var.f9650f = 0;
        k2Var.b(i10, false);
        int i11 = 0;
        int i12 = i10;
        while (true) {
            int i13 = 7;
            k2Var.l(bn0Var.f6617a, 0, 7, false);
            bn0Var.E(0);
            int iL = bn0Var.L();
            if (iL == 44096 || iL == 44097) {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                byte[] bArr = bn0Var.f6617a;
                if (bArr.length < 7) {
                    i4 = -1;
                } else {
                    int i14 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                    if (i14 == 65535) {
                        i14 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
                    } else {
                        i13 = 4;
                    }
                    if (iL == 44097) {
                        i13 += 2;
                    }
                    i4 = i14 + i13;
                }
                if (i4 == -1) {
                    break;
                }
                k2Var.b(i4 - 7, false);
            } else {
                k2Var.f9650f = 0;
                i12++;
                if (i12 - i10 >= 8192) {
                    break;
                }
                k2Var.b(i12, false);
                i11 = 0;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void d(r2 r2Var) {
        this.f6510a.a(r2Var, new ga(Integer.MIN_VALUE, 0, 1));
        r2Var.z();
        r2Var.A(new t2(-9223372036854775807L, 0L));
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void e(long j, long j10) {
        this.f6512c = false;
        this.f6510a.zza();
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final int f(q2 q2Var, cf.e4 e4Var) {
        bn0 bn0Var = this.f6511b;
        int iF = q2Var.f(bn0Var.f6617a, 0, 16384);
        if (iF == -1) {
            return -1;
        }
        bn0Var.E(0);
        bn0Var.C(iF);
        boolean z2 = this.f6512c;
        a9 a9Var = this.f6510a;
        if (!z2) {
            a9Var.f6187o = 0L;
            this.f6512c = true;
        }
        a9Var.c(bn0Var);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void zzf() {
    }
}
