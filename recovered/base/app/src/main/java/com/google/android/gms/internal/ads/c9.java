package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c9 implements p2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bn0 f6829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final gl0 f6830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r2 f6831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f6832f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6835i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d9 f6827a = new d9(null, 0, "audio/mp4a-latm", true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bn0 f6828b = new bn0(2048);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f6833g = -1;

    static {
        int i4 = r41.O;
    }

    public c9() {
        bn0 bn0Var = new bn0(10);
        this.f6829c = bn0Var;
        byte[] bArr = bn0Var.f6617a;
        this.f6830d = new gl0(bArr, bArr.length);
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final boolean c(q2 q2Var) throws EOFException, InterruptedIOException {
        bn0 bn0Var;
        k2 k2Var;
        int i4 = 0;
        while (true) {
            bn0Var = this.f6829c;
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
        if (this.f6833g == -1) {
            this.f6833g = i4;
        }
        int i10 = 0;
        int i11 = 0;
        int i12 = i4;
        do {
            k2Var.l(bn0Var.f6617a, 0, 2, false);
            bn0Var.E(0);
            if ((bn0Var.L() & 65526) == 65520) {
                i10++;
                if (i10 >= 4 && i11 > 188) {
                    return true;
                }
                k2Var.l(bn0Var.f6617a, 0, 4, false);
                gl0 gl0Var = this.f6830d;
                gl0Var.d(14);
                int iH = gl0Var.h(13);
                if (iH <= 6) {
                    i12++;
                    k2Var.f9650f = 0;
                    k2Var.b(i12, false);
                } else {
                    k2Var.b(iH - 6, false);
                    i11 += iH;
                }
            } else {
                i12++;
                k2Var.f9650f = 0;
                k2Var.b(i12, false);
            }
            i10 = 0;
            i11 = 0;
        } while (i12 - i4 < 8192);
        return false;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void d(r2 r2Var) {
        this.f6831e = r2Var;
        this.f6827a.a(r2Var, new ga(Integer.MIN_VALUE, 0, 1));
        r2Var.z();
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void e(long j, long j10) {
        this.f6834h = false;
        this.f6827a.zza();
        this.f6832f = j10;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final int f(q2 q2Var, cf.e4 e4Var) throws ra {
        this.f6831e.getClass();
        bn0 bn0Var = this.f6828b;
        int iF = q2Var.f(bn0Var.f6617a, 0, 2048);
        if (!this.f6835i) {
            this.f6831e.A(new t2(-9223372036854775807L, 0L));
            this.f6835i = true;
        }
        if (iF == -1) {
            return -1;
        }
        bn0Var.E(0);
        bn0Var.C(iF);
        boolean z2 = this.f6834h;
        d9 d9Var = this.f6827a;
        if (!z2) {
            d9Var.f7203u = this.f6832f;
            this.f6834h = true;
        }
        d9Var.c(bn0Var);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void zzf() {
    }
}
