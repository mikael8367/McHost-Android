package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ka implements ja {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r2 f9756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l3 f9757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ma f9758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final jy1 f9759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f9761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9762g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9763h;

    public ka(r2 r2Var, l3 l3Var, ma maVar, String str, int i4) throws ra {
        this.f9756a = r2Var;
        this.f9757b = l3Var;
        this.f9758c = maVar;
        int i10 = maVar.f10520a;
        int i11 = maVar.f10521b;
        int i12 = maVar.f10523d * i10;
        int i13 = maVar.f10522c;
        int i14 = i12 / 8;
        if (i13 != i14) {
            throw ra.a(null, x8.b.b(new StringBuilder(String.valueOf(i14).length() + 28 + String.valueOf(i13).length()), "Expected block size: ", i14, "; got: ", i13));
        }
        int i15 = i11 * i14;
        int i16 = i15 * 8;
        int iMax = Math.max(i14, i15 / 10);
        this.f9760e = iMax;
        nx1 nx1Var = new nx1();
        nx1Var.d("audio/wav");
        nx1Var.e(str);
        nx1Var.f11032h = i16;
        nx1Var.f11033i = i16;
        nx1Var.f11038o = iMax;
        nx1Var.G = i10;
        int i17 = maVar.f10524e;
        nx1Var.H = i17 == 0 ? -1 : i17 << 2;
        nx1Var.I = i11;
        nx1Var.J = i4;
        this.f9759d = new jy1(nx1Var);
    }

    @Override // com.google.android.gms.internal.ads.ja
    public final void a(long j) {
        this.f9761f = j;
        this.f9762g = 0;
        this.f9763h = 0L;
    }

    @Override // com.google.android.gms.internal.ads.ja
    public final boolean b(q2 q2Var, long j) {
        int i4;
        int i10;
        long j10 = j;
        while (j10 > 0 && (i4 = this.f9762g) < (i10 = this.f9760e)) {
            int iD = this.f9757b.d(q2Var, (int) Math.min(i10 - i4, j10), true);
            if (iD == -1) {
                j10 = 0;
            } else {
                this.f9762g += iD;
                j10 -= (long) iD;
            }
        }
        int i11 = this.f9762g;
        ma maVar = this.f9758c;
        int i12 = maVar.f10522c;
        int i13 = i11 / i12;
        if (i13 > 0) {
            long jW = this.f9761f + zr0.w(this.f9763h, 1000000L, maVar.f10521b, RoundingMode.DOWN);
            int i14 = i13 * i12;
            int i15 = this.f9762g - i14;
            this.f9757b.e(jW, 1, i14, i15, null);
            this.f9763h += (long) i13;
            this.f9762g = i15;
        }
        return j10 <= 0;
    }

    @Override // com.google.android.gms.internal.ads.ja
    public final void c(int i4, long j) {
        this.f9756a.A(new na(this.f9758c, 1, i4, j));
        this.f9757b.b(this.f9759d);
    }
}
