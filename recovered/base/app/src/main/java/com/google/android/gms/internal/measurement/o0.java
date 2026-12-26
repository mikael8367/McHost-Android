package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends p0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f17503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17505e;

    public o0(byte[] bArr, int i4, int i10) {
        r0.l(i4, i4 + i10, bArr.length);
        this.f17503c = bArr;
        this.f17504d = i4;
        this.f17505e = i10;
    }

    @Override // com.google.android.gms.internal.measurement.r0
    public final byte a(int i4) {
        return this.f17503c[this.f17504d + i4];
    }

    @Override // com.google.android.gms.internal.measurement.r0
    public final int b() {
        return this.f17505e;
    }

    @Override // com.google.android.gms.internal.measurement.r0
    public final p0 d(int i4, int i10) {
        int iL = r0.l(i4, i10, this.f17505e);
        if (iL == 0) {
            return r0.f17593b;
        }
        return new o0(this.f17503c, this.f17504d + i4, iL);
    }

    @Override // com.google.android.gms.internal.measurement.r0
    public final void e(int i4, byte[] bArr) {
        System.arraycopy(this.f17503c, this.f17504d, bArr, 0, i4);
    }

    @Override // com.google.android.gms.internal.measurement.r0
    public final void f(w0 w0Var) {
        w0Var.d(this.f17503c, this.f17504d, this.f17505e);
    }

    @Override // com.google.android.gms.internal.measurement.r0
    public final boolean g(r0 r0Var) {
        boolean z2 = r0Var instanceof q0;
        if (!z2 && !(r0Var instanceof o0)) {
            return r0Var.g(this);
        }
        int iB = r0Var.b();
        int i4 = this.f17505e;
        if (i4 > iB) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 18 + String.valueOf(i4).length());
            sb2.append("Length too large: ");
            sb2.append(i4);
            sb2.append(i4);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (i4 > r0Var.b()) {
            int iB2 = r0Var.b();
            throw new IllegalArgumentException(x8.b.b(new StringBuilder(String.valueOf(i4).length() + 27 + String.valueOf(iB2).length()), "Ran off end of other: 0, ", i4, ", ", iB2));
        }
        byte[] bArr = this.f17503c;
        int i10 = this.f17504d;
        if (z2) {
            return r0.m(i10, 0, i4, bArr, ((q0) r0Var).f17568c);
        }
        if (!(r0Var instanceof o0)) {
            return r0Var.d(0, i4).equals(d(i10, i4 + i10));
        }
        o0 o0Var = (o0) r0Var;
        return r0.m(i10, o0Var.f17504d, i4, bArr, o0Var.f17503c);
    }

    @Override // com.google.android.gms.internal.measurement.r0
    public final int h(int i4, int i10) {
        return n1.a(i4, this.f17503c, this.f17504d, i10);
    }
}
