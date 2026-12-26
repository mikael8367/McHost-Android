package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.uo1;
import com.google.android.recaptcha.internal.a;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g1 extends h1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f16440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f16442f;

    public g1(byte[] bArr, int i4, int i10) {
        f1.d(i4, i4 + i10, bArr.length);
        this.f16440d = bArr;
        this.f16441e = i4;
        this.f16442f = i10;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f1
    public final byte a(int i4) {
        return this.f16440d[this.f16441e + i4];
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f1
    public final int b() {
        return this.f16442f;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f1
    public final h1 e(int i4, int i10) {
        int iD = f1.d(i4, i10, this.f16442f);
        if (iD == 0) {
            return f1.f16410b;
        }
        return new g1(this.f16440d, this.f16441e + i4, iD);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f1
    public final void g(int i4, byte[] bArr) {
        System.arraycopy(this.f16440d, this.f16441e, bArr, 0, i4);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f1
    public final boolean i(f1 f1Var) {
        if (!(f1Var instanceof i1) && !(f1Var instanceof g1)) {
            return f1Var.i(this);
        }
        int iB = f1Var.b();
        int i4 = this.f16442f;
        if (i4 > iB) {
            throw new IllegalArgumentException("Length too large: " + i4 + i4);
        }
        if (i4 > f1Var.b()) {
            throw new IllegalArgumentException(a.k("Ran off end of other: 0, ", i4, f1Var.b(), ", "));
        }
        boolean z2 = f1Var instanceof i1;
        byte[] bArr = this.f16440d;
        int i10 = this.f16441e;
        if (z2) {
            return f1.h(i10, 0, i4, bArr, ((i1) f1Var).f16493d);
        }
        if (!(f1Var instanceof g1)) {
            return f1Var.e(0, i4).equals(e(i10, i4 + i10));
        }
        g1 g1Var = (g1) f1Var;
        return f1.h(i10, g1Var.f16441e, i4, bArr, g1Var.f16440d);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f1
    public final void k(m1 m1Var) {
        m1Var.i(this.f16440d, this.f16441e, this.f16442f);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f1
    public final int l(int i4, int i10) {
        return w1.a(i4, this.f16440d, this.f16441e, i10);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f1
    public final j1 m() {
        return uo1.v(this.f16440d, this.f16441e, this.f16442f);
    }
}
