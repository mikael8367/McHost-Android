package com.google.android.gms.internal.ads;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jg1 extends qe1 {
    public byte[] C;
    public int D;
    public int E;
    public boolean F;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v01 f9397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Uri f9398f;

    public jg1(byte[] bArr) {
        v01 v01Var = new v01(bArr, 1);
        super(false);
        this.f9397e = v01Var;
        iz.l(bArr.length > 0);
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public final long a(cm1 cm1Var) throws yk1 {
        b(cm1Var);
        this.f9398f = cm1Var.f6921a;
        byte[] bArr = this.f9397e.f13732a;
        this.C = bArr;
        long j = cm1Var.f6923c;
        int length = bArr.length;
        if (j > length) {
            throw new yk1();
        }
        int i4 = (int) j;
        this.D = i4;
        int i10 = length - i4;
        this.E = i10;
        long j10 = cm1Var.f6924d;
        if (j10 != -1) {
            this.E = (int) Math.min(i10, j10);
        }
        this.F = true;
        g(cm1Var);
        return j10 != -1 ? j10 : this.E;
    }

    @Override // com.google.android.gms.internal.ads.zt1
    public final int f(byte[] bArr, int i4, int i10) {
        if (i10 == 0) {
            return 0;
        }
        int i11 = this.E;
        if (i11 == 0) {
            return -1;
        }
        int iMin = Math.min(i10, i11);
        byte[] bArr2 = this.C;
        bArr2.getClass();
        System.arraycopy(bArr2, this.D, bArr, i4, iMin);
        this.D += iMin;
        this.E -= iMin;
        n(iMin);
        return iMin;
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public final Uri zzc() {
        return this.f9398f;
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public final void zzd() {
        if (this.F) {
            this.F = false;
            o();
        }
        this.f9398f = null;
        this.C = null;
    }
}
