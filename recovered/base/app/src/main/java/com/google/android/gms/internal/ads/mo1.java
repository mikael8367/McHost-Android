package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mo1 extends no1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f10663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10665e;

    public mo1(byte[] bArr, int i4, int i10) {
        qo1.b(i4, i4 + i10, bArr.length);
        this.f10663c = bArr;
        this.f10664d = i4;
        this.f10665e = i10;
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final byte e(int i4) {
        return this.f10663c[this.f10664d + i4];
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final int f() {
        return this.f10665e;
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final qo1 g(int i4, int i10) {
        int iB = qo1.b(i4, i10, this.f10665e);
        if (iB == 0) {
            return qo1.f12119b;
        }
        return new mo1(this.f10663c, this.f10664d + i4, iB);
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final qo1 h(int i4, int i10) {
        int iB = qo1.b(i4, i10, this.f10665e);
        if (iB == 0) {
            return qo1.f12119b;
        }
        return new mo1(this.f10663c, this.f10664d + i4, iB);
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final void i(byte[] bArr, int i4, int i10, int i11) {
        System.arraycopy(this.f10663c, this.f10664d + i4, bArr, i10, i11);
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final ByteBuffer j() {
        return ByteBuffer.wrap(this.f10663c, this.f10664d, this.f10665e).asReadOnlyBuffer();
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final void k(xo1 xo1Var) {
        xo1Var.D(this.f10663c, this.f10664d, this.f10665e);
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final String l() {
        Charset charset = StandardCharsets.ISO_8859_1;
        return new String(this.f10663c, this.f10664d, this.f10665e, charset);
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final boolean m(qo1 qo1Var) {
        return ((qo1Var instanceof oo1) || (qo1Var instanceof mo1)) ? w(qo1Var, 0, this.f10665e) : qo1Var.m(this);
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final int o(int i4, int i10, int i11) {
        return np1.b(i4, this.f10663c, this.f10664d + i10, i11);
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final uo1 p() {
        return uo1.j(this.f10663c, this.f10664d, this.f10665e);
    }

    @Override // com.google.android.gms.internal.ads.no1
    public final boolean w(qo1 qo1Var, int i4, int i10) {
        if (i10 > qo1Var.f()) {
            int length = String.valueOf(i10).length();
            int i11 = this.f10665e;
            StringBuilder sb2 = new StringBuilder(length + 18 + String.valueOf(i11).length());
            sb2.append("Length too large: ");
            sb2.append(i10);
            sb2.append(i11);
            throw new IllegalArgumentException(sb2.toString());
        }
        int i12 = i4 + i10;
        if (i12 > qo1Var.f()) {
            int iF = qo1Var.f();
            int length2 = String.valueOf(i4).length();
            StringBuilder sb3 = new StringBuilder(length2 + 24 + String.valueOf(i10).length() + 2 + String.valueOf(iF).length());
            a4.a.t(sb3, "Ran off end of other: ", i4, ", ", i10);
            throw new IllegalArgumentException(s.f0.m(iF, ", ", sb3));
        }
        boolean z2 = qo1Var instanceof oo1;
        byte[] bArr = this.f10663c;
        int i13 = this.f10664d;
        if (z2) {
            return qo1.d(i13, i4, i10, bArr, ((oo1) qo1Var).f11382c);
        }
        if (!(qo1Var instanceof mo1)) {
            return qo1Var.h(i4, i12).equals(h(i13, i10 + i13));
        }
        mo1 mo1Var = (mo1) qo1Var;
        return qo1.d(i13, mo1Var.f10664d + i4, i10, bArr, mo1Var.f10663c);
    }
}
