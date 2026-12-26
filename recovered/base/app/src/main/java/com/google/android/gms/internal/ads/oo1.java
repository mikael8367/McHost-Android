package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class oo1 extends no1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f11382c;

    public oo1(byte[] bArr) {
        bArr.getClass();
        this.f11382c = bArr;
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final byte e(int i4) {
        return this.f11382c[i4];
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final int f() {
        return this.f11382c.length;
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final qo1 g(int i4, int i10) {
        byte[] bArr = this.f11382c;
        int iB = qo1.b(i4, i10, bArr.length);
        return iB == 0 ? qo1.f12119b : new mo1(bArr, i4, iB);
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final qo1 h(int i4, int i10) {
        byte[] bArr = this.f11382c;
        int iB = qo1.b(i4, i10, bArr.length);
        return iB == 0 ? qo1.f12119b : new mo1(bArr, i4, iB);
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final void i(byte[] bArr, int i4, int i10, int i11) {
        System.arraycopy(this.f11382c, i4, bArr, i10, i11);
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final ByteBuffer j() {
        return ByteBuffer.wrap(this.f11382c).asReadOnlyBuffer();
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final void k(xo1 xo1Var) {
        byte[] bArr = this.f11382c;
        xo1Var.D(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final String l() {
        return new String(this.f11382c, StandardCharsets.ISO_8859_1);
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final boolean m(qo1 qo1Var) {
        boolean z2 = qo1Var instanceof oo1;
        byte[] bArr = this.f11382c;
        if (z2) {
            return Arrays.equals(bArr, ((oo1) qo1Var).f11382c);
        }
        return qo1Var instanceof mo1 ? w(qo1Var, 0, bArr.length) : qo1Var.m(this);
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final int o(int i4, int i10, int i11) {
        return np1.b(i4, this.f11382c, i10, i11);
    }

    @Override // com.google.android.gms.internal.ads.qo1
    public final uo1 p() {
        byte[] bArr = this.f11382c;
        return uo1.j(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.ads.no1
    public final boolean w(qo1 qo1Var, int i4, int i10) {
        int iF = qo1Var.f();
        byte[] bArr = this.f11382c;
        if (i10 > iF) {
            int length = String.valueOf(i10).length();
            int length2 = bArr.length;
            StringBuilder sb2 = new StringBuilder(length + 18 + String.valueOf(length2).length());
            sb2.append("Length too large: ");
            sb2.append(i10);
            sb2.append(length2);
            throw new IllegalArgumentException(sb2.toString());
        }
        int i11 = i4 + i10;
        if (i11 > qo1Var.f()) {
            int iF2 = qo1Var.f();
            int length3 = String.valueOf(i4).length();
            StringBuilder sb3 = new StringBuilder(length3 + 24 + String.valueOf(i10).length() + 2 + String.valueOf(iF2).length());
            a4.a.t(sb3, "Ran off end of other: ", i4, ", ", i10);
            throw new IllegalArgumentException(s.f0.m(iF2, ", ", sb3));
        }
        if (qo1Var instanceof oo1) {
            return qo1.d(0, i4, i10, bArr, ((oo1) qo1Var).f11382c);
        }
        if (!(qo1Var instanceof mo1)) {
            return qo1Var.h(i4, i11).equals(h(0, i10));
        }
        mo1 mo1Var = (mo1) qo1Var;
        return qo1.d(0, mo1Var.f10664d + i4, i10, bArr, mo1Var.f10663c);
    }
}
