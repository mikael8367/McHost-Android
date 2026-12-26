package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r1 extends s1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f18083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18085e;

    public r1(byte[] bArr, int i4, int i10) {
        s1.i(i4, i4 + i10, bArr.length);
        this.f18083c = bArr;
        this.f18084d = i4;
        this.f18085e = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.s1
    public final byte a(int i4) {
        int i10 = this.f18085e;
        if (((i10 - (i4 + 1)) | i4) >= 0) {
            return this.f18083c[this.f18084d + i4];
        }
        if (i4 < 0) {
            throw new ArrayIndexOutOfBoundsException(l.c.e(i4, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("Index > length: ", i4, i10, ", "));
    }

    @Override // com.google.android.gms.internal.play_billing.s1
    public final byte b(int i4) {
        return this.f18083c[this.f18084d + i4];
    }

    @Override // com.google.android.gms.internal.play_billing.s1
    public final int d(int i4, int i10) {
        return j2.a(i4, this.f18083c, this.f18084d, i10);
    }

    @Override // com.google.android.gms.internal.play_billing.s1
    public final int e() {
        return this.f18085e;
    }

    @Override // com.google.android.gms.internal.play_billing.s1
    public final s1 f(int i4, int i10) {
        int i11 = s1.i(i4, i10, this.f18085e);
        if (i11 == 0) {
            return s1.f18090b;
        }
        return new r1(this.f18083c, this.f18084d + i4, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.s1
    public final void g(u1 u1Var) {
        u1Var.s(this.f18083c, this.f18084d, this.f18085e);
    }

    @Override // com.google.android.gms.internal.play_billing.s1
    public final boolean h(s1 s1Var) {
        boolean z2 = s1Var instanceof t1;
        if (!z2 && !(s1Var instanceof r1)) {
            return s1Var.h(this);
        }
        int iE = s1Var.e();
        int i4 = this.f18085e;
        if (i4 > iE) {
            throw new IllegalArgumentException("Length too large: " + i4 + i4);
        }
        if (i4 > s1Var.e()) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.k("Ran off end of other: 0, ", i4, s1Var.e(), ", "));
        }
        byte[] bArr = this.f18083c;
        int i10 = this.f18084d;
        if (z2) {
            return s1.k(i10, 0, i4, bArr, ((t1) s1Var).f18098c);
        }
        if (!(s1Var instanceof r1)) {
            return s1Var.f(0, i4).equals(f(i10, i4 + i10));
        }
        r1 r1Var = (r1) s1Var;
        return s1.k(i10, r1Var.f18084d, i4, bArr, r1Var.f18083c);
    }
}
