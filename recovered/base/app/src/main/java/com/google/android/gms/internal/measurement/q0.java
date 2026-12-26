package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q0 extends p0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f17568c;

    public q0(byte[] bArr) {
        bArr.getClass();
        this.f17568c = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.r0
    public final byte a(int i4) {
        return this.f17568c[i4];
    }

    @Override // com.google.android.gms.internal.measurement.r0
    public final int b() {
        return this.f17568c.length;
    }

    @Override // com.google.android.gms.internal.measurement.r0
    public final p0 d(int i4, int i10) {
        byte[] bArr = this.f17568c;
        int iL = r0.l(0, i10, bArr.length);
        return iL == 0 ? r0.f17593b : new o0(bArr, 0, iL);
    }

    @Override // com.google.android.gms.internal.measurement.r0
    public final void e(int i4, byte[] bArr) {
        System.arraycopy(this.f17568c, 0, bArr, 0, i4);
    }

    @Override // com.google.android.gms.internal.measurement.r0
    public final void f(w0 w0Var) {
        byte[] bArr = this.f17568c;
        w0Var.d(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.measurement.r0
    public final boolean g(r0 r0Var) {
        boolean z2 = r0Var instanceof q0;
        byte[] bArr = this.f17568c;
        if (z2) {
            return Arrays.equals(bArr, ((q0) r0Var).f17568c);
        }
        boolean z8 = r0Var instanceof o0;
        if (!z8) {
            return r0Var.g(this);
        }
        o0 o0Var = (o0) r0Var;
        int i4 = o0Var.f17505e;
        int length = bArr.length;
        if (length > i4) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 18 + String.valueOf(length).length());
            sb2.append("Length too large: ");
            sb2.append(length);
            sb2.append(length);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (length > i4) {
            throw new IllegalArgumentException(x8.b.b(new StringBuilder(String.valueOf(length).length() + 27 + String.valueOf(i4).length()), "Ran off end of other: 0, ", length, ", ", i4));
        }
        if (z2) {
            return r0.m(0, 0, length, bArr, ((q0) r0Var).f17568c);
        }
        if (!z8) {
            return r0Var.d(0, length).equals(d(0, length));
        }
        return r0.m(0, o0Var.f17504d, length, bArr, o0Var.f17503c);
    }

    @Override // com.google.android.gms.internal.measurement.r0
    public final int h(int i4, int i10) {
        return n1.a(i4, this.f17568c, 0, i10);
    }
}
