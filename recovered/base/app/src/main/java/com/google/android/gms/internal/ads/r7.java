package com.google.android.gms.internal.ads;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r7 implements l3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l3 f12337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p7 f12338b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q7 f12343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public jy1 f12344h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f12345i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12340d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12341e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f12342f = zr0.f15761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bn0 f12339c = new bn0();

    public r7(l3 l3Var, p7 p7Var) {
        this.f12337a = l3Var;
        this.f12338b = p7Var;
    }

    @Override // com.google.android.gms.internal.ads.l3
    public final void b(jy1 jy1Var) {
        String str = jy1Var.f9560o;
        str.getClass();
        iz.l(ea.f(str) == 3);
        boolean zEquals = jy1Var.equals(this.f12344h);
        p7 p7Var = this.f12338b;
        if (!zEquals) {
            this.f12344h = jy1Var;
            this.f12343g = p7Var.f(jy1Var) ? p7Var.i(jy1Var) : null;
        }
        q7 q7Var = this.f12343g;
        l3 l3Var = this.f12337a;
        if (q7Var == null) {
            l3Var.b(jy1Var);
            return;
        }
        nx1 nx1Var = new nx1(jy1Var);
        nx1Var.e("application/x-media3-cues");
        nx1Var.j = str;
        nx1Var.f11042s = Long.MAX_VALUE;
        nx1Var.N = p7Var.g(jy1Var);
        l3Var.b(new jy1(nx1Var));
    }

    @Override // com.google.android.gms.internal.ads.l3
    public final int c(zt1 zt1Var, int i4, boolean z2) throws EOFException {
        if (this.f12343g == null) {
            return this.f12337a.c(zt1Var, i4, z2);
        }
        g(i4);
        int iF = zt1Var.f(this.f12342f, this.f12341e, i4);
        if (iF != -1) {
            this.f12341e += iF;
            return iF;
        }
        if (z2) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.google.android.gms.internal.ads.l3
    public final void e(long j, int i4, int i10, int i11, j3 j3Var) {
        if (this.f12343g == null) {
            this.f12337a.e(j, i4, i10, i11, j3Var);
            return;
        }
        iz.u("DRM on subtitles is not supported", j3Var == null);
        int i12 = (this.f12341e - i11) - i10;
        try {
            this.f12343g.e(this.f12342f, i12, i10, new b7.c(this, j, i4));
        } catch (RuntimeException e10) {
            if (!this.f12345i) {
                throw e10;
            }
            yv0.E("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", e10);
        }
        int i13 = i12 + i10;
        this.f12340d = i13;
        if (i13 == this.f12341e) {
            this.f12340d = 0;
            this.f12341e = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.l3
    public final void f(bn0 bn0Var, int i4, int i10) {
        if (this.f12343g == null) {
            this.f12337a.f(bn0Var, i4, i10);
            return;
        }
        g(i4);
        bn0Var.H(this.f12342f, this.f12341e, i4);
        this.f12341e += i4;
    }

    public final void g(int i4) {
        int length = this.f12342f.length;
        int i10 = this.f12341e;
        if (length - i10 >= i4) {
            return;
        }
        int i11 = i10 - this.f12340d;
        int iMax = Math.max(i11 + i11, i4 + i11);
        byte[] bArr = this.f12342f;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.f12340d, bArr2, 0, i11);
        this.f12340d = 0;
        this.f12341e = i11;
        this.f12342f = bArr2;
    }
}
