package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t1 extends s1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f18098c;

    public t1(byte[] bArr) {
        bArr.getClass();
        this.f18098c = bArr;
    }

    @Override // com.google.android.gms.internal.play_billing.s1
    public final byte a(int i4) {
        return this.f18098c[i4];
    }

    @Override // com.google.android.gms.internal.play_billing.s1
    public final byte b(int i4) {
        return this.f18098c[i4];
    }

    @Override // com.google.android.gms.internal.play_billing.s1
    public final int d(int i4, int i10) {
        return j2.a(i4, this.f18098c, 0, i10);
    }

    @Override // com.google.android.gms.internal.play_billing.s1
    public final int e() {
        return this.f18098c.length;
    }

    @Override // com.google.android.gms.internal.play_billing.s1
    public final s1 f(int i4, int i10) {
        byte[] bArr = this.f18098c;
        int i11 = s1.i(0, i10, bArr.length);
        return i11 == 0 ? s1.f18090b : new r1(bArr, 0, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.s1
    public final void g(u1 u1Var) {
        byte[] bArr = this.f18098c;
        u1Var.s(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.play_billing.s1
    public final boolean h(s1 s1Var) {
        boolean z2 = s1Var instanceof t1;
        byte[] bArr = this.f18098c;
        if (z2) {
            return Arrays.equals(bArr, ((t1) s1Var).f18098c);
        }
        boolean z8 = s1Var instanceof r1;
        if (!z8) {
            return s1Var.h(this);
        }
        r1 r1Var = (r1) s1Var;
        int i4 = r1Var.f18085e;
        int length = bArr.length;
        if (length > i4) {
            throw new IllegalArgumentException("Length too large: " + length + length);
        }
        if (length > i4) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.k("Ran off end of other: 0, ", length, i4, ", "));
        }
        if (z2) {
            return s1.k(0, 0, length, bArr, ((t1) s1Var).f18098c);
        }
        if (!z8) {
            return s1Var.f(0, length).equals(f(0, length));
        }
        return s1.k(0, r1Var.f18084d, length, bArr, r1Var.f18083c);
    }
}
